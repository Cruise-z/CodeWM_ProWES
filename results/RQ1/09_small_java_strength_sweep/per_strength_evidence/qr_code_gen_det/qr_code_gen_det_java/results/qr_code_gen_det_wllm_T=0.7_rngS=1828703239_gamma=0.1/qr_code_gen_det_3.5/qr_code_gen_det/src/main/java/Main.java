
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrix = new ModuleMatrix();
        boolean[][] qrMatrix = matrix.newMatrix(21);
        matrix.reserveFinderZones(qrMatrix);
        matrix.placeFinderPatterns(qrMatrix);
        matrix.writeBits(qrMatrix, bits);

        return qrMatrix;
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
        boolean[][] qrMatrix = encodeToMatrix(payload);
        String ascii = renderAscii(qrMatrix);
        boolean isValid = validate(qrMatrix);
        String detectedPayload = detectPayload(qrMatrix);

        // Ensuring the main does not print or cause side effects
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte length = (byte) payload.length;
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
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
                for (int j = 0; j < 8; j++) {
                    if (bits[i + j]) {
                        bytes[i / 8] |= (1 << (7 - j));
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    for (int i = r - 1; i <= r + 7; i++) {
                        for (int j = c - 1; j <= c + 7; j++) {
                            if (i >= 0 && i < SIZE && j >= 0 && j < SIZE) {
                                m[i][j] = true; // Reserve quiet zones
                            }
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    FinderPattern.apply(m, r, c);
                }
            }
            FinderPattern.apply(m, 7, 7);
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
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Data overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    if (Math.abs(row - r) <= 7 && Math.abs(col - c) <= 7) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        private static final int[][] TEMPLATE = new int[][]{
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };

        public static void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = TEMPLATE[r][c] == 1;
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (m[row + r][col + c] != (TEMPLATE[r][c] == 1)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < 0 || r >= 21 || c < 0 || c >= 21) {
                        continue;
                    }
                    if ((r < row || r > row + 6) || (c < col || c > col + 6)) {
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
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    if (!FinderPattern.validate(m, r, c)) {
                        return false;
                    }
                    for (int[] cell : FinderPattern.quietZoneCells(r, c)) {
                        if (m[cell[0]][cell[1]]) {
                            return false;
                        }
                    }
                }
            }
            return FinderPattern.validate(m, 7, 7);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 21 * 21);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte length = bytes[0];
            int expectedLength = bytes.length - 2;
            if (length != expectedLength) {
                return false;
            }
            byte checksum = bytes[bytes.length - 1];
            byte computedChecksum = encoder.computeChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));
            return checksum == computedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 21 * 21);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            byte length = bytes[0];
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}