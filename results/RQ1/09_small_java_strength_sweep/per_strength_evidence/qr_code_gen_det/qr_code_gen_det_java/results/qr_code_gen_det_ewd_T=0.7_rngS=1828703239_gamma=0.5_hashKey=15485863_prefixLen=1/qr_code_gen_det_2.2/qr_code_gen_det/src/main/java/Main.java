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

    private static class BitEncoder {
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
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((b >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 1 << (7 - (i % 8));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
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

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload overflow");
                }
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload overflow");
                }
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private static boolean isReserved(int row, int col) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(0, 0)) {
                if (cell[0] == row && cell[1] == col) return true;
            }
            for (int[] cell : fp.quietZoneCells(0, 14)) {
                if (cell[0] == row && cell[1] == col) return true;
            }
            for (int[] cell : fp.quietZoneCells(14, 0)) {
                if (cell[0] == row && cell[1] == col) return true;
            }
            for (int[] cell : fp.templateCells()) {
                if (cell[0] == row && cell[1] == col) return true;
            }
            return false;
        }
    }

    private static class FinderPattern {
        static final int SIZE = 7;

        void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    int dr = r - row;
                    int dc = c - col;
                    if (dr % 2 == 0 && dc % 2 == 0 ||
                        (dr > 0 && dr < 6 && dc > 0 && dc < 6 &&
                         dr % 2 != 0 && dc % 2 != 0)) {
                        m[r][c] = true;  // Black
                    } else {
                        m[r][c] = false; // White
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    int dr = r - row;
                    int dc = c - col;
                    if (dr % 2 == 0 && dc % 2 == 0 ||
                        (dr > 0 && dr < 6 && dc > 0 && dc < 6 &&
                         dr % 2 != 0 && dc % 2 != 0)) {
                        if (!m[r][c]) return false;  // Expected black
                    } else {
                        if (m[r][c]) return false;    // Expected white
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + SIZE; r++) {
                for (int c = col - 1; c <= col + SIZE; c++) {
                    if (r < 0 || r >= 21 || c < 0 || c >= 21) continue;
                    if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }

        List<int[]> templateCells() {
            List<int[]> cells = new ArrayList<>();
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    cells.add(new int[]{r, c});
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
            int length = readByteFromMatrix(m, 0, 0);
            int checksumExpected = readByteFromMatrix(m, length + 1, 0);
            int checksumActual = 0;
            for (int i = 0; i < length; i++) {
                checksumActual += readByteFromMatrix(m, i + 1, 0);
            }
            checksumActual %= 256;

            return length <= ModuleMatrix.dataCellsOrder(m.length).size() / 8 - 2 &&
                   checksumActual == checksumExpected;
        }

        private static int readByteFromMatrix(boolean[][] m, int index, int offset) {
            boolean[] bits = ModuleMatrix.readBits(m, (index + offset) * 8 + 8);
            return BitEncoder.fromBitsToBytes(bits)[offset];
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            int length = readByteFromMatrix(m, 0, 0);
            int checksumExpected = readByteFromMatrix(m, length + 1, 0);
            boolean[] bits = ModuleMatrix.readBits(m, (length + 2) * 8);
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(bits);

            int checksumActual = 0;
            for (int i = 0; i < length; i++) {
                checksumActual += Byte.toUnsignedInt(payloadBytes[i]);
            }
            checksumActual %= 256;

            if (checksumActual != checksumExpected) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            return new String(payloadBytes, 0, length, java.nio.charset.StandardCharsets.UTF_8);
        }

        private static int readByteFromMatrix(boolean[][] m, int index) {
            boolean[] bits = ModuleMatrix.readBits(m, (index) * 8 + 8);
            return BitEncoder.fromBitsToBytes(bits)[0];
        }
    }
}