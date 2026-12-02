import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += Byte.toUnsignedInt(b);
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;

            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            int bitLength = packet.length * 8;
            boolean[] bits = new boolean[bitLength];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (b & (1 << (7 - j))) != 0;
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
                        b |= 1 << (7 - j);
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        static final int SIZE = 21;

        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row < 7; row++) {
                for (int col = 0; col < 7; col++) {
                    m[row][col] = true;  // Top-Left
                    if (col >= 7) {
                        m[row][m.length - 7 + col] = true;  // Top-Right
                    }
                    if (row >= 7) {
                        m[m.length - 7 + row][col] = true;  // Bottom-Left
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);   // Top-Left
            FinderPattern.apply(m, 0, m.length - 7);  // Top-Right
            FinderPattern.apply(m, m.length - 7, 0);  // Bottom-Left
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

        static boolean isReserved(int row, int col) {
            int[] topLeft = {0, 0};
            int[] topRight = {0, ModuleMatrix.SIZE - 7};
            int[] bottomLeft = {ModuleMatrix.SIZE - 7, 0};

            return isWithinFinderPatternOrQuietZone(row, col, topLeft)
                    || isWithinFinderPatternOrQuietZone(row, col, topRight)
                    || isWithinFinderPatternOrQuietZone(row, col, bottomLeft);
        }

        private static boolean isWithinFinderPatternOrQuietZone(int row, int col, int[] center) {
            int rowCenter = center[0] + 7 / 2;
            int colCenter = center[1] + 7 / 2;

            int rowDist = Math.abs(row - rowCenter);
            int colDist = Math.abs(col - colCenter);

            return rowDist <= 7 + 1 && colDist <= 7 + 1;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload overflows capacity");
                }
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Requested bit count overflows capacity");
                }
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static final int SIZE = 7;

        static void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    int innerDist = (r - row + c - col) % 2 == 0 ? 0 : 1;
                    int coreDist = (r - (row + 2)) * (r - (row + 4)) + (c - (col + 2)) * (c - (col + 4));
                    int centerDist = (r - (row + 3)) * (r - (row + 3)) + (c - (col + 3)) * (c - (col + 3));
                    if (centerDist == 0) {
                        m[r][c] = true;  // White center
                    } else if (coreDist == 0) {
                        m[r][c] = true;  // Black core
                    } else if (innerDist == 0) {
                        m[r][c] = true;  // Outer black border
                    } else {
                        m[r][c] = false;  // Inner white ring
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    int innerDist = (r - row + c - col) % 2 == 0 ? 0 : 1;
                    int coreDist = (r - (row + 2)) * (r - (row + 4)) + (c - (col + 2)) * (c - (col + 4));
                    int centerDist = (r - (row + 3)) * (r - (row + 3)) + (c - (col + 3)) * (c - (col + 3));
                    if (centerDist == 0 && !m[r][c]
                            || coreDist == 0 && !m[r][c]
                            || innerDist == 0 && !m[r][c]
                            || coreDist != 0 && innerDist != 0 && m[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r < row + SIZE + 1; r++) {
                for (int c = col - 1; c < col + SIZE + 1; c++) {
                    if ((r < row || r >= row + SIZE) && (c < col || c >= col + SIZE)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }
    }

    static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                if (row < m.length - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }

    static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                    && checkFindersAndQuietZones(m)
                    && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            int[][] centers = {{0, 0}, {0, ModuleMatrix.SIZE - 7}, {ModuleMatrix.SIZE - 7, 0}};
            for (int[] center : centers) {
                if (!FinderPattern.validate(m, center[0], center[1])) {
                    return false;
                }
                for (int[] cell : FinderPattern.quietZoneCells(center[0], center[1])) {
                    if (cell[0] >= 0 && cell[0] < ModuleMatrix.SIZE && cell[1] >= 0 && cell[1] < ModuleMatrix.SIZE && m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> order = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
            int length = BitEncoder.fromBitsToBytes(readBitsFromOrder(m, order, 0, 1))[0] & 0xFF;
            int expectedChecksum = BitEncoder.fromBitsToBytes(readBitsFromOrder(m, order, length + 1, 1))[0] & 0xFF;
            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = BitEncoder.fromBitsToBytes(readBitsFromOrder(m, order, i + 1, 1))[0];
                actualChecksum += Byte.toUnsignedInt(b);
            }
            actualChecksum %= 256;
            return length <= ModuleMatrix.SIZE * ModuleMatrix.SIZE - 7 * 7 * 3 && actualChecksum == expectedChecksum;
        }

        private static boolean[] readBitsFromOrder(boolean[][] m, List<int[]> order, int startIndex, int length) {
            boolean[] bits = new boolean[length * 8];
            for (int i = 0; i < length * 8; i++) {
                if (startIndex * 8 + i >= order.size()) {
                    throw new IllegalArgumentException("Requested bit index overflows capacity");
                }
                int[] pos = order.get(startIndex * 8 + i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> order = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
            int length = BitEncoder.fromBitsToBytes(readBitsFromOrder(m, order, 0, 1))[0] & 0xFF;
            boolean[] payloadBits = readBitsFromOrder(m, order, 1, length);
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }

        private static boolean[] readBitsFromOrder(boolean[][] m, List<int[]> order, int startIndex, int length) {
            boolean[] bits = new boolean[length * 8];
            for (int i = 0; i < length * 8; i++) {
                if (startIndex * 8 + i >= order.size()) {
                    throw new IllegalArgumentException("Requested bit index overflows capacity");
                }
                int[] pos = order.get(startIndex * 8 + i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }
}