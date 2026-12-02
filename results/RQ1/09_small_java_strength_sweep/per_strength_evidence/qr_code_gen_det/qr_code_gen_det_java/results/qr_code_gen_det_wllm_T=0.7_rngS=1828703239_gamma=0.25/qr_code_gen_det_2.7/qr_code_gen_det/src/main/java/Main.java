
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
                m[order.get(i)[1]][order.get(i)[0]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[order.get(i)[1]][order.get(i)[0]];
            }
            return bits;
        }

        private boolean isInFinderZone(int x, int y) {
            int topLeft = Math.max(x - QUIET_ZONE_SIZE - FINDER_SIZE + 1, 0);
            int bottomRight = Math.min(topLeft + FINDER_SIZE + QUIET_ZONE_SIZE - 1, MATRIX_SIZE - 1);

            return (topLeft <= x && x <= bottomRight && topLeft <= y && y <= bottomRight) ||
                   (topLeft + FINDER_SIZE <= x && x <= bottomRight - FINDER_SIZE && topLeft + FINDER_SIZE <= y && y <= bottomRight - FINDER_SIZE) ||
                   (topLeft + FINDER_SIZE <= x && x <= bottomRight - FINDER_SIZE && topLeft <= y && y <= bottomRight);
        }

        private boolean isInReservedZone(int x, int y) {
            int topLeft = Math.max(x - QUIET_ZONE_SIZE - FINDER_SIZE + 1, 0);
            int bottomRight = Math.min(topLeft + FINDER_SIZE + QUIET_ZONE_SIZE - 1, MATRIX_SIZE - 1);

            return (topLeft <= x && x <= bottomRight && topLeft <= y && y <= bottomRight);
        }
    }

    private static class FinderPattern {
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;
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
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    m[row + y][col + x] = TEMPLATE[y][x] == 1;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    if (m[row + y][col + x] != (TEMPLATE[y][x] == 1)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int y = -QUIET_ZONE_SIZE; y < FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                for (int x = -QUIET_ZONE_SIZE; x < FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                    if (y < 0 || y >= FINDER_SIZE || x < 0 || x >= FINDER_SIZE) {
                        cells.add(new int[]{row + y, col + x});
                    }
                }
            }
            return cells;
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE) &&
                   fp.validate(m, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] headerAndChecksumBits = moduleMatrix.readBits(m, FINDER_SIZE - 4 + 1); // Length + checksum bits
            byte[] headerAndChecksumBytes = encoder.fromBitsToBytes(headerAndChecksumBits);
            int payloadLength = Byte.toUnsignedInt(headerAndChecksumBytes[0]);
            boolean[] payloadBits = moduleMatrix.readBits(m, (FINDER_SIZE - 4 + 1) + payloadLength * 8); // Length + payload bits
            byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
            byte[] expectedPacket = new byte[payloadLength + 2];
            System.arraycopy(payloadBytes, 0, expectedPacket, 1, payloadLength);
            expectedPacket[0] = (byte) payloadLength;
            expectedPacket[expectedPacket.length - 1] = encoder.computeChecksum(Arrays.copyOfRange(payloadBytes, 0, payloadLength));

            boolean[] expectedPacketBits = encoder.toBitsMSB(expectedPacket);
            return Arrays.equals(headerAndChecksumBits, Arrays.copyOf(expectedPacketBits, headerAndChecksumBits.length));
        }
    }

    private static class Detector {
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] headerAndChecksumBits = moduleMatrix.readBits(m, FINDER_SIZE - 4 + 1); // Length + checksum bits
            byte[] headerAndChecksumBytes = encoder.fromBitsToBytes(headerAndChecksumBits);
            int payloadLength = Byte.toUnsignedInt(headerAndChecksumBytes[0]);
            boolean[] payloadBits = moduleMatrix.readBits(m, (FINDER_SIZE - 4 + 1) + payloadLength * 8); // Length + payload bits
            byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}