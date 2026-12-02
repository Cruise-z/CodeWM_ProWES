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

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (isReservedCell(r, c)) continue;
                    order.add(new int[]{r, c});
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Not enough space in matrix for data");
            }

            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Requested more bits than available");
            }

            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int row, int col) {
            int[] corners = {0, 0, 0, 14, 14, 0};
            for (int i = 0; i < 3; i++) {
                int r = corners[i * 2];
                int c = corners[i * 2 + 1];
                if (row >= r - 1 && row <= r + 7 && col >= c - 1 && col <= c + 7) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            int[] sizes = {7, 5, 3, 1};
            int[] colors = {1, 0, 1, 0};

            for (int i = 0; i < sizes.length; i++) {
                int size = sizes[i];
                int color = colors[i];
                for (int r = row + 3 - size / 2; r < row + 3 + size / 2 + 1; r++) {
                    for (int c = col + 3 - size / 2; c < col + 3 + size / 2 + 1; c++) {
                        if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                            m[r][c] = (color == 1);
                        }
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            FinderPattern pattern = new FinderPattern();
            int[] sizes = {7, 5, 3, 1};
            int[] colors = {1, 0, 1, 0};

            for (int i = 0; i < sizes.length; i++) {
                int size = sizes[i];
                int color = colors[i];
                for (int r = row + 3 - size / 2; r < row + 3 + size / 2 + 1; r++) {
                    for (int c = col + 3 - size / 2; c < col + 3 + size / 2 + 1; c++) {
                        if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                            if (m[r][c] != (color == 1)) {
                                return false;
                            }
                        } else {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 2; r < row + 9; r++) {
                for (int c = col - 2; c < col + 9; c++) {
                    if ((r < row || r > row + 6 || c < col || c > col + 6) && (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE)) {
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
            for (int r = 0; r < MATRIX_SIZE; r++) {
                for (int c = 0; c < MATRIX_SIZE; c++) {
                    sb.append(m[r][c] ? '#' : '.');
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
            int[] corners = {0, 0, 0, 14, 14, 0};

            for (int i = 0; i < 3; i++) {
                int row = corners[i * 2];
                int col = corners[i * 2 + 1];
                if (!pattern.validate(m, row, col)) {
                    return false;
                }

                List<int[]> quietZone = pattern.quietZoneCells(row, col);
                for (int[] cell : quietZone) {
                    if (m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }

            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
            int bitCount = order.size();
            boolean[] bits = matrixGenerator.readBits(m, bitCount);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }

            int declaredLength = bytes[0] & 0xFF;
            if (declaredLength != bytes.length - 2) {
                return false;
            }

            byte[] payload = new byte[declaredLength];
            System.arraycopy(bytes, 1, payload, 0, declaredLength);
            byte checksum = bytes[bytes.length - 1];

            return checksum == encoder.computeChecksum(payload);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
            int bitCount = order.size();
            boolean[] bits = matrixGenerator.readBits(m, bitCount);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid matrix data");
            }

            int declaredLength = bytes[0] & 0xFF;
            if (declaredLength != bytes.length - 2) {
                throw new IllegalArgumentException("Header length mismatch");
            }

            byte[] payload = new byte[declaredLength];
            System.arraycopy(bytes, 1, payload, 0, declaredLength);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}