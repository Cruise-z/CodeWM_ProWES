import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_PATTERN_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedAscii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output or external IO allowed
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(MATRIX_SIZE);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        for (int[] position : moduleMatrix.dataCellsOrder(MATRIX_SIZE)) {
            if (moduleMatrix.isReserved(position[0], position[1])) {
                continue;
            }
            if (moduleMatrix.writeNextBit(matrix, bits)) {
                break;
            }
        }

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
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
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
    }

    private static class ModuleMatrix {
        private boolean[][] reservedCells;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            reservedCells = new boolean[MATRIX_SIZE][MATRIX_SIZE];
            for (int x = 0; x < 3; x++) {
                int topLeftX = x * (MATRIX_SIZE - FINDER_PATTERN_SIZE);
                int topLeftY = 0;
                for (int[] cell : quietZoneCells(topLeftX, topLeftY)) {
                    reservedCells[cell[0]][cell[1]] = true;
                }
                for (int[] cell : quietZoneCells(topLeftX, MATRIX_SIZE - FINDER_PATTERN_SIZE)) {
                    reservedCells[cell[0]][cell[1]] = true;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE);
            fp.apply(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    order.add(new int[]{row, col});
                }
            }
            return order;
        }

        public boolean isReserved(int row, int col) {
            return reservedCells[row][col];
        }

        public boolean writeNextBit(boolean[][] matrix, boolean[] bits) {
            for (int i = 0; i < bits.length; i++) {
                if (!isReserved(i / MATRIX_SIZE, i % MATRIX_SIZE)) {
                    matrix[i / MATRIX_SIZE][i % MATRIX_SIZE] = bits[i];
                    return true;
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        private static final boolean[][] PATTERN = {
                {true, true, true, true, true, true, true},
                {true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < FINDER_PATTERN_SIZE; i++) {
                for (int j = 0; j < FINDER_PATTERN_SIZE; j++) {
                    m[row + i][col + j] = PATTERN[i][j];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < FINDER_PATTERN_SIZE; i++) {
                for (int j = 0; j < FINDER_PATTERN_SIZE; j++) {
                    if (m[row + i][col + j] != PATTERN[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -QUIET_ZONE_SIZE; i <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
                for (int j = -QUIET_ZONE_SIZE; j <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                    if (i < 0 || j < 0 || i >= MATRIX_SIZE || j >= MATRIX_SIZE) {
                        continue;
                    }
                    if (i < row || i >= row + FINDER_PATTERN_SIZE || j < col || j >= col + FINDER_PATTERN_SIZE) {
                        cells.add(new int[]{i, j});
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
        public boolean isValid(boolean[][] matrix) {
            return checkDimensions(matrix) && checkFindersAndQuietZones(matrix) && checkHeaderAndChecksum(matrix);
        }

        private boolean checkDimensions(boolean[][] matrix) {
            return matrix.length == MATRIX_SIZE && matrix[0].length == MATRIX_SIZE;
        }

        private boolean checkFindersAndQuietZones(boolean[][] matrix) {
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(matrix, 0, 0)) {
                return false;
            }
            if (!fp.validate(matrix, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE)) {
                return false;
            }
            if (!fp.validate(matrix, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0)) {
                return false;
            }
            return true;
        }

        private boolean checkHeaderAndChecksum(boolean[][] matrix) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> dataCells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[dataCells.size()];
            for (int i = 0; i < bits.length; i++) {
                int[] cell = dataCells.get(i);
                if (!moduleMatrix.isReserved(cell[0], cell[1])) {
                    bits[i] = matrix[cell[0]][cell[1]];
                }
            }
            BitEncoder encoder = new BitEncoder();
            byte[] packet = encoder.fromBitsToBytes(bits);
            if (packet.length < 2) {
                return false;
            }
            byte expectedLength = packet[0];
            byte calculatedChecksum = 0;
            for (int i = 1; i < packet.length - 1; i++) {
                calculatedChecksum += packet[i];
            }
            return packet.length - 2 == expectedLength && packet[packet.length - 1] == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] matrix) {
            if (!validate(matrix)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> dataCells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[dataCells.size()];
            for (int i = 0; i < bits.length; i++) {
                int[] cell = dataCells.get(i);
                if (!moduleMatrix.isReserved(cell[0], cell[1])) {
                    bits[i] = matrix[cell[0]][cell[1]];
                }
            }
            BitEncoder encoder = new BitEncoder();
            byte[] packet = encoder.fromBitsToBytes(bits);
            byte[] payload = new byte[packet[0]];
            System.arraycopy(packet, 1, payload, 0, payload.length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}