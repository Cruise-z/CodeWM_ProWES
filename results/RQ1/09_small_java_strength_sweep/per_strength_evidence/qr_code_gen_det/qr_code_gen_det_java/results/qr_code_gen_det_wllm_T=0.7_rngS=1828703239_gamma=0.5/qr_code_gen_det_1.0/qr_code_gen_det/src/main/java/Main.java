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
        private static final int[][] PATTERN = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_PATTERN_SIZE; r++) {
                for (int c = 0; c < FINDER_PATTERN_SIZE; c++) {
                    m[row + r][col + c] = PATTERN[r][c] == 1;
                }
            }
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - QUIET_ZONE_SIZE; r <= row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = col - QUIET_ZONE_SIZE; c <= col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        cells.add(new int[]{r, c});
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
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE) &&
                   fp.validate(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> dataCells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            int bitIndex = 0;
            int header = 0;
            for (int i = 0; i < 8; i++, bitIndex++) {
                while (moduleMatrix.isReserved(dataCells.get(bitIndex)[0], dataCells.get(bitIndex)[1])) {
                    bitIndex++;
                }
                header = (header << 1) | (m[dataCells.get(bitIndex)[0]][dataCells.get(bitIndex)[1]] ? 1 : 0);
            }
            if (header != dataCells.size() - 8 - 8) {
                return false;
            }
            byte[] payload = new byte[header];
            for (int i = 0; i < header; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++, bitIndex++) {
                    while (moduleMatrix.isReserved(dataCells.get(bitIndex)[0], dataCells.get(bitIndex)[1])) {
                        bitIndex++;
                    }
                    b = (byte) ((b << 1) | (m[dataCells.get(bitIndex)[0]][dataCells.get(bitIndex)[1]] ? 1 : 0));
                }
                payload[i] = b;
            }
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte expectedChecksum = 0;
            for (int j = 0; j < 8; j++, bitIndex++) {
                while (moduleMatrix.isReserved(dataCells.get(bitIndex)[0], dataCells.get(bitIndex)[1])) {
                    bitIndex++;
                }
                expectedChecksum = (byte) ((expectedChecksum << 1) | (m[dataCells.get(bitIndex)[0]][dataCells.get(bitIndex)[1]] ? 1 : 0));
            }
            return checksum == expectedChecksum;
        }
    }

    private static class Detector {
        private static final int[][] PATTERN = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };

        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> dataCells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            int bitIndex = 0;
            int header = 0;
            for (int i = 0; i < 8; i++, bitIndex++) {
                while (moduleMatrix.isReserved(dataCells.get(bitIndex)[0], dataCells.get(bitIndex)[1])) {
                    bitIndex++;
                }
                header = (header << 1) | (m[dataCells.get(bitIndex)[0]][dataCells.get(bitIndex)[1]] ? 1 : 0);
            }
            byte[] payload = new byte[header];
            for (int i = 0; i < header; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++, bitIndex++) {
                    while (moduleMatrix.isReserved(dataCells.get(bitIndex)[0], dataCells.get(bitIndex)[1])) {
                        bitIndex++;
                    }
                    b = (byte) ((b << 1) | (m[dataCells.get(bitIndex)[0]][dataCells.get(bitIndex)[1]] ? 1 : 0));
                }
                payload[i] = b;
            }
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}