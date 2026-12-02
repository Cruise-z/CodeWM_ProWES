
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix, finderHelper);
        matrixHelper.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        Validator validator = new Validator();
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    m[r][c] = true;    // top-left
                    m[r][m.length - 9 + c] = true;    // top-right
                    m[m.length - 9 + r][c] = true;    // bottom-left
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);       // top-left
            fp.apply(m, 0, m.length - 7); // top-right
            fp.apply(m, m.length - 7, 0); // bottom-left
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int CORE_SIZE = 3;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    boolean cell = !((r >= 2 && r <= 4) && (c >= 2 && c <= 4));
                    m[row + r][col + c] = cell;
                }
            }
            for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                    if (r < 0 || r >= SIZE + 2 * QUIET_ZONE || c < 0 || c >= SIZE + 2 * QUIET_ZONE) {
                        m[row + r][col + c] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    boolean cell = !((r >= 2 && r <= 4) && (c >= 2 && c <= 4));
                    if (m[row + r][col + c] != cell) {
                        return false;
                    }
                }
            }
            for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                    if ((r < 0 || r >= SIZE + 2 * QUIET_ZONE || c < 0 || c >= SIZE + 2 * QUIET_ZONE) && m[row + r][col + c]) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, m.length - 7) && fp.validate(m, m.length - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixHelper.dataCellsOrder(m.length);
            int headerSize = 8;
            int headerEnd = Math.min(headerSize, order.size());
            boolean[] headerBits = new boolean[headerEnd];
            for (int i = 0; i < headerEnd; i++) {
                int[] cell = order.get(i);
                headerBits[i] = m[cell[0]][cell[1]];
            }
            int payloadLength = bytesToInt(encoder.fromBitsToBytes(headerBits)[0]);
            int actualLength = order.size() - headerSize - 8;
            if (payloadLength > actualLength) {
                return false;
            }
            boolean[] payloadBits = new boolean[payloadLength * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] cell = order.get(headerSize + i);
                payloadBits[i] = m[cell[0]][cell[1]];
            }
            boolean[] checksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] cell = order.get(headerSize + payloadBits.length + i);
                checksumBits[i] = m[cell[0]][cell[1]];
            }
            byte computedChecksum = encoder.computeChecksum(encoder.fromBitsToBytes(payloadBits));
            byte providedChecksum = encoder.fromBitsToBytes(checksumBits)[0];
            return computedChecksum == providedChecksum;
        }

        private int bytesToInt(byte b) {
            return b & 0xFF;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixHelper.dataCellsOrder(m.length);
            int headerSize = 8;
            int headerEnd = Math.min(headerSize, order.size());
            boolean[] headerBits = new boolean[headerEnd];
            for (int i = 0; i < headerEnd; i++) {
                int[] cell = order.get(i);
                headerBits[i] = m[cell[0]][cell[1]];
            }
            int payloadLength = bytesToInt(encoder.fromBitsToBytes(headerBits)[0]);
            boolean[] payloadBits = new boolean[payloadLength * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] cell = order.get(headerSize + i);
                payloadBits[i] = m[cell[0]][cell[1]];
            }
            byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }

        private int bytesToInt(byte b) {
            return b & 0xFF;
        }
    }
}