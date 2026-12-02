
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
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (x + j >= 0 && x + j < 21 && y + i >= 0 && y + i < 21) {
                        m[y + i][x + j] = (i < 0 || i > 6 || j < 0 || j > 6);
                    }
                }
            }
        }

        private boolean isReserved(int x, int y) {
            return (x < 8 && y < 8) || (x > 12 && y < 8) || (x < 8 && y > 12);
        }
    }

    private static class FinderPattern {

        void apply(boolean[][] m, int row, int col) {
            for (int y = row; y < row + 7; y++) {
                for (int x = col; x < col + 7; x++) {
                    int dx = x - col;
                    int dy = y - row;
                    m[y][x] = (dx % 2 == 0 && dy % 2 == 0) || (2 <= dx && dx <= 4 && 2 <= dy && dy <= 4);
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int y = row; y < row + 7; y++) {
                for (int x = col; x < col + 7; x++) {
                    int dx = x - col;
                    int dy = y - row;
                    boolean expected = (dx % 2 == 0 && dy % 2 == 0) || (2 <= dx && dx <= 4 && 2 <= dy && dy <= 4);
                    if (m[y][x] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int y = row - 1; y <= row + 7; y++) {
                for (int x = col - 1; x <= col + 7; x++) {
                    if ((y < row || y > row + 6 || x < col || x > col + 6) && x >= 0 && x < 21 && y >= 0 && y < 21) {
                        quietZones.add(new int[]{x, y});
                    }
                }
            }
            return quietZones;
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
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0) &&
                   validateQuietZone(m, 0, 0) && validateQuietZone(m, 0, 14) && validateQuietZone(m, 14, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] headerAndChecksum = mm.readBits(m, 9);
            BitEncoder be = new BitEncoder();
            byte[] headerAndChecksumBytes = be.fromBitsToBytes(headerAndChecksum);
            byte length = headerAndChecksumBytes[0];
            byte checksum = headerAndChecksumBytes[1];
            boolean[] payloadBits = mm.readBits(m, length * 8 + 9);
            byte[] payloadBytes = be.fromBitsToBytes(payloadBits);
            byte calculatedChecksum = 0;
            for (int i = 1; i < payloadBytes.length - 1; i++) {
                calculatedChecksum += payloadBytes[i];
            }
            return length == payloadBytes.length - 2 && checksum == calculatedChecksum;
        }

        private boolean validateQuietZone(boolean[][] m, int row, int col) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(row, col)) {
                if (m[cell[1]][cell[0]]) {
                    return false;
                }
            }
            return true;
        }
    }

    private static class Detector {

        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, mm.dataCellsOrder(21).size());
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);
            byte length = bytes[0];
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + length);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}