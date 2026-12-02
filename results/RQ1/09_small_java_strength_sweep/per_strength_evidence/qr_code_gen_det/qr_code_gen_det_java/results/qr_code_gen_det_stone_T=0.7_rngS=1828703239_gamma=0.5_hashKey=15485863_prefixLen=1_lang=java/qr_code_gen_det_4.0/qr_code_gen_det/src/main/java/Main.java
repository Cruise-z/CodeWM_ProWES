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
            throw new IllegalArgumentException("Payload overflows matrix capacity");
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
        if (!validate(matrix)) {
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

    private static class BitEncoder {
        public static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            int index = 0;
            for (byte b : packet) {
                for (int j = 7; j >= 0; j--) {
                    bits[index++] = ((b >> j) & 0x01) == 1;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            int index = 0;
            for (int i = 0; i < bits.length; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i + j]) {
                        b |= (1 << (7 - j));
                    }
                }
                bytes[index++] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int[][] FINDER_PATTERN_TEMPLATE = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };
        private static final int QUIET_ZONE = 1;

        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int[][] pos : FinderPattern.CORNERS) {
                for (int r = -QUIET_ZONE; r <= 7 + QUIET_ZONE; r++) {
                    for (int c = -QUIET_ZONE; c <= 7 + QUIET_ZONE; c++) {
                        if (pos[0] + r >= 0 && pos[1] + r < SIZE && pos[1] + c >= 0 && pos[1] + c < SIZE) {
                            m[pos[0] + r][pos[1] + c] = false;
                        }
                    }
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            for (int[][] pos : FinderPattern.CORNERS) {
                for (int r = 0; r < 7; r++) {
                    for (int c = 0; c < 7; c++) {
                        m[pos[0] + r][pos[1] + c] = FINDER_PATTERN_TEMPLATE[r][c];
                    }
                }
            }
        }

        public static boolean canFit(boolean[][] m, int bitCount) {
            List<int[]> dataOrder = dataCellsOrder(m);
            return dataOrder.size() >= bitCount;
        }

        public static List<int[]> dataCellsOrder(boolean[][] m) {
            List<int[]> dataOrder = new ArrayList<>();
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    if (!isReserved(r, c)) {
                        dataOrder.add(new int[]{r, c});
                    }
                }
            }
            return dataOrder;
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataOrder = dataCellsOrder(m);
            for (int i = 0; i < bits.length; i++) {
                int[] pos = dataOrder.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataOrder = dataCellsOrder(m);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = dataOrder.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private static boolean isReserved(int r, int c) {
            for (int[][] pos : FinderPattern.CORNERS) {
                int dr = r - pos[0];
                int dc = c - pos[1];
                if (dr >= -QUIET_ZONE && dr <= 7 + QUIET_ZONE && dc >= -QUIET_ZONE && dc <= 7 + QUIET_ZONE) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        public static final int[][] TOP_LEFT = {0, 0};
        public static final int[][] TOP_RIGHT = {0, 14};
        public static final int[][] BOTTOM_LEFT = {14, 0};
        public static final int[][][][] CORNERS = {{TOP_LEFT}, {TOP_RIGHT}, {BOTTOM_LEFT}};

        public static void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (r >= 0 && r < 7 && c >= 0 && c < 7) {
                        m[row + r][col + c] = FINDER_PATTERN_TEMPLATE[r][c];
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (r >= 0 && r < 7 && c >= 0 && c < 7) {
                        if (m[row + r][col + c] != FINDER_PATTERN_TEMPLATE[r][c]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = -QUIET_ZONE; r <= 7 + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c <= 7 + QUIET_ZONE; c++) {
                    if ((r < 0 || r >= 7 || c < 0 || c >= 7) && row + r >= 0 && row + r < ModuleMatrix.SIZE && col + c >= 0 && col + c < ModuleMatrix.SIZE) {
                        quietZone.add(new int[]{row + r, col + c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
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
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            for (int[][] pos : FinderPattern.CORNERS) {
                if (!FinderPattern.validate(m, pos[0], pos[1])) {
                    return false;
                }
                for (int[] qc : FinderPattern.quietZoneCells(pos[0], pos[1])) {
                    if (m[qc[0]][qc[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(m);
            boolean[] bits = ModuleMatrix.readBits(m, dataOrder.size());
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int expectedLength = bytes[0] & 0xFF;
            int checksumIndex = expectedLength + 1;
            if (checksumIndex >= bytes.length) {
                return false;
            }

            int actualLength = bytes.length - 2;
            if (expectedLength != actualLength) {
                return false;
            }

            int checksum = 0;
            for (int i = 0; i < actualLength; i++) {
                checksum += bytes[1 + i] & 0xFF;
            }
            checksum %= 256;

            return checksum == (bytes[checksumIndex] & 0xFF);
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(m);
            boolean[] bits = ModuleMatrix.readBits(m, dataOrder.size());
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}