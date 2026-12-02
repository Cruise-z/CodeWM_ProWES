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

        if (!ModuleMatrix.canFit(matrix, bitCount)) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Matrix validation failed");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // This main method is deterministic and side-effect free, hence no output or external I/O.
        assert fixture.equals(detectedPayload) : "Detected payload does not match original";
        assert isValid : "Validation failed for generated matrix";
        assert !"".equals(rendered) : "Rendering produced an empty string";
    }

    private static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[payload.length + 1] = checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            int length = bits.length / 8;
            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= 1 << (7 - j);
                    }
                }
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
            for (int row = 0; row < 7; row++) {
                for (int col = 0; col < 7; col++) {
                    if (isValidFinderCell(row, col) || isValidFinderCell(row, m[0].length - 7 + col) || isValidFinderCell(m.length - 7 + row, col)) {
                        reserveCell(m, row, col);
                        reserveCell(m, row, m[0].length - 7 + col);
                        reserveCell(m, m.length - 7 + row, col);
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, m[0].length - 7);
            pattern.apply(m, m.length - 7, 0);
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
            for (int i = 0; i < Math.min(order.size(), bits.length); i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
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

        static boolean canFit(boolean[][] m, int bitCount) {
            return dataCellsOrder(m.length).size() >= bitCount;
        }

        private static boolean isValidFinderCell(int row, int col) {
            return (row >= 0 && row < 7) && (col >= 0 && col < 7);
        }

        private static boolean isReserved(int row, int col) {
            return (isValidFinderCell(row, col) || isValidFinderCell(row, 7) || isValidFinderCell(row, 7 + 7 + 7) ||
                    isValidFinderCell(7, col) || isValidFinderCell(7 + 7 + 7, col));
        }

        private static void reserveCell(boolean[][] m, int row, int col) {
            if (isValidFinderCell(row, col) || isValidFinderCell(row, m[0].length - 7 + col) || isValidFinderCell(m.length - 7 + row, col)) {
                m[row][col] = true; // Reserve cell
            }
        }
    }

    private static class FinderPattern {
        static final int SIZE = 7;
        static final int QUIET_ZONE = 1;

        void apply(boolean[][] m, int row, int col) {
            for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE; c++) {
                    if (r >= 0 && c >= 0 && r < m.length && c < m[0].length) {
                        if (Math.abs(r - (row + SIZE / 2)) <= SIZE / 2 && Math.abs(c - (col + SIZE / 2)) <= SIZE / 2) {
                            m[r][c] = ((r - row) % 2 == 0) ^ ((c - col) % 2 == 0);
                        } else {
                            m[r][c] = false;
                        }
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    if (Math.abs(r - (row + SIZE / 2)) <= 1 && Math.abs(c - (col + SIZE / 2)) <= 1) {
                        if (!m[r][c]) {
                            return false;
                        }
                    } else if (m[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE; c++) {
                    if ((r < row || r > row + SIZE - 1) || (c < col || c > col + SIZE - 1)) {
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
                for (boolean b : row) {
                    sb.append(b ? '#' : '.');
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
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 0, 0) && pattern.validate(m, 0, m[0].length - 7) && pattern.validate(m, m.length - 7, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, m.length * m[0].length - ModuleMatrix.dataCellsOrder(m.length).size());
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
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Matrix validation failed");
            }

            boolean[] bits = ModuleMatrix.readBits(m, m.length * m[0].length - ModuleMatrix.dataCellsOrder(m.length).size());
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            if (bytes[0] > bytes.length - 2) {
                throw new IllegalArgumentException("Payload length mismatch");
            }

            byte expectedChecksum = 0;
            for (int i = 0; i < bytes[0]; i++) {
                expectedChecksum += bytes[1 + i];
            }
            expectedChecksum %= 256;

            if (expectedChecksum != bytes[1 + bytes[0]]) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            return new String(bytes, 1, bytes[0], java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}