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
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bytes[i] |= (bits[i * 8 + (7 - j)] ? 1 : 0) << j;
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;
                    m[i][m.length - 7 + j] = true;
                    m[m.length - 7 + i][j] = true;
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, m.length - 7);
            finderPattern.apply(m, m.length - 7, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j, size)) {
                        cells.add(new int[]{i, j});
                    }
                }
            }
            return cells;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                m[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bitCount > cells.size()) {
                throw new IllegalArgumentException("Bit count exceeds available cells");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[cells.get(i)[0]][cells.get(i)[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col, int size) {
            // Top-left finder pattern and quiet zone
            if (row < 8 && col < 8) return true;
            // Top-right finder pattern and quiet zone
            if (row < 8 && col > size - 8) return true;
            // Bottom-left finder pattern and quiet zone
            if (row > size - 8 && col < 8) return true;
            // Center reserved cells
            if ((row == 10 || row == 11) && (col == 10 || col == 11)) return true;
            return false;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            // Draw 7x7 outer black border
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = true;
                }
            }
            // Draw 5x5 inner white ring
            for (int i = 1; i < 6; i++) {
                for (int j = 1; j < 6; j++) {
                    m[row + i][col + j] = false;
                }
            }
            // Draw 3x3 black core
            for (int i = 2; i < 5; i++) {
                for (int j = 2; j < 5; j++) {
                    m[row + i][col + j] = true;
                }
            }
            // Draw 1x1 white center
            m[row + 3][col + 3] = false;
            // Draw 1-cell quiet zone around the pattern
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length) {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Check 7x7 outer black border
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (((i == 0 || i == 6 || j == 0 || j == 6) && !m[row + i][col + j]) ||
                        ((i > 0 && i < 6 && j > 0 && j < 6) && m[row + i][col + j])) {
                        return false;
                    }
                }
            }
            // Check 3x3 black core
            for (int i = 2; i < 5; i++) {
                for (int j = 2; j < 5; j++) {
                    if (!m[row + i][col + j]) {
                        return false;
                    }
                }
            }
            // Check 1x1 white center
            if (m[row + 3][col + 3]) {
                return false;
            }
            // Check 1-cell quiet zone
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length && m[row + i][col + j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
                        cells.add(new int[]{row + i, col + j});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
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
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) &&
                   finderPattern.validate(m, 0, m.length - 7) &&
                   finderPattern.validate(m, m.length - 7, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(m, m.length * m[0].length);
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte expectedLength = bytes[0];
            byte expectedChecksum = bytes[bytes.length - 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i];
            }
            return expectedLength == (bytes.length - 2) && expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(m, m.length * m[0].length);
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            byte payloadLength = bytes[0];
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            if (payloadBytes.length != payloadLength) {
                throw new IllegalArgumentException("Invalid payload length");
            }
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}