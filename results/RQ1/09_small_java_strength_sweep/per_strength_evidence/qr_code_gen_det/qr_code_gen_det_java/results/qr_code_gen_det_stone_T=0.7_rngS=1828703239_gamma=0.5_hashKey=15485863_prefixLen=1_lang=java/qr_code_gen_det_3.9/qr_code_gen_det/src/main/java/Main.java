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

        if (!ModuleMatrix.canFit(matrix, bitCount(bits))) {
            throw new IllegalArgumentException("Payload overflow capacity");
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

        // This main method is deterministic and side-effect free.
        assert rendered != null;
        assert isValid;
        assert fixture.equals(detectedPayload);
    }

    private static int bitCount(boolean[] bits) {
        return bits.length;
    }

    static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[payload.length + 1] = (byte) checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 0x01) == 0x01;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (1 << (7 - j));
                    }
                }
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            int[] corners = {0, m.length - 7};
            for (int row : corners) {
                for (int col : corners) {
                    for (int r = row - 1; r <= row + 7; r++) {
                        for (int c = col - 1; c <= col + 7; c++) {
                            if (r >= 0 && c >= 0 && r < m.length && c < m[0].length) {
                                m[r][c] = false;
                            }
                        }
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            int[] corners = {0, m.length - 7};
            FinderPattern fp = new FinderPattern();
            for (int row : corners) {
                for (int col : corners) {
                    fp.apply(m, row, col);
                }
            }
        }

        static boolean canFit(boolean[][] m, int bitCount) {
            List<int[]> dataOrder = dataCellsOrder(m);
            return bitCount <= dataOrder.size();
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            int[][] reserved = new int[size][size];
            int[] corners = {0, size - 7};
            for (int row : corners) {
                for (int col : corners) {
                    for (int r = row - 1; r <= row + 7; r++) {
                        for (int c = col - 1; c <= col + 7; c++) {
                            if (r >= 0 && c >= 0 && r < size && c < size) {
                                reserved[r][c] = 1;
                            }
                        }
                    }
                }
            }

            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (reserved[r][c] == 0) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            int[][] pattern = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
            };

            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (r + row >= 0 && c + col >= 0 && r + row < m.length && c + col < m[0].length) {
                        m[r + row][c + col] = (pattern[r][c] == 1);
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            int[][] pattern = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
            };

            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (r + row >= 0 && c + col >= 0 && r + row < m.length && c + col < m[0].length) {
                        if (m[r + row][c + col] != (pattern[r][c] == 1)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 2; r <= row + 8; r++) {
                for (int c = col - 2; c <= col + 8; c++) {
                    if (r >= 0 && c >= 0 && !(r >= row && c >= col && r < row + 7 && c < col + 7)) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean b : row) {
                    if (b) {
                        sb.append('#');
                    } else {
                        sb.append('.');
                    }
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
            int[] corners = {0, m.length - 7};
            FinderPattern fp = new FinderPattern();
            for (int row : corners) {
                for (int col : corners) {
                    if (!fp.validate(m, row, col)) {
                        return false;
                    }
                    for (int[] cell : fp.quietZoneCells(row, col)) {
                        if (cell[0] >= 0 && cell[1] >= 0 && cell[0] < m.length && cell[1] < m[0].length) {
                            if (m[cell[0]][cell[1]]) {
                                return false;
                            }
                        }
                    }
                }
            }
            return true;
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int expectedLength = bytes[0] & 0xFF;
            int expectedChecksum = bytes[expectedLength + 1] & 0xFF;

            int actualLength = bytes.length - 2;
            int actualChecksum = 0;
            for (int i = 0; i < actualLength; i++) {
                actualChecksum += (bytes[1 + i] & 0xFF);
            }
            actualChecksum %= 256;

            return actualLength == expectedLength && actualChecksum == expectedChecksum;
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Matrix validation failed");
            }

            boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}