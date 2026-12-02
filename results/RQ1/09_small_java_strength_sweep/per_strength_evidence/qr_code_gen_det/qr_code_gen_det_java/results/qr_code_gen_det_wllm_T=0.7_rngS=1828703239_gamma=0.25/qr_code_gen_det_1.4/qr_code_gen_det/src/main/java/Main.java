import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int HEADER_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No IO or side effects allowed; just ensure everything runs without exceptions
        assert ascii.length() == MATRIX_SIZE * (MATRIX_SIZE + 1); // 21 lines of 22 characters each
        assert isValid;
        assert payload.equals(detectedPayload);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(payloadBytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);
        boolean[][] matrix = new ModuleMatrix().newMatrix(MATRIX_SIZE);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);
        new ModuleMatrix().writeBits(matrix, bits);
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

    static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > MATRIX_SIZE * MATRIX_SIZE - HEADER_SIZE - CHECKSUM_SIZE - countReservedCells()) {
                throw new IllegalArgumentException("Payload exceeds capacity");
            }
            byte[] header = {(byte) payload.length};
            byte[] checksum = {calculateChecksum(payload)};
            byte[] packet = new byte[HEADER_SIZE + payload.length + CHECKSUM_SIZE];
            System.arraycopy(header, 0, packet, 0, HEADER_SIZE);
            System.arraycopy(payload, 0, packet, HEADER_SIZE, payload.length);
            System.arraycopy(checksum, 0, packet, HEADER_SIZE + payload.length, CHECKSUM_SIZE);
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * Byte.SIZE];
            for (int i = 0; i < packet.length; i++) {
                for (int j = Byte.SIZE - 1; j >= 0; j--) {
                    bits[i * Byte.SIZE + (Byte.SIZE - 1 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / Byte.SIZE];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = Byte.SIZE - 1; j >= 0; j--) {
                    bytes[i] |= (bits[i * Byte.SIZE + (Byte.SIZE - 1 - j)] ? 1 : 0) << j;
                }
            }
            return bytes;
        }

        private byte calculateChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += b & 0xFF;
            }
            return (byte) (sum % 256);
        }
    }

    static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int y = 0; y < FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                    if (y < FINDER_SIZE || x < FINDER_SIZE) {
                        m[y][x] = true; // Reserve for top-left finder
                    }
                    if (y < FINDER_SIZE && x >= MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE) {
                        m[y][MATRIX_SIZE - 1 - x] = true; // Reserve for top-right finder
                    }
                    if (y >= MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && x < FINDER_SIZE) {
                        m[MATRIX_SIZE - 1 - y][x] = true; // Reserve for bottom-left finder
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            new FinderPattern().apply(m, 0, 0); // Top-left
            new FinderPattern().apply(m, 0, MATRIX_SIZE - FINDER_SIZE); // Top-right
            new FinderPattern().apply(m, MATRIX_SIZE - FINDER_SIZE, 0); // Bottom-left
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReservedCell(y, x)) {
                        order.add(new int[]{y, x});
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int y, int x) {
            return (y < FINDER_SIZE + QUIET_ZONE_SIZE && x < FINDER_SIZE + QUIET_ZONE_SIZE)
                    || (y < FINDER_SIZE + QUIET_ZONE_SIZE && x >= MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)
                    || (y >= MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && x < FINDER_SIZE + QUIET_ZONE_SIZE);
        }

        private int countReservedCells() {
            int count = (FINDER_SIZE + QUIET_ZONE_SIZE) * (FINDER_SIZE + QUIET_ZONE_SIZE) * 3;
            // Overlapping quiet zones between finders
            count -= QUIET_ZONE_SIZE * QUIET_ZONE_SIZE * 4; // 4 corners of overlapping quiet zones
            return count;
        }
    }

    static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    boolean isBlack = (y == 0 || y == FINDER_SIZE - 1 || x == 0 || x == FINDER_SIZE - 1)
                            || (y == 1 || y == FINDER_SIZE - 2 || x == 1 || x == FINDER_SIZE - 2)
                            || (y == 2 || y == FINDER_SIZE - 3 || x == 2 || x == FINDER_SIZE - 3);
                    m[row + y][col + x] = isBlack;
                }
            }
            // Apply quiet zones
            for (int y = -QUIET_ZONE_SIZE; y <= FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                for (int x = -QUIET_ZONE_SIZE; x <= FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                    if (y < 0 || y >= MATRIX_SIZE || x < 0 || x >= MATRIX_SIZE) continue;
                    if (Math.abs(y) <= QUIET_ZONE_SIZE || Math.abs(x) <= QUIET_ZONE_SIZE) {
                        m[row + y][col + x] = false;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    boolean isBlack = (y == 0 || y == FINDER_SIZE - 1 || x == 0 || x == FINDER_SIZE - 1)
                            || (y == 1 || y == FINDER_SIZE - 2 || x == 1 || x == FINDER_SIZE - 2)
                            || (y == 2 || y == FINDER_SIZE - 3 || x == 2 || x == FINDER_SIZE - 3);
                    if (m[row + y][col + x] != isBlack) {
                        return false;
                    }
                }
            }
            // Validate quiet zones
            for (int y = -QUIET_ZONE_SIZE; y <= FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                for (int x = -QUIET_ZONE_SIZE; x <= FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                    if (y < 0 || y >= MATRIX_SIZE || x < 0 || x >= MATRIX_SIZE) continue;
                    if ((Math.abs(y) <= QUIET_ZONE_SIZE || Math.abs(x) <= QUIET_ZONE_SIZE) && m[row + y][col + x]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int y = -QUIET_ZONE_SIZE; y <= FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                for (int x = -QUIET_ZONE_SIZE; x <= FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                    if (y < 0 || y >= MATRIX_SIZE || x < 0 || x >= MATRIX_SIZE) continue;
                    if (Math.abs(y) <= QUIET_ZONE_SIZE || Math.abs(x) <= QUIET_ZONE_SIZE) {
                        quietZones.add(new int[]{row + y, col + x});
                    }
                }
            }
            return quietZones;
        }
    }

    static class Renderer {
        String toAscii(boolean[][] m) {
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

    static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == MATRIX_SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            return new FinderPattern().validate(m, 0, 0)
                    && new FinderPattern().validate(m, 0, MATRIX_SIZE - FINDER_SIZE)
                    && new FinderPattern().validate(m, MATRIX_SIZE - FINDER_SIZE, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = new ModuleMatrix().readBits(m, HEADER_SIZE + CHECKSUM_SIZE + calculateMaxPayloadBits());
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            int expectedLength = bytes[0] & 0xFF;
            int expectedChecksum = bytes[expectedLength + 1] & 0xFF;
            int calculatedChecksum = new BitEncoder().calculateChecksum(Arrays.copyOfRange(bytes, 1, 1 + expectedLength));
            return expectedLength == bytes.length - HEADER_SIZE - CHECKSUM_SIZE
                    && expectedChecksum == calculatedChecksum;
        }

        private int calculateMaxPayloadBits() {
            return (MATRIX_SIZE * MATRIX_SIZE - HEADER_SIZE - CHECKSUM_SIZE - new ModuleMatrix().countReservedCells()) * Byte.SIZE;
        }
    }

    static class Detector {
        String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = new ModuleMatrix().readBits(m, calculateMaxPayloadBits());
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + length);
            byte expectedChecksum = bytes[length + 1];
            byte calculatedChecksum = new BitEncoder().calculateChecksum(payloadBytes);
            if (expectedChecksum != calculatedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }

        private int calculateMaxPayloadBits() {
            return (MATRIX_SIZE * MATRIX_SIZE - HEADER_SIZE - CHECKSUM_SIZE - new ModuleMatrix().countReservedCells()) * Byte.SIZE;
        }
    }
}