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

        // No IO or side effects allowed; just ensure everything works as expected
        assert ascii.length() == MATRIX_SIZE * (MATRIX_SIZE + 1); // 21 lines of 22 chars each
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
                throw new IllegalArgumentException("Payload too large");
            }
            byte[] header = {(byte) payload.length};
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[header.length + payload.length + CHECKSUM_SIZE];
            System.arraycopy(header, 0, packet, 0, header.length);
            System.arraycopy(payload, 0, packet, header.length, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * Byte.SIZE];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < Byte.SIZE; j++) {
                    bits[i * Byte.SIZE + j] = (packet[i] & (1 << (Byte.SIZE - j - 1))) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / Byte.SIZE];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < Byte.SIZE; j++) {
                    if (bits[i * Byte.SIZE + j]) {
                        bytes[i] |= 1 << (Byte.SIZE - j - 1);
                    }
                }
            }
            return bytes;
        }

        private byte calculateChecksum(byte[] payload) {
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            return checksum;
        }
    }

    static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 3; i++) {
                int x = (i % 2 == 0) ? 0 : m.length - FINDER_SIZE;
                int y = (i < 2) ? 0 : m.length - FINDER_SIZE;
                markQuietZone(m, x, y);
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            for (int i = 0; i < 3; i++) {
                int x = (i % 2 == 0) ? 0 : m.length - FINDER_SIZE;
                int y = (i < 2) ? 0 : m.length - FINDER_SIZE;
                new FinderPattern().apply(m, x, y);
            }
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Too many bits to encode");
            }
            for (int i = 0; i < bits.length; i++) {
                m[order.get(i)[0]][order.get(i)[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[order.get(i)[0]][order.get(i)[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            return isInFinderZone(row, col, 0, 0) || isInFinderZone(row, col, MATRIX_SIZE - FINDER_SIZE, 0) || isInFinderZone(row, col, 0, MATRIX_SIZE - FINDER_SIZE);
        }

        private boolean isInFinderZone(int row, int col, int x, int y) {
            return row >= x && row < x + FINDER_SIZE + QUIET_ZONE_SIZE && col >= y && col < y + FINDER_SIZE + QUIET_ZONE_SIZE;
        }

        private void markQuietZone(boolean[][] m, int x, int y) {
            for (int r = x - QUIET_ZONE_SIZE; r < x + FINDER_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = y - QUIET_ZONE_SIZE; c < y + FINDER_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                        m[r][c] = false;
                    }
                }
            }
        }
    }

    static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_SIZE; r++) {
                for (int c = 0; c < FINDER_SIZE; c++) {
                    boolean isBlack = (r == 0 || r == FINDER_SIZE - 1 || c == 0 || c == FINDER_SIZE - 1) ||
                                    (r >= 2 && r <= 4 && c >= 2 && c <= 4) ||
                                    (r == 3 && c == 3);
                    m[row + r][col + c] = isBlack;
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_SIZE; r++) {
                for (int c = 0; c < FINDER_SIZE; c++) {
                    boolean isBlack = (r == 0 || r == FINDER_SIZE - 1 || c == 0 || c == FINDER_SIZE - 1) ||
                                    (r >= 2 && r <= 4 && c >= 2 && c <= 4) ||
                                    (r == 3 && c == 3);
                    if (m[row + r][col + c] != isBlack) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - QUIET_ZONE_SIZE; r < row + FINDER_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = col - QUIET_ZONE_SIZE; c < col + FINDER_SIZE + QUIET_ZONE_SIZE; c++) {
                    if ((r < row || r >= row + FINDER_SIZE) || (c < col || c >= col + FINDER_SIZE)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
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
            for (int i = 0; i < 3; i++) {
                int x = (i % 2 == 0) ? 0 : m.length - FINDER_SIZE;
                int y = (i < 2) ? 0 : m.length - FINDER_SIZE;
                if (!new FinderPattern().validate(m, x, y)) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, HEADER_SIZE + CHECKSUM_SIZE);
            byte[] headerAndChecksum = new BitEncoder().fromBitsToBytes(bits);
            int expectedLength = Byte.toUnsignedInt(headerAndChecksum[0]);
            if (expectedLength > MATRIX_SIZE * MATRIX_SIZE - HEADER_SIZE - CHECKSUM_SIZE - countReservedCells()) {
                return false;
            }
            boolean[] payloadBits = matrix.readBits(m, HEADER_SIZE + expectedLength + CHECKSUM_SIZE);
            byte[] payloadAndChecksum = new BitEncoder().fromBitsToBytes(payloadBits);
            byte[] payload = Arrays.copyOfRange(payloadAndChecksum, HEADER_SIZE, HEADER_SIZE + expectedLength);
            byte checksum = payloadAndChecksum[payloadAndChecksum.length - 1];
            return checksum == new BitEncoder().calculateChecksum(payload);
        }

        private int countReservedCells() {
            return 3 * (FINDER_SIZE * FINDER_SIZE + (FINDER_SIZE + 2 * QUIET_ZONE_SIZE) * (FINDER_SIZE + 2 * QUIET_ZONE_SIZE) - FINDER_SIZE * FINDER_SIZE);
        }
    }

    static class Detector {
        String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, HEADER_SIZE + CHECKSUM_SIZE);
            byte[] headerAndChecksum = new BitEncoder().fromBitsToBytes(bits);
            int expectedLength = Byte.toUnsignedInt(headerAndChecksum[0]);
            boolean[] payloadBits = matrix.readBits(m, HEADER_SIZE + expectedLength + CHECKSUM_SIZE);
            byte[] payloadAndChecksum = new BitEncoder().fromBitsToBytes(payloadBits);
            byte[] payload = Arrays.copyOfRange(payloadAndChecksum, HEADER_SIZE, HEADER_SIZE + expectedLength);
            return new String(payload, StandardCharsets.UTF_8);
        }
    }
}