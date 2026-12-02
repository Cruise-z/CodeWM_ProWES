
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
                            m[x + dx][y + dy] = true;  // Reserve cells by setting them to 'true'
                        }
                    }
                }
            }
            clearCenterQuietZones(m);  // Clear the 1-cell quiet zone centers of the finders
        }

        private void clearCenterQuietZones(boolean[][] m) {
            for (int i = 0; i < 3; i++) {
                int x = (i == 1) ? SIZE - FINDER_PATTERN_SIZE : 0;
                int y = (i == 2) ? SIZE - FINDER_PATTERN_SIZE : 0;
                m[x + 3][y + 3] = false;
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int i = 0; i < 3; i++) {
                int x = (i == 1) ? SIZE - FINDER_PATTERN_SIZE : 0;
                int y = (i == 2) ? SIZE - FINDER_PATTERN_SIZE : 0;
                finderPattern.apply(m, x, y);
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

        private boolean isReservedCell(int row, int col) {
            int quietZoneOffset = QUIET_ZONE_SIZE + FINDER_PATTERN_SIZE;
            return (row < quietZoneOffset || col < quietZoneOffset ||
                    row > (SIZE - quietZoneOffset) || col > (SIZE - quietZoneOffset)) &&
                   (row <= FINDER_PATTERN_SIZE || col <= FINDER_PATTERN_SIZE ||
                    row >= (SIZE - FINDER_PATTERN_SIZE) || col >= (SIZE - FINDER_PATTERN_SIZE));
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix capacity.");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Requested bits exceed matrix capacity.");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        private static final boolean[][] TEMPLATE = {
            {true , true , true , true , true , true , true },
            {true , false, false, false, false, false, true },
            {true , false, true , true , true , false, true },
            {true , false, true , false, true , false, true },
            {true , false, true , true , true , false, true },
            {true , false, false, false, false, false, true },
            {true , true , true , true , true , true , true }
        };

        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE.length; i++) {
                for (int j = 0; j < TEMPLATE[i].length; j++) {
                    m[row + i][col + j] = TEMPLATE[i][j];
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
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int i = -1; i <= TEMPLATE.length; i++) {
                for (int j = -1; j <= TEMPLATE[0].length; j++) {
                    if ((i < 0 || i >= TEMPLATE.length || j < 0 || j >= TEMPLATE[0].length)) {
                        quietZones.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZones;
        }
    }

    static class Renderer {
        private static final char WHITE = '.';
        private static final char BLACK = '#';
        private static final String NEW_LINE = "\n";

        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? BLACK : WHITE);
                }
                sb.append(NEW_LINE);
            }
            return sb.toString();
        }
    }

    static class Validator {
        private static final int SIZE = 21;

        boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                && checkFindersAndQuietZones(m)
                && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m != null && m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int i = 0; i < 3; i++) {
                int x = (i == 1) ? SIZE - FinderPattern.TEMPLATE.length : 0;
                int y = (i == 2) ? SIZE - FinderPattern.TEMPLATE.length : 0;
                if (!finderPattern.validate(m, x, y)) {
                    return false;
                }
                for (int[] quietZone : finderPattern.quietZoneCells(x, y)) {
                    int qx = quietZone[0];
                    int qy = quietZone[1];
                    if (qx >= 0 && qx < SIZE && qy >= 0 && qy < SIZE && m[qx][qy]) {
                        return false;
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            int bitCount = SIZE * SIZE - MODULE_MATRIX.DATA_CELLS_COUNT;
            boolean[] bits = moduleMatrix.readBits(m, bitCount);
            if (bits.length < BitEncoder.HEADER_LENGTH_SIZE + BitEncoder.CHECKSUM_SIZE) {
                return false;
            }
            int expectedLength = bitsToByte(bits, 0);
            byte expectedChecksum = bitsToByte(bits, BitEncoder.HEADER_LENGTH_SIZE + expectedLength);
            byte actualChecksum = BitEncoder.calculateChecksum(fromBitsToBytes(bits, BitEncoder.HEADER_LENGTH_SIZE, expectedLength));
            return expectedLength == (bits.length - BitEncoder.HEADER_LENGTH_SIZE - BitEncoder.CHECKSUM_SIZE) &&
                   actualChecksum == expectedChecksum;
        }

        private static byte bitsToByte(boolean[] bits, int start) {
            byte result = 0;
            for (int i = start; i < start + 8; i++) {
                result <<= 1;
                result |= (bits[i] ? 1 : 0);
            }
            return result;
        }

        private static byte[] fromBitsToBytes(boolean[] bits, int start, int bitLength) {
            byte[] bytes = new byte[bitLength / 8];
            for (int i = start; i < start + bitLength; i++) {
                bytes[(i - start) / 8] |= (bits[i] ? (1 << (7 - (i - start) % 8)) : 0);
            }
            return bytes;
        }
    }

    static class Detector {
        private static final int SIZE = 21;

        String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            BitEncoder bitEncoder = new BitEncoder();
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            int bitCount = SIZE * SIZE - MODULE_MATRIX.DATA_CELLS_COUNT;
            boolean[] bits = moduleMatrix.readBits(m, bitCount);
            byte[] packet = bitEncoder.fromBitsToBytes(bits);
            if (packet.length <= BitEncoder.HEADER_LENGTH_SIZE + BitEncoder.CHECKSUM_SIZE) {
                throw new IllegalArgumentException("Malformed packet");
            }
            int length = Byte.toUnsignedInt(packet[0]);
            byte checksum = packet[packet.length - BitEncoder.CHECKSUM_SIZE];
            byte actualChecksum = BitEncoder.calculateChecksum(Arrays.copyOfRange(packet, BitEncoder.HEADER_LENGTH_SIZE, BitEncoder.HEADER_LENGTH_SIZE + length));
            if (checksum != actualChecksum) {
                throw new IllegalArgumentException("Checksum error");
            }
            byte[] payload = Arrays.copyOfRange(packet, BitEncoder.HEADER_LENGTH_SIZE, BitEncoder.HEADER_LENGTH_SIZE + length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}