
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
                        order.add(new int[]{y, x});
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
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int row, int col) {
            return isWithinBox(row, col, 0, 0) || isWithinBox(row, col, 0, MATRIX_SIZE - 7) || isWithinBox(row, col, MATRIX_SIZE - 7, 0);
        }

        private boolean isWithinBox(int row, int col, int topLeftRow, int topLeftCol) {
            return row >= topLeftRow && row < topLeftRow + 7 && col >= topLeftCol && col < topLeftCol + 7;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    if (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) {
                        m[row + i][col + j] = true;
                    } else if (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) {
                        m[row + i][col + j] = false;
                    } else if (i == 2 || i == SIZE - 3 || j == 2 || j == SIZE - 3) {
                        m[row + i][col + j] = true;
                    } else if (i == 3 && j == 3) {
                        m[row + i][col + j] = false;
                    }
                }
            }
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    if ((row + i < 0 || row + i >= ModuleMatrix.MATRIX_SIZE || col + j < 0 || col + j >= ModuleMatrix.MATRIX_SIZE)
                            || (Math.abs(i) <= QUIET_ZONE && Math.abs(j) <= QUIET_ZONE)) {
                        continue;
                    }
                    m[row + i][col + j] = false;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    if (((i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) && !m[row + i][col + j])
                            || ((i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) && m[row + i][col + j])
                            || ((i == 2 || i == SIZE - 3 || j == 2 || j == SIZE - 3) && !m[row + i][col + j])
                            || ((i == 3 && j == 3) && m[row + i][col + j])) {
                        return false;
                    }
                }
            }
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    if ((row + i < 0 || row + i >= ModuleMatrix.MATRIX_SIZE || col + j < 0 || col + j >= ModuleMatrix.MATRIX_SIZE)
                            || (Math.abs(i) <= QUIET_ZONE && Math.abs(j) <= QUIET_ZONE)) {
                        continue;
                    }
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    if (Math.abs(i) <= QUIET_ZONE && Math.abs(j) <= QUIET_ZONE) {
                        cells.add(new int[]{row + i, col + j});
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

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) && fp.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            int headerSize = 1;
            int checksumSize = 1;
            int bitCount = order.size() - headerSize - checksumSize;
            boolean[] headerBits = new boolean[headerSize];
            boolean[] payloadBits = new boolean[bitCount];
            boolean[] checksumBits = new boolean[checksumSize];

            for (int i = 0; i < headerBits.length; i++) {
                int[] cell = order.get(i);
                headerBits[i] = m[cell[0]][cell[1]];
            }
            for (int i = 0; i < payloadBits.length; i++) {
                int[] cell = order.get(headerBits.length + i);
                payloadBits[i] = m[cell[0]][cell[1]];
            }
            for (int i = 0; i < checksumBits.length; i++) {
                int[] cell = order.get(headerBits.length + payloadBits.length + i);
                checksumBits[i] = m[cell[0]][cell[1]];
            }

            byte header = (byte) BitEncoder.fromBitsToBytes(headerBits)[0];
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
            byte expectedChecksum = (byte) BitEncoder.fromBitsToBytes(checksumBits)[0];
            byte computedChecksum = new BitEncoder().computeChecksum(payloadBytes);

            return header == payloadBytes.length && expectedChecksum == computedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            int headerSize = 1;
            int checksumSize = 1;
            int bitCount = order.size() - headerSize - checksumSize;
            boolean[] headerBits = new boolean[headerSize];
            boolean[] payloadBits = new boolean[bitCount];
            boolean[] checksumBits = new boolean[checksumSize];

            for (int i = 0; i < headerBits.length; i++) {
                int[] cell = order.get(i);
                headerBits[i] = m[cell[0]][cell[1]];
            }
            for (int i = 0; i < payloadBits.length; i++) {
                int[] cell = order.get(headerBits.length + i);
                payloadBits[i] = m[cell[0]][cell[1]];
            }
            for (int i = 0; i < checksumBits.length; i++) {
                int[] cell = order.get(headerBits.length + payloadBits.length + i);
                checksumBits[i] = m[cell[0]][cell[1]];
            }

            byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}