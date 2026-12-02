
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
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int x = 0 + i;
                    int y = 0 + j;
                    int u = 0 + i;
                    int v = SIZE - 7 + j;
                    int w = SIZE - 7 + i;
                    int z = 0 + j;

                    if (isInBounds(m, x, y)) m[x][y] = true;
                    if (isInBounds(m, u, v)) m[u][v] = true;
                    if (isInBounds(m, w, z)) m[w][z] = true;
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int[] pos : getFinderPositions()) {
                int row = pos[0];
                int col = pos[1];
                finderPattern.apply(m, row, col);
            }
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity.");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Requested bits exceed available cells.");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isInBounds(boolean[][] m, int x, int y) {
            return x >= 0 && x < m.length && y >= 0 && y < m[x].length;
        }

        private boolean isReserved(int row, int col) {
            for (int[] pos : getFinderPositions()) {
                int r = pos[0];
                int c = pos[1];
                for (int i = -1; i <= 8; i++) {
                    for (int j = -1; j <= 8; j++) {
                        if (row == r + i && col == c + j) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private List<int[]> getFinderPositions() {
            return Arrays.asList(
                    new int[]{0, 0}, // Top-left
                    new int[]{0, SIZE - 7}, // Top-right
                    new int[]{SIZE - 7, 0} // Bottom-left
            );
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final boolean[][] TEMPLATE = {
                {true,  true,  true,  true,  true,  true,  true},
                {true, false, false, false, false, false, true},
                {true, false,  true,  true,  true, false, true},
                {true, false,  true, false,  true, false, true},
                {true, false,  true,  true,  true, false, true},
                {true, false, false, false, false, false, true},
                {true,  true,  true,  true,  true,  true,  true}
        };

        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    int x = row + i - 1;
                    int y = col + j - 1;
                    if (isInBounds(m, x, y)) {
                        m[x][y] = TEMPLATE[i][j];
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    int x = row + i - 1;
                    int y = col + j - 1;
                    if (isInBounds(m, x, y) && m[x][y] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int i = -1; i <= SIZE; i++) {
                for (int j = -1; j <= SIZE; j++) {
                    int x = row + i - 1;
                    int y = col + j - 1;
                    if (!(i >= 0 && i < SIZE && j >= 0 && j < SIZE)) {
                        quietZones.add(new int[]{x, y});
                    }
                }
            }
            return quietZones;
        }

        private boolean isInBounds(boolean[][] m, int x, int y) {
            return x >= 0 && x < m.length && y >= 0 && y < m[x].length;
        }
    }

    private static class Renderer {
        private static final char BLACK_CHAR = '#';
        private static final char WHITE_CHAR = '.';
        private static final String NEW_LINE = "\n";

        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? BLACK_CHAR : WHITE_CHAR);
                }
                sb.append(NEW_LINE);
            }
            return sb.toString().trim();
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
            for (int[] pos : getFinderPositions()) {
                int row = pos[0];
                int col = pos[1];
                if (!finderPattern.validate(m, row, col)) {
                    return false;
                }
                for (int[] qzPos : finderPattern.quietZoneCells(row, col)) {
                    int x = qzPos[0];
                    int y = qzPos[1];
                    if (isInBounds(m, x, y) && m[x][y]) {
                        return false;
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            int bitCount = (SIZE * SIZE) - getReservedCellCount();
            boolean[] bits = matrixModule.readBits(m, bitCount);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < HEADER_SIZE + CHECKSUM_SIZE) {
                return false;
            }

            int expectedLength = bytes[0];
            byte expectedChecksum = bytes[bytes.length - 1];

            if (expectedLength + HEADER_SIZE + CHECKSUM_SIZE != bytes.length) {
                return false;
            }

            byte[] payload = Arrays.copyOfRange(bytes, HEADER_SIZE, bytes.length - CHECKSUM_SIZE);
            byte computedChecksum = encoder.computeChecksum(payload);

            return expectedChecksum == computedChecksum;
        }

        private int getReservedCellCount() {
            int finderCells = 3 * 7 * 7;
            int quietZoneCellsPerFinder = 8 * 8 - 7 * 7;
            int quietZones = 3 * quietZoneCellsPerFinder;
            return finderCells + quietZones;
        }

        private boolean isInBounds(boolean[][] m, int x, int y) {
            return x >= 0 && x < m.length && y >= 0 && y < m[x].length;
        }

        private List<int[]> getFinderPositions() {
            return Arrays.asList(
                    new int[]{0, 0}, // Top-left
                    new int[]{0, SIZE - 7}, // Top-right
                    new int[]{SIZE - 7, 0} // Bottom-left
            );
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
            BitEncoder encoder = new BitEncoder();
            int bitCount = (SIZE * SIZE) - validator.getReservedCellCount();
            boolean[] bits = matrixModule.readBits(m, bitCount);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < BitEncoder.HEADER_SIZE + BitEncoder.CHECKSUM_SIZE) {
                throw new IllegalArgumentException("Invalid payload length");
            }

            int payloadLength = bytes[0];
            byte checksum = bytes[bytes.length - 1];

            if (payloadLength + BitEncoder.HEADER_SIZE + BitEncoder.CHECKSUM_SIZE != bytes.length) {
                throw new IllegalArgumentException("Mismatched payload length");
            }

            byte[] payload = Arrays.copyOfRange(bytes, BitEncoder.HEADER_SIZE, bytes.length - BitEncoder.CHECKSUM_SIZE);
            byte computedChecksum = encoder.computeChecksum(payload);

            if (checksum != computedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}