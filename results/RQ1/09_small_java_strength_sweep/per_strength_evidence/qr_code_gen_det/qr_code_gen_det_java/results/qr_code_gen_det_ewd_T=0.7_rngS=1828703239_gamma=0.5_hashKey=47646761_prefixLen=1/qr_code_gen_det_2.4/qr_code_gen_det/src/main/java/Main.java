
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
        private static final int HEADER_SIZE = 1; // Length header
        private static final int CHECKSUM_SIZE = 1; // Checksum byte

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int payloadLength = payload.length;
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[HEADER_SIZE + payloadLength + CHECKSUM_SIZE];
            packet[0] = (byte) payloadLength;
            System.arraycopy(payload, 0, packet, HEADER_SIZE, payloadLength);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            int byteLength = bits.length / 8;
            byte[] bytes = new byte[byteLength];
            for (int i = 0; i < byteLength; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }

        private byte computeChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum = (checksum + (b & 0xFF)) % 256;
            }
            return (byte) checksum;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;

        boolean[][] newMatrix(int size) {
            if (size != SIZE) {
                throw new IllegalArgumentException("Matrix size must be " + SIZE);
            }
            return new boolean[SIZE][SIZE];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    if ((i >= 0 && i <= 6 && j >= 0 && j <= 6) || // Top left
                        (i >= 0 && i <= 6 && j >= 12 && j <= 18) || // Top right
                        (i >= 12 && i <= 18 && j >= 0 && j <= 6)) { // Bottom left
                        m[i][j] = true; // Reserve finder zone
                    }
                }
            }
            // Add quiet zones
            addQuietZone(m, 0, 0);
            addQuietZone(m, 0, 14);
            addQuietZone(m, 14, 0);
        }

        private void addQuietZone(boolean[][] m, int x, int y) {
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int nx = x + i;
                    int ny = y + j;
                    if (nx >= 0 && nx < SIZE && ny >= 0 && ny < SIZE && (Math.abs(i) > 6 || Math.abs(j) > 6)) {
                        m[nx][ny] = false;
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, 14);
            finderPattern.apply(m, 14, 0);
        }

        List<int[]> dataCellsOrder(int size) {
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

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int row, int col) {
            // Check finder patterns and quiet zones
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int x = row + i;
                    int y = col + j;
                    if (x >= 0 && x < SIZE && y >= 0 && y < SIZE && (Math.abs(i) <= 6 && Math.abs(j) <= 6)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        private static final int TEMPLATE_SIZE = 7;
        private static final boolean[][] TEMPLATE = {
            { true,  true,  true,  true,  true,  true,  true },
            { true, false, false, false, false, false, true },
            { true, false,  true,  true,  true, false, true },
            { true, false,  true, false,  true, false, true },
            { true, false,  true,  true,  true, false, true },
            { true, false, false, false, false, false, true },
            { true,  true,  true,  true,  true,  true,  true }
        };

        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE_SIZE; i++) {
                for (int j = 0; j < TEMPLATE_SIZE; j++) {
                    m[row + i][col + j] = TEMPLATE[i][j];
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE_SIZE; i++) {
                for (int j = 0; j < TEMPLATE_SIZE; j++) {
                    if (m[row + i][col + j] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int x = row + i;
                    int y = col + j;
                    if ((Math.abs(i) > 6 || Math.abs(j) > 6)) {
                        quietZones.add(new int[]{x, y});
                    }
                }
            }
            return quietZones;
        }
    }

    private static class Renderer {
        private static final char BLACK = '#';
        private static final char WHITE = '.';
        private static final String NEWLINE = "\n";

        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? BLACK : WHITE);
                }
                sb.append(NEWLINE);
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private static final int SIZE = 21;

        boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                && checkFindersAndQuietZones(m)
                && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            if (!finderPattern.validate(m, 0, 0)) return false;
            if (!finderPattern.validate(m, 0, 14)) return false;
            if (!finderPattern.validate(m, 14, 0)) return false;
            // Ensure quiet zones around finder patterns are white
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int x = 0 + i;
                    int y = 0 + j;
                    if ((Math.abs(i) > 6 || Math.abs(j) > 6)) {
                        if (!(x >= 0 && x < SIZE && y >= 0 && y < SIZE && !m[x][y])) return false;
                    }
                    x = 0 + i;
                    y = 14 + j;
                    if ((Math.abs(i) > 6 || Math.abs(j) > 6)) {
                        if (!(x >= 0 && x < SIZE && y >= 0 && y < SIZE && !m[x][y])) return false;
                    }
                    x = 14 + i;
                    y = 0 + j;
                    if ((Math.abs(i) > 6 || Math.abs(j) > 6)) {
                        if (!(x >= 0 && x < SIZE && y >= 0 && y < SIZE && !m[x][y])) return false;
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = matrixModule.readBits(m, 8 + m[0].length * m.length - 9 * 64 - 9);
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            int expectedLength = bytes[0] & 0xFF;
            int actualLength = bytes.length - 2;

            if (expectedLength != actualLength) return false;

            byte checksum = bytes[bytes.length - 1];
            byte computedChecksum = bitEncoder.computeChecksum(Arrays.copyOf(bytes, bytes.length - 1));

            return checksum == computedChecksum;
        }
    }

    private static class Detector {
        private static final int SIZE = 21;

        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = matrixModule.readBits(m, 8 + m[0].length * m.length - 9 * 64 - 9);
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            int payloadLength = bytes[0] & 0xFF;
            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + payloadLength);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}