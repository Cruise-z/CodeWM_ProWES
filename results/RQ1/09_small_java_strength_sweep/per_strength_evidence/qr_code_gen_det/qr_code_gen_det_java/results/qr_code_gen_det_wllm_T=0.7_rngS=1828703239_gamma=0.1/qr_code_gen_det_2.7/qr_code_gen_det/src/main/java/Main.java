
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

        // Ensure no side effects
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
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            return checksum % 256;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (1 << (7 - j));
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static final int MATRIX_SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[r][c] = true;
                }
            }
            for (int r = 0; r < 7; r++) {
                for (int c = MATRIX_SIZE - 7; c < MATRIX_SIZE; c++) {
                    m[r][c] = true;
                }
            }
            for (int r = MATRIX_SIZE - 7; r < MATRIX_SIZE; r++) {
                for (int c = 0; c < 7; c++) {
                    m[r][c] = true;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            applyFinderPattern(m, 0, 0);
            applyFinderPattern(m, 0, MATRIX_SIZE - 7);
            applyFinderPattern(m, MATRIX_SIZE - 7, 0);
        }

        private void applyFinderPattern(boolean[][] m, int row, int col) {
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if (r >= 0 && r < 7 && c >= 0 && c < 7) {
                        boolean bit = ((r == 0 || r == 6 || c == 0 || c == 6) ||
                                (r == 1 || r == 5 || c == 1 || c == 5) ||
                                (r == 2 || r == 4 || c == 2 || c == 4) ||
                                (r == 3 && c == 3));
                        m[row + r][col + c] = bit;
                    } else {
                        m[row + r][col + c] = false;
                    }
                }
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReservedCell(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        private boolean isReservedCell(int row, int col) {
            return (row < 7 && col < 7) || (row < 7 && col >= (MATRIX_SIZE - 7)) || (row >= (MATRIX_SIZE - 7) && col < 7);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static final int FINDER_PATTERN_SIZE = 7;
        public static final int QUIET_ZONE_SIZE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int r = -QUIET_ZONE_SIZE; r < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = -QUIET_ZONE_SIZE; c < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    boolean bit = Math.abs(r) > 6 || Math.abs(c) > 6;
                    if (r >= 0 && r < FINDER_PATTERN_SIZE && c >= 0 && c < FINDER_PATTERN_SIZE) {
                        bit = ((r == 0 || r == 6 || c == 0 || c == 6) ||
                                (r == 1 || r == 5 || c == 1 || c == 5) ||
                                (r == 2 || r == 4 || c == 2 || c == 4) ||
                                (r == 3 && c == 3));
                    }
                    m[row + r][col + c] = bit;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_PATTERN_SIZE; r++) {
                for (int c = 0; c < FINDER_PATTERN_SIZE; c++) {
                    boolean bit = ((r == 0 || r == 6 || c == 0 || c == 6) ||
                            (r == 1 || r == 5 || c == 1 || c == 5) ||
                            (r == 2 || r == 4 || c == 2 || c == 4) ||
                            (r == 3 && c == 3));
                    if (m[row + r][col + c] != bit) {
                        return false;
                    }
                }
            }
            for (int r = -QUIET_ZONE_SIZE; r < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = -QUIET_ZONE_SIZE; c < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r < 0 || r >= FINDER_PATTERN_SIZE || c < 0 || c >= FINDER_PATTERN_SIZE) {
                        if (m[row + r][col + c] != false) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -QUIET_ZONE_SIZE; r < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = -QUIET_ZONE_SIZE; c < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r < 0 || r >= FINDER_PATTERN_SIZE || c < 0 || c >= FINDER_PATTERN_SIZE) {
                        cells.add(new int[]{row + r, col + c});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public static final char BLACK = '#';
        public static final char WHITE = '.';

        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean pixel : row) {
                    sb.append(pixel ? BLACK : WHITE);
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private final ModuleMatrix matrixHelper = new ModuleMatrix();
        private final FinderPattern finderPattern = new FinderPattern();

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            return finderPattern.validate(m, 0, 0) &&
                   finderPattern.validate(m, 0, ModuleMatrix.MATRIX_SIZE - FinderPattern.FINDER_PATTERN_SIZE) &&
                   finderPattern.validate(m, ModuleMatrix.MATRIX_SIZE - FinderPattern.FINDER_PATTERN_SIZE, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            BitEncoder encoder = new BitEncoder();
            boolean[] headerAndChecksumBits = matrixHelper.readBits(m, 16);
            byte[] headerAndChecksumBytes = encoder.fromBitsToBytes(headerAndChecksumBits);
            int length = headerAndChecksumBytes[0] & 0xFF;
            int expectedChecksum = headerAndChecksumBytes[15] & 0xFF;
            int actualChecksum = computeActualChecksum(length, m);
            return expectedChecksum == actualChecksum;
        }

        private int computeActualChecksum(int length, boolean[][] m) {
            BitEncoder encoder = new BitEncoder();
            boolean[] payloadBits = matrixHelper.readBits(m, (length + 1) * 8);
            byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
            int checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += (payloadBytes[i] & 0xFF);
            }
            return checksum % 256;
        }
    }

    private static class Detector {
        private final ModuleMatrix matrixHelper = new ModuleMatrix();
        private final BitEncoder encoder = new BitEncoder();

        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] payloadBits = matrixHelper.readBits(m, 96);
            byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
            int length = payloadBytes[0] & 0xFF;
            byte[] payload = new byte[length];
            System.arraycopy(payloadBytes, 1, payload, 0, length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}