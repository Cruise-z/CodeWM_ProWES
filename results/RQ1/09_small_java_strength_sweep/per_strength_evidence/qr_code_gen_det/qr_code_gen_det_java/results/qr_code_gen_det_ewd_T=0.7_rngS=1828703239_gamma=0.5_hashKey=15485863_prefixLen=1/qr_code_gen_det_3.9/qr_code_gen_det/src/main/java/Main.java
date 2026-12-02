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

    static final class BitEncoder {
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
                        b |= (1 << (7 - j));
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    static final class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            int[][] finderZones = {{0, 0}, {0, m.length - 7}, {m.length - 7, 0}};
            for (int[] pos : finderZones) {
                for (int r = -1; r <= 7; r++) {
                    for (int c = -1; c <= 7; c++) {
                        int row = pos[0] + r, col = pos[1] + c;
                        if (row >= 0 && row < m.length && col >= 0 && col < m.length) {
                            m[row][col] = true;  // Reserve cells
                        }
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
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
            int[][] finderZones = {{0, 0}, {0, size - 7}, {size - 7, 0}};
            for (int[] pos : finderZones) {
                if (Math.abs(row - pos[0]) <= 7 && Math.abs(col - pos[1]) <= 7) {
                    return true;
                }
            }
            return false;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload overflow");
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
                    throw new IllegalArgumentException("Payload overflow");
                }
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static final class FinderPattern {
        static final int SIZE = 7;

        void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    int cellValue = (r % 2 == 0 || c % 2 == 0 || r >= 2 && r < 5 && c >= 2 && c < 5) ? 1 : 0;
                    if (cellValue == 0 && isInQuietZone(r, c)) {
                        throw new IllegalArgumentException("Cannot overlap with quiet zone");
                    }
                    if (cellValue == 0 || isInQuietZone(r, c)) {
                        cellValue = 0;  // Quiet zone
                    } else {
                        cellValue = r % 2 == 0 || c % 2 == 0 || r >= 2 && r < 5 && c >= 2 && c < 5 ? 1 : 0;
                    }
                    m[row + r][col + c] = cellValue != 0;
                }
            }
        }

        private boolean isInQuietZone(int r, int c) {
            return r >= 0 && r < 7 && c >= 0 && c < 7 && (r == 0 || c == 0 || r == 6 || c == 6);
        }

        static boolean validate(boolean[][] m, int row, int col) {
            FinderPattern fp = new FinderPattern();
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    int matrixValue = r >= 0 && c >= 0 && r < 7 && c < 7 && row + r < m.length && col + c < m.length && m[row + r][col + c] ? 1 : 0;
                    int expectedValue = (r % 2 == 0 || c % 2 == 0 || r >= 2 && r < 5 && c >= 2 && c < 5) ? 1 : 0;
                    if (fp.isInQuietZone(r, c)) {
                        expectedValue = 0;  // Quiet zone
                    } else if (r == 0 || c == 0 || r == 6 || c == 6) {
                        expectedValue = 0;  // Outer boundary must be 0
                    } else {
                        expectedValue = r % 2 == 0 || c % 2 == 0 || r >= 2 && r < 5 && c >= 2 && c < 5 ? 1 : 0;
                    }
                    if (matrixValue != expectedValue) {
                        return false;
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -1; r < 0 || r > -8; r--) {
                for (int c = -1; c < 0 || c > -8; c--) {
                    if (!(r == 0 || c == 0 || r == 6 || c == 6)) {
                        cells.add(new int[]{row + r, col + c});
                    }
                }
            }
            return cells;
        }
    }

    static final class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean b : row) {
                    sb.append(b ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static final class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            int[][] finderZones = {{0, 0}, {0, m.length - 7}, {m.length - 7, 0}};
            for (int[] pos : finderZones) {
                if (!fp.validate(m, pos[0], pos[1])) {
                    return false;
                }
                for (int[] cell : fp.quietZoneCells(pos[0], pos[1])) {
                    if (cell[0] >= 0 && cell[1] >= 0 && cell[0] < m.length && cell[1] < m.length && m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            int length = BitEncoder.fromBitsToBytes(readDataBits(m))[0] & 0xFF;
            int expectedChecksum = BitEncoder.fromBitsToBytes(readDataBits(m))[length + 1] & 0xFF;
            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = BitEncoder.fromBitsToBytes(readDataBits(m))[1 + i];
                actualChecksum += Byte.toUnsignedInt(b);
            }
            actualChecksum %= 256;

            return length <= ModuleMatrix.dataCellsOrder(m.length).size() && expectedChecksum == actualChecksum;
        }

        private static boolean[] readDataBits(boolean[][] m) {
            int length = BitEncoder.fromBitsToBytes(readDataBits(m))[0] & 0xFF;
            int dataBitCount = (length + 2) * 8;  // Header + Length
            return ModuleMatrix.readBits(m, dataBitCount);
        }

    }

    static final class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            int length = BitEncoder.fromBitsToBytes(Validator.readDataBits(m))[0] & 0xFF;
            int dataBitCount = (length + 2) * 8;  // Header + Length
            boolean[] bits = ModuleMatrix.readBits(m, dataBitCount);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int checksumIndex = bytes[0] + 1;
            int checksumExpected = bytes[checksumIndex] & 0xFF;
            int checksumActual = 0;
            for (int i = 0; i < length; i++) {
                checksumActual += Byte.toUnsignedInt(bytes[i + 1]);
            }
            checksumActual %= 256;

            if (checksumExpected != checksumActual) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}