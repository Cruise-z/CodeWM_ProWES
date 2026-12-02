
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

        // No assertions or prints here, just ensuring all calls work.
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        matrixHelper.writeBits(matrix, bits);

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
            int length = payload.length;
            byte[] header = new byte[]{(byte) length};
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[length + 2];
            System.arraycopy(header, 0, packet, 0, 1);
            System.arraycopy(payload, 0, packet, 1, length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b |= (bits[i + j] ? 1 : 0) << (7 - j);
                }
                bytes[i / 8] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < FINDER_SIZE; i++) {
                for (int j = 0; j < FINDER_SIZE; j++) {
                    m[i][j] = true;
                    m[i][MATRIX_SIZE - FINDER_SIZE + j] = true;
                    m[MATRIX_SIZE - FINDER_SIZE + i][j] = true;
                }
            }
            for (int i = 0; i < FINDER_SIZE; i++) {
                for (int j = 0; j < QUIET_ZONE; j++) {
                    m[i][FINDER_SIZE + j] = false;
                    m[FINDER_SIZE + j][i] = false;
                    m[i][MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE + j] = false;
                    m[MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE + j][i] = false;
                    m[MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE + j][MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE + j] = false;
                    m[i][MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE + j] = false;
                    m[MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE + j][i] = false;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, MATRIX_SIZE - FINDER_SIZE);
            fp.apply(m, MATRIX_SIZE - FINDER_SIZE, 0);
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

        private boolean isReserved(int row, int col) {
            return (row < FINDER_SIZE && col < FINDER_SIZE)
                    || (row < FINDER_SIZE && col > MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE)
                    || (row > MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE && col < FINDER_SIZE);
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int CORE_SIZE = 3;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    m[row + i][col + j] = (i % 2 == 0) == (j % 2 == 0);
                }
            }
            for (int i = 1; i <= CORE_SIZE; i++) {
                for (int j = 1; j <= CORE_SIZE; j++) {
                    m[row + i][col + j] = false;
                }
            }
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < QUIET_ZONE; j++) {
                    m[row + i][col - QUIET_ZONE + j] = false;
                    m[row - QUIET_ZONE + j][col + i] = false;
                    m[row + SIZE][col + j] = false;
                    m[row + j][col + SIZE] = false;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    if (m[row + i][col + j] != ((i % 2 == 0) == (j % 2 == 0))) {
                        return false;
                    }
                }
            }
            for (int i = 1; i <= CORE_SIZE; i++) {
                for (int j = 1; j <= CORE_SIZE; j++) {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < QUIET_ZONE; j++) {
                    if (m[row + i][col - QUIET_ZONE + j] || m[row - QUIET_ZONE + j][col + i]
                            || m[row + SIZE][col + j] || m[row + j][col + SIZE]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = 0; i < SIZE; i++) {
                cells.add(new int[]{row + i, col - QUIET_ZONE});
                cells.add(new int[]{row - QUIET_ZONE, col + i});
                cells.add(new int[]{row + SIZE, col + i});
                cells.add(new int[]{row + i, col + SIZE});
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
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_SIZE)
                    && fp.validate(m, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_SIZE, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            boolean[] bits = new boolean[Math.min(order.size(), 9 * 8)]; // 9 bytes max for header and payload + checksum
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int length = bytes[0] & 0xFF;
            if (bytes.length < length + 2) {
                return false;
            }
            byte checksum = bytes[length + 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += bytes[i];
            }
            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            boolean[] bits = new boolean[order.size()];
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, length + 1);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}