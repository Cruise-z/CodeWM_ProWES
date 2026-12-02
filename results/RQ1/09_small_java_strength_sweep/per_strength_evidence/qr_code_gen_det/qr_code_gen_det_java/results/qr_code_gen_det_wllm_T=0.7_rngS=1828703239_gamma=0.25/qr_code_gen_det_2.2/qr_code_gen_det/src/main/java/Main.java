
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
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 0x80 >> (i % 8);
                }
            }
            return bytes;
        }

        private byte computeChecksum(byte[] payload) {
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            return checksum;
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;
                    m[i][MATRIX_SIZE - 7 + j] = true;
                    m[MATRIX_SIZE - 7 + i][j] = true;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, MATRIX_SIZE - 7);
            fp.apply(m, MATRIX_SIZE - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReservedCell(x, y)) {
                        order.add(new int[]{x, y});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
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

        private boolean isReservedCell(int x, int y) {
            return isWithinBox(x, y, 0, 0) || isWithinBox(x, y, 0, MATRIX_SIZE - 7) || isWithinBox(x, y, MATRIX_SIZE - 7, 0);
        }

        private boolean isWithinBox(int x, int y, int topLeftX, int topLeftY) {
            return x >= topLeftX && x < topLeftX + 7 && y >= topLeftY && y < topLeftY + 7;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    if (isBorderOrCore(y, x)) {
                        m[row + y][col + x] = true;
                    } else if (isCenter(y, x)) {
                        m[row + y][col + x] = false;
                    }
                }
            }
            for (int[] cell : quietZoneCells(row, col)) {
                m[cell[0]][cell[1]] = false;
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    if (isBorderOrCore(y, x) && !m[row + y][col + x]) {
                        return false;
                    }
                    if (isCenter(y, x) && m[row + y][col + x]) {
                        return false;
                    }
                }
            }
            for (int[] cell : quietZoneCells(row, col)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int y = row - QUIET_ZONE; y < row + SIZE + QUIET_ZONE; y++) {
                for (int x = col - QUIET_ZONE; x < col + SIZE + QUIET_ZONE; x++) {
                    if (y < row || y >= row + SIZE || x < col || x >= col + SIZE) {
                        cells.add(new int[]{y, x});
                    }
                }
            }
            return cells;
        }

        private boolean isBorderOrCore(int y, int x) {
            return y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1 ||
                   (y == 1 && (x == 1 || x == SIZE - 2)) ||
                   (y == SIZE - 2 && (x == 1 || x == SIZE - 2)) ||
                   (x == 1 && (y == 1 || y == SIZE - 2)) ||
                   (x == SIZE - 2 && (y == 1 || y == SIZE - 2));
        }

        private boolean isCenter(int y, int x) {
            return y == SIZE / 2 && x == SIZE / 2;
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
        private static final int HEADER_SIZE = 1;
        private static final int CHECKSUM_SIZE = 1;

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
                   fp.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            int bitCount = order.size() - HEADER_SIZE - CHECKSUM_SIZE;
            boolean[] bits = moduleMatrix.readBits(m, bitCount + HEADER_SIZE + CHECKSUM_SIZE);

            byte[] headerAndPayloadWithChecksum = encoder.fromBitsToBytes(bits);
            byte payloadLength = headerAndPayloadWithChecksum[0];
            byte[] payloadBytes = Arrays.copyOfRange(headerAndPayloadWithChecksum, HEADER_SIZE, HEADER_SIZE + payloadLength);
            byte expectedChecksum = encoder.computeChecksum(payloadBytes);
            byte actualChecksum = headerAndPayloadWithChecksum[HEADER_SIZE + payloadLength];

            return payloadLength == payloadBytes.length && expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            int bitCount = order.size() - Validator.HEADER_SIZE - Validator.CHECKSUM_SIZE;
            boolean[] bits = moduleMatrix.readBits(m, bitCount + Validator.HEADER_SIZE + Validator.CHECKSUM_SIZE);

            byte[] headerAndPayloadWithChecksum = encoder.fromBitsToBytes(bits);
            byte payloadLength = headerAndPayloadWithChecksum[0];
            byte[] payloadBytes = Arrays.copyOfRange(headerAndPayloadWithChecksum, Validator.HEADER_SIZE, Validator.HEADER_SIZE + payloadLength);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}