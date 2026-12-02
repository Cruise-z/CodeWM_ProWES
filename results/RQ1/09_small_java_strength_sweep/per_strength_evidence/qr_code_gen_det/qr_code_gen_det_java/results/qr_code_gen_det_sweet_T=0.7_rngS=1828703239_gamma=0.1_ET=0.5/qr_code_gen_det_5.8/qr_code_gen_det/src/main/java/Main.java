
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
                    // Reserve (0,0), (0,14), (14,0)
                    if ((r < 9 && c < 9) || (r < 9 && c > 11) || (r > 11 && c < 9)) {
                        m[r][c] = true;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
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
            List<int[]> order = dataCellsOrder(21);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(21);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            // 9x9 reserved blocks at tl/tr/bl plus 1 wide quiet zones around them
            return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9) ||
                   (row == 9 && col == 9) || (row == 9 && col == 11) || (row == 11 && col == 9) ||
                   (row == 9 && col == 9) || (row == 9 && col == 11) || (row == 11 && col == 9);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    // Outer black: even borders (r,c = 0..5;7), inner white: even borders (r,c = 1..4;7), inner black: even borders (r,c = 2..3;7), inner white: even borders (r,c = 3;7)
                    if ((r == 0 || r == 6 || c == 0 || c == 6) || (r == 1 || r == 5 || c == 1 || c == 5) ||
                        (r == 2 || r == 4 || c == 2 || c == 4) || (r == 3 && c == 3)) {
                        m[row + r][col + c] = !((r >= 1 && r <= 5) && (c >= 1 && c <= 5));
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    // Outer black: even borders (r,c = 0..5;7), inner white: even borders (r,c = 1..4;7), inner black: even borders (r,c = 2..3;7), inner white: even borders (r,c = 3;7)
                    boolean expected = !((r >= 1 && r <= 5) && (c >= 1 && c <= 5));
                    if (m[row + r][col + c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int r = -1; r < 8; r++) {
                for (int c = -1; c < 8; c++) {
                    if ((r < 0 || r > 6 || c < 0 || c > 6) && withinBounds(row + r, col + c)) {
                        quietZones.add(new int[]{row + r, col + c});
                    }
                }
            }
            return quietZones;
        }

        private boolean withinBounds(int row, int col) {
            return row >= 0 && row < 21 && col >= 0 && col < 21;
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
            for (int r : new int[]{0, 0, 14}) {
                int c = (r == 0) ? 0 : 14;
                if (!fp.validate(m, r, c)) {
                    return false;
                }
                for (int[] cell : fp.quietZoneCells(r, c)) {
                    if (m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 42); // Read only up to enough bit for length (<=15 bytes, including max-length header/checksum fields)
            byte[] payloadBytes = encoder.fromBitsToBytes(bits);
            int headerLength = Math.min(payloadBytes[0], 15);
            byte headerChecksum = computeChecksum(Arrays.copyOfRange(payloadBytes, 1, headerLength + 1));
            return headerChecksum == payloadBytes[headerLength + 1];
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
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
            boolean[] bits = matrixHelper.readBits(m, 42); // Read only up to enough bit for length (<=15 bytes, including max-length header/checksum fields)
            byte[] payloadBytes = encoder.fromBitsToBytes(bits);
            int headerLength = Math.min(payloadBytes[0], 15);
            byte headerChecksum = computeChecksum(Arrays.copyOfRange(payloadBytes, 1, headerLength + 1));
            if (headerChecksum != payloadBytes[headerLength + 1]) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(Arrays.copyOfRange(payloadBytes, 1, headerLength + 1), java.nio.charset.StandardCharsets.UTF_8);
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }
    }
}