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
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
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
            for (int x = 0; x < 8; x++) {
                for (int y = 0; y < 8; y++) {
                    if (!(x == 1 && y == 1 || x == 1 && y == 6 || x == 6 && y == 1)) {
                        m[x][y] = true; // Top left
                        m[x][m.length - 1 - y] = true; // Top right
                        m[m.length - 1 - x][y] = true; // Bottom left
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0); // Top left
            finderPattern.apply(m, 0, 14); // Top right
            finderPattern.apply(m, 14, 0); // Bottom left
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int x = 0; x < size; x++) {
                for (int y = 0; y < size; y++) {
                    if (!isReserved(x, y)) {
                        order.add(new int[]{x, y});
                    }
                }
            }
            return order;
        }

        private boolean isReserved(int x, int y) {
            return (x < 8 && y < 8) || (x < 8 && y > 12) || (x > 12 && y < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final boolean[][] TEMPLATE = {
                {true, true, true, true, true, true, true},
                {true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE.length; i++) {
                for (int j = 0; j < TEMPLATE[i].length; j++) {
                    m[row + i][col + j] = TEMPLATE[i][j];
                }
            }
            for (int[] qzCell : quietZoneCells(row, col)) {
                m[qzCell[0]][qzCell[1]] = false;
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE.length; i++) {
                for (int j = 0; j < TEMPLATE[i].length; j++) {
                    if (m[row + i][col + j] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            for (int[] qzCell : quietZoneCells(row, col)) {
                if (m[qzCell[0]][qzCell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int x = -1; x <= 7; x++) {
                for (int y = -1; y <= 7; y++) {
                    if (x < 0 || x >= 8 || y < 0 || y >= 8) {
                        cells.add(new int[]{row + x, col + y});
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
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                    && checkFindersAndQuietZones(m)
                    && checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0)
                    && finderPattern.validate(m, 0, 14)
                    && finderPattern.validate(m, 14, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int expectedLength = bytes[0] & 0xFF;
            int expectedChecksum = bytes[bytes.length - 1] & 0xFF;
            int calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum = (calculatedChecksum + bytes[i]) % 256;
            }
            return bytes.length - 2 == expectedLength && expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}