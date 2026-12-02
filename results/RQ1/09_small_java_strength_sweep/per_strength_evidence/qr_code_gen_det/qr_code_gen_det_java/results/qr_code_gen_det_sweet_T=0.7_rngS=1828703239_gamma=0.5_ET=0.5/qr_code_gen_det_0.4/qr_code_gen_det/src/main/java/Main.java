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
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 253) {
                throw new IllegalArgumentException("Payload overflow");
            }
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = checksum;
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

        public byte[] fromBitsToBytes(boolean[] bits) {
            int byteLength = (bits.length + 7) / 8;
            byte[] bytes = new byte[byteLength];
            for (int i = 0; i < byteLength; i++) {
                for (int j = 0; j < 8 && (i * 8 + j) < bits.length; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (1 << (7 - j));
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
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true; // Top-left finder
                    m[i][SIZE - 7 + j] = true; // Top-right finder
                    m[SIZE - 7 + i][j] = true; // Bottom-left finder
                }
            }
            // Clear quiet zones
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if ((i >= 0 && i < 7 && j >= 0 && j < 7) || // Top-left
                        (i >= 0 && i < 7 && j >= SIZE - 8 && j < SIZE - 1) || // Top-right
                        (i >= SIZE - 8 && i < SIZE - 1 && j >= 0 && j < 7)) { // Bottom-left
                        continue;
                    }
                    if (i >= -1 && i <= 7 && j >= -1 && j <= 7 ||
                        i >= -1 && i <= 7 && j >= SIZE - 8 && j <= SIZE + 1 ||
                        i >= SIZE - 8 && i <= SIZE + 1 && j >= -1 && j <= 7) {
                        m[i + 1][j + 1] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0); // Top-left
            fp.apply(m, 0, SIZE - 7); // Top-right
            fp.apply(m, SIZE - 7, 0); // Bottom-left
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
            // Check for finder patterns and quiet zones
            return (row < 7 && col < 7) ||
                   (row < 7 && col >= SIZE - 7) ||
                   (row >= SIZE - 7 && col < 7);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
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
        private static final int[][] TEMPLATE = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE.length; i++) {
                for (int j = 0; j < TEMPLATE[i].length; j++) {
                    m[row + i][col + j] = TEMPLATE[i][j] == 1;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE.length; i++) {
                for (int j = 0; j < TEMPLATE[i].length; j++) {
                    if (m[row + i][col + j] != (TEMPLATE[i][j] == 1)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (!((i >= 0 && i < 7 && j >= 0 && j < 7) || // Finder pattern area
                          (i >= 0 && i < 7 && j >= 21 - 8 && j < 21 - 1) || // Finder pattern area
                          (i >= 21 - 8 && i < 21 - 1 && j >= 0 && j < 7))) { // Finder pattern area
                        quietZones.add(new int[]{row + i, col + j});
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
        private static final int SIZE = 21;

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, SIZE - 7) &&
                   fp.validate(m, SIZE - 7, 0) &&
                   checkQuietZones(m, fp.quietZoneCells(0, 0)) &&
                   checkQuietZones(m, fp.quietZoneCells(0, SIZE - 7)) &&
                   checkQuietZones(m, fp.quietZoneCells(SIZE - 7, 0));
        }

        private boolean checkQuietZones(boolean[][] m, List<int[]> quietZones) {
            for (int[] pos : quietZones) {
                if (pos[0] >= 0 && pos[0] < SIZE && pos[1] >= 0 && pos[1] < SIZE && m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 255 * 8); // Read maximum possible bits
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int length = bytes[0] & 0xFF;
            if (length + 2 > bytes.length) {
                return false;
            }
            byte checksum = 0;
            for (int i = 1; i < length + 1; i++) {
                checksum += bytes[i];
            }
            checksum %= 256;
            return checksum == (bytes[length + 1] & 0xFF);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 255 * 8); // Read maximum possible bits
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, length + 1);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}