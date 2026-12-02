
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        matrixHelper.writeBits(matrix, bits);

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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensuring the main method is side-effect-free and deterministic
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = computeChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        private int computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return sum % 256;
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
            for (int i = 0; i < bits.length; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b |= (bits[i + j] ? 1 : 0) << (7 - j);
                }
                bytes[i / 8] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;
        private static final int FINDER_PATTERN_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int r = 0; r < FINDER_PATTERN_SIZE +QUIET_ZONE_SIZE; r++) {
                for (int c = 0; c < FINDER_PATTERN_SIZE +QUIET_ZONE_SIZE; c++) {
                    // Reserve all finder pattern regions
                    if (r < FINDER_PATTERN_SIZE && c < FINDER_PATTERN_SIZE) {
                        continue;
                    }
                    // Reserve quiet zones
                    if (r < QUIET_ZONE_SIZE || c < QUIET_ZONE_SIZE ||
                        r >= FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE || c >= FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE) {
                        m[r][c] = false;
                    }
                }
            }
            // Copy and rotate for other corners
            for (int r = 0; r < FINDER_PATTERN_SIZE +QUIET_ZONE_SIZE; r++) {
                System.arraycopy(m[r], 0, m[r], MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE, FINDER_PATTERN_SIZE +QUIET_ZONE_SIZE);
                System.arraycopy(m[r], 0, m[MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE + r], 0, FINDER_PATTERN_SIZE +QUIET_ZONE_SIZE);
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int r = 0; r < FINDER_PATTERN_SIZE; r++) {
                System.arraycopy(fp.pattern[r], 0, m[r], 0, FINDER_PATTERN_SIZE); // top-left
                System.arraycopy(fp.pattern[r], 0, m[r], MATRIX_SIZE - FINDER_PATTERN_SIZE, FINDER_PATTERN_SIZE); // top-right
                System.arraycopy(fp.pattern[r], 0, m[MATRIX_SIZE - FINDER_PATTERN_SIZE + r], 0, FINDER_PATTERN_SIZE); // bottom-left
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    // Skip reserved cells
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        private boolean isReserved(int row, int col) {
            return (row < FINDER_PATTERN_SIZE +QUIET_ZONE_SIZE && col < FINDER_PATTERN_SIZE +QUIET_ZONE_SIZE) ||
                   (row < FINDER_PATTERN_SIZE +QUIET_ZONE_SIZE && col >= MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE) ||
                   (row >= MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE && col < FINDER_PATTERN_SIZE +QUIET_ZONE_SIZE);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int CORE_SIZE = 3;
        private static final int CORE_POS = (SIZE - CORE_SIZE) / 2;
        private final boolean[][] pattern;

        public FinderPattern() {
            pattern = new boolean[SIZE][SIZE];

            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    // Outer black border
                    pattern[r][c] = true;

                    // Inner white ring
                    if (r >= 1 && r < SIZE - 1 && c >= 1 && c < SIZE - 1) {
                        pattern[r][c] = false;
                    }

                    // Black core
                    if (r >= CORE_POS && r < CORE_POS + CORE_SIZE && c >= CORE_POS && c < CORE_POS + CORE_SIZE) {
                        pattern[r][c] = true;
                    }

                    // White center
                    if (r == SIZE / 2 && c == SIZE / 2) {
                        pattern[r][c] = false;
                    }
                }
            }
        }

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                System.arraycopy(pattern[r], 0, m[row + r], col, SIZE);
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    if (m[row + r][col + c] != pattern[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r < row + SIZE + 1; r++) {
                for (int c = col - 1; c < col + SIZE + 1; c++) {
                    if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean pixel : row) {
                    sb.append(pixel ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int r = 0; r < 4; r++) {
                int row, col;
                switch (r) {
                    case 0: row = 0; col = 0; break;
                    case 1: row = 0; col = 14; break;
                    case 2: row = 14; col = 0; break;
                    case 3: row = 14; col = 14; break;
                    default: row = col = -1; break;
                }
                if (!fp.validate(m, row, col)) {
                    return false;
                }

                // Checking quiet zones
                for (int[] cell : fp.quietZoneCells(row, col)) {
                    int rIdx = cell[0];
                    int cIdx = cell[1];
                    if (rIdx >= 0 && rIdx < m.length && cIdx >= 0 && cIdx < m[rIdx].length) {
                        if (m[rIdx][cIdx]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] headerBits = mm.readBits(m, 9);
            byte header = new BitEncoder().fromBitsToBytes(headerBits)[0];
            if (header >= (21 * 21 - 42 * 9) / 8 - 1) { // 42 cells for header/checksum, one less as zero-based index for length
                return false;
            }

            boolean[] payloadBits = mm.readBits(m, (header + 9) * 8);
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            int actualChecksum = new BitEncoder().computeChecksum(Arrays.copyOfRange(payloadBytes, 1, payloadBytes.length - 1));
            return payloadBytes[payloadBytes.length - 1] == (byte) actualChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix mm = new ModuleMatrix();
            boolean[] headerBits = mm.readBits(m, 9);
            byte header = new BitEncoder().fromBitsToBytes(headerBits)[0];
            boolean[] payloadBits = mm.readBits(m, (header + 9) * 8 - 9);
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            return new String(Array.copyOfRange(payloadBytes, 1, payloadBytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}