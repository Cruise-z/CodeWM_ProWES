import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        String fixture = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(fixture);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);

            // Ensure everything works as expected
            assert asciiRendering.equals("#..............#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#..............#\n" +
                                        "#.....#####....#\n" +
                                        "#.....#...#....#\n" +
                                        "#.....#####....#\n" +
                                        "#................#\n" +
                                        "#................#\n" +
                                        "#................#\n" +
                                        "#................#\n" +
                                        "#.....#####....#\n" +
                                        "#.....#.#..#####\n" +
                                        "#.....#####...##\n" +
                                        "#................#\n" +
                                        "#................#\n" +
                                        "#................#\n" +
                                        "#................#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#..............#\n");
            assert isValid;
            assert detectedPayload.equals(fixture);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] packet = bitEncoder.buildPacket(bitEncoder.utf8Bytes(payload));
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = calculateChecksum(payload);
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + (7 - j)] ? 1 : 0));
                }
            }
            return bytes;
        }

        private byte calculateChecksum(byte[] payload) {
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            return checksum;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            applyTemplate(m, 0, 0);
            applyTemplate(m, 0, m[0].length - 7);
            applyTemplate(m, m.length - 7, 0);
        }

        public void placeFinderPatterns(boolean[][] m) {
            applyTemplate(m, 0, 0);
            applyTemplate(m, 0, m[0].length - 7);
            applyTemplate(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReservedCell(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity.");
            }
            for (int i = 0; i < bits.length; i++) {
                m[coordinates.get(i)[0]][coordinates.get(i)[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[coordinates.get(i)[0]][coordinates.get(i)[1]];
            }
            return bits;
        }

        private void applyTemplate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = ((r + c) % 2 == 0) || (r >= 2 && r <= 4 && c >= 2 && c <= 4);
                }
            }
        }

        private boolean isReservedCell(int row, int col) {
            return (row < 8 && col < 8) ||
                   (row < 8 && col > 12) ||
                   (row > 12 && col < 8);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = ((r + c) % 2 == 0) || (r >= 2 && r <= 4 && c >= 2 && c <= 4);
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    boolean expected = ((r + c) % 2 == 0) || (r >= 2 && r <= 4 && c >= 2 && c <= 4);
                    if (m[row + r][col + c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if ((r < 0 || r >= 7 || c < 0 || c >= 7) && withinBounds(row + r, col + c)) {
                        cells.add(new int[]{row + r, col + c});
                    }
                }
            }
            return cells;
        }

        private boolean withinBounds(int row, int col) {
            return row >= 0 && row < 21 && col >= 0 && col < 21;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString().trim();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(m, 0, 0) || !fp.validate(m, 0, m[0].length - 7) || !fp.validate(m, m.length - 7, 0)) {
                return false;
            }
            for (int[] cell : fp.quietZoneCells(0, 0)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : fp.quietZoneCells(0, m[0].length - 7)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : fp.quietZoneCells(m.length - 7, 0)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, moduleMatrix.dataCellsOrder(m.length).size());
            BitEncoder bitEncoder = new BitEncoder();
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            byte expectedLength = bytes[0];
            byte calculatedChecksum = bitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));

            if (expectedLength != bytes.length - 2 || calculatedChecksum != bytes[bytes.length - 1]) {
                return false;
            }
            return true;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, moduleMatrix.dataCellsOrder(m.length).size());
            BitEncoder bitEncoder = new BitEncoder();
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            byte expectedLength = bytes[0];
            byte calculatedChecksum = bitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));

            if (expectedLength != bytes.length - 2 || calculatedChecksum != bytes[bytes.length - 1]) {
                throw new IllegalArgumentException("Invalid checksum");
            }

            return new String(Arrays.copyOfRange(bytes, 1, bytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}