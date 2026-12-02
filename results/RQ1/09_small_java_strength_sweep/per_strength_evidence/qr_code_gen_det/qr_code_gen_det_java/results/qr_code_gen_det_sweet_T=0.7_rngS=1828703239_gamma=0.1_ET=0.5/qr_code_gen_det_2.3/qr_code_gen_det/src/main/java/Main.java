
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix, finderHelper);
        matrixHelper.writeBits(matrix, bits);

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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int x = 0; x < 9; x++) {
                for (int y = 0; y < 9; y++) {
                    m[x][y] = true;  // Reserve top-left corner
                    m[x][m.length - 9 + y] = true;  // Reserve top-right corner
                    m[m.length - 9 + x][y] = true;  // Reserve bottom-left corner
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);  // Top-left
            fp.apply(m, 0, m.length - 7);  // Top-right
            fp.apply(m, m.length - 7, 0);  // Bottom-left
        }

        public List<int[]> dataCellsOrder(int size) {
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

        private boolean isReserved(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    m[row + r][col + c] = !((r == 1 || r == 5) && (c == 1 || c == 5))
                            && !((r == 2 || r == 4) && (c == 2 || c == 4));
                }
            }
            for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                    if (r < 0 || c < 0 || r >= m.length || c >= m.length) continue;
                    if (r < QUIET_ZONE || c < QUIET_ZONE || r >= SIZE + QUIET_ZONE || c >= SIZE + QUIET_ZONE) {
                        m[row + r][col + c] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    boolean expected = !((r == 1 || r == 5) && (c == 1 || c == 5))
                            && !((r == 2 || r == 4) && (c == 2 || c == 4));
                    if (m[row + r][col + c] != expected) {
                        return false;
                    }
                }
            }
            for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                    if (r < 0 || c < 0 || r >= m.length || c >= m.length) continue;
                    if (r < QUIET_ZONE || c < QUIET_ZONE || r >= SIZE + QUIET_ZONE || c >= SIZE + QUIET_ZONE) {
                        if (m[row + r][col + c]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZoneCells = new ArrayList<>();
            for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                    if (r < 0 || c < 0 || r >= SIZE + 2 * QUIET_ZONE || c >= SIZE + 2 * QUIET_ZONE) continue;
                    if (r < QUIET_ZONE || c < QUIET_ZONE || r >= SIZE + QUIET_ZONE || c >= SIZE + QUIET_ZONE) {
                        quietZoneCells.add(new int[]{row + r, col + c});
                    }
                }
            }
            return quietZoneCells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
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

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0)
                    && fp.validate(m, 0, m.length - 7)
                    && fp.validate(m, m.length - 7, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 2 * 8 + 1 + 8);  // 2 bytes header, 1 byte checksum, 8 bytes payload
            byte headerLength = (byte) ((bits[0] << 7) | (bits[1] << 6) | (bits[2] << 5) | (bits[3] << 4)
                    | (bits[4] << 3) | (bits[5] << 2) | (bits[6] << 1) | bits[7]);
            byte checksum = (byte) ((bits[16] << 7) | (bits[17] << 6) | (bits[18] << 5) | (bits[19] << 4)
                    | (bits[20] << 3) | (bits[21] << 2) | (bits[22] << 1) | bits[23]);
            byte[] payloadBytes = new byte[headerLength];
            for (int i = 0; i < headerLength; i++) {
                payloadBytes[i] = (byte) ((bits[24 + i * 8] << 7) | (bits[25 + i * 8] << 6) | (bits[26 + i * 8] << 5) | (bits[27 + i * 8] << 4)
                        | (bits[28 + i * 8] << 3) | (bits[29 + i * 8] << 2) | (bits[30 + i * 8] << 1) | bits[31 + i * 8]);
            }
            byte computedChecksum = new BitEncoder().computeChecksum(payloadBytes);
            return headerLength <= 8 && checksum == computedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 2 * 8 + 1 + 8);  // 2 bytes header, 1 byte checksum, 8 bytes payload
            byte headerLength = (byte) ((bits[0] << 7) | (bits[1] << 6) | (bits[2] << 5) | (bits[3] << 4)
                    | (bits[4] << 3) | (bits[5] << 2) | (bits[6] << 1) | bits[7]);
            byte[] payloadBytes = new byte[headerLength];
            for (int i = 0; i < headerLength; i++) {
                payloadBytes[i] = (byte) ((bits[24 + i * 8] << 7) | (bits[25 + i * 8] << 6) | (bits[26 + i * 8] << 5) | (bits[27 + i * 8] << 4)
                        | (bits[28 + i * 8] << 3) | (bits[29 + i * 8] << 2) | (bits[30 + i * 8] << 1) | bits[31 + i * 8]);
            }
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}