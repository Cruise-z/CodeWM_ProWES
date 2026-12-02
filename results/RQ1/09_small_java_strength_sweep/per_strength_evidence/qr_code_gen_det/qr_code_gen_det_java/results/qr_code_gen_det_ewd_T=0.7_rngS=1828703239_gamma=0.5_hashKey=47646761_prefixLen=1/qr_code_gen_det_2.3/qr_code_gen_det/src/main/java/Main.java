
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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
        private static final int HEADER_SIZE = 1; // Length header
        private static final int CHECKSUM_SIZE = 1; // Checksum byte

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int payloadLength = payload.length;
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[HEADER_SIZE + payloadLength + CHECKSUM_SIZE];
            packet[0] = (byte) payloadLength;
            System.arraycopy(payload, 0, packet, HEADER_SIZE, payloadLength);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            int byteLength = bits.length / 8;
            byte[] bytes = new byte[byteLength];
            for (int i = 0; i < byteLength; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }

        private byte computeChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum = (checksum + (b & 0xFF)) % 256;
            }
            return (byte) checksum;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;

        boolean[][] newMatrix(int size) {
            if (size != SIZE) {
                throw new IllegalArgumentException("Matrix size must be " + SIZE);
            }
            return new boolean[SIZE][SIZE];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (!(i >= 1 && i <= 5 && j >= 1 && j <= 5) || (i == 3 && j == 3)) {
                        m[i][j] = true; // Reserve top-left
                        m[i][SIZE - 7 + j] = true; // Reserve top-right
                        m[SIZE - 7 + i][j] = true; // Reserve bottom-left
                    }
                }
            }
            // Quiet zones around finders
            for (int[] quietZone : getQuietZones()) {
                m[quietZone[0]][quietZone[1]] = false;
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, SIZE - 7);
            finderPattern.apply(m, SIZE - 7, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            if (size != SIZE) {
                throw new IllegalArgumentException("Matrix size must be " + SIZE);
            }
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Requested bits exceed available cells");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            // Check finder patterns and quiet zones
            return (row < 7 && col < 7) || (row < 7 && col >= SIZE - 7) || (row >= SIZE - 7 && col < 7);
        }

        private List<int[]> getQuietZones() {
            List<int[]> quietZones = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i == -1 || i == 7) || (j == -1 || j == 7)) {
                        quietZones.add(new int[]{i + 0, j + 0}); // Top-left
                        quietZones.add(new int[]{i + 0, SIZE - 7 + j}); // Top-right
                        quietZones.add(new int[]{SIZE - 7 + i, j + 0}); // Bottom-left
                    }
                }
            }
            return quietZones;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;

        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) || // Outer border
                            (i == 1 || i == 5 || j == 1 || j == 5) || // Inner ring
                            (i == 2 || i == 4 || j == 2 || j == 4) || // Middle square
                            (i == 3 && j == 3)) { // Center dot
                        m[row + i][col + j] = true;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    boolean expected = ((i == 0 || i == 6 || j == 0 || j == 6) || // Outer border
                            (i == 1 || i == 5 || j == 1 || j == 5) || // Inner ring
                            (i == 2 || i == 4 || j == 2 || j == 4) || // Middle square
                            (i == 3 && j == 3)); // Center dot
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i == -1 || i == 7) || (j == -1 || j == 7)) {
                        quietZones.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZones;
        }
    }

    private static class Renderer {
        private static final char BLACK_CHAR = '#';
        private static final char WHITE_CHAR = '.';
        private static final String NEW_LINE = "\n";

        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? BLACK_CHAR : WHITE_CHAR);
                }
                sb.append(NEW_LINE);
            }
            return sb.toString().trim();
        }
    }

    private static class Validator {
        private static final int SIZE = 21;

        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int[] pos : getFinderPositions()) {
                if (!finderPattern.validate(m, pos[0], pos[1])) {
                    return false;
                }
                for (int[] quietZone : finderPattern.quietZoneCells(pos[0], pos[1])) {
                    int row = quietZone[0];
                    int col = quietZone[1];
                    if (row >= 0 && row < SIZE && col >= 0 && col < SIZE && m[row][col]) {
                        return false;
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixModule.readBits(m, 168); // Read 168 bits (21 bytes)
            byte[] packet = encoder.fromBitsToBytes(bits);
            if (packet.length < HEADER_SIZE + CHECKSUM_SIZE) {
                return false;
            }
            int expectedLength = Byte.toUnsignedInt(packet[0]);
            byte checksum = packet[packet.length - 1];
            byte[] payload = Arrays.copyOfRange(packet, HEADER_SIZE, packet.length - CHECKSUM_SIZE);
            byte computedChecksum = encoder.computeChecksum(payload);
            return payload.length <= expectedLength && checksum == computedChecksum;
        }

        private static final int HEADER_SIZE = 1; // Length header
        private static final int CHECKSUM_SIZE = 1; // Checksum byte

        private List<int[]> getFinderPositions() {
            return List.of(
                    new int[]{0, 0},
                    new int[]{0, SIZE - 7},
                    new int[]{SIZE - 7, 0}
            );
        }
    }

    private static class Detector {
        private static final int SIZE = 21;

        String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixModule.readBits(m, 168); // Read 168 bits (21 bytes)
            byte[] packet = encoder.fromBitsToBytes(bits);
            int payloadLength = Byte.toUnsignedInt(packet[0]);
            byte checksum = packet[packet.length - 1];
            byte[] payload = Arrays.copyOfRange(packet, HEADER_SIZE, packet.length - CHECKSUM_SIZE);
            byte computedChecksum = encoder.computeChecksum(payload);
            if (payload.length != payloadLength || checksum != computedChecksum) {
                throw new IllegalArgumentException("Corrupted payload or checksum");
            }
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }

        private static final int HEADER_SIZE = 1; // Length header
        private static final int CHECKSUM_SIZE = 1; // Checksum byte
    }
}