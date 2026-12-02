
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
                    if (!isReservedCell(y, x)) {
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

        private boolean isReservedCell(int row, int col) {
            // Check for finder pattern and quiet zones
            return isWithin(row, col, 0, 0) || isWithin(row, col, 0, MATRIX_SIZE - 7) || isWithin(row, col, MATRIX_SIZE - 7, 0);
        }

        private boolean isWithin(int row, int col, int topLeftRow, int topLeftCol) {
            for (int dy = -1; dy <= 8; dy++) {
                for (int dx = -1; dx <= 8; dx++) {
                    if (row == topLeftRow + dy && col == topLeftCol + dx) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    if ((y == 0 || y == FINDER_SIZE - 1 || x == 0 || x == FINDER_SIZE - 1) || 
                        (y == 1 || y == FINDER_SIZE - 2 || x == 1 || x == FINDER_SIZE - 2) ||
                        (y == 2 || y == FINDER_SIZE - 3 || x == 2 || x == FINDER_SIZE - 3)) {
                        m[row + y][col + x] = true;
                    } else {
                        m[row + y][col + x] = false;
                    }
                }
            }
            for (int y = -QUIET_ZONE_SIZE; y <= FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                for (int x = -QUIET_ZONE_SIZE; x <= FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                    if (y < 0 || y >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE || 
                        x < 0 || x >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE || 
                        Math.abs(y - (FINDER_SIZE - 1)) > 1 || 
                        Math.abs(x - (FINDER_SIZE - 1)) > 1) {
                        m[row + y][col + x] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    boolean expected = (y == 0 || y == FINDER_SIZE - 1 || x == 0 || x == FINDER_SIZE - 1) || 
                                        (y == 1 || y == FINDER_SIZE - 2 || x == 1 || x == FINDER_SIZE - 2) ||
                                        (y == 2 || y == FINDER_SIZE - 3 || x == 2 || x == FINDER_SIZE - 3);
                    if (m[row + y][col + x] != expected) {
                        return false;
                    }
                }
            }
            for (int y = -QUIET_ZONE_SIZE; y <= FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                for (int x = -QUIET_ZONE_SIZE; x <= FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                    if (y < 0 || y >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE || 
                        x < 0 || x >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE || 
                        Math.abs(y - (FINDER_SIZE - 1)) > 1 || 
                        Math.abs(x - (FINDER_SIZE - 1)) > 1) {
                        if (m[row + y][col + x]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZoneCells = new ArrayList<>();
            for (int y = -QUIET_ZONE_SIZE; y <= FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                for (int x = -QUIET_ZONE_SIZE; x <= FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                    if (y < 0 || y >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE || 
                        x < 0 || x >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE || 
                        Math.abs(y - (FINDER_SIZE - 1)) > 1 || 
                        Math.abs(x - (FINDER_SIZE - 1)) > 1) {
                        quietZoneCells.add(new int[]{row + y, col + x});
                    }
                }
            }
            return quietZoneCells;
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
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, 21 - 7) && fp.validate(m, 21 - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = mm.readBits(m, 192); // 24 bytes, including header, payload, and checksum
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 3) {
                return false;
            }
            int header = bytes[0] & 0xFF;
            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + header);
            byte checksum = bytes[1 + header];
            return payload.length == header && checksum == encoder.computeChecksum(payload);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = mm.readBits(m, 192); // 24 bytes, including header, payload, and checksum
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int header = bytes[0] & 0xFF;
            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + header);
            return new String(payload, StandardCharsets.UTF_8);
        }
    }
}