import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        try {
            String payload = "HELLO";
            boolean[][] matrix = encodeToMatrix(payload);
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
                                        "#.....#####....#\n" +
                                        "#.....#####....#\n" +
                                        "#.....#####....#\n" +
                                        "#.....#####....#\n" +
                                        "#.....#####....#\n" +
                                        "#..............#\n" +
                                        "######.....#####\n" +
                                        "######.....#####\n" +
                                        "######.....#####\n" +
                                        "#..............#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#.......#......#\n" +
                                        "#..............#\n");
            assert isValid;
            assert detectedPayload.equals(payload);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        Validator validator = new Validator();
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 127) {
                throw new IllegalArgumentException("Payload too large");
            }
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum = (byte) (checksum % 256);
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = checksum;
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
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    m[y][x] = true;
                }
            }
            for (int y = 0; y < 7; y++) {
                for (int x = 14; x < 21; x++) {
                    m[y][x] = true;
                }
            }
            for (int y = 14; y < 21; y++) {
                for (int x = 0; x < 7; x++) {
                    m[y][x] = true;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, 14);
            finderPattern.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(x, y)) {
                        cells.add(new int[]{y, x});
                    }
                }
            }
            return cells;
        }

        private boolean isReserved(int x, int y) {
            // Finder patterns and quiet zones
            return (x < 7 && y < 7) || (x >= 14 && y < 7) || (x < 7 && y >= 14);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Bits overflow matrix capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                m[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bitCount > cells.size()) {
                throw new IllegalArgumentException("Bit count exceeds matrix capacity");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[cells.get(i)[0]][cells.get(i)[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // Outer black border
            for (int y = row; y < row + 7; y++) {
                for (int x = col; x < col + 7; x++) {
                    m[y][x] = true;
                }
            }
            // Inner white ring
            for (int y = row + 1; y < row + 6; y++) {
                for (int x = col + 1; x < col + 6; x++) {
                    m[y][x] = false;
                }
            }
            // Inner black core
            for (int y = row + 2; y < row + 5; y++) {
                for (int x = col + 2; x < col + 5; x++) {
                    m[y][x] = true;
                }
            }
            // White center
            m[row + 3][col + 3] = false;
            // Quiet zone
            for (int y = row - 1; y <= row + 7; y++) {
                for (int x = col - 1; x <= col + 7; x++) {
                    if (y < row || y > row + 6 || x < col || x > col + 6) {
                        m[y][x] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Check outer black border
            for (int y = row; y < row + 7; y++) {
                for (int x = col; x < col + 7; x++) {
                    if (!m[y][x]) {
                        return false;
                    }
                }
            }
            // Check inner white ring
            for (int y = row + 1; y < row + 6; y++) {
                for (int x = col + 1; x < col + 6; x++) {
                    if (m[y][x]) {
                        return false;
                    }
                }
            }
            // Check inner black core
            for (int y = row + 2; y < row + 5; y++) {
                for (int x = col + 2; x < col + 5; x++) {
                    if (!m[y][x]) {
                        return false;
                    }
                }
            }
            // Check white center
            if (m[row + 3][col + 3]) {
                return false;
            }
            // Check quiet zone
            for (int y = row - 1; y <= row + 7; y++) {
                for (int x = col - 1; x <= col + 7; x++) {
                    if (y < row || y > row + 6 || x < col || x > col + 6) {
                        if (m[y][x]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int y = row - 1; y <= row + 7; y++) {
                for (int x = col - 1; x <= col + 7; x++) {
                    if (y < row || y > row + 6 || x < col || x > col + 6) {
                        cells.add(new int[]{y, x});
                    }
                }
            }
            return cells;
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
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) &&
                   finderPattern.validate(m, 0, 14) &&
                   finderPattern.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, 256);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int payloadLength = bytes[0] & 0xFF;
            if (payloadLength + 2 > bytes.length) {
                return false;
            }
            byte checksum = 0;
            for (int i = 0; i < payloadLength; i++) {
                checksum += bytes[i + 1];
            }
            checksum = (byte) (checksum % 256);
            return checksum == bytes[payloadLength + 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, 256);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            int payloadLength = bytes[0] & 0xFF;
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, payloadLength + 1);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}