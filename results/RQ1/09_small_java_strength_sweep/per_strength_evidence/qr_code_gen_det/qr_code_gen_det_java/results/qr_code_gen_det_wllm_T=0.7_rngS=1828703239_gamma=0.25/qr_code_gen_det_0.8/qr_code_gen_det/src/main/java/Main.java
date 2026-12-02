import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes.");
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = calculateChecksum(payload);
            return packet;
        }

        private byte calculateChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            return (byte) (checksum % 256);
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
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] = (byte) ((bytes[i / 8] << 1) | (bits[i] ? 1 : 0));
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                Arrays.fill(row, false);
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;
                    m[i][SIZE - 7 + j] = true;
                    m[SIZE - 7 + i][j] = true;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, SIZE - 7);
            fp.apply(m, SIZE - 7, 0);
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
            return (row < 8 && col < 8) || (row < 8 && col >= SIZE - 8) || (row >= SIZE - 8 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity.");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if ((r - row) % 2 == 0 && (c - col) % 2 == 0) {
                        m[r][c] = true;
                    } else if (((r - row) == 1 || (r - row) == 5) && ((c - col) == 1 || (c - col) == 5)) {
                        m[r][c] = true;
                    } else if ((r - row) == 3 && (c - col) == 3) {
                        m[r][c] = true;
                    } else {
                        m[r][c] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    boolean expected = ((r - row) % 2 == 0 && (c - col) % 2 == 0) ||
                                      (((r - row) == 1 || (r - row) == 5) && ((c - col) == 1 || (c - col) == 5)) ||
                                      ((r - row) == 3 && (c - col) == 3);
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < 0 || c < 0 || r >= ModuleMatrix.SIZE || c >= ModuleMatrix.SIZE) {
                        continue;
                    }
                    if (!((r >= row && r < row + 7) && (c >= col && c < col + 7))) {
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
            return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(m, 0, 0) || !fp.validate(m, 0, ModuleMatrix.SIZE - 7) || !fp.validate(m, ModuleMatrix.SIZE - 7, 0)) {
                return false;
            }
            for (int[] pos : fp.quietZoneCells(0, 0)) {
                if (m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            for (int[] pos : fp.quietZoneCells(0, ModuleMatrix.SIZE - 7)) {
                if (m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            for (int[] pos : fp.quietZoneCells(ModuleMatrix.SIZE - 7, 0)) {
                if (m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int expectedLength = bytes[0] & 0xFF;
            int actualLength = bytes.length - 2;
            if (expectedLength != actualLength) {
                return false;
            }
            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + expectedLength);
            byte expectedChecksum = bytes[1 + expectedLength];
            byte actualChecksum = encoder.calculateChecksum(payload);
            return expectedChecksum == actualChecksum;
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
            boolean[] bits = matrixHelper.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}