import java.util.ArrayList;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = (MATRIX_SIZE * MATRIX_SIZE) / 8 - 2; // 2 for header and checksum

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure everything works as expected
        assert ascii != null;
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixGenerator = new ModuleMatrix();
        boolean[][] matrix = matrixGenerator.newMatrix(MATRIX_SIZE);
        matrixGenerator.reserveFinderZones(matrix);
        matrixGenerator.placeFinderPatterns(matrix);
        matrixGenerator.writeBits(matrix, bits);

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
        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > PAYLOAD_MAX_LENGTH) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }

            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = computeChecksum(payload);
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            int index = 0;
            for (byte b : packet) {
                for (int i = 7; i >= 0; i--) {
                    bits[index++] = (b & (1 << i)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            int index = 0;
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[index++]) {
                        bytes[i] |= 1 << (7 - j);
                    }
                }
            }
            return bytes;
        }

        private byte computeChecksum(byte[] data) {
            int checksum = 0;
            for (byte b : data) {
                checksum += (int) b & 0xFF;
            }
            return (byte) (checksum % 256);
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            int[] corners = {0, 0, 0, 14, 14, 0};
            for (int i = 0; i < 3; i++) {
                int row = corners[i * 2];
                int col = corners[i * 2 + 1];
                for (int r = row - 1; r <= row + 7; r++) {
                    for (int c = col - 1; c <= col + 7; c++) {
                        if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                            m[r][c] = true;
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            int[] corners = {0, 0, 0, 14, 14, 0};
            for (int i = 0; i < 3; i++) {
                int row = corners[i * 2];
                int col = corners[i * 2 + 1];
                pattern.apply(m, row, col);
            }
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
            int bitIndex = 0;
            for (int[] cell : dataCells) {
                if (bitIndex < bits.length) {
                    m[cell[0]][cell[1]] = bits[bitIndex++];
                } else {
                    break;
                }
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            int bitIndex = 0;
            for (int[] cell : dataCells) {
                if (bitIndex < bitCount) {
                    bits[bitIndex++] = m[cell[0]][cell[1]];
                } else {
                    break;
                }
            }
            return bits;
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            List<int[]> quietZone = new ArrayList<>();

            // Reserve finder quiet zones
            quietZone.addAll(new FinderPattern().quietZoneCells(0, 0));
            quietZone.addAll(new FinderPattern().quietZoneCells(0, 14));
            quietZone.addAll(new FinderPattern().quietZoneCells(14, 0));

            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    int[] cell = {row, col};
                    if (row == 6 && (col < 7 || col > 14) || // Horizontal alignment patterns
                        col == 6 && (row < 7 || row > 14) || // Vertical alignment patterns
                        quietZone.contains(cell)) {
                        continue;
                    }
                    cells.add(cell);
                }
            }
            return cells;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            int[][] template = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
            };
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (row + r < MATRIX_SIZE && col + c < MATRIX_SIZE) {
                        m[row + r][col + c] = template[r][c] == 1;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            int[][] template = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
            };
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (row + r < MATRIX_SIZE && col + c < MATRIX_SIZE) {
                        if (m[row + r][col + c] != (template[r][c] == 1)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 2; r <= row + 8; r++) {
                for (int c = col - 2; c <= col + 8; c++) {
                    if (r < row || r > row + 6 || c < col || c > col + 6) {
                        if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                            quietZone.add(new int[]{r, c});
                        }
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < MATRIX_SIZE; row++) {
                for (int col = 0; col < MATRIX_SIZE; col++) {
                    sb.append(m[row][col] ? '#' : '.');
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
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 0, 0) &&
                   pattern.validate(m, 0, 14) &&
                   pattern.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            List<int[]> dataCells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = matrixGenerator.readBits(m, 256); // Read enough bits for header and payload
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int payloadLength = bytes[0] & 0xFF;
            int checksumIndex = 1 + payloadLength;
            if (checksumIndex + 1 >= bytes.length) {
                return false;
            }
            byte calculatedChecksum = encoder.computeChecksum(java.util.Arrays.copyOfRange(bytes, 1, checksumIndex + 1));
            return calculatedChecksum == bytes[checksumIndex + 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            List<int[]> dataCells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = matrixGenerator.readBits(m, 256); // Read enough bits for header and payload
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            int payloadLength = bytes[0] & 0xFF;
            int checksumIndex = 1 + payloadLength;
            if (checksumIndex + 1 >= bytes.length) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            byte calculatedChecksum = encoder.computeChecksum(java.util.Arrays.copyOfRange(bytes, 1, checksumIndex + 1));
            if (calculatedChecksum != bytes[checksumIndex + 1]) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(java.util.Arrays.copyOfRange(bytes, 1, checksumIndex + 1), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}