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
            for (int i = 0; i < bits.length; i += Byte.SIZE) {
                byte b = 0;
                for (int j = 0; j < Byte.SIZE; j++) {
                    b |= (bits[i + j] ? 1 : 0) << (Byte.SIZE - 1 - j);
                }
                bytes[i / Byte.SIZE] = b;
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
            for (int[] position : getFinderPositions()) {
                for (int r = -QUIET_ZONE_SIZE; r <= FINDER_SIZE + QUIET_ZONE_SIZE; r++) {
                    for (int c = -QUIET_ZONE_SIZE; c <= FINDER_SIZE + QUIET_ZONE_SIZE; c++) {
                        if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                            m[position[0] + r][position[1] + c] = false;
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            for (int[] position : getFinderPositions()) {
                new FinderPattern().apply(m, position[0], position[1]);
            }
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReservedCell(r, c)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Too many bits to encode");
            }
            for (int i = 0; i < bits.length; i++) {
                m[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[cells.get(i)[0]][cells.get(i)[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int row, int col) {
            for (int[] position : getFinderPositions()) {
                if (Math.abs(row - position[0]) <= FINDER_SIZE / 2 + QUIET_ZONE_SIZE &&
                    Math.abs(col - position[1]) <= FINDER_SIZE / 2 + QUIET_ZONE_SIZE) {
                    return true;
                }
            }
            return false;
        }

        private List<int[]> getFinderPositions() {
            return Arrays.asList(new int[]{0, 0}, new int[]{0, MATRIX_SIZE - FINDER_SIZE}, new int[]{MATRIX_SIZE - FINDER_SIZE, 0});
        }
    }

    static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_SIZE; r++) {
                for (int c = 0; c < FINDER_SIZE; c++) {
                    m[row + r][col + c] = !((r == 0 || r == FINDER_SIZE - 1 || c == 0 || c == FINDER_SIZE - 1) ^ ((r >= 2 && r <= 4) && (c >= 2 && c <= 4)));
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_SIZE; r++) {
                for (int c = 0; c < FINDER_SIZE; c++) {
                    if (m[row + r][col + c] != !((r == 0 || r == FINDER_SIZE - 1 || c == 0 || c == FINDER_SIZE - 1) ^ ((r >= 2 && r <= 4) && (c >= 2 && c <= 4)))) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -QUIET_ZONE_SIZE; r <= FINDER_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = -QUIET_ZONE_SIZE; c <= FINDER_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE || (r >= 0 && r < FINDER_SIZE && c >= 0 && c < FINDER_SIZE)) {
                        continue;
                    }
                    cells.add(new int[]{row + r, col + c});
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
            for (int[] position : new ModuleMatrix().getFinderPositions()) {
                if (!new FinderPattern().validate(m, position[0], position[1])) {
                    return false;
                }
                for (int[] quietCell : new FinderPattern().quietZoneCells(position[0], position[1])) {
                    if (m[quietCell[0]][quietCell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            int headerLength = cells.size() < Byte.SIZE ? 0 : m[cells.get(0)[0]][cells.get(0)[1]] ? 128 : 0;
            for (int i = 1; i < Byte.SIZE; i++) {
                headerLength |= m[cells.get(i)[0]][cells.get(i)[1]] ? (1 << (Byte.SIZE - 1 - i)) : 0;
            }
            if (headerLength > cells.size() - Byte.SIZE) {
                return false;
            }
            boolean[] payloadBits = new boolean[headerLength * Byte.SIZE];
            for (int i = Byte.SIZE; i < Byte.SIZE + payloadBits.length; i++) {
                payloadBits[i - Byte.SIZE] = m[cells.get(i)[0]][cells.get(i)[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            byte expectedChecksum = 0;
            for (byte b : payloadBytes) {
                expectedChecksum += b;
            }
            boolean[] checksumBits = new boolean[Byte.SIZE];
            for (int i = Byte.SIZE + payloadBits.length; i < Byte.SIZE + payloadBits.length + Byte.SIZE; i++) {
                checksumBits[i - Byte.SIZE - payloadBits.length] = m[cells.get(i)[0]][cells.get(i)[1]];
            }
            byte actualChecksum = new BitEncoder().fromBitsToBytes(checksumBits)[0];
            return expectedChecksum == actualChecksum;
        }
    }

    static class Detector {
        String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            int headerLength = cells.size() < Byte.SIZE ? 0 : m[cells.get(0)[0]][cells.get(0)[1]] ? 128 : 0;
            for (int i = 1; i < Byte.SIZE; i++) {
                headerLength |= m[cells.get(i)[0]][cells.get(i)[1]] ? (1 << (Byte.SIZE - 1 - i)) : 0;
            }
            boolean[] payloadBits = new boolean[headerLength * Byte.SIZE];
            for (int i = Byte.SIZE; i < Byte.SIZE + payloadBits.length; i++) {
                payloadBits[i - Byte.SIZE] = m[cells.get(i)[0]][cells.get(i)[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}