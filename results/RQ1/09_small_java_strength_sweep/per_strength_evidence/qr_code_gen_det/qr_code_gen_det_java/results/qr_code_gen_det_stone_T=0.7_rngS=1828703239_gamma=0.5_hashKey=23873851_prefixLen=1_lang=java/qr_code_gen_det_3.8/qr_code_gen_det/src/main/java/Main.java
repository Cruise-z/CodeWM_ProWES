import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - 7*7*3 - 2 (header + checksum) / 8

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output or IO side effects
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum allowed length.");
        }

        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(MATRIX_SIZE);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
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
            return s.getBytes(StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = computeChecksum(payload);
            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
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

        private static byte computeChecksum(byte[] bytes) {
            int checksum = 0;
            for (byte b : bytes) {
                checksum += (int) (b & 0xFF);
            }
            return (byte) (checksum % 256);
        }
    }

    private static class ModuleMatrix {
        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i >= 0 && i <= 6 && j >= 0 && j <= 6) ||
                        (i >= 0 && i <= 6 && j >= 14 && j <= 20) ||
                        (i >= 14 && i <= 20 && j >= 0 && j <= 6)) {
                        m[i][j] = true; // Mark reserved
                    }
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, 14);
            finderPattern.apply(m, 14, 0);
        }

        public static List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        cells.add(new int[]{i, j});
                    }
                }
            }
            return cells;
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bitCount; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private static boolean isReservedCell(int row, int col) {
            // Check if the cell is within any of the finder patterns or their quiet zones
            return (row >= 0 && row <= 6 && col >= 0 && col <= 6) || // Top-left
                   (row >= 0 && row <= 6 && col >= 14 && col <= 20) || // Top-right
                   (row >= 14 && row <= 20 && col >= 0 && col <= 6); // Bottom-left
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            applySquare(m, row, col, 7, true); // Outer
            applySquare(m, row + 1, col + 1, 5, false); // Inner
            applySquare(m, row + 2, col + 2, 3, true); // Core
            applySquare(m, row + 3, col + 3, 1, false); // Center
        }

        private static void applySquare(boolean[][] m, int row, int col, int size, boolean color) {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    m[row + i][col + j] = color;
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            return validateSquare(m, row, col, 7, true) && // Outer
                   validateSquare(m, row + 1, col + 1, 5, false) && // Inner
                   validateSquare(m, row + 2, col + 2, 3, true) && // Core
                   validateSquare(m, row + 3, col + 3, 1, false); // Center
        }

        private static boolean validateSquare(boolean[][] m, int row, int col, int size, boolean color) {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (m[row + i][col + j] != color) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i < 0 || i > 6 || j < 0 || j > 6) &&
                        (row + i >= 0 && row + i < MATRIX_SIZE && col + j >= 0 && col + j < MATRIX_SIZE)) {
                        cells.add(new int[]{row + i, col + j});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? '#' : '.');
                }
                sb.append('\n');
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
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) &&
                   finderPattern.validate(m, 0, 14) &&
                   finderPattern.validate(m, 14, 0) &&
                   validateQuietZone(m, 0, 0) &&
                   validateQuietZone(m, 0, 14) &&
                   validateQuietZone(m, 14, 0);
        }

        private static boolean validateQuietZone(boolean[][] m, int row, int col) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(row, col)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] headerAndPayload = ModuleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] packet = BitEncoder.fromBitsToBytes(headerAndPayload);
            byte expectedLength = packet[0];
            byte[] payload = new byte[expectedLength];
            System.arraycopy(packet, 1, payload, 0, expectedLength);
            byte checksum = packet[packet.length - 1];

            return expectedLength == payload.length && checksum == BitEncoder.computeChecksum(payload);
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[] headerAndPayload = ModuleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] packet = BitEncoder.fromBitsToBytes(headerAndPayload);
            byte[] payload = new byte[packet[0]];
            System.arraycopy(packet, 1, payload, 0, payload.length);

            return new String(payload, StandardCharsets.UTF_8);
        }
    }
}