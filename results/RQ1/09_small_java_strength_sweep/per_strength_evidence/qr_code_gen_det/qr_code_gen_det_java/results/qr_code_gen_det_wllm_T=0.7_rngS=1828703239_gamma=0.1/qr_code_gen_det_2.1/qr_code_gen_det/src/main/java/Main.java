
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix, finderHelper);
        matrixHelper.writeBits(matrix, bits);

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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            int byteLength = (bits.length + 7) / 8;
            byte[] bytes = new byte[byteLength];
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] |= (bits[i] ? 1 : 0) << (7 - (i % 8));
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static final int MATRIX_SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int x = 0; x < 9; x++) {
                for (int y = 0; y < 9; y++) {
                    if (!(x >= 2 && x <= 6 && y >= 2 && y <= 6) && !(x == 4 && y == 4)) {
                        m[y][x] = true; // Reserve quiet zones
                    }
                }
            }
            for (int x = MATRIX_SIZE - 9; x < MATRIX_SIZE; x++) {
                for (int y = 0; y < 9; y++) {
                    if (!(x >= MATRIX_SIZE - 7 && x <= MATRIX_SIZE - 3 && y >= 2 && y <= 6) && !(x == MATRIX_SIZE - 5 && y == 4)) {
                        m[y][x] = true; // Reserve quiet zones
                    }
                }
            }
            for (int x = 0; x < 9; x++) {
                for (int y = MATRIX_SIZE - 9; y < MATRIX_SIZE; y++) {
                    if (!(x >= 2 && x <= 6 && y >= MATRIX_SIZE - 7 && y <= MATRIX_SIZE - 3) && !(x == 4 && y == MATRIX_SIZE - 5)) {
                        m[y][x] = true; // Reserve quiet zones
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);
            fp.apply(m, 0, MATRIX_SIZE - 7);
            fp.apply(m, MATRIX_SIZE - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(x, y)) {
                        coordinates.add(new int[]{x, y});
                    }
                }
            }
            return coordinates;
        }

        private boolean isReserved(int x, int y) {
            return (x <= 8 && y <= 8) || (x <= 8 && y >= MATRIX_SIZE - 8) || (x >= MATRIX_SIZE - 8 && y <= 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataPositions = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > dataPositions.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = dataPositions.get(i);
                m[pos[1]][pos[0]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataPositions = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = dataPositions.get(i);
                bits[i] = m[pos[1]][pos[0]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static final int FINDER_PATTERN_SIZE = 7;

        public void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < FINDER_PATTERN_SIZE; y++) {
                for (int x = 0; x < FINDER_PATTERN_SIZE; x++) {
                    if ((x == 0 || x == FINDER_PATTERN_SIZE - 1 || y == 0 || y == FINDER_PATTERN_SIZE - 1) ||
                            (x >= 2 && x <= 4 && y >= 2 && y <= 4)) {
                        m[row + y][col + x] = true;
                    }
                }
            }
            for (int[] qz : quietZoneCells(row, col)) {
                m[qz[0]][qz[1]] = false; // Ensure quiet zones are white
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < FINDER_PATTERN_SIZE; y++) {
                for (int x = 0; x < FINDER_PATTERN_SIZE; x++) {
                    boolean expected = (x == 0 || x == FINDER_PATTERN_SIZE - 1 || y == 0 || y == FINDER_PATTERN_SIZE - 1) ||
                                      (x >= 2 && x <= 4 && y >= 2 && y <= 4);
                    if (m[row + y][col + x] != expected) {
                        return false;
                    }
                }
            }
            for (int[] qz : quietZoneCells(row, col)) {
                if (m[qz[0]][qz[1]]) {
                    return false; // Quiet zones must be white
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int y = -1; y <= 8; y++) {
                for (int x = -1; x <= 8; x++) {
                    if ((x < 0 || x > 6 || y < 0 || y > 6) &&
                            row + y >= 0 && row + y < ModuleMatrix.MATRIX_SIZE &&
                            col + x >= 0 && col + x < ModuleMatrix.MATRIX_SIZE) {
                        cells.add(new int[]{row + y, col + x});
                    }
                }
            }
            return cells;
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
            return m.length == ModuleMatrix.MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
                   fp.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 9 * 8); // Read 9 bytes for header, payload, checksum
            byte[] bytes = be.fromBitsToBytes(bits);
            int headerLength = bytes[0] & 0xFF;
            if (headerLength > 8 || headerLength < 0) {
                return false;
            }
            byte computedChecksum = be.computeChecksum(Arrays.copyOfRange(bytes, 1, 1 + headerLength));
            return computedChecksum == bytes[bytes.length - 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 9 * 8); // Read 9 bytes for header, payload, checksum
            byte[] bytes = be.fromBitsToBytes(bits);
            int headerLength = bytes[0] & 0xFF;
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + headerLength);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}