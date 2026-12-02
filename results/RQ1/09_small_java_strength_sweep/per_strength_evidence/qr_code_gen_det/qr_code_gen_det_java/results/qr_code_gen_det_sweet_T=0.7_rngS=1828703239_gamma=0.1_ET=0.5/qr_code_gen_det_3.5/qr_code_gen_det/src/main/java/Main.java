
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
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    int actualRow = row + r;
                    int actualCol = col + c;
                    if (actualRow >= 0 && actualRow < m.length && actualCol >= 0 && actualCol < m.length) {
                        boolean isBorder = Math.abs(r) == QUIET_ZONE || Math.abs(c) == QUIET_ZONE ||
                                (Math.abs(r) <= 1 && Math.abs(c) <= 1) || (Math.abs(r) == 3 && Math.abs(c) == 3);
                        m[actualRow][actualCol] = !isBorder;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    int actualRow = row + r;
                    int actualCol = col + c;
                    if (actualRow < 0 || actualRow >= m.length || actualCol < 0 || actualCol >= m.length) {
                        return false;
                    }
                    boolean expected = !((r == 0 || r == 6) && (c == 0 || c == 6)) &&
                                       !((r == 1 || r == 5) && (c == 1 || c == 5)) &&
                                       !((r == 2 || r == 4) && (c == 2 || c == 4)) &&
                                       !((r == 3) && (c == 3));
                    if (m[actualRow][actualCol] != expected) {
                        return false;
                    }
                }
            }
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    if ((Math.abs(r) > 0 && Math.abs(r) < SIZE + 1) && (Math.abs(c) > 0 && Math.abs(c) < SIZE + 1)) {
                        continue;
                    }
                    int actualRow = row + r;
                    int actualCol = col + c;
                    if (actualRow >= 0 && actualRow < m.length && actualCol >= 0 && actualCol < m.length) {
                        if (m[actualRow][actualCol]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    int actualRow = row + r;
                    int actualCol = col + c;
                    if (r == -QUIET_ZONE || r == SIZE + QUIET_ZONE - 1 || c == -QUIET_ZONE || c == SIZE + QUIET_ZONE - 1) {
                        quietZones.add(new int[]{actualRow, actualCol});
                    }
                }
            }
            return quietZones;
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

        private boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, m.length - 7) && fp.validate(m, m.length - 7, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            int headerSize = 9;
            boolean[] headerBits = mm.readBits(m, headerSize);
            byte header = be.fromBitsToBytes(headerBits)[0];
            int payloadLength = header & 0xFF;
            if (payloadLength > 19) {
                return false;
            }
            int packetSize = payloadLength + 2;
            boolean[] packetBits = mm.readBits(m, packetSize * 8);
            byte[] packet = be.fromBitsToBytes(packetBits);
            byte expectedChecksum = computeChecksum(Arrays.copyOfRange(packet, 1, packet.length - 1));
            return packet[packet.length - 1] == expectedChecksum;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            int headerSize = 9;
            boolean[] headerBits = mm.readBits(m, headerSize);
            byte header = be.fromBitsToBytes(headerBits)[0];
            int payloadLength = header & 0xFF;
            int packetSize = payloadLength + 2;
            boolean[] packetBits = mm.readBits(m, packetSize * 8);
            byte[] packet = be.fromBitsToBytes(packetBits);
            return new String(Arrays.copyOfRange(packet, 1, packet.length - 1), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}