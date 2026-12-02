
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

        // Encode payload
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place bits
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
        byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte[] header = new byte[]{(byte) length};
            int checksum = computeChecksum(payload);
            byte[] packet = new byte[length + 2];
            System.arraycopy(header, 0, packet, 0, 1);
            System.arraycopy(payload, 0, packet, 1, length);
            packet[packet.length - 1] = (byte) checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length / 8; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }

        private int computeChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            return checksum % 256;
        }
    }

    private static class ModuleMatrix {
        static final int SIZE = 21;
        static final int FINDER_SIZE = 7;
        static final int QUIET_ZONE = 1;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] matrix) {
            for (int posX : new int[]{0, SIZE - FINDER_SIZE - QUIET_ZONE, SIZE - FINDER_SIZE - QUIET_ZONE}) {
                for (int posy : new int[]{0, SIZE - FINDER_SIZE - QUIET_ZONE, SIZE - FINDER_SIZE - QUIET_ZONE}) {
                    reserveZone(matrix, posX, posy);
                }
            }
        }

        void placeFinderPatterns(boolean[][] matrix) {
            for (int posx : new int[]{0, SIZE - FINDER_SIZE - QUIET_ZONE, SIZE - FINDER_SIZE - QUIET_ZONE}) {
                for (int posy : new int[]{0, SIZE - FINDER_SIZE - QUIET_ZONE, SIZE - FINDER_SIZE - QUIET_ZONE}) {
                    FinderPattern fp = new FinderPattern();
                    fp.apply(matrix, posx, posy);
                }
            }
        }

        void writeBits(boolean[][] matrix, boolean[] bits) {
            List<int[]> dataCells = dataCellsOrder(SIZE);
            for (int i = 0; i < bits.length; i++) {
                int x = dataCells.get(i)[0];
                int y = dataCells.get(i)[1];
                matrix[x][y] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] matrix, int bitCount) {
            List<int[]> dataCells = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int x = dataCells.get(i)[0];
                int y = dataCells.get(i)[1];
                bits[i] = matrix[x][y];
            }
            return bits;
        }

        private void reserveZone(boolean[][] matrix, int x, int y) {
            for (int dx = -QUIET_ZONE; dx <= FINDER_SIZE + QUIET_ZONE - 1; dx++) {
                for (int dy = -QUIET_ZONE; dy <= FINDER_SIZE + QUIET_ZONE - 1; dy++) {
                    if (x + dx >= 0 && x + dx < SIZE && y + dy >= 0 && y + dy < SIZE) {
                        matrix[x + dx][y + dy] = true; // Reserve cells, assuming white (false) by default
                    }
                }
            }
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    // Avoid finder pattern and quiet zones
                    if (!isInReservedArea(x, y)) {
                        cells.add(new int[]{x, y});
                    }
                }
            }
            return cells;
        }

        private boolean isInReservedArea(int x, int y) {
            for (int posx : new int[]{0, SIZE - FINDER_SIZE - QUIET_ZONE, SIZE - FINDER_SIZE - QUIET_ZONE}) {
                for (int posy : new int[]{0, SIZE - FINDER_SIZE - QUIET_ZONE, SIZE - FINDER_SIZE - QUIET_ZONE}) {
                    if (Math.abs(x - posx) < FINDER_SIZE + QUIET_ZONE && Math.abs(y - posy) < FINDER_SIZE + QUIET_ZONE) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        static final int FINDER_SIZE = 7;
        static final int CORE_SIZE = 3;
        static final int CORE_POS = (FINDER_SIZE - CORE_SIZE) / 2;

        void apply(boolean[][] matrix, int x, int y) {
            for (int dx = 0; dx < FINDER_SIZE; dx++) {
                for (int dy = 0; dy < FINDER_SIZE; dy++) {
                    // Outer black border: true, Inner white: false, Inner black: true, Center white: false
                    matrix[x + dx][y + dy] = (dx == 0 || dx == FINDER_SIZE - 1 || dy == 0 || dy == FINDER_SIZE - 1 ||
                            (dx >= CORE_POS && dx < CORE_POS + CORE_SIZE && dy >= CORE_POS && dy < CORE_POS + CORE_SIZE &&
                                    !(dx == CORE_POS + CORE_SIZE / 2 && dy == CORE_POS + CORE_SIZE / 2))) &&
                            !((dx >= CORE_POS && dx < CORE_POS + CORE_SIZE) && (dy >= CORE_POS && dy < CORE_POS + CORE_SIZE)
                                    && dx == CORE_POS + CORE_SIZE / 2 && dy == CORE_POS + CORE_SIZE / 2);
                }
            }
        }

        boolean validate(boolean[][] matrix, int x, int y) {
            for (int dx = 0; dx < FINDER_SIZE; dx++) {
                for (int dy = 0; dy < FINDER_SIZE; dy++) {
                    boolean expected = (dx == 0 || dx == FINDER_SIZE - 1 || dy == 0 || dy == FINDER_SIZE - 1 ||
                            (dx >= CORE_POS && dx < CORE_POS + CORE_SIZE && dy >= CORE_POS && dy < CORE_POS + CORE_SIZE &&
                                    !(dx == CORE_POS + CORE_SIZE / 2 && dy == CORE_POS + CORE_SIZE / 2))) &&
                            !((dx >= CORE_POS && dx < CORE_POS + CORE_SIZE) && (dy >= CORE_POS && dy < CORE_POS + CORE_SIZE)
                                    && dx == CORE_POS + CORE_SIZE / 2 && dy == CORE_POS + CORE_SIZE / 2);
                    if (matrix[x + dx][y + dy] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int x, int y) {
            List<int[]> cells = new ArrayList<>();
            for (int dx = -1; dx <= FINDER_SIZE; dx++) {
                for (int dy = -1; dy <= FINDER_SIZE; dy++) {
                    if ((dx < 0 || dx > FINDER_SIZE - 1 || dy < 0 || dy > FINDER_SIZE - 1)) {
                        cells.add(new int[]{x + dx, y + dy});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] matrix) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : matrix) {
                for (boolean pixel : row) {
                    sb.append(pixel ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        boolean isValid(boolean[][] matrix) {
            return checkDimensions(matrix) && checkFindersAndQuietZones(matrix) && checkHeaderAndChecksum(matrix);
        }

        boolean checkDimensions(boolean[][] matrix) {
            return matrix.length == ModuleMatrix.SIZE && Arrays.stream(matrix).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] matrix) {
            for (int posx : new int[]{0, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE}) {
                for (int posy : new int[]{0, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE}) {
                    FinderPattern fp = new FinderPattern();
                    if (!fp.validate(matrix, posx, posy)) {
                        return false;
                    }
                    for (int[] cell : fp.quietZoneCells(posx, posy)) {
                        if (cell[0] >= 0 && cell[0] < ModuleMatrix.SIZE && cell[1] >= 0 && cell[1] < ModuleMatrix.SIZE && matrix[cell[0]][cell[1]]) {
                            return false; // Quiet Zone cells must be white
                        }
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] matrix) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(matrix, (ModuleMatrix.SIZE * ModuleMatrix.SIZE) -
                    reservedCellsCount(Matrix.SIZE));
            byte[] packet = bitEncoder.fromBitsToBytes(bits);
            if (packet.length < 2) {
                return false; // Not enough data for header and checksum
            }
            int headerLength = (packet[0] & 0xFF);
            int actualChecksum = (packet[packet.length - 1] & 0xFF);
            int computedChecksum = bitEncoder.computeChecksum(Arrays.copyOfRange(packet, 1, packet.length - 1));
            return headerLength == packet.length - 2 && actualChecksum == computedChecksum;
        }

        private int reservedCellsCount(int size) {
            int cornerOverlaps = (FINDER_SIZE + ModuleMatrix.QUIET_ZONE - 1) * (FINDER_SIZE + ModuleMatrix.QUIET_ZONE - 1);
            return cornerOverlaps + cornerOverlaps + cornerOverlaps - ModuleMatrix.QUIET_ZONE - ModuleMatrix.QUIET_ZONE - ModuleMatrix.QUIET_ZONE;
        }
    }

    private static class Detector {
        String decode(boolean[][] matrix) {
            Validator validator = new Validator();
            if (!validator.isValid(matrix)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(matrix, (ModuleMatrix.SIZE * ModuleMatrix.SIZE) -
                    reservedCellsCount(Matrix.SIZE));
            byte[] packet = bitEncoder.fromBitsToBytes(bits);
            byte[] payloadBytes = Arrays.copyOfRange(packet, 1, packet.length - 1); // Ignore header and checksum
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }

        private int reservedCellsCount(int size) {
            int cornerOverlaps = (FINDER_SIZE + ModuleMatrix.QUIET_ZONE - 1) * (FINDER_SIZE + ModuleMatrix.QUIET_ZONE - 1);
            return cornerOverlaps + cornerOverlaps + cornerOverlaps - ModuleMatrix.QUIET_ZONE - ModuleMatrix.QUIET_ZONE - ModuleMatrix.QUIET_ZONE;
        }
    }
}