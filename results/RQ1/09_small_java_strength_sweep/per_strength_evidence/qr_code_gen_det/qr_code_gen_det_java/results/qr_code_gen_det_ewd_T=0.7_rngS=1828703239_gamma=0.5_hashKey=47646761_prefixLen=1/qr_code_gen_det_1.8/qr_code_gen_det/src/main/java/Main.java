import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum = (checksum + b) % 256;
            }
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] = (byte) ((bytes[i / 8] << 1) | (bits[i] ? 1 : 0));
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int[] point : getFinderPatternCoordinates()) {
                m[point[0]][point[1]] = true;
            }
            for (int[] point : getQuietZoneCoordinates()) {
                m[point[0]][point[1]] = false;
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] point : getFinderPatternCenters()) {
                fp.apply(m, point[0], point[1]);
            }
        }

        private List<int[]> getFinderPatternCenters() {
            return Arrays.asList(new int[]{3, 3}, new int[]{3, 17}, new int[]{17, 3});
        }

        private List<int[]> getFinderPatternCoordinates() {
            List<int[]> coordinates = new ArrayList<>();
            for (int[] center : getFinderPatternCenters()) {
                for (int i = center[0] - 3; i <= center[0] + 3; i++) {
                    for (int j = center[1] - 3; j <= center[1] + 3; j++) {
                        coordinates.add(new int[]{i, j});
                    }
                }
            }
            return coordinates;
        }

        private List<int[]> getQuietZoneCoordinates() {
            List<int[]> coordinates = new ArrayList<>();
            for (int[] center : getFinderPatternCenters()) {
                for (int i = center[0] - 4; i <= center[0] + 4; i++) {
                    for (int j = center[1] - 4; j <= center[1] + 4; j++) {
                        if (Math.abs(i - center[0]) > 3 || Math.abs(j - center[1]) > 3) {
                            coordinates.add(new int[]{i, j});
                        }
                    }
                }
            }
            return coordinates;
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        private boolean isReservedCell(int row, int col) {
            for (int[] point : getFinderPatternCoordinates()) {
                if (point[0] == row && point[1] == col) return true;
            }
            for (int[] point : getQuietZoneCoordinates()) {
                if (point[0] == row && point[1] == col) return true;
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    int r = row - 3 + i;
                    int c = col - 3 + j;
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        if (i == 0 || i == 6 || j == 0 || j == 6) {
                            m[r][c] = true;
                        } else if (i == 1 || i == 5 || j == 1 || j == 5) {
                            m[r][c] = false;
                        } else if (i == 2 || i == 4 || j == 2 || j == 4) {
                            m[r][c] = true;
                        } else if (i == 3 && j == 3) {
                            m[r][c] = false;
                        }
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    int r = row - 3 + i;
                    int c = col - 3 + j;
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        if ((i == 0 || i == 6 || j == 0 || j == 6) && !m[r][c]) return false;
                        if ((i == 1 || i == 5 || j == 1 || j == 5) && m[r][c]) return false;
                        if ((i == 2 || i == 4 || j == 2 || j == 4) && !m[r][c]) return false;
                        if (i == 3 && j == 3 && m[r][c]) return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int i = -4; i <= 4; i++) {
                for (int j = -4; j <= 4; j++) {
                    if ((i < -3 || i > 3 || j < -3 || j > 3) && Math.abs(i) != 4 && Math.abs(j) != 4) {
                        quietZones.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZones;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private static final int SIZE = 21;

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] center : new int[][]{{3, 3}, {3, 17}, {17, 3}}) {
                if (!fp.validate(m, center[0], center[1])) return false;
            }
            for (int[] point : getQuietZoneCoordinates()) {
                int r = point[0];
                int c = point[1];
                if (r >= 0 && r < m.length && c >= 0 && c < m[r].length && m[r][c]) return false;
            }
            return true;
        }

        private List<int[]> getQuietZoneCoordinates() {
            List<int[]> quietZones = new ArrayList<>();
            for (int[] center : new int[][]{{3, 3}, {3, 17}, {17, 3}}) {
                for (int i = -4; i <= 4; i++) {
                    for (int j = -4; j <= 4; j++) {
                        if ((i < -3 || i > 3 || j < -3 || j > 3) && Math.abs(i) != 4 && Math.abs(j) != 4) {
                            quietZones.add(new int[]{center[0] + i, center[1] + j});
                        }
                    }
                }
            }
            return quietZones;
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            BitEncoder encoder = new BitEncoder();
            ModuleMatrix matrixModule = new ModuleMatrix();
            boolean[] bits = matrixModule.readBits(m, 192);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int expectedLength = bytes[0];
            if (expectedLength > 22) return false;

            int expectedChecksum = bytes[expectedLength + 1];
            int actualChecksum = 0;
            for (int i = 1; i <= expectedLength; i++) {
                actualChecksum = (actualChecksum + bytes[i]) % 256;
            }
            return actualChecksum == expectedChecksum;
        }
    }

    private static class Detector {
        private static final int SIZE = 21;

        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            BitEncoder encoder = new BitEncoder();
            ModuleMatrix matrixModule = new ModuleMatrix();
            boolean[] bits = matrixModule.readBits(m, 192);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = bytes[0];
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}