
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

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

    public static void main(String[] args) {
        try {
            String fixturePayload = "HELLO";
            boolean[][] matrix = encodeToMatrix(fixturePayload);
            renderAscii(matrix);
            validate(matrix);
            detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exceptions if needed
        }
    }

    static class BitEncoder {
        private static final int HEADER_LENGTH_SIZE = 1;
        private static final int CHECKSUM_SIZE = 1;

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[HEADER_LENGTH_SIZE + payload.length + CHECKSUM_SIZE];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte calculateChecksum(byte[] data) {
            int sum = 0;
            for (byte b : data) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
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
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] |= (bits[i] ? (1 << (7 - i % 8)) : 0);
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int FINDER_PATTERN_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 3; i++) {
                int x = (i == 1) ? SIZE - FINDER_PATTERN_SIZE : 0;
                int y = (i == 2) ? SIZE - FINDER_PATTERN_SIZE : 0;
                for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; dx++) {
                    for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; dy++) {
                        if (x + dx >= 0 && x + dx < SIZE && y + dy >= 0 && y + dy < SIZE) {
                            m[x + dx][y + dy] = true;  // Reserve cells by setting them initially black
                        }
                    }
                }
            }
            // Unset quiet zone cells after setting reserved zones to ensure they're white
            for (int i = 0; i < 3; i++) {
                int x = (i == 1) ? SIZE - FINDER_PATTERN_SIZE : 0;
                int y = (i == 2) ? SIZE - FINDER_PATTERN_SIZE : 0;
                for (int dx = -QUIET_ZONE_SIZE; dx <= QUIET_ZONE_SIZE; dx++) {
                    for (int dy = -QUIET_ZONE_SIZE; dy <= QUIET_ZONE_SIZE; dy++) {
                        if (x + dx >= 0 && x + dx < SIZE && y + dy >= 0 && y + dy < SIZE) {
                            m[x + dx][y + dy] = false;
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int i = 0; i < 3; i++) {
                int x = (i == 1) ? SIZE - FINDER_PATTERN_SIZE : 0;
                int y = (i == 2) ? SIZE - FINDER_PATTERN_SIZE : 0;
                finderPattern.apply(m, y, x);
            }
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        cells.add(new int[]{i, j});
                    }
                }
            }
            Collections.sort(cells, this::customComparator);
            return cells;
        }

        private int customComparator(int[] o1, int[] o2) {
            if (o1[0] == o2[0]) {
                return Integer.compare(o1[1], o2[1]);
            }
            return Integer.compare(o1[0], o2[0]);
        }

        private boolean isReservedCell(int row, int col) {
            // Corners of finder patterns and quiet zones
            if ((row <= FINDER_PATTERN_SIZE && col <= FINDER_PATTERN_SIZE) || // Top left
                (row <= FINDER_PATTERN_SIZE && col >= (SIZE - FINDER_PATTERN_SIZE)) || // Top right
                (row >= (SIZE - FINDER_PATTERN_SIZE) && col <= FINDER_PATTERN_SIZE)) { // Bottom left
                return true;
            }
            // Quiet zones around finder patterns
            if ((row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE && col <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE) || // Top left
                (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE && col >= (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE)) || // Top right
                (row >= (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE) && col <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) { // Bottom left
                return true;
            }
            // Vertical separator line between top finder patterns (optional)
            if ((col == (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE + 1) || col == (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE - 1))
                    && (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                return true;
            }
            // Horizontal separator line between top finder patterns (optional)
            if ((row == (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE + 1))
                    && (col <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE || col >= (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE))) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE + 1))
                    && (row >= (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE))) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE - 1))
                    && (row >= (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE))) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE + 1))
                    && (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE - 1))
                    && (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE + 1))
                    && (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE - 1))
                    && (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE + 1))
                    && (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE - 1))
                    && (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE + 1))
                    && (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                return true;
            }
            // Vertical separator line between bottom left and top right finder patterns (optional)
            if ((col == (SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE - 1))
                    && (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                return true;
            }
            return false;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(SIZE);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Payload overflows capacity.");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = cells.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(SIZE);
            if (bitCount > cells.size()) {
                throw new IllegalArgumentException("Requested bits exceed capacity.");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bits.length; i++) {
                int[] pos = cells.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        private static final int SIZE = 7;
        private static final boolean[][] TEMPLATE = {
            { true, true, true, true, true, true, true },
            { true, false, false, false, false, false, true },
            { true, false, true, true, true, false, true },
            { true, false, true, true, true, false, true },
            { true, false, true, true, true, false, true },
            { true, false, false, false, false, false, true },
            { true, true, true, true, true, true, true }
        };

        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    m[row + i][col + j] = TEMPLATE[i][j];
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    if (m[row + i][col + j] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= SIZE; i++) {
                for (int j = -1; j <= SIZE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                        if ((i == -1 || i == SIZE || j == -1 || j == SIZE)) {
                            cells.add(new int[]{r, c});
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

        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? BLACK : WHITE);
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static class Validator {
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();
        private static final FinderPattern FINDER_PATTERN = new FinderPattern();

        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == MODULE_MATRIX.SIZE && Arrays.stream(m).allMatch(row -> row.length == MODULE_MATRIX.SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            int topFinderX = 0;
            int topFinderY = 0;
            int topRightFinderX = MODULE_MATRIX.SIZE - FinderPattern.SIZE;
            int topRightFinderY = 0;
            int bottomLeftFinderX = 0;
            int bottomLeftFinderY = MODULE_MATRIX.SIZE - FinderPattern.SIZE;

            if (!(FINDER_PATTERN.validate(m, topFinderY, topFinderX) &&
                  FINDER_PATTERN.validate(m, topRightFinderY, topRightFinderX) &&
                  FINDER_PATTERN.validate(m, bottomLeftFinderY, bottomLeftFinderX))) {
                return false;
            }
            if (!(isQuietZoneValid(m, topFinderY, topFinderX) &&
                  isQuietZoneValid(m, topRightFinderY, topRightFinderX) &&
                  isQuietZoneValid(m, bottomLeftFinderY, bottomLeftFinderX))) {
                return false;
            }
            return true;
        }

        private boolean isQuietZoneValid(boolean[][] m, int finderRow, int finderCol) {
            for (int i = -1; i <= FinderPattern.SIZE; i++) {
                for (int j = -1; j <= FinderPattern.SIZE; j++) {
                    int r = finderRow + i;
                    int c = finderCol + j;
                    if ((i == -1 || i == FinderPattern.SIZE || j == -1 || j == FinderPattern.SIZE) &&
                            (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) &&
                            m[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            BitEncoder bitEncoder = new BitEncoder();
            int bitCount = (MODULE_MATRIX.SIZE * MODULE_MATRIX.SIZE) - MODULE_MATRIX.dataCellsOrder(MODULE_MATRIX.SIZE).size();
            boolean[] bits = MODULE_MATRIX.readBits(m, bitCount);

            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            if (bytes.length <= BitEncoder.HEADER_LENGTH_SIZE + BitEncoder.CHECKSUM_SIZE) {
                return false;
            }
            int expectedLength = bytes[0] & 0xFF;
            if (expectedLength > (bytes.length - BitEncoder.HEADER_LENGTH_SIZE - BitEncoder.CHECKSUM_SIZE)) {
                return false;
            }
            byte checksum = bytes[bytes.length - BitEncoder.CHECKSUM_SIZE];
            byte calculatedChecksum = bitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, BitEncoder.HEADER_LENGTH_SIZE, bytes.length - BitEncoder.CHECKSUM_SIZE));

            if (checksum != calculatedChecksum) {
                return false;
            }
            return true;
        }
    }

    static class Detector {
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();
        private static final BitEncoder BIT_ENCODER = new BitEncoder();
        private static final Validator VALIDATOR = new Validator();

        String decode(boolean[][] m) {
            if (!VALIDATOR.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            int bitCount = (MODULE_MATRIX.SIZE * MODULE_MATRIX.SIZE) - MODULE_MATRIX.dataCellsOrder(MODULE_MATRIX.SIZE).size();
            boolean[] bits = MODULE_MATRIX.readBits(m, bitCount);

            byte[] bytes = BIT_ENCODER.fromBitsToBytes(bits);

            int expectedLength = bytes[0];
            byte checksum = bytes[bytes.length - BitEncoder.CHECKSUM_SIZE];
            byte[] dataBytes = Arrays.copyOfRange(bytes, BitEncoder.HEADER_LENGTH_SIZE, bytes.length - BitEncoder.CHECKSUM_SIZE);

            if (checksum != BIT_ENCODER.calculateChecksum(dataBytes)) {
                throw new IllegalArgumentException("Checksum error");
            }
            if (dataBytes.length != expectedLength) {
                throw new IllegalArgumentException("Length mismatch");
            }
            return new String(dataBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}