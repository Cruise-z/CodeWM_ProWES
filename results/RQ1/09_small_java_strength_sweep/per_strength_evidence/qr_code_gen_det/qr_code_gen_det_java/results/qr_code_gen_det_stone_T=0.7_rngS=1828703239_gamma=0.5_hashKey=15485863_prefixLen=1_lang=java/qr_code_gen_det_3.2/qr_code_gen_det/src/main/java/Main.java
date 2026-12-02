import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // These assertions serve as in-memory checks instead of print statements
        assert isValid : "Matrix validation failed!";
        assert payload.equals(detectedPayload) : "Detected payload mismatch!";
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);

        int availableBits = ModuleMatrix.dataCellsOrder(21).size();
        if (bits.length > availableBits) {
            throw new IllegalArgumentException("Payload overflow capacity");
        }

        ModuleMatrix.writeBits(matrix, bits);
        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return Detector.decode(matrix);
    }

    private static class BitEncoder {
        public static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (1 << (7 - j));
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
                for (int[] cell : fp.quietZoneCells(pos[0], pos[1])) {
                    if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21) {
                        m[cell[0]][cell[1]] = false;
                    }
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
                fp.apply(m, pos[0], pos[1]);
            }
        }

        public static List<int[]> dataCellsOrder(int size) {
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

        private static boolean isReserved(int row, int col) {
            FinderPattern fp = new FinderPattern();
            for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
                if (fp.validateSquare(pos[0], pos[1], row, col) || fp.isQuietZone(pos[0], pos[1], row, col)) {
                    return true;
                }
            }
            return false;
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(21);
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> order = dataCellsOrder(21);
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static final int SIZE = 7;
        public static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    int matrixRow = row + r;
                    int matrixCol = col + c;
                    if (matrixRow >= 0 && matrixRow < 21 && matrixCol >= 0 && matrixCol < 21) {
                        boolean color = ((r == 0 || r == 6 || c == 0 || c == 6) ||
                                (r == 1 || r == 5 || c == 1 || c == 5) ||
                                (r == 2 || r == 4 || c == 2 || c == 4) ||
                                (r == 3 && c == 3));
                        m[matrixRow][matrixCol] = color;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    int matrixRow = row + r;
                    int matrixCol = col + c;
                    if (matrixRow < 0 || matrixRow >= 21 || matrixCol < 0 || matrixCol >= 21) {
                        return false;
                    }
                    boolean color = ((r == 0 || r == 6 || c == 0 || c == 6) ||
                            (r == 1 || r == 5 || c == 1 || c == 5) ||
                            (r == 2 || r == 4 || c == 2 || c == 4) ||
                            (r == 3 && c == 3));
                    if (m[matrixRow][matrixCol] != color) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                    if (r < 0 || r >= SIZE + 2 * QUIET_ZONE || c < 0 || c >= SIZE + 2 * QUIET_ZONE) {
                        int matrixRow = row + r - QUIET_ZONE;
                        int matrixCol = col + c - QUIET_ZONE;
                        cells.add(new int[]{matrixRow, matrixCol});
                    }
                }
            }
            return cells;
        }

        public boolean validateSquare(int centerX, int centerY, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    int matrixRow = centerX + r;
                    int matrixCol = centerY + c;
                    if (matrixRow == row && matrixCol == col) {
                        boolean color = ((r == 0 || r == 6 || c == 0 || c == 6) ||
                                (r == 1 || r == 5 || c == 1 || c == 5) ||
                                (r == 2 || r == 4 || c == 2 || c == 4) ||
                                (r == 3 && c == 3));
                        return color;
                    }
                }
            }
            return false;
        }

        public boolean isQuietZone(int centerX, int centerY, int row, int col) {
            for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                    int matrixRow = centerX + r - QUIET_ZONE;
                    int matrixCol = centerY + c - QUIET_ZONE;
                    if (matrixRow == row && matrixCol == col) {
                        return r < 0 || r >= SIZE + 2 * QUIET_ZONE || c < 0 || c >= SIZE + 2 * QUIET_ZONE;
                    }
                }
            }
            return false;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < 21; row++) {
                for (int col = 0; col < 21; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                if (row < 20) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
                if (!fp.validate(m, pos[0], pos[1])) {
                    return false;
                }
                for (int[] cell : fp.quietZoneCells(pos[0], pos[1])) {
                    if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21) {
                        if (m[cell[0]][cell[1]]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            if (bytes[0] > bytes.length - 2) {
                return false;
            }

            byte expectedChecksum = 0;
            for (int i = 0; i < bytes[0]; i++) {
                expectedChecksum += bytes[1 + i];
            }
            expectedChecksum %= 256;

            return expectedChecksum == bytes[1 + bytes[0]];
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            byte length = bytes[0];
            byte[] payload = new byte[length];
            for (int i = 0; i < length; i++) {
                payload[i] = bytes[1 + i];
            }

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}