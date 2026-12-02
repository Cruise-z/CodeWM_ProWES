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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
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
                    bits[i * 8 + j] = ((b >> (7 - j)) & 1) == 1;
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
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int row = -1; row <= 7; row++) {
                for (int col = -1; col <= 7; col++) {
                    if (isValidPosition(m, 0, 0, row, col)
                            || isValidPosition(m, 0, m[0].length - 7, row, col)
                            || isValidPosition(m, m.length - 7, 0, row, col)) {
                        m[0 + row + 1][0 + col + 1] = true;
                    }
                }
            }
        }

        private static boolean isValidPosition(boolean[][] m, int baseRow, int baseCol, int row, int col) {
            int absRow = Math.abs(row);
            int absCol = Math.abs(col);
            return !(absRow == 0 && absCol == 0 || absRow == 0 && absCol == 6 || absRow == 6 && absCol == 0 ||
                    (absRow > 1 && absRow < 6 && absCol == 0) || (absRow == 0 && absCol > 1 && absCol < 6) ||
                    (absRow == 3 && absCol == 3));
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, m[0].length - 7);
            FinderPattern.apply(m, m.length - 7, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!FinderPattern.quietZoneCells(row, col).isEmpty() || isReserved(row, col)) {
                        continue;
                    }
                    order.add(new int[]{row, col});
                }
            }
            return order;
        }

        private static boolean isReserved(int row, int col) {
            int[] topLeft = {0, 0};
            int[] topRight = {0, 14};
            int[] bottomLeft = {14, 0};

            int[][] reserved = {
                    {-1, -1}, {-1, 0}, {-1, 1}, {-1, 2}, {-1, 3}, {-1, 4}, {-1, 5}, {-1, 6}, {-1, 7},
                    {0, -1}, {0, 7},
                    {1, -1}, {1, 7},
                    {2, -1}, {2, 7},
                    {3, -1}, {3, 7},
                    {4, -1}, {4, 7},
                    {5, -1}, {5, 7},
                    {6, -1}, {6, 7},
                    {7, -1}
            };

            for (int[] offset : reserved) {
                if (isCellReserved(topLeft, offset, row, col) || isCellReserved(topRight, offset, row, col) || isCellReserved(bottomLeft, offset, row, col)) {
                    return true;
                }
            }
            return false;
        }

        private static boolean isCellReserved(int[] base, int[] offset, int row, int col) {
            int testRow = base[0] + offset[0] + 1;
            int testCol = base[1] + offset[1] + 1;
            return testRow == row && testCol == col;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                m[order.get(i)[0]][order.get(i)[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[order.get(i)[0]][order.get(i)[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    int dr = r - row;
                    int dc = c - col;
                    if ((dr >= 0 && dr <= 6) && (dc >= 0 && dc <= 6)) {
                        boolean isBorderOrCenter = (dr == 0 || dr == 6 || dc == 0 || dc == 6) || (dr == 3 && dc == 3);
                        boolean isWhiteRing = (dr >= 1 && dr <= 5) && (dc >= 1 && dc <= 5) && !(dr == 3 && dc == 3);
                        boolean isBlackCore = (dr >= 2 && dr <= 4) && (dc >= 2 && dc <= 4);
                        m[r][c] = isBorderOrCenter || isBlackCore;
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    int dr = r - row;
                    int dc = c - col;
                    if ((dr >= 0 && dr <= 6) && (dc >= 0 && dc <= 6)) {
                        boolean isBorderOrCenter = (dr == 0 || dr == 6 || dc == 0 || dc == 6) || (dr == 3 && dc == 3);
                        boolean isWhiteRing = (dr >= 1 && dr <= 5) && (dc >= 1 && dc <= 5) && !(dr == 3 && dc == 3);
                        boolean isBlackCore = (dr >= 2 && dr <= 4) && (dc >= 2 && dc <= 4);
                        boolean expected = isBorderOrCenter || isBlackCore;
                        if (m[r][c] != expected) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if ((r == row - 1 || r == row + 7) && c >= col && c <= col + 6) {
                        cells.add(new int[]{r, c});
                    } else if ((c == col - 1 || c == col + 7) && r >= row && r <= row + 6) {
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
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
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
            int[] topLeft = {0, 0};
            int[] topRight = {0, m[0].length - 7};
            int[] bottomLeft = {m.length - 7, 0};

            List<int[]> topLeftQuietZone = FinderPattern.quietZoneCells(topLeft[0], topLeft[1]);
            List<int[]> topRightQuietZone = FinderPattern.quietZoneCells(topRight[0], topRight[1]);
            List<int[]> bottomLeftQuietZone = FinderPattern.quietZoneCells(bottomLeft[0], bottomLeft[1]);

            for (int[] cell : topLeftQuietZone) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : topRightQuietZone) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : bottomLeftQuietZone) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }

            return FinderPattern.validate(m, topLeft[0], topLeft[1])
                    && FinderPattern.validate(m, topRight[0], topRight[1])
                    && FinderPattern.validate(m, bottomLeft[0], bottomLeft[1]);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int length = (m[order.get(0)[0]][order.get(0)[1]] ? 1 : 0);
            int checksumIndex = 1 + length;
            boolean[] bits = ModuleMatrix.readBits(m, checksumIndex + 1);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int expectedChecksum = bytes[length];
            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                actualChecksum += bytes[i];
            }
            actualChecksum %= 256;

            return expectedChecksum == actualChecksum;
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int length = (m[order.get(0)[0]][order.get(0)[1]] ? 1 : 0);
            int checksumIndex = 1 + length;
            boolean[] bits = ModuleMatrix.readBits(m, checksumIndex + 1);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int checksum = bytes[length];
            int calculatedChecksum = 0;
            for (int i = 0; i < length; i++) {
                calculatedChecksum += bytes[i];
            }
            calculatedChecksum %= 256;

            if (checksum != calculatedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            byte[] payload = new byte[length];
            System.arraycopy(bytes, 0, payload, 0, length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}