import java.util.ArrayList;
import java.util.List;

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        int matrixSize = 21;
        boolean[][] matrix = ModuleMatrix.newMatrix(matrixSize);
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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // This main method is deterministic and side-effect-free
        assert isValid : "Validation failed!";
        assert payload.equals(detectedPayload) : "Detected payload mismatch!";
    }

    private static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            checksum &= 0xFF;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (b & (0x80 >>> j)) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            int length = bits.length / 8;
            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        b |= (0x80 >>> j);
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                java.util.Arrays.fill(row, false);
            }
            return matrix;
        }

        static void reserveFinderZones(boolean[][] m) {
            applyReserved(m, 0, 0);
            applyReserved(m, 0, 14);
            applyReserved(m, 14, 0);
        }

        private static void applyReserved(boolean[][] m, int row, int col) {
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        m[r][c] = true;  // Reserved cell
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, 14);
            FinderPattern.apply(m, 14, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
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
            // Check if the cell is within a finder pattern or quiet zone
            return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            int bitIndex = 0;
            for (int[] cell : order) {
                if (bitIndex < bits.length) {
                    m[cell[0]][cell[1]] = bits[bitIndex++];
                } else {
                    break;
                }
            }
            if (bitIndex < bits.length) {
                throw new IllegalArgumentException("Payload overflow");
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            int[][] pattern = {
                    {1, 1, 1, 1, 1, 1, 1},
                    {1, 0, 0, 0, 0, 0, 1},
                    {1, 0, 1, 1, 1, 0, 1},
                    {1, 0, 1, 1, 1, 0, 1},
                    {1, 0, 1, 1, 1, 0, 1},
                    {1, 0, 0, 0, 0, 0, 1},
                    {1, 1, 1, 1, 1, 1, 1}
            };
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = pattern[r][c] == 1;
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            int[][] pattern = {
                    {1, 1, 1, 1, 1, 1, 1},
                    {1, 0, 0, 0, 0, 0, 1},
                    {1, 0, 1, 1, 1, 0, 1},
                    {1, 0, 1, 1, 1, 0, 1},
                    {1, 0, 1, 1, 1, 0, 1},
                    {1, 0, 0, 0, 0, 0, 1},
                    {1, 1, 1, 1, 1, 1, 1}
            };
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (m[row + r][col + c] != (pattern[r][c] == 1)) {
                        return false;
                    }
                }
            }
            for (int[] cell : quietZoneCells(row, col)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if ((r < row || r > row + 6 || c < col || c > col + 6) && r >= 0 && r < 21 && c >= 0 && c < 21) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        static String toAscii(boolean[][] m) {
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
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && java.util.Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, 14) && FinderPattern.validate(m, 14, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int length = readByte(m, order, 0);
            int expectedChecksum = readByte(m, order, length + 1);
            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                actualChecksum += readByte(m, order, i + 1) & 0xFF;
            }
            actualChecksum &= 0xFF;
            return length <= 21 && expectedChecksum == actualChecksum;
        }

        private static int readByte(boolean[][] m, List<int[]> order, int index) {
            int[] cellStart = order.get(index * 8);
            int value = 0;
            for (int i = 0; i < 8; i++) {
                int[] cell = order.get(cellStart[0] * 21 + cellStart[1] + i);
                if (m[cell[0]][cell[1]]) {
                    value |= (0x80 >>> i);
                }
            }
            return value;
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int length = readByte(m, order, 0);
            byte[] payload = new byte[length];
            for (int i = 0; i < length; i++) {
                payload[i] = (byte) readByte(m, order, i + 1);
            }
            int checksum = readByte(m, order, length + 1);
            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                actualChecksum += payload[i] & 0xFF;
            }
            actualChecksum &= 0xFF;
            if (checksum != actualChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }

        private static int readByte(boolean[][] m, List<int[]> order, int index) {
            int[] cellStart = order.get(index * 8);
            int value = 0;
            for (int i = 0; i < 8; i++) {
                int[] cell = order.get(cellStart[0] * 21 + cellStart[1] + i);
                if (m[cell[0]][cell[1]]) {
                    value |= (0x80 >>> i);
                }
            }
            return value;
        }
    }
}