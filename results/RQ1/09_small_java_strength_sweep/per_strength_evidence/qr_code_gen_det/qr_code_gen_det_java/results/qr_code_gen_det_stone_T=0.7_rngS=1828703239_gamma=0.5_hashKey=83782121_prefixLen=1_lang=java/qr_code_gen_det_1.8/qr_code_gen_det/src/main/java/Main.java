import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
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
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum &= 0xFF;

            byte[] packet = new byte[2 + payload.length];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (0x80 >> j);
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;

        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true; // Finder pattern at top-left
                    m[i][MATRIX_SIZE - 7 + j] = true; // Finder pattern at top-right
                    m[MATRIX_SIZE - 7 + i][j] = true; // Finder pattern at bottom-left
                }
            }
            for (int i = 1; i < 6; i++) {
                for (int j = 1; j < 6; j++) {
                    m[i][j] = false; // Inner white ring
                    m[i][MATRIX_SIZE - 7 + j] = false; // Inner white ring
                    m[MATRIX_SIZE - 7 + i][j] = false; // Inner white ring
                }
            }
            for (int i = 2; i < 5; i++) {
                for (int j = 2; j < 5; j++) {
                    m[i][j] = true; // Inner black core
                    m[i][MATRIX_SIZE - 7 + j] = true; // Inner black core
                    m[MATRIX_SIZE - 7 + i][j] = true; // Inner black core
                }
            }
            for (int i = 3; i < 4; i++) {
                for (int j = 3; j < 4; j++) {
                    m[i][j] = false; // Inner white center
                    m[i][MATRIX_SIZE - 7 + j] = false; // Inner white center
                    m[MATRIX_SIZE - 7 + i][j] = false; // Inner white center
                }
            }
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i < 0 || j < 0 || i >= 7 || j >= 7) {
                        setQuietZone(m, 0, 0, i, j);
                        setQuietZone(m, 0, MATRIX_SIZE - 7, i, j);
                        setQuietZone(m, MATRIX_SIZE - 7, 0, i, j);
                    }
                }
            }
        }

        private static void setQuietZone(boolean[][] m, int baseRow, int baseCol, int offsetRow, int offsetCol) {
            int row = baseRow + offsetRow;
            int col = baseCol + offsetCol;
            if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                m[row][col] = false;
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, MATRIX_SIZE - 7);
            FinderPattern.apply(m, MATRIX_SIZE - 7, 0);
        }

        public static List<int[]> dataCellsOrder(int size) {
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

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private static boolean isReservedCell(int row, int col) {
            return (row < 7 && col < 7) || (row < 7 && col >= MATRIX_SIZE - 7) || (row >= MATRIX_SIZE - 7 && col < 7);
        }
    }

    private static class FinderPattern {
        private static final int TEMPLATE_SIZE = 7;

        public static void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE_SIZE; i++) {
                for (int j = 0; j < TEMPLATE_SIZE; j++) {
                    m[row + i][col + j] = (i == 0 || i == 6 || j == 0 || j == 6) || ((i >= 2 && i <= 4) && (j >= 2 && j <= 4));
                }
            }
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i < 0 || j < 0 || i >= 7 || j >= 7) {
                        setQuietZone(m, row, col, i, j);
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE_SIZE; i++) {
                for (int j = 0; j < TEMPLATE_SIZE; j++) {
                    boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) || ((i >= 2 && i <= 4) && (j >= 2 && j <= 4));
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i < 0 || j < 0 || i >= 7 || j >= 7) {
                        quietZone.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZone;
        }

        private static void setQuietZone(boolean[][] m, int baseRow, int baseCol, int offsetRow, int offsetCol) {
            int row = baseRow + offsetRow;
            int col = baseCol + offsetCol;
            if (row >= 0 && row < m.length && col >= 0 && col < m[0].length) {
                m[row][col] = false;
            }
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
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
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, 14) && FinderPattern.validate(m, 14, 0);
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[][] dataOnlyMatrix = new boolean[m.length][m[0].length];
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[0].length; j++) {
                    dataOnlyMatrix[i][j] = m[i][j];
                }
            }
            ModuleMatrix.reserveFinderZones(dataOnlyMatrix);
            boolean[] bits = ModuleMatrix.readBits(dataOnlyMatrix, ModuleMatrix.dataCellsOrder(21).size());

            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int length = bytes[0] & 0xFF;
            int expectedChecksum = bytes[bytes.length - 1] & 0xFF;
            int calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i];
            }
            calculatedChecksum &= 0xFF;
            return length == (bytes.length - 2) && expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[][] dataOnlyMatrix = new boolean[m.length][m[0].length];
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[0].length; j++) {
                    dataOnlyMatrix[i][j] = m[i][j];
                }
            }
            ModuleMatrix.reserveFinderZones(dataOnlyMatrix);
            boolean[] bits = ModuleMatrix.readBits(dataOnlyMatrix, ModuleMatrix.dataCellsOrder(21).size());

            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}