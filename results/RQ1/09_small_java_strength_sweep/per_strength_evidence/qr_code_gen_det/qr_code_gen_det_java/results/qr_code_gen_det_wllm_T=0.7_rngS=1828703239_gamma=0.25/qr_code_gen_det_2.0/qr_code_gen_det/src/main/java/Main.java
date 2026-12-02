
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

        // Ensure everything works as expected
        assert ascii != null;
        assert valid;
        assert payload.equals(detectedPayload);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] packet = bitEncoder.buildPacket(bitEncoder.utf8Bytes(payload));
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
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
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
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

        static final int SIZE = 21;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    for (int dy = -1; dy <= 7; dy++) {
                        for (int dx = -1; dx <= 7; dx++) {
                            if (y + dy >= 0 && y + dy < SIZE && x + dx >= 0 && x + dx < SIZE) {
                                m[y + dy][x + dx] = true;
                            }
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    fp.apply(m, y, x);
                }
            }
            fp.apply(m, 14, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(y, x)) {
                        order.add(new int[]{y, x});
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReserved(int y, int x) {
            for (int dy = -1; dy <= 7; dy++) {
                for (int dx = -1; dx <= 7; dx++) {
                    if (y + dy == 0 || y + dy == 14) {
                        if (x + dx == 0 || x + dx == 14) {
                            return true;
                        }
                    }
                    if (y + dy == 14 && x + dx == 0) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private static class FinderPattern {

        void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    if ((y == 0 || y == 6 || x == 0 || x == 6) || (y == 2 && x == 2) || (y == 4 && x == 4)) {
                        m[row + y][col + x] = true;
                    } else {
                        m[row + y][col + x] = false;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    boolean expected = (y == 0 || y == 6 || x == 0 || x == 6) || (y == 2 && x == 2) || (y == 4 && x == 4);
                    if (m[row + y][col + x] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int y = -1; y <= 7; y++) {
                for (int x = -1; x <= 7; x++) {
                    if ((y < 0 || y > 6 || x < 0 || x > 6) && row + y >= 0 && row + y < ModuleMatrix.SIZE && col + x >= 0 && col + x < ModuleMatrix.SIZE) {
                        quietZone.add(new int[]{row + y, col + x});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {

        String toAscii(boolean[][] m) {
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

        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    if (!fp.validate(m, y, x)) {
                        return false;
                    }
                }
            }
            if (!fp.validate(m, 14, 0)) {
                return false;
            }
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    for (int[] cell : fp.quietZoneCells(y, x)) {
                        if (m[cell[0]][cell[1]]) {
                            return false;
                        }
                    }
                }
            }
            for (int[] cell : fp.quietZoneCells(14, 0)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
            boolean[] bits = moduleMatrix.readBits(m, order.size());
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }
            byte length = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i];
            }
            return length == bytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {

        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
            boolean[] bits = moduleMatrix.readBits(m, order.size());

            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            int length = bytes[0];
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);

            return new String(payload, StandardCharsets.UTF_8);
        }
    }
}