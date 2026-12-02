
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

        // No IO or external effects, just ensuring all operations pass
        assert ascii != null && valid && detectedPayload.equals(payload);
    }

    public static boolean[][] encodeToMatrix(String payload) {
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
            return s.getBytes(StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte[] header = new byte[]{(byte) length};
            int checksum = Arrays.stream(payload).sum() & 0xFF;
            byte[] checksumByte = new byte[]{(byte) checksum};

            byte[] packet = new byte[length + 2];
            System.arraycopy(header, 0, packet, 0, 1);
            System.arraycopy(payload, 0, packet, 1, length);
            System.arraycopy(checksumByte, 0, packet, length + 1, 1);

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
                    bytes[i / 8] |= 1 << (7 - (i % 8));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static final int MATRIX_SIZE = 21;
        public static final int FINDER_SIZE = 7;
        public static final int QUIET_ZONE_SIZE = 1;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] matrix) {
            for (int x : new int[]{0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE}) {
                for (int y : new int[]{0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE}) {
                    FinderPattern.apply(matrix, x, y);
                }
            }
            FinderPattern.apply(matrix, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
        }

        public void placeFinderPatterns(boolean[][] matrix) {
            for (int x : new int[]{0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE}) {
                for (int y : new int[]{0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE}) {
                    FinderPattern.apply(matrix, x, y);
                }
            }
            FinderPattern.apply(matrix, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(x, y)) {
                        order.add(new int[]{x, y});
                    }
                }
            }
            return order;
        }

        private boolean isReserved(int x, int y) {
            for (int fx : new int[]{0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE}) {
                for (int fy : new int[]{0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE}) {
                    if (isInReservedArea(x, y, fx, fy)) {
                        return true;
                    }
                }
            }
            return isInReservedArea(x, y, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
        }

        private boolean isInReservedArea(int x, int y, int fx, int fy) {
            return Math.abs(x - fx) <= QUIET_ZONE_SIZE + FINDER_SIZE - 1 &&
                   Math.abs(y - fy) <= QUIET_ZONE_SIZE + FINDER_SIZE - 1;
        }

        public void writeBits(boolean[][] matrix, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                matrix[cell[1]][cell[0]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] matrix, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = matrix[cell[1]][cell[0]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] matrix, int row, int col) {
            for (int dy = 0; dy < 7; dy++) {
                for (int dx = 0; dx < 7; dx++) {
                    int x = dx + col;
                    int y = dy + row;
                    boolean isBlack =
                        (dx >= 0 && dx < 7 && dy >= 0 && dy < 7) &&
                        (
                            (dx >= 0 && dx < 7 && dy == 0 || dy == 6) ||
                            (dy >= 0 && dy < 7 && dx == 0 || dx == 6) ||
                            (dx >= 2 && dx < 5 && dy >= 2 && dy < 5)
                        );
                    matrix[y][x] = isBlack;
                }
            }
        }

        public static boolean validate(boolean[][] matrix, int row, int col) {
            for (int dy = 0; dy < 7; dy++) {
                for (int dx = 0; dx < 7; dx++) {
                    int x = dx + col;
                    int y = dy + row;
                    boolean isBlack =
                        (dx >= 0 && dx < 7 && dy >= 0 && dy < 7) &&
                        (
                            (dx >= 0 && dx < 7 && dy == 0 || dy == 6) ||
                            (dy >= 0 && dy < 7 && dx == 0 || dx == 6) ||
                            (dx >= 2 && dx < 5 && dy >= 2 && dy < 5)
                        );
                    if (matrix[y][x] != isBlack) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int dy = -1; dy <= 7; dy++) {
                for (int dx = -1; dx <= 7; dx++) {
                    int x = dx + col;
                    int y = dy + row;
                    if ((Math.abs(dx) == 7 || Math.abs(dy) == 7) || (Math.abs(dx) == 1 && dy == 1)) {
                        cells.add(new int[]{x, y});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] matrix) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : matrix) {
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString().stripTrailing();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] matrix) {
            return checkDimensions(matrix) &&
                   checkFindersAndQuietZones(matrix) &&
                   checkHeaderAndChecksum(matrix);
        }

        public boolean checkDimensions(boolean[][] matrix) {
            return matrix.length == ModuleMatrix.MATRIX_SIZE &&
                   Arrays.stream(matrix).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] matrix) {
            for (int fx : new int[]{0, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE_SIZE}) {
                for (int fy : new int[]{0, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE_SIZE}) {
                    if (!FinderPattern.validate(matrix, fx, fy)) {
                        return false;
                    }
                }
            }
            return FinderPattern.validate(matrix, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE_SIZE, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] matrix) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();

            List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            boolean[] bits = moduleMatrix.readBits(matrix, order.size());

            byte[] headerAndPayloadWithChecksum = bitEncoder.fromBitsToBytes(bits);
            int header = Byte.toUnsignedInt(headerAndPayloadWithChecksum[0]);
            int actualChecksum = Byte.toUnsignedInt(headerAndPayloadWithChecksum[header + 1]);
            int expectedChecksum = 0;
            for (int i = 1; i <= header; i++) {
                expectedChecksum += headerAndPayloadWithChecksum[i];
            }
            expectedChecksum &= 0xFF;

            return header < headerAndPayloadWithChecksum.length - 1 && actualChecksum == expectedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] matrix) {
            Validator validator = new Validator();
            if (!validator.isValid(matrix)) {
                throw new IllegalArgumentException("Invalid QR code matrix");
            }

            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();

            List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            boolean[] bits = moduleMatrix.readBits(matrix, order.size());

            byte[] headerAndPayloadWithChecksum = bitEncoder.fromBitsToBytes(bits);
            int header = Byte.toUnsignedInt(headerAndPayloadWithChecksum[0]);
            byte[] payloadBytes = new byte[header];
            System.arraycopy(headerAndPayloadWithChecksum, 1, payloadBytes, 0, header);

            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}