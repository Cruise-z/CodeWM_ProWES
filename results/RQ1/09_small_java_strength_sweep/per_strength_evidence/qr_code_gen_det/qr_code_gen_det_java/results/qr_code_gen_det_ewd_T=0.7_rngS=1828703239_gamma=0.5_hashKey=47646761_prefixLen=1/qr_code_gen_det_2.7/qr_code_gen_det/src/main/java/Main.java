
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[][] matrix = matrixModule.newMatrix(21);

        // Encode payload
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Reserve finder zones and place finder patterns
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);

        // Write bits to matrix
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
        Validator validator = new Validator();
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    static class BitEncoder {
        private static final int CHECKSUM_SIZE = 1;

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] & (1 << (7 - j))) != 0);
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            int byteLength = bits.length / 8;
            byte[] bytes = new byte[byteLength];
            for (int i = 0; i < byteLength; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? (1 << (7 - j)) : 0);
                }
            }
            return bytes;
        }

        private byte calculateChecksum(byte[] data) {
            int checksum = 0;
            for (byte b : data) {
                checksum += b;
            }
            return (byte) (checksum % 256);
        }
    }

    static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int FINDERS_COUNT = 3;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < FINDERS_COUNT; i++) {
                int x = (i == 1) ? SIZE - 8 : 0;
                int y = (i == 2) ? SIZE - 8 : 0;
                reserveFinderZone(m, x, y);
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int i = 0; i < FINDERS_COUNT; i++) {
                int x = (i == 1) ? SIZE - 8 : 0;
                int y = (i == 2) ? SIZE - 8 : 0;
                finderPattern.apply(m, y, x);
            }
        }

        void reserveFinderZone(boolean[][] m, int x, int y) {
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (x + j >= 0 && x + j < SIZE && y + i >= 0 && y + i < SIZE) {
                        m[y + i][x + j] = true; // Marking as reserved by default, override in placeFinderPatterns for correct pattern
                    }
                }
            }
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
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Requested bits exceed available cells");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int row, int col) {
            // Check for finder patterns and quiet zones
            if ((row < 8 && col < 8) || (row < 8 && col >= 13) || (row >= 13 && col < 8)) {
                return true;
            }
            return false;
        }
    }

    static class FinderPattern {
        private static final boolean[][] TEMPLATE = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE.length; i++) {
                for (int j = 0; j < TEMPLATE[i].length; j++) {
                    m[row + i][col + j] = TEMPLATE[i][j];
                }
            }
            // Apply quiet zone
            for (int i = -1; i <= TEMPLATE.length; i++) {
                for (int j = -1; j <= TEMPLATE.length; j++) {
                    if ((i == -1 || i == TEMPLATE.length || j == -1 || j == TEMPLATE.length)) {
                        if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m.length) {
                            m[row + i][col + j] = false;
                        }
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE.length; i++) {
                for (int j = 0; j < TEMPLATE[i].length; j++) {
                    if (m[row + i][col + j] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            // Validate quiet zone
            for (int i = -1; i <= TEMPLATE.length; i++) {
                for (int j = -1; j <= TEMPLATE.length; j++) {
                    if ((i == -1 || i == TEMPLATE.length || j == -1 || j == TEMPLATE.length)) {
                        if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m.length && m[row + i][col + j] != false) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= TEMPLATE.length; i++) {
                for (int j = -1; j <= TEMPLATE.length; j++) {
                    if ((i == -1 || i == TEMPLATE.length || j == -1 || j == TEMPLATE.length)) {
                        if (row + i >= 0 && row + i < ModuleMatrix.SIZE && col + j >= 0 && col + j < ModuleMatrix.SIZE) {
                            cells.add(new int[]{row + i, col + j});
                        }
                    }
                }
            }
            return cells;
        }
    }

    static class Renderer {
        private static final char WHITE = '.';
        private static final char BLACK = '#';
        private static final String NEW_LINE = "\n";

        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? BLACK : WHITE);
                }
                sb.append(NEW_LINE);
            }
            return sb.toString().trim();
        }
    }

    static class Validator {
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();
        private static final FinderPattern FINDER_PATTERN = new FinderPattern();
        private static final BitEncoder BIT_ENCODER = new BitEncoder();

        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == MODULE_MATRIX.SIZE && Arrays.stream(m).allMatch(row -> row.length == MODULE_MATRIX.SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            for (int i = 0; i < ModuleMatrix.FINDERS_COUNT; i++) {
                int x = (i == 1) ? MODULE_MATRIX.SIZE - 8 : 0;
                int y = (i == 2) ? MODULE_MATRIX.SIZE - 8 : 0;
                if (!FINDER_PATTERN.validate(m, y, x)) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            int bitCount = MODULE_MATRIX.dataCellsOrder(MODULE_MATRIX.SIZE).size();
            boolean[] bits = MODULE_MATRIX.readBits(m, bitCount);
            byte[] bytes = BIT_ENCODER.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }
            int expectedLength = bytes[0];
            int actualPayloadSize = bytes.length - 2;

            if (expectedLength != actualPayloadSize) {
                return false;
            }

            byte checksum = BIT_ENCODER.calculateChecksum(Arrays.copyOfRange(bytes, 1, 1 + expectedLength));
            if (checksum != bytes[1 + expectedLength]) {
                return false;
            }

            return true;
        }
    }

    static class Detector {
        private static final BitEncoder BIT_ENCODER = new BitEncoder();
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();

        String decode(boolean[][] m) {
            int bitCount = MODULE_MATRIX.dataCellsOrder(MODULE_MATRIX.SIZE).size();
            boolean[] bits = MODULE_MATRIX.readBits(m, bitCount);
            byte[] bytes = BIT_ENCODER.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid payload length");
            }
            int expectedLength = bytes[0];
            int actualPayloadSize = bytes.length - 2;

            if (expectedLength != actualPayloadSize) {
                throw new IllegalArgumentException("Mismatched payload length and content");
            }

            byte checksum = BIT_ENCODER.calculateChecksum(Arrays.copyOfRange(bytes, 1, 1 + expectedLength));
            if (checksum != bytes[1 + expectedLength]) {
                throw new IllegalArgumentException("Invalid checksum");
            }

            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + expectedLength);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}