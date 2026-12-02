import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix, finderPattern);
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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            if (length > 253) { // 253 bytes for payload, 1 for length, 1 for checksum
                throw new IllegalArgumentException("Payload too large");
            }
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = calculateChecksum(payload);
            return packet;
        }

        private byte calculateChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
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
            int length = bits.length / 8;
            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    if (!((row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
                          (row >= 0 && row <= 6 && col >= 14 && col <= 20) ||
                          (row >= 14 && row <= 20 && col >= 0 && col <= 6))) {
                        continue;
                    }
                    m[row][col] = false;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (isReserved(row, col)) {
                        continue;
                    }
                    order.add(new int[]{row, col});
                }
            }
            return order;
        }

        private boolean isReserved(int row, int col) {
            return (row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
                   (row >= 0 && row <= 6 && col >= 14 && col <= 20) ||
                   (row >= 14 && row <= 20 && col >= 0 && col <= 6);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int r = row - QUIET_ZONE; r < row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c < col + SIZE + QUIET_ZONE; c++) {
                    if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
                        m[r][c] = false;
                    } else {
                        int relRow = r - row;
                        int relCol = c - col;
                        m[r][c] = (relRow % 2 == 0 && relCol % 2 == 0) || (relRow == 1 && relCol >= 1 && relCol <= 5) || (relRow == 5 && relCol >= 1 && relCol <= 5) || (relRow >= 1 && relRow <= 5 && relCol == 1) || (relRow >= 1 && relRow <= 5 && relCol == 5) || (relRow == 3 && relCol == 3);
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    int relRow = r - row;
                    int relCol = c - col;
                    boolean expected = (relRow % 2 == 0 && relCol % 2 == 0) || (relRow == 1 && relCol >= 1 && relCol <= 5) || (relRow == 5 && relCol >= 1 && relCol <= 5) || (relRow >= 1 && relRow <= 5 && relCol == 1) || (relRow >= 1 && relRow <= 5 && relCol == 5) || (relRow == 3 && relCol == 3);
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - QUIET_ZONE; r < row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c < col + SIZE + QUIET_ZONE; c++) {
                    if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
                        cells.add(new int[]{r, c});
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
            return sb.toString().trim();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, 14) &&
                   fp.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 256);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes[0] + 2 > bytes.length) {
                return false;
            }
            byte expectedChecksum = encoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, bytes[0] + 1));
            return expectedChecksum == bytes[bytes[0] + 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 256);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            return new String(Arrays.copyOfRange(bytes, 1, bytes[0] + 1), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}