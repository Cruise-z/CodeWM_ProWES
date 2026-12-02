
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
        // Encode payload
        byte[] payloadBytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(payloadBytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        // Prepare matrix and place finders and payload
        boolean[][] matrix = new ModuleMatrix().newMatrix(21);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);
        new ModuleMatrix().writeBits(matrix, bits);

        return matrix;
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

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 248) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte[] header = new byte[] { (byte) payload.length };
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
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
                    bytes[i / 8] |= 1 << (7 - (i % 8));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] matrix) {
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    for (int dy = -1; dy <= 7; dy++) {
                        for (int dx = -1; dx <= 7; dx++) {
                            if (y + dy >= 0 && y + dy < SIZE &&
                                x + dx >= 0 && x + dx < SIZE) {
                                    matrix[y + dy][x + dx] = true;
                                }
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] matrix) {
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    new FinderPattern().apply(matrix, y, x);
                }
            }
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    if (y == 6 && x == 6) {
                        continue; // White center
                    }
                    boolean bit = (y == 0 || y == 6 || (y == 3 && x > 0 && x < 6)) ^ 
                                 (x == 0 || x == 6 || (x == 3 && y > 0 && y < 6));
                    matrix[y][x] ^= bit;
                    matrix[SIZES - y - 1][SIZES - x - 1] ^= bit;
                }
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    // Skip reserved cells, i.e., reservedFinderZones
                    // This logic can be refined to exclude all finder pattern and quiet zones precisely
                    // but here for simplicity's sake, we skip the outermost layer which includes finder zones
                    // This needs a proper check for excluded coordinates
                    // This simple check excludes only partial cells, full exclusion needs complex handling
                    if (((y < 9 && x < 9) || (y < 9 && x > 11) || (y > 11 && x < 9)) && ((y < 9 && x < 9)
                             || (y < 9 && x > 11) || (y > 11 && x < 9)
                             || (y == 6 && (x < 9 || x > 11)) || (x == 6 && (y < 9 || y > 11)))) {
                        order.add(new int[]{x, y});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] matrix, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload exceeds matrix capacity");
                }
                int x = order.get(i)[0];
                int y = order.get(i)[1];
                matrix[y][x] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] matrix, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> order = dataCellsOrder(SIZE);
            for (int i = 0; i < bitCount; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload exceeds matrix capacity");
                }
                int x = order.get(i)[0];
                int y = order.get(i)[1];
                bits[i] = matrix[y][x];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static final int WIDTH = 7;

        public void apply(boolean[][] matrix, int row, int col) {
            for (int dy = -1; dy <= 7; dy++) {
                for (int dx = -1; dx <= 7; dx++) {
                    if (row + dy >= 0 && row + dy < ModuleMatrix.SIZE &&
                        col + dx >= 0 && col + dx < ModuleMatrix.SIZE) {
                        boolean bit = (Math.abs(dy - 3) < 4 && Math.abs(dx - 3) < 4) ||
                                    (Math.abs(dy - 3) == 4 && Math.abs(dx - 3) < 4) ||
                                    (Math.abs(dy - 3) < 4 && Math.abs(dx - 3) == 4);
                        matrix[row + dy][col + dx] ^= bit;
                    }
                }
            }
        }

        public boolean validate(boolean[][] matrix, int row, int col) {
            for (int dy = -1; dy <= 7; dy++) {
                for (int dx = -1; dx <= 7; dx++) {
                    if (row + dy >= 0 && row + dy < ModuleMatrix.SIZE &&
                        col + dx >= 0 && col + dx < ModuleMatrix.SIZE) {
                        boolean expected = (Math.abs(dy - 3) < 4 && Math.abs(dx - 3) < 4) ||
                                         (Math.abs(dy - 3) == 4 && Math.abs(dx - 3) < 4) ||
                                         (Math.abs(dy - 3) < 4 && Math.abs(dx - 3) == 4);
                        if (matrix[row + dy][col + dx] != expected) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int dy = -1; dy <= 7; dy++) {
                for (int dx = -1; dx <= 7; dx++) {
                    if (Math.abs(dy - 3) > 4 || Math.abs(dx - 3) > 4) {
                        int y = row + dy;
                        int x = col + dx;
                        if (y >= 0 && y < ModuleMatrix.SIZE && x >= 0 && x < ModuleMatrix.SIZE) {
                            quietZones.add(new int[]{x, y});
                        }
                    }
                }
            }
            return quietZones;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] matrix) {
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
        public boolean isValid(boolean[][] matrix) {
            return checkDimensions(matrix) &&
                   checkFindersAndQuietZones(matrix) &&
                   checkHeaderAndChecksum(matrix);
        }

        public boolean checkDimensions(boolean[][] matrix) {
            return matrix.length == ModuleMatrix.SIZE &&
                   Arrays.stream(matrix).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] matrix) {
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    if (!new FinderPattern().validate(matrix, y, x)) {
                        return false;
                    }
                    for (int[] cell : new FinderPattern().quietZoneCells(y, x)) {
                        if (matrix[cell[1]][cell[0]]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] matrix) {
            List<int[]> order = new ModuleMatrix().dataCellsOrder(ModuleMatrix.SIZE);
            if (order.size() < 9) {
                return false;
            }
            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int x = order.get(i)[0];
                int y = order.get(i)[1];
                headerBits[i] = matrix[y][x];
            }
            int header = new BitEncoder().fromBitsToBytes(headerBits)[0] & 0xFF;
            if (header >= order.size() / 9 - 1) {
                return false;
            }
            boolean[] payloadBits = new boolean[header * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int x = order.get(8 + i)[0];
                int y = order.get(8 + i)[1];
                payloadBits[i] = matrix[y][x];
            }
            boolean[] checksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int x = order.get(8 + payloadBits.length + i)[0];
                int y = order.get(8 + payloadBits.length + i)[1];
                checksumBits[i] = matrix[y][x];
            }
            byte checksum = new BitEncoder().fromBitsToBytes(checksumBits)[0];

            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            byte calculatedChecksum = 0;
            for (byte b : payloadBytes) {
                calculatedChecksum += b;
            }
            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] matrix) {
            if (!new Validator().isValid(matrix)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            List<int[]> order = new ModuleMatrix().dataCellsOrder(ModuleMatrix.SIZE);
            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int x = order.get(i)[0];
                int y = order.get(i)[1];
                headerBits[i] = matrix[y][x];
            }
            int header = new BitEncoder().fromBitsToBytes(headerBits)[0] & 0xFF;
            boolean[] payloadBits = new boolean[header * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int x = order.get(8 + i)[0];
                int y = order.get(8 + i)[1];
                payloadBits[i] = matrix[y][x];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}