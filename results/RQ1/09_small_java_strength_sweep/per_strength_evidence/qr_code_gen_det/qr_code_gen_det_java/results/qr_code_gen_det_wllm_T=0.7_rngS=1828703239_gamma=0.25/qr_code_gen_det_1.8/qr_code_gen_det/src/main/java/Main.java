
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
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            applyQuietZone(m, 0, 0);
            applyQuietZone(m, 0, 14);
            applyQuietZone(m, 14, 0);
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
        }

        List<int[]> dataCellsOrder(int size) {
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

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(21);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                m[order.get(i)[1]][order.get(i)[0]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(21);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[order.get(i)[1]][order.get(i)[0]];
            }
            return bits;
        }

        private void applyQuietZone(boolean[][] m, int x, int y) {
            for (int dy = -1; dy <= 7; dy++) {
                for (int dx = -1; dx <= 7; dx++) {
                    int nx = x + dx;
                    int ny = y + dy;
                    if (nx >= 0 && nx < 21 && ny >= 0 && ny < 21) {
                        m[ny][nx] = (Math.abs(dx) == 7 || Math.abs(dy) == 7 || (Math.abs(dx) == 6 && Math.abs(dy) == 6) ||
                                (Math.abs(dx) == 5 && Math.abs(dy) == 5) || (Math.abs(dx) == 4 && Math.abs(dy) == 4) ||
                                (Math.abs(dx) == 3 && Math.abs(dy) == 3) || (Math.abs(dx) == 2 && Math.abs(dy) == 2) ||
                                (Math.abs(dx) == 1 && Math.abs(dy) == 1)) ? false : true;
                    }
                }
            }
        }

        private boolean isReserved(int x, int y) {
            return (x < 8 && y < 8) || (x < 8 && y > 12) || (x > 12 && y < 8);
        }
    }

    private static class FinderPattern {

        void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    m[row + y][col + x] = (y == 0 || y == 6 || x == 0 || x == 6) || (y == 1 || y == 5 || x == 1 || x == 5)
                            || (y == 2 || y == 4 || x == 2 || x == 4) || (y == 3 && x == 3);
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    boolean expected = (y == 0 || y == 6 || x == 0 || x == 6) || (y == 1 || y == 5 || x == 1 || x == 5)
                            || (y == 2 || y == 4 || x == 2 || x == 4) || (y == 3 && x == 3);
                    if (m[row + y][col + x] != expected) {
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

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int y = -1; y <= 7; y++) {
                for (int x = -1; x <= 7; x++) {
                    int nx = col + x;
                    int ny = row + y;
                    if (nx >= 0 && nx < 21 && ny >= 0 && ny < 21 && (Math.abs(x) > 6 || Math.abs(y) > 6)) {
                        cells.add(new int[]{ny, nx});
                    }
                }
            }
            return cells;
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
            return sb.toString().trim();
        }
    }

    private static class Validator {

        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 21 * 21);
            byte[] packet = be.fromBitsToBytes(bits);
            if (packet.length < 2) {
                return false;
            }
            byte length = packet[0];
            if (length + 2 > packet.length) {
                return false;
            }
            byte checksum = 0;
            for (int i = 1; i < packet.length - 1; i++) {
                checksum += packet[i];
            }
            return checksum == packet[packet.length - 1];
        }
    }

    private static class Detector {

        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 21 * 21);
            byte[] packet = be.fromBitsToBytes(bits);
            byte length = packet[0];
            byte[] payload = Arrays.copyOfRange(packet, 1, 1 + length);
            return new String(payload, StandardCharsets.UTF_8);
        }
    }
}