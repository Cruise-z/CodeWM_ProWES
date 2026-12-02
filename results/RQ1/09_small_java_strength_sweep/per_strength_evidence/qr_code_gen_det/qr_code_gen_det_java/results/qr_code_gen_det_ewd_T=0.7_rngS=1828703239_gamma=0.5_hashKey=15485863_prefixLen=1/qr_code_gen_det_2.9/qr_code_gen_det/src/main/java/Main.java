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
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure everything works as expected without side effects
        assert isValid : "Matrix validation failed!";
        assert payload.equals(detectedPayload) : "Detected payload mismatch!";
    }

    // Inner classes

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
                        b |= 1 << (7 - j);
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
            for (int row = -2; row <= 8; row++) {
                for (int col = -2; col <= 8; col++) {
                    setReserved(m, row, col);
                }
            }
        }

        private static void setReserved(boolean[][] m, int row, int col) {
            for (int r = row + 7; r >= row && row >= 0 && row < 21 && col >= 0 && col < 21; r--, col--) {
                m[r][col] = true;  // Reserved marker
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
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
            return isWithinFinderPattern(row, col, 0, 0) ||
                   isWithinFinderPattern(row, col, 0, 14) ||
                   isWithinFinderPattern(row, col, 14, 0);
        }

        private static boolean isWithinFinderPattern(int row, int col, int topLeftRow, int topLeftCol) {
            int offsetRow = row - topLeftRow;
            int offsetCol = col - topLeftCol;
            return offsetRow >= -2 && offsetRow <= 8 &&
                   offsetCol >= -2 && offsetCol <= 8 &&
                   (offsetRow <= 1 || offsetRow >= 7 ||
                    offsetCol <= 1 || offsetCol >= 7);
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload overflow!");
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
                    throw new IllegalArgumentException("Payload overflow!");
                }
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static final class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    int offsetR = r - row;
                    int offsetC = c - col;
                    if ((offsetR == 0 || offsetR == 6 || offsetC == 0 || offsetC == 6) ||
                        (offsetR == 1 && (offsetC >= 1 && offsetC <= 5)) ||
                        (offsetR == 5 && (offsetC >= 1 && offsetC <= 5)) ||
                        ((offsetR >= 2 && offsetR <= 4) && (offsetC >= 2 && offsetC <= 4))) {
                        m[r][c] = true;
                    } else {
                        m[r][c] = false;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            FinderPattern fp = new FinderPattern();
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    int offsetR = r - row;
                    int offsetC = c - col;
                    if ((offsetR == 0 || offsetR == 6 || offsetC == 0 || offsetC == 6) ||
                        (offsetR == 1 && (offsetC >= 1 && offsetC <= 5)) ||
                        (offsetR == 5 && (offsetC >= 1 && offsetC <= 5)) ||
                        ((offsetR >= 2 && offsetR <= 4) && (offsetC >= 2 && offsetC <= 4))) {
                        if (!m[r][c]) return false;
                    } else if (m[r][c]) return false;
                }
            }
            for (int r : quietZoneCells(row, col)) {
                if (m[r[0]][r[1]]) return false;
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 2; r < row + 9; r++) {
                for (int c = col - 2; c < col + 9; c++) {
                    if ((r < row || r > row + 6 || c < col || c > col + 6)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }
    }

    static final class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static final class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.dataCellsOrder(m.length).size());
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int length = Byte.toUnsignedInt(bytes[0]);
            int checksumIndex = bytes.length - 1;
            int checksumExpected = bytes[checksumIndex] & 0xFF;
            int checksumActual = 0;
            for (int i = 1; i < checksumIndex; i++) {
                checksumActual = (checksumActual + Byte.toUnsignedInt(bytes[i])) % 256;
            }

            return length == bytes.length - 2 &&
                   checksumActual == checksumExpected;
        }
    }

    static final class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix!");
            }

            boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.dataCellsOrder(m.length).size());
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int length = Byte.toUnsignedInt(bytes[0]);
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}