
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
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                Arrays.fill(row, false);
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row < 7; row++) {
                for (int col = 0; col < 7; col++) {
                    m[row][col] = true; // top-left
                    m[row][SIZE - 7 + col] = true; // top-right
                    m[SIZE - 7 + row][col] = true; // bottom-left
                }
            }
            for (int row = 1; row < 6; row++) {
                for (int col = 1; col < 6; col++) {
                    m[row][col] = false; // top-left
                    m[row][SIZE - 6 + col] = false; // top-right
                    m[SIZE - 6 + row][col] = false; // bottom-left
                }
            }
            for (int row = 2; row < 5; row++) {
                for (int col = 2; col < 5; col++) {
                    m[row][col] = true; // top-left
                    m[row][SIZE - 5 + col] = true; // top-right
                    m[SIZE - 5 + row][col] = true; // bottom-left
                }
            }
            for (int row = 3; row < 4; row++) {
                for (int col = 3; col < 4; col++) {
                    m[row][col] = false; // top-left
                    m[row][SIZE - 4 + col] = false; // top-right
                    m[SIZE - 4 + row][col] = false; // bottom-left
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);
            fp.apply(m, 0, SIZE - 7);
            fp.apply(m, SIZE - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col > SIZE - 8) || (row > SIZE - 8 && col < 8);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = (r % 6 != 0 && c % 6 != 0) ^ (r % 4 != 0 || c % 4 != 0);
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (m[row + r][col + c] != ((r % 6 != 0 && c % 6 != 0) ^ (r % 4 != 0 || c % 4 != 0))) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -1; r < 8; r++) {
                for (int c = -1; c < 8; c++) {
                    if (r < 0 || r > 6 || c < 0 || c > 6) {
                        cells.add(new int[]{row + r, col + c});
                    }
                }
            }
            return cells;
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, ModuleMatrix.SIZE - 7) &&
                   fp.validate(m, ModuleMatrix.SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.SIZE);
            int headerLength = Math.min(order.size(), 8);
            boolean[] headerBits = new boolean[headerLength];
            for (int i = 0; i < headerLength; i++) {
                int[] cell = order.get(i);
                headerBits[i] = m[cell[0]][cell[1]];
            }
            byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
            int payloadLength = headerBytes[0] & 0xFF;

            int bitCount = 8 + payloadLength * 8 + 8;
            if (bitCount > order.size()) {
                return false;
            }

            boolean[] payloadBits = matrixHelper.readBits(m, bitCount);
            byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
            byte checksum = payloadBytes[payloadBytes.length - 1];

            byte calculatedChecksum = 0;
            for (int i = 1; i < payloadBytes.length - 1; i++) {
                calculatedChecksum += payloadBytes[i];
            }

            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.SIZE);
            int headerLength = Math.min(order.size(), 8);
            boolean[] headerBits = new boolean[headerLength];
            for (int i = 0; i < headerLength; i++) {
                int[] cell = order.get(i);
                headerBits[i] = m[cell[0]][cell[1]];
            }
            byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
            int payloadLength = headerBytes[0] & 0xFF;

            int bitCount = 8 + payloadLength * 8 + 8;
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[] payloadBits = matrixHelper.readBits(m, bitCount);
            byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
            byte[] payloadOnly = new byte[payloadLength];
            System.arraycopy(payloadBytes, 1, payloadOnly, 0, payloadLength);

            return new String(payloadOnly, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}