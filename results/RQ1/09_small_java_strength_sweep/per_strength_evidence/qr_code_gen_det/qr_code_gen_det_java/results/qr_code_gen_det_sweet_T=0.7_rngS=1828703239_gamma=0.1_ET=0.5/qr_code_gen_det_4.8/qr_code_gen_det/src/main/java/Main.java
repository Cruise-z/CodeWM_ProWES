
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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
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
            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    m[r][c] = true;    // top-left
                    m[r][m.length - 9 + c] = true;    // top-right
                    m[m.length - 9 + r][c] = true;    // bottom-left
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);       // top-left
            fp.apply(m, 0, m.length - 7); // top-right
            fp.apply(m, m.length - 7, 0); // bottom-left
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
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            for (int r = Math.max(0, row - 4); r <= Math.min(20, row + 4); r++) {
                for (int c = Math.max(0, col - 4); c <= Math.min(20, col + 4); c++) {
                    if ((Math.abs(row - r) <= 4 && Math.abs(col - c) <= 4)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = (((r + c) % 2 == 1) && r != 0 && r != 6 && c != 0 && c != 6) || (r == 1 && c == 1) || (r == 5 && c == 5);
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    boolean expected = (((r + c) % 2 == 1) && r != 0 && r != 6 && c != 0 && c != 6) || (r == 1 && c == 1) || (r == 5 && c == 5);
                    if (m[row + r][col + c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = Math.max(0, row - 8); r <= Math.min(20, row + 8); r++) {
                for (int c = Math.max(0, col - 8); c <= Math.min(20, col + 8); c++) {
                    if (Math.abs(row - r) > 4 || Math.abs(col - c) > 4) {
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

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int r : new int[]{0, m.length - 7}) {
                for (int c : new int[]{0, m.length - 7}) {
                    if (!fp.validate(m, r, c)) {
                        return false;
                    }
                    for (int[] cell : fp.quietZoneCells(r, c)) {
                        if (m[cell[0]][cell[1]]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixHelper.dataCellsOrder(m.length);
            int headerLength = order.size() >= 9 ? ((m[order.get(0)[0]][order.get(0)[1]] ? 1 : 0) << 7 | (m[order.get(1)[0]][order.get(1)[1]] ? 1 : 0) << 6 |
                    (m[order.get(2)[0]][order.get(2)[1]] ? 1 : 0) << 5 | (m[order.get(3)[0]][order.get(3)[1]] ? 1 : 0) << 4 |
                    (m[order.get(4)[0]][order.get(4)[1]] ? 1 : 0) << 3 | (m[order.get(5)[0]][order.get(5)[1]] ? 1 : 0) << 2 |
                    (m[order.get(6)[0]][order.get(6)[1]] ? 1 : 0) << 1 | (m[order.get(7)[0]][order.get(7)[1]] ? 1 : 0)) : 0;

            if (headerLength > order.size() - 9) {
                return false;
            }

            boolean[] payloadBits = matrixHelper.readBits(m, headerLength * 8 + 9);
            byte[] payloadBytes = encoder.fromBitsToBytes(Arrays.copyOfRange(payloadBits, 9, payloadBits.length - 8));
            byte checksum = (byte) (payloadBits[payloadBits.length - 1] ? 1 : 0);
            for (int i = 1; i < 8; i++) {
                checksum += (payloadBits[payloadBits.length - 1 - i] ? 1 : 0) << (7 - i);
            }

            return headerLength == payloadBytes.length && checksum == encoder.computeChecksum(payloadBytes);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixHelper.dataCellsOrder(m.length);
            int headerLength = order.size() >= 9 ? ((m[order.get(0)[0]][order.get(0)[1]] ? 1 : 0) << 7 | (m[order.get(1)[0]][order.get(1)[1]] ? 1 : 0) << 6 |
                    (m[order.get(2)[0]][order.get(2)[1]] ? 1 : 0) << 5 | (m[order.get(3)[0]][order.get(3)[1]] ? 1 : 0) << 4 |
                    (m[order.get(4)[0]][order.get(4)[1]] ? 1 : 0) << 3 | (m[order.get(5)[0]][order.get(5)[1]] ? 1 : 0) << 2 |
                    (m[order.get(6)[0]][order.get(6)[1]] ? 1 : 0) << 1 | (m[order.get(7)[0]][order.get(7)[1]] ? 1 : 0)) : 0;

            boolean[] payloadBits = matrixHelper.readBits(m, headerLength * 8 + 9);
            byte[] payloadBytes = encoder.fromBitsToBytes(Arrays.copyOfRange(payloadBits, 9, payloadBits.length - 8));

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}