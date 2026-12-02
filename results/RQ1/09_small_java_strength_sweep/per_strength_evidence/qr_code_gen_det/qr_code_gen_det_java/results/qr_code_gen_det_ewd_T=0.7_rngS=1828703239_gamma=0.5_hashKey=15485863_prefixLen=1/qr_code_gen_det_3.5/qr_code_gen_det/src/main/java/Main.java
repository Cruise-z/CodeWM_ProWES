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
                checksum += b;
            }
            checksum &= 0xFF;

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
                    bits[i * 8 + j] = ((b >> (7 - j)) & 0x01) != 0;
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
                        b |= (1 << (7 - j));
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int row = -2; row <= 8; row++) {
                for (int col = -2; col <= 8; col++) {
                    if (withinBounds(row, col, m)) {
                        m[row][col] = true;  // Reserve quiet zone as black initially, will be set back to white
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, m.length - 7);
            pattern.apply(m, m.length - 7, 0);
            for (int row = -2; row <= 8; row++) {
                for (int col = -2; col <= 8; col++) {
                    if (withinBounds(row, col, m) && FinderPattern.quietZoneCells(0, 0).contains(new int[]{row, col})
                            || withinBounds(row, col, m) && FinderPattern.quietZoneCells(0, m.length - 7).contains(new int[]{row, col})
                            || withinBounds(row, col, m) && FinderPattern.quietZoneCells(m.length - 7, 0).contains(new int[]{row, col})) {
                        m[row][col] = false;  // Set quiet zone to white
                    }
                }
            }
        }

        private static boolean withinBounds(int row, int col, boolean[][] m) {
            return row >= 0 && row < m.length && col >= 0 && col < m.length;
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col, size)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        private static boolean isReserved(int row, int col, int size) {
            List<Integer> reservedRows = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, size - 7, size - 6, size - 5, size - 4, size - 3, size - 2, size - 1);
            List<Integer> reservedColsStartLeft = List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 0, 1, 2);
            List<Integer> reservedColsStartRight = List.of(size - 7, size - 6, size - 5, size - 4, size - 3, size - 2, size - 1, size - 7, size - 6, size - 7, size - 6, size - 5);

            if (reservedRows.contains(row) && reservedColsStartLeft.contains(col) ||
                reservedRows.contains(row) && reservedColsStartRight.contains(col)) {
                return true;
            }
            return false;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < Math.min(order.size(), bits.length); i++) {
                m[order.get(i)[0]][order.get(i)[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < Math.min(order.size(), bitCount); i++) {
                bits[i] = m[order.get(i)[0]][order.get(i)[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (withinPatternBounds(r, c)) {
                        boolean color = ((r - row) / 2 == 0 || (c - col) / 2 == 0) && ((r - row) / 4 != 0 || (c - col) / 4 != 0);
                        m[r][c] = !color;
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (withinPatternBounds(r, c)) {
                        boolean color = ((r - row) / 2 == 0 || (c - col) / 2 == 0) && ((r - row) / 4 != 0 || (c - col) / 4 != 0);
                        if (m[r][c] == color) {
                            return false;
                        }
                    } else {
                        // Quiet zone should be white
                        if (m[r][c] == true) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        private static boolean withinPatternBounds(int r, int c) {
            return 0 <= r && r < 7 && 0 <= c && c < 7;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZoneCells = new ArrayList<>();
            for (int r = row - 2; r < row + 9; r++) {
                for (int c = col - 2; c < col + 9; c++) {
                    if (r == row - 2 || r == row + 8 || c == col - 2 || c == col + 8) {
                        quietZoneCells.add(new int[]{r, c});
                    }
                }
            }
            return quietZoneCells;
        }
    }

    static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean bit : row) {
                    sb.append(bit ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 0, 0) && pattern.validate(m, 0, m.length - 7) && pattern.validate(m, m.length - 7, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            int[][] headerSize = {{0, 0}};
            int headerLength = 8;  // 1 byte length header, in bits (8 bits)

            List<Integer> reservedIndices = reservedIndices(21);
            for (int i : reservedIndices) {
                if (i < headerLength) {
                    return false;  // Reserved cells in header position
                }
            }

            boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.dataCellsOrder(m.length).size());
            int length = extractHeaderLength(bits);

            int expectedChecksum = calculateChecksum(bits, length);
            int actualChecksum = extractChecksum(bits, length);
            return length >= 0 && length <= 21 && expectedChecksum == actualChecksum;
        }

        private static List<Integer> reservedIndices(int matrixSize) {
            List<Integer> reservedIndices = new ArrayList<>();
            int index = 0;
            for (int row = 0; row < matrixSize; row++) {
                for (int col = 0; col < matrixSize; col++) {
                    if (ModuleMatrix.isReserved(row, col, matrixSize)) {
                        reservedIndices.add(index);
                    }
                    index++;
                }
            }
            return reservedIndices;
        }

        private static int extractHeaderLength(boolean[] bits) {
            int length = 0;
            for (int i = 0; i < 8; i++) {
                if (bits[i]) {
                    length |= (1 << (7 - i));
                }
            }
            return length;
        }

        private static int extractChecksum(boolean[] bits, int length) {
            int checksumIndex = (length + 1) * 8;  // Skip length byte and actual payload
            int checksum = 0;
            for (int i = 0; i < 8; i++) {
                if (bits[checksumIndex + i]) {
                    checksum |= (1 << (7 - i));
                }
            }
            return checksum;
        }

        private static int calculateChecksum(boolean[] bits, int length) {
            int checksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = BitEncoder.fromBitsToBytes(slice(bits, (i + 1) * 8, (i + 2) * 8))[0];  // Skip length byte
                checksum += b;
            }
            return checksum & 0xFF;
        }

        private static boolean[] slice(boolean[] array, int startInclusive, int endExclusive) {
            int length = endExclusive - startInclusive;
            boolean[] result = new boolean[length];
            System.arraycopy(array, startInclusive, result, 0, length);
            return result;
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Matrix is invalid");
            }

            int[][] headerSize = {{0, 0}};
            int headerLength = 8;  // 1 byte length header, in bits (8 bits)

            List<Integer> reservedIndices = reservedIndices(21);
            for (int i : reservedIndices) {
                if (i < headerLength) {
                    throw new IllegalArgumentException("Reserved cells in header position");
                }
            }

            boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.dataCellsOrder(m.length).size());
            int length = extractHeaderLength(bits);

            int expectedChecksum = calculateChecksum(bits, length);
            int actualChecksum = extractChecksum(bits, length);
            if (expectedChecksum != actualChecksum) {
                throw new IllegalArgumentException("Checksum does not match");
            }

            byte[] payloadBytes = BitEncoder.fromBitsToBytes(slice(bits, 8, (8 + length) * 8));
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }

        private static List<Integer> reservedIndices(int matrixSize) {
            List<Integer> reservedIndices = new ArrayList<>();
            int index = 0;
            for (int row = 0; row < matrixSize; row++) {
                for (int col = 0; col < matrixSize; col++) {
                    if (ModuleMatrix.isReserved(row, col, matrixSize)) {
                        reservedIndices.add(index);
                    }
                    index++;
                }
            }
            return reservedIndices;
        }

        private static int extractHeaderLength(boolean[] bits) {
            int length = 0;
            for (int i = 0; i < 8; i++) {
                if (bits[i]) {
                    length |= (1 << (7 - i));
                }
            }
            return length;
        }

        private static int extractChecksum(boolean[] bits, int length) {
            int checksumIndex = (length + 1) * 8;  // Skip length byte and actual payload
            int checksum = 0;
            for (int i = 0; i < 8; i++) {
                if (bits[checksumIndex + i]) {
                    checksum |= (1 << (7 - i));
                }
            }
            return checksum;
        }

        private static int calculateChecksum(boolean[] bits, int length) {
            int checksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = BitEncoder.fromBitsToBytes(slice(bits, (i + 1) * 8, (i + 2) * 8))[0];  // Skip length byte
                checksum += b;
            }
            return checksum & 0xFF;
        }

        private static boolean[] slice(boolean[] array, int startInclusive, int endExclusive) {
            int length = endExclusive - startInclusive;
            boolean[] result = new boolean[length];
            System.arraycopy(array, startInclusive, result, 0, length);
            return result;
        }
    }
}