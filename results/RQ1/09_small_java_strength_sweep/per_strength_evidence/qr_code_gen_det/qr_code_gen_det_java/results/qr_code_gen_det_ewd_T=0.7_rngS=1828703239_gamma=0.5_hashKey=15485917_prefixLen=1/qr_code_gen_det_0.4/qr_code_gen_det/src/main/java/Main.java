import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure all operations are deterministic and side-effect-free
        if (!isValid || !detectedPayload.equals(fixture)) {
            throw new IllegalStateException("QR Code operations failed validation or detection.");
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload == null || payload.length() > 255) {
            throw new IllegalArgumentException("Payload must be non-null and no longer than 255 characters.");
        }

        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixHelper = new ModuleMatrix();
        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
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

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            int index = 0;
            for (byte b : packet) {
                for (int i = 7; i >= 0; i--) {
                    bits[index++] = ((b >> i) & 1) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        b |= (1 << (7 - j));
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;
        private static final int[] FINDER_PATTERN_POSITIONS = {0, 14};

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int pos : FINDER_PATTERN_POSITIONS) {
                for (int i = -1; i <= 7; i++) {
                    for (int j = -1; j <= 7; j++) {
                        if (pos + i >= 0 && pos + i < MATRIX_SIZE && pos + j >= 0 && pos + j < MATRIX_SIZE) {
                            m[pos + i][pos + j] = true;
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finder = new FinderPattern();
            for (int x : FINDER_PATTERN_POSITIONS) {
                for (int y : FINDER_PATTERN_POSITIONS) {
                    finder.apply(m, x, y);
                }
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        private boolean isReservedCell(int row, int col) {
            for (int pos : FINDER_PATTERN_POSITIONS) {
                if (Math.abs(row - pos) <= 7 && Math.abs(col - pos) <= 7) {
                    return true;
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix.");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    m[row + i][col + j] = ((i == 0 || i == 6 || j == 0 || j == 6) ^ (i == 1 || i == 5 || j == 1 || j == 5));
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    boolean expected = ((i == 0 || i == 6 || j == 0 || j == 6) ^ (i == 1 || i == 5 || j == 1 || j == 5));
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (row + i >= 0 && row + i < ModuleMatrix.MATRIX_SIZE && col + j >= 0 && col + j < ModuleMatrix.MATRIX_SIZE) {
                        if (Math.abs(i) > 6 || Math.abs(j) > 6) {
                            quietZone.add(new int[]{row + i, col + j});
                        }
                    }
                }
            }
            return quietZone;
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
            return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finder = new FinderPattern();
            for (int x : ModuleMatrix.FINDER_PATTERN_POSITIONS) {
                for (int y : ModuleMatrix.FINDER_PATTERN_POSITIONS) {
                    if (!finder.validate(m, x, y)) {
                        return false;
                    }
                    for (int[] cell : finder.quietZoneCells(x, y)) {
                        if (m[cell[0]][cell[1]]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            boolean[] bits = matrixHelper.readBits(m, 256);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int expectedLength = bytes[0] & 0xFF;
            int expectedChecksum = bytes[expectedLength + 1] & 0xFF;
            int calculatedChecksum = 0;
            for (int i = 1; i <= expectedLength; i++) {
                calculatedChecksum += bytes[i] & 0xFF;
            }
            calculatedChecksum %= 256;
            return expectedLength + 2 == bytes.length && expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            boolean[] bits = matrixHelper.readBits(m, 256);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}