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
                int x = corners[i * 2], y = corners[i * 2 + 1];
                for (int row = -1; row <= 7; row++) {
                    for (int col = -1; col <= 7; col++) {
                        if (x + row >= 0 && x + row < MATRIX_SIZE && y + col >= 0 && y + col < MATRIX_SIZE) {
                            m[x + row][y + col] = true;
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            int[] corners = {0, 0, 0, 14, 14, 0};
            for (int i = 0; i < 3; i++) {
                int x = corners[i * 2], y = corners[i * 2 + 1];
                pattern.apply(m, x, y);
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

            FinderPattern pattern = new FinderPattern();
            int[] corners = {0, 0, 0, 14, 14, 0};
            for (int i = 0; i < 3; i++) {
                int x = corners[i * 2], y = corners[i * 2 + 1];
                quietZone.addAll(pattern.quietZoneCells(x, y));
            }

            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (isReserved(row, col, quietZone)) {
                        continue;
                    }
                    cells.add(new int[]{row, col});
                }
            }

            return cells;
        }

        private boolean isReserved(int row, int col, List<int[]> quietZone) {
            if ((row < 7 && col < 7) || (row < 7 && col >= size - 7) || (row >= size - 7 && col < 7)) {
                return true;
            }
            for (int[] cell : quietZone) {
                if (cell[0] == row && cell[1] == col) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // Draw the 7x7 outer black border
            for (int r = row - 3; r <= row + 3; r++) {
                for (int c = col - 3; c <= col + 3; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        m[r][c] = true;
                    }
                }
            }

            // Draw the 5x5 inner white ring
            for (int r = row - 2; r <= row + 2; r++) {
                for (int c = col - 2; c <= col + 2; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        m[r][c] = false;
                    }
                }
            }

            // Draw the 3x3 black core
            for (int r = row - 1; r <= row + 1; r++) {
                for (int c = col - 1; c <= col + 1; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        m[r][c] = true;
                    }
                }
            }

            // Draw the 1x1 white center
            if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                m[row][col] = false;
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 outer black border
            for (int r = row - 3; r <= row + 3; r++) {
                for (int c = col - 3; c <= col + 3; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        if ((r < row - 2 || r > row + 2 || c < col - 2 || c > col + 2) != m[r][c]) {
                            return false;
                        }
                    }
                }
            }

            // Validate the 3x3 black core
            for (int r = row - 1; r <= row + 1; r++) {
                for (int c = col - 1; c <= col + 1; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        if (!m[r][c]) {
                            return false;
                        }
                    }
                }
            }

            // Validate the 1x1 white center
            if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                return !m[row][col];
            }

            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 4; r <= row + 4; r++) {
                for (int c = col - 4; c <= col + 4; c++) {
                    if (r < row - 3 || r > row + 3 || c < col - 3 || c > col + 3) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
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
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            int[] corners = {0, 0, 0, 14, 14, 0};
            for (int i = 0; i < 3; i++) {
                int x = corners[i * 2], y = corners[i * 2 + 1];
                if (!pattern.validate(m, x, y)) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            boolean[] bits = matrixGenerator.readBits(m, PAYLOAD_MAX_LENGTH * 8 + 2 * 8);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes[0] != bytes.length - 2) {
                return false;
            }
            return encoder.computeChecksum(java.util.Arrays.copyOfRange(bytes, 1, bytes.length - 1)) == bytes[bytes.length - 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            boolean[] bits = matrixGenerator.readBits(m, PAYLOAD_MAX_LENGTH * 8 + 2 * 8);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            return new String(java.util.Arrays.copyOfRange(bytes, 1, bytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}