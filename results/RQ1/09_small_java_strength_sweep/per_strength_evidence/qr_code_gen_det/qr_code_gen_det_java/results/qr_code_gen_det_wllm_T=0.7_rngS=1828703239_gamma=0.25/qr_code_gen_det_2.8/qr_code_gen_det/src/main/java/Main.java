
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

        // No IO or external dependencies, just ensuring all operations work as expected
        assert ascii != null && valid && detectedPayload.equals(payload);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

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
            byte checksum = (byte) Arrays.stream(payload).sum();
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                for (int j = 0; j < 8; j++) {
                    bytes[i / 8] = (byte) ((bytes[i / 8] << 1) | (bits[i + j] ? 1 : 0));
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
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    for (int dy = -1; dy <= 7; dy++) {
                        for (int dx = -1; dx <= 7; dx++) {
                            int ry = y + dy;
                            int rx = x + dx;
                            if (ry >= 0 && ry < 21 && rx >= 0 && rx < 21) {
                                m[ry][rx] = false;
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

        private boolean isReserved(int row, int col) {
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    if (Math.abs(row - y) < 8 && Math.abs(col - x) < 8) {
                        return true;
                    }
                }
            }
            return false;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(21);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload overflow");
                }
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(21);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    int ry = row + y;
                    int rx = col + x;
                    if (ry >= 0 && ry < 21 && rx >= 0 && rx < 21) {
                        m[ry][rx] = (y == 0 || y == 6 || x == 0 || x == 6 || (y == 3 && x == 3));
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    int ry = row + y;
                    int rx = col + x;
                    if (ry < 0 || ry > 20 || rx < 0 || rx > 20) {
                        return false;
                    }
                    boolean expected = (y == 0 || y == 6 || x == 0 || x == 6 || (y == 3 && x == 3));
                    if (m[ry][rx] != expected) {
                        return false;
                    }
                }
            }
            for (int dy : new int[]{-1, 1}) {
                for (int dx : new int[]{-1, 1}) {
                    int ry = row + 7 * dy;
                    int rx = col + 7 * dx;
                    if (ry < 0 || ry > 20 || rx < 0 || rx > 20 || m[ry][rx]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int y : new int[]{-1, 7}) {
                for (int x = -1; x <= 7; x++) {
                    cells.add(new int[]{row + y, col + x});
                }
            }
            for (int y = 0; y < 7; y++) {
                cells.add(new int[]{row + y, col - 1});
                cells.add(new int[]{row + y, col + 8});
            }
            return cells;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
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
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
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
                        int ry = cell[0];
                        int rx = cell[1];
                        if (ry >= 0 && ry < 21 && rx >= 0 && rx < 21 && m[ry][rx]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();

            boolean[] bits = moduleMatrix.readBits(m, 21 * 21);
            byte[] payloadBytes = bitEncoder.fromBitsToBytes(bits);
            int header = payloadBytes[0] & 0xFF;
            byte checksum = payloadBytes[payloadBytes.length - 1];
            byte calculatedChecksum = (byte) Arrays.stream(payloadBytes, 0, payloadBytes.length - 1).sum();

            return header == payloadBytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            Validator validator = new Validator();
            BitEncoder bitEncoder = new BitEncoder();
            ModuleMatrix moduleMatrix = new ModuleMatrix();

            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[] bits = moduleMatrix.readBits(m, 21 * 21);
            byte[] payloadBytes = bitEncoder.fromBitsToBytes(bits);

            int length = payloadBytes[0] & 0xFF;
            byte[] payload = new byte[length];
            System.arraycopy(payloadBytes, 1, payload, 0, length);

            return new String(payload, StandardCharsets.UTF_8);
        }
    }
}