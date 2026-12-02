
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
                    if (!(x >= 4 && x <= 6 && y >= 4 && y <= 6)) {
                        m[x][y] = true; // Reserve top-left finder pattern
                        m[x][MATRIX_SIZE - 9 + y] = true; // Reserve top-right finder pattern
                        m[MATRIX_SIZE - 9 + x][y] = true; // Reserve bottom-left finder pattern
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0); // Top-left
            fp.apply(m, 0, MATRIX_SIZE - 7); // Top-right
            fp.apply(m, MATRIX_SIZE - 7, 0); // Bottom-left
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        private boolean isReserved(int row, int col) {
            // Check top-left finder pattern
            if (row >= 0 && row < 9 && col >= 0 && col < 9) {
                return true;
            }
            // Check top-right finder pattern
            if (row >= 0 && row < 9 && col >= MATRIX_SIZE - 9 && col < MATRIX_SIZE) {
                return true;
            }
            // Check bottom-left finder pattern
            if (row >= MATRIX_SIZE - 9 && row < MATRIX_SIZE && col >= 0 && col < 9) {
                return true;
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static final int PATTERN_SIZE = 7;
        public static final int QUIET_ZONE_SIZE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < PATTERN_SIZE; r++) {
                for (int c = 0; c < PATTERN_SIZE; c++) {
                    m[row + r][col + c] = !((r == 1 || r == 5) && (c == 1 || c == 5)) && !((r == 2 || r == 4) && (c == 2 || c == 4)) && !(r == 3 && c == 3);
                }
            }
            applyQuietZone(m, row, col);
        }

        private void applyQuietZone(boolean[][] m, int row, int col) {
            for (int r = -QUIET_ZONE_SIZE; r < PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = -QUIET_ZONE_SIZE; c < PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r < 0 || r >= ModuleMatrix.MATRIX_SIZE || c < 0 || c >= ModuleMatrix.MATRIX_SIZE) continue;
                    if (r >= 0 && r < PATTERN_SIZE && c >= 0 && c < PATTERN_SIZE) continue;
                    m[row + r][col + c] = false;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < PATTERN_SIZE; r++) {
                for (int c = 0; c < PATTERN_SIZE; c++) {
                    boolean expected = !((r == 1 || r == 5) && (c == 1 || c == 5)) && !((r == 2 || r == 4) && (c == 2 || c == 4)) && !(r == 3 && c == 3);
                    if (m[row + r][col + c] != expected) {
                        return false;
                    }
                }
            }
            for (int r = -QUIET_ZONE_SIZE; r < PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = -QUIET_ZONE_SIZE; c < PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r < 0 || r >= ModuleMatrix.MATRIX_SIZE || c < 0 || c >= ModuleMatrix.MATRIX_SIZE) continue;
                    if (r >= 0 && r < PATTERN_SIZE && c >= 0 && c < PATTERN_SIZE) continue;
                    if (m[row + r][col + c] != false) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = -QUIET_ZONE_SIZE; r < PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = -QUIET_ZONE_SIZE; c < PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r < 0 || r >= ModuleMatrix.MATRIX_SIZE || c < 0 || c >= ModuleMatrix.MATRIX_SIZE) continue;
                    if (r >= 0 && r < PATTERN_SIZE && c >= 0 && c < PATTERN_SIZE) continue;
                    quietZone.add(new int[]{row + r, col + c});
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    sb.append(m[r][c] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) && fp.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 9 * 8); // Read header and payload
            byte[] bytes = be.fromBitsToBytes(bits);
            if (bytes.length < 2) return false; // At least header and checksum
            int payloadLength = bytes[0] & 0xFF;
            if (bytes.length != payloadLength + 2) return false; // Header, payload, checksum
            byte checksumExpected = bytes[bytes.length - 1];
            byte checksumActual = be.computeChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));
            return checksumExpected == checksumActual;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator v = new Validator();
            if (!v.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, (mm.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).size() * 8) - (9 * 8)); // Read payload
            byte[] payloadBytes = be.fromBitsToBytes(bits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}