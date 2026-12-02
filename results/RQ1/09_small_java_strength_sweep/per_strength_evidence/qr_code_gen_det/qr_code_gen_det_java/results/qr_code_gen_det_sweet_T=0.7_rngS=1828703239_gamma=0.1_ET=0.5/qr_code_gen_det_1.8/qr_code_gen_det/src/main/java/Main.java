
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
                    m[x][y] = true;  // Top-left
                    m[x][m.length - 9 + y] = true;  // Top-right
                    m[m.length - 9 + x][y] = true;  // Bottom-left
                }
            }
            for (int x = 1; x < 8; x++) {
                for (int y = 1; y < 8; y++) {
                    m[x][y] = false;  // Top-left
                    m[x][m.length - 9 + y] = false;  // Top-right
                    m[m.length - 9 + x][y] = false;  // Bottom-left
                }
            }
            for (int x = 2; x < 7; x++) {
                for (int y = 2; y < 7; y++) {
                    m[x][y] = true;  // Top-left
                    m[x][m.length - 9 + y] = true;  // Top-right
                    m[m.length - 9 + x][y] = true;  // Bottom-left
                }
            }
            for (int x = 3; x < 6; x++) {
                for (int y = 3; y < 6; y++) {
                    m[x][y] = false;  // Top-left
                    m[x][m.length - 9 + y] = false;  // Top-right
                    m[m.length - 9 + x][y] = false;  // Bottom-left
                }
            }
            for (int x = 4; x < 5; x++) {
                for (int y = 4; y < 5; y++) {
                    m[x][y] = true;  // Top-left
                    m[x][m.length - 9 + y] = true;  // Top-right
                    m[m.length - 9 + x][y] = true;  // Bottom-left
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity.");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            return (row < 9 && col < 9) || (row < 9 && col >= m.length - 9) || (row >= m.length - 9 && col < 9);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    boolean isBorder = (r == row || r == row + 6 || c == col || c == col + 6);
                    boolean isInnerBorder = (r == row + 1 || r == row + 5 || c == col + 1 || c == col + 5);
                    boolean isCore = (r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4);
                    boolean isCenter = (r == row + 3 && c == col + 3);
                    m[r][c] = isBorder || (isInnerBorder && !isCore) || (isCore && !isCenter);
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    boolean expected = (r == row || r == row + 6 || c == col || c == col + 6) ||
                                       ((r == row + 1 || r == row + 5 || c == col + 1 || c == col + 5) && !(r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4)) ||
                                       ((r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4) && !(r == row + 3 && c == col + 3)) ||
                                       (r == row + 3 && c == col + 3);
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if ((r < row || r > row + 6 || c < col || c > col + 6) && r >= 0 && r < 21 && c >= 0 && c < 21) {
                        quietZones.add(new int[]{r, c});
                    }
                }
            }
            return quietZones;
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
            return fp.validate(m, 0, 0) && fp.validate(m, 0, m.length - 7) && fp.validate(m, m.length - 7, 0) &&
                   Arrays.stream(fp.quietZoneCells(0, 0)).allMatch(coord -> !m[coord[0]][coord[1]]) &&
                   Arrays.stream(fp.quietZoneCells(0, m.length - 7)).allMatch(coord -> !m[coord[0]][coord[1]]) &&
                   Arrays.stream(fp.quietZoneCells(m.length - 7, 0)).allMatch(coord -> !m[coord[0]][coord[1]]);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 196); // 21*21 - reserved cells
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int length = bytes[0] & 0xFF;
            int expectedChecksum = bytes[length + 1] & 0xFF;
            int actualChecksum = encoder.computeChecksum(Arrays.copyOfRange(bytes, 1, length + 1));
            return length == bytes.length - 2 && expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 196); // 21*21 - reserved cells
            byte[] bytes = encoder.fromBitsToBytes(bits);
            return new String(Arrays.copyOfRange(bytes, 1, bytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}