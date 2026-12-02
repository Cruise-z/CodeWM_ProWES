
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrix = new ModuleMatrix();
        boolean[][] qrMatrix = matrix.newMatrix(21);
        matrix.reserveFinderZones(qrMatrix);
        matrix.placeFinderPatterns(qrMatrix);
        matrix.writeBits(qrMatrix, bits);

        return qrMatrix;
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
        boolean[][] qrMatrix = encodeToMatrix(payload);
        String ascii = renderAscii(qrMatrix);
        boolean isValid = validate(qrMatrix);
        String detectedPayload = detectPayload(qrMatrix);

        // Ensuring operations are completed without side effects
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = checksum;
            return packet;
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
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= (1 << (7 - (i % 8)));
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

        public void reserveFinderZones(boolean[][] m) {
            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    // Reserve top-left
                    m[r][c] = true;
                    // Reserve top-right
                    m[r][SIZE - 9 + c] = true;
                    // Reserve bottom-left
                    m[SIZE - 9 + r][c] = true;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            for (int r = 0; r < 9; r++) {
                for (int c = 0; c < 9; c++) {
                    // Place top-left
                    pattern.apply(m, r, c);
                    // Place top-right
                    pattern.apply(m, r, SIZE - 9 + c);
                    // Place bottom-left
                    pattern.apply(m, SIZE - 9 + r, c);
                }
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    // Skip reserved cells
                    if (!isReservedCell(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        private boolean isReservedCell(int row, int col) {
            // Check top-left finder pattern and quiet zone
            if (row < 9 && col < 9) return true;
            // Check top-right finder pattern and quiet zone
            if (row < 9 && col >= (SIZE - 9)) return true;
            // Check bottom-left finder pattern and quiet zone
            if (row >= (SIZE - 9) && col < 9) return true;
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final boolean[][] TEMPLATE = new boolean[][]{
                {true, true, true, true, true, true, true},
                {true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = TEMPLATE[r][c];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (m[row + r][col + c] != TEMPLATE[r][c]) {
                        return false;
                    }
                }
            }
            for (int r = -1; r < 8; r++) {
                for (int c = -1; c < 8; c++) {
                    if (r < 0 || c < 0 || r > 6 || c > 6) {
                        if (m[row + r][col + c] != false) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int r = -1; r < 8; r++) {
                for (int c = -1; c < 8; c++) {
                    if (r < 0 || c < 0 || r > 6 || c > 6) {
                        quietZones.add(new int[]{row + r, col + c});
                    }
                }
            }
            return quietZones;
        }
    }

    private static class Renderer {
        public static final char TRUE_CHAR = '#';
        public static final char FALSE_CHAR = '.';
        public static final char NEW_LINE = '\n';

        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    sb.append(m[r][c] ? TRUE_CHAR : FALSE_CHAR);
                }
                if (r < m.length - 1) {
                    sb.append(NEW_LINE);
                }
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private static final ModuleMatrix MATRIX = new ModuleMatrix();
        private static final FinderPattern FINDER_PATTERN = new FinderPattern();

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            return FINDER_PATTERN.validate(m, 0, 0) &&
                   FINDER_PATTERN.validate(m, 0, ModuleMatrix.SIZE - 9) &&
                   FINDER_PATTERN.validate(m, ModuleMatrix.SIZE - 9, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = MATRIX.readBits(m, 9 * 8); // 9 bytes = 7 bytes payload + 1 byte header + 1 byte checksum
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            byte header = bytes[0];
            byte expectedChecksum = bytes[bytes.length - 1];
            byte actualChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                actualChecksum += bytes[i];
            }
            actualChecksum %= 256;
            return header == bytes.length - 2 && expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        private static final ModuleMatrix MATRIX = new ModuleMatrix();
        private static final BitEncoder ENCODER = new BitEncoder();
        private static final Validator VALIDATOR = new Validator();

        public String decode(boolean[][] m) {
            if (!VALIDATOR.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = MATRIX.readBits(m, 9 * 8); // 9 bytes = 7 bytes payload + 1 byte header + 1 byte checksum
            byte[] bytes = ENCODER.fromBitsToBytes(bits);
            byte header = bytes[0];
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}