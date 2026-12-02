import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure all operations are deterministic and side-effect-free
        if (!isValid || !fixture.equals(detectedPayload)) {
            throw new IllegalStateException("QR Code operations failed validation or detection.");
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload == null || payload.length() > 255) {
            throw new IllegalArgumentException("Payload must be non-null and no longer than 255 characters.");
        }

        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixHelper = new ModuleMatrix();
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

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload too long.");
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
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length must be multiple of 8.");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int[][] FINDER_PATTERN_POSITIONS = {{0, 0}, {0, 14}, {14, 0}};
        private static final boolean[][] FINDER_PATTERN_TEMPLATE = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int[] pos : FINDER_PATTERN_POSITIONS) {
                for (int i = -1; i <= 7; i++) {
                    for (int j = -1; j <= 7; j++) {
                        if (pos[0] + i >= 0 && pos[0] + i < SIZE && pos[1] + j >= 0 && pos[1] + j < SIZE) {
                            m[pos[0] + i][pos[1] + j] = false;
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] pos : FINDER_PATTERN_POSITIONS) {
                fp.apply(m, pos[0], pos[1]);
            }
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
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Requested bits exceed matrix capacity.");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            for (int[] pos : FINDER_PATTERN_POSITIONS) {
                if (Math.abs(pos[0] - row) <= 7 && Math.abs(pos[1] - col) <= 7) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < FINDER_PATTERN_TEMPLATE.length; i++) {
                for (int j = 0; j < FINDER_PATTERN_TEMPLATE[i].length; j++) {
                    m[row + i][col + j] = FINDER_PATTERN_TEMPLATE[i][j];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < FINDER_PATTERN_TEMPLATE.length; i++) {
                for (int j = 0; j < FINDER_PATTERN_TEMPLATE[i].length; j++) {
                    if (m[row + i][col + j] != FINDER_PATTERN_TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i < 0 || i > 6 || j < 0 || j > 6) {
                        quietZone.add(new int[]{row + i, col + j});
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] pos : ModuleMatrix.FINDER_PATTERN_POSITIONS) {
                if (!fp.validate(m, pos[0], pos[1])) {
                    return false;
                }
                for (int[] quietPos : fp.quietZoneCells(pos[0], pos[1])) {
                    if (quietPos[0] >= 0 && quietPos[0] < 21 && quietPos[1] >= 0 && quietPos[1] < 21) {
                        if (m[quietPos[0]][quietPos[1]]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            List<int[]> order = matrixHelper.dataCellsOrder(21);
            boolean[] bits = matrixHelper.readBits(m, order.size());

            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }
            byte length = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i];
            }
            calculatedChecksum %= 256;

            return length == bytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid QR Code matrix.");
            }

            ModuleMatrix matrixHelper = new ModuleMatrix();
            List<int[]> order = matrixHelper.dataCellsOrder(21);
            boolean[] bits = matrixHelper.readBits(m, order.size());

            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                throw new IllegalArgumentException("Payload too short.");
            }
            byte length = bytes[0];

            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}