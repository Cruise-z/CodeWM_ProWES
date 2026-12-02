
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
                int x = (i == 1) ? SIZE - FINDER_PATTERN_SIZE : (i == 2) ? 0 : (SIZE - FINDER_PATTERN_SIZE);
                int y = (i == 1) ? (SIZE - FINDER_PATTERN_SIZE) : 0;
                for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; dx++) {
                    for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; dy++) {
                        int px = x + dx;
                        int py = y + dy;
                        if (px >= 0 && px < SIZE && py >= 0 && py < SIZE) {
                            m[py][px] = true;
                        }
                    }
                }
            }
            // Unreserve quiet zone
            for (int i = 0; i < 3; i++) {
                int x = (i == 1) ? SIZE - FINDER_PATTERN_SIZE : (i == 2) ? 0 : (SIZE - FINDER_PATTERN_SIZE);
                int y = (i == 1) ? (SIZE - FINDER_PATTERN_SIZE) : 0;
                for (int dx = -QUIET_ZONE_SIZE + 1; dx < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; dx++) {
                    for (int dy = -QUIET_ZONE_SIZE + 1; dy < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; dy++) {
                        int px = x + dx;
                        int py = y + dy;
                        if (px >= 0 && px < SIZE && py >= 0 && py < SIZE) {
                            m[py][px] = false;
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            for (int i = 0; i < 3; i++) {
                int x = (i == 1) ? SIZE - FINDER_PATTERN_SIZE : (i == 2) ? 0 : (SIZE - FINDER_PATTERN_SIZE);
                int y = (i == 1) ? (SIZE - FINDER_PATTERN_SIZE) : 0;
                new FinderPattern().apply(m, y, x);
            }
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; ++r) {
                for (int c = 0; c < size; ++c) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Not enough space for data");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (order.size() < bitCount) {
                throw new IllegalArgumentException("Not enough space for data");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            int quiet = QUIET_ZONE_SIZE + FINDER_PATTERN_SIZE;
            if ((row <= quiet && col <= quiet)
                || (row <= quiet && col >= (SIZE - quiet))
                || (row >= (SIZE - quiet) && col <= quiet)) {
                return true;
            }
            if ((row <= quiet && col == (SIZE / 2 - QUIET_ZONE_SIZE) - 1)
                || (row <= quiet && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 1)
                || (row <= quiet && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 2)
                || (row <= quiet && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 3)
                || (row <= quiet && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 4)) {
                return true;
            }
            if ((col <= quiet && row == (SIZE / 2 - QUIET_ZONE_SIZE) - 1)
                || (col <= quiet && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 1)
                || (col <= quiet && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 2)
                || (col <= quiet && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 3)
                || (col <= quiet && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 4)) {
                return true;
            }
            if ((row >= (SIZE - quiet) && col == (SIZE / 2 - QUIET_ZONE_SIZE) - 1)
                || (row >= (SIZE - quiet) && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 1)
                || (row >= (SIZE - quiet) && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 2)
                || (row >= (SIZE - quiet) && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 3)
                || (row >= (SIZE - quiet) && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 4)) {
                return true;
            }
            if ((col >= (SIZE - quiet) && row == (SIZE / 2 - QUIET_ZONE_SIZE) - 1)
                || (col >= (SIZE - quiet) && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 1)
                || (col >= (SIZE - quiet) && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 2)
                || (col >= (SIZE - quiet) && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 3)
                || (col >= (SIZE - quiet) && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 4)) {
                return true;
            }
            if ((row <= quiet && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 5)
                || (row <= quiet && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 6)) {
                return true;
            }
            if ((col <= quiet && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 5)
                || (col <= quiet && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 6)) {
                return true;
            }
            if ((row >= (SIZE - quiet) && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 5)
                || (row >= (SIZE - quiet) && col == (SIZE / 2 - QUIET_ZONE_SIZE) + 6)) {
                return true;
            }
            if ((col >= (SIZE - quiet) && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 5)
                || (col >= (SIZE - quiet) && row == (SIZE / 2 - QUIET_ZONE_SIZE) + 6)) {
                return true;
            }
            if ((row <= quiet && col == (SIZE / 2 - QUIET_ZONE_SIZE) - QUIET_ZONE_SIZE)
                || (row <= quiet && col == (SIZE / 2 - QUIET_ZONE_SIZE) + FINDER_PATTERN_SIZE)) {
                return true;
            }
            if ((col <= quiet && row == (SIZE / 2 - QUIET_ZONE_SIZE) - QUIET_ZONE_SIZE)
                || (col <= quiet && row == (SIZE / 2 - QUIET_ZONE_SIZE) + FINDER_PATTERN_SIZE)) {
                return true;
            }
            if ((row >= (SIZE - quiet) && col == (SIZE / 2 - QUIET_ZONE_SIZE) - QUIET_ZONE_SIZE)
                || (row >= (SIZE - quiet) && col == (SIZE / 2 - QUIET_ZONE_SIZE) + FINDER_PATTERN_SIZE)) {
                return true;
            }
            if ((col >= (SIZE - quiet) && row == (SIZE / 2 - QUIET_ZONE_SIZE) - QUIET_ZONE_SIZE)
                || (col >= (SIZE - quiet) && row == (SIZE / 2 - QUIET_ZONE_SIZE) + FINDER_PATTERN_SIZE)) {
                return true;
            }
            return false;
        }
    }

    static class FinderPattern {
        private static final boolean[][] TEMPLATE = {
            { true,  true,  true,  true,  true,  true,  true },
            { true, false, false, false, false, false, true },
            { true, false,  true,  true,  true, false, true },
            { true, false,  true, false,  true, false, true },
            { true, false,  true,  true,  true, false, true },
            { true, false, false, false, false, false, true },
            { true,  true,  true,  true,  true,  true,  true },
        };

        void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < TEMPLATE.length; ++r) {
                for (int c = 0; c < TEMPLATE[r].length; ++c) {
                    m[row + r][col + c] = TEMPLATE[r][c];
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < TEMPLATE.length; ++r) {
                for (int c = 0; c < TEMPLATE[r].length; ++c) {
                    if (m[row + r][col + c] != TEMPLATE[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            int quiet = ModuleMatrix.QUIET_ZONE_SIZE;
            int finderSize = ModuleMatrix.FINDER_PATTERN_SIZE;
            List<int[]> quietZones = new ArrayList<>();
            for (int r = -quiet; r < quiet + finderSize; ++r) {
                for (int c = -quiet; c < quiet + finderSize; ++c) {
                    int px = col + r;
                    int py = row + c;
                    if ((r < -quiet + quiet || c < -quiet + quiet || r > -quiet + finderSize - quiet || c > -quiet + finderSize - quiet)
                            && px >= 0 && px < ModuleMatrix.SIZE && py >= 0 && py < ModuleMatrix.SIZE) {
                        quietZones.add(new int[]{px, py});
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
            for (int r = 0; r < m.length; ++r) {
                for (int c = 0; c < m[r].length; ++c) {
                    sb.append(m[r][c] ? BLACK : WHITE);
                }
                sb.append(NEW_LINE);
            }
            return sb.toString();
        }
    }

    static class Validator {
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();

        boolean isValid(boolean[][] m) {
            if (!MODULE_MATRIX.checkDimensions(m)) {
                return false;
            }
            if (!MODULE_MATRIX.checkFindersAndQuietZones(m)) {
                return false;
            }
            if (!MODULE_MATRIX.checkHeaderAndChecksum(m)) {
                return false;
            }
            return true;
        }

        private static boolean checkDimensions(boolean[][] m) {
            if (m.length != ModuleMatrix.SIZE) {
                return false;
            }
            for (boolean[] row : m) {
                if (row.length != ModuleMatrix.SIZE) {
                    return false;
                }
            }
            return true;
        }

        private static boolean checkFindersAndQuietZones(boolean[][] m) {
            for (int i = 0; i < 3; i++) {
                int x = (i == 1) ? ModuleMatrix.SIZE - ModuleMatrix.FINDER_PATTERN_SIZE : (i == 2) ? 0 : (ModuleMatrix.SIZE - ModuleMatrix.FINDER_PATTERN_SIZE);
                int y = (i == 1) ? (ModuleMatrix.SIZE - ModuleMatrix.FINDER_PATTERN_SIZE) : 0;
                if (!new FinderPattern().validate(m, y, x)) {
                    return false;
                }
                for (int[] qzCell : new FinderPattern().quietZoneCells(y, x)) {
                    if (m[qzCell[0]][qzCell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private static boolean checkHeaderAndChecksum(boolean[][] m) {
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = MODULE_MATRIX.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE - MODULE_MATRIX.dataCellsOrder(ModuleMatrix.SIZE).size());
            byte[] dataBytes = bitEncoder.fromBitsToBytes(bits);

            int expectedLength = Byte.toUnsignedInt(dataBytes[0]);
            int expectedChecksumIndex = dataBytes.length - bitEncoder.CHECKSUM_SIZE;
            byte actualChecksum = dataBytes[expectedChecksumIndex];
            byte expectedChecksum = BitEncoder.calculateChecksum(Arrays.copyOfRange(dataBytes, 1, expectedChecksumIndex));

            if (dataBytes.length - bitEncoder.HEADER_LENGTH_SIZE - bitEncoder.CHECKSUM_SIZE != expectedLength) {
                return false;
            }
            if (actualChecksum != expectedChecksum) {
                return false;
            }
            return true;
        }
    }

    static class Detector {
        private static final BitEncoder BIT_ENCODER = new BitEncoder();
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();

        String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = MODULE_MATRIX.readBits(m, MODULE_MATRIX.SIZE * MODULE_MATRIX.SIZE - MODULE_MATRIX.dataCellsOrder(MODULE_MATRIX.SIZE).size());
            byte[] dataBytes = BIT_ENCODER.fromBitsToBytes(bits);

            int expectedLength = Byte.toUnsignedInt(dataBytes[0]);
            int expectedChecksumIndex = dataBytes.length - BIT_ENCODER.CHECKSUM_SIZE;
            byte actualChecksum = dataBytes[expectedChecksumIndex];
            byte expectedChecksum = BitEncoder.calculateChecksum(Arrays.copyOfRange(dataBytes, 1, expectedChecksumIndex));

            if (dataBytes.length - BIT_ENCODER.HEADER_LENGTH_SIZE - BIT_ENCODER.CHECKSUM_SIZE != expectedLength) {
                throw new IllegalArgumentException("Length mismatch");
            }
            if (actualChecksum != expectedChecksum) {
                throw new IllegalArgumentException("Checksum error");
            }
            byte[] payload = Arrays.copyOfRange(dataBytes, 1, expectedChecksumIndex);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}