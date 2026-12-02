
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No assertions or prints here, just to ensure everything runs without exceptions
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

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

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte[] header = new byte[]{(byte) payload.length};
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[header.length + payload.length + 1];
            System.arraycopy(header, 0, packet, 0, header.length);
            System.arraycopy(payload, 0, packet, header.length, payload.length);
            packet[packet.length - 1] = checksum;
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
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 1 << (7 - i % 8);
                }
            }
            return bytes;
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
        private static final int MATRIX_SIZE = 21;
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int y = 0; y < MATRIX_SIZE; y++) {
                for (int x = 0; x < MATRIX_SIZE; x++) {
                    if (isInFinderZone(x, y)) {
                        m[y][x] = true;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE);
            fp.apply(m, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isInReservedZone(x, y)) {
                        order.add(new int[]{x, y});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[1]][cell[0]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[1]][cell[0]];
            }
            return bits;
        }

        private boolean isInFinderZone(int x, int y) {
            return isInZone(x, y, 0, 0) || isInZone(x, y, 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)
                    || isInZone(x, y, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
        }

        private boolean isInZone(int x, int y, int topLeftX, int topLeftY) {
            for (int dy = 0; dy < FINDER_SIZE + QUIET_ZONE_SIZE; dy++) {
                for (int dx = 0; dx < FINDER_SIZE + QUIET_ZONE_SIZE; dx++) {
                    if (topLeftX + dx == x && topLeftY + dy == y) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean isInReservedZone(int x, int y) {
            return isInFinderZone(x, y);
        }
    }

    private static class FinderPattern {
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int y = row; y < row + FINDER_SIZE; y++) {
                for (int x = col; x < col + FINDER_SIZE; x++) {
                    int distanceFromCenter = Math.max(Math.abs(y - (row + 3)), Math.abs(x - (col + 3)));
                    m[y][x] = (distanceFromCenter == 3 || distanceFromCenter == 0) || (distanceFromCenter < 3 && distanceFromCenter % 2 == 0);
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = row; y < row + FINDER_SIZE; y++) {
                for (int x = col; x < col + FINDER_SIZE; x++) {
                    int distanceFromCenter = Math.max(Math.abs(y - (row + 3)), Math.abs(x - (col + 3)));
                    boolean expected = (distanceFromCenter == 3 || distanceFromCenter == 0) || (distanceFromCenter < 3 && distanceFromCenter % 2 == 0);
                    if (m[y][x] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int y = row - QUIET_ZONE_SIZE; y < row + FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                for (int x = col - QUIET_ZONE_SIZE; x < col + FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                    if (y < row || y >= row + FINDER_SIZE || x < col || x >= col + FINDER_SIZE) {
                        quietZone.add(new int[]{x, y});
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
        private static final int MATRIX_SIZE = 21;
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)
                    && fp.validate(m, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0)
                    && checkQuietZone(m, 0, 0)
                    && checkQuietZone(m, 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)
                    && checkQuietZone(m, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int headerLength = bytes[0] & 0xFF;
            int actualPayloadLength = bytes.length - 2; // subtract header and checksum
            if (headerLength != actualPayloadLength) {
                return false;
            }
            byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            byte expectedChecksum = bytes[bytes.length - 1];
            byte computedChecksum = encoder.computeChecksum(payload);
            return expectedChecksum == computedChecksum;
        }

        private boolean checkQuietZone(boolean[][] m, int topLeftX, int topLeftY) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(topLeftX, topLeftY)) {
                if (cell[0] >= 0 && cell[0] < MATRIX_SIZE && cell[1] >= 0 && cell[1] < MATRIX_SIZE) {
                    if (m[cell[1]][cell[0]]) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            BitEncoder encoder = new BitEncoder();
            ModuleMatrix moduleMatrix = new ModuleMatrix();

            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[] bits = moduleMatrix.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid payload");
            }
            int headerLength = bytes[0] & 0xFF;
            byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1); // subtract header and checksum
            return new String(payload, StandardCharsets.UTF_8);
        }
    }
}