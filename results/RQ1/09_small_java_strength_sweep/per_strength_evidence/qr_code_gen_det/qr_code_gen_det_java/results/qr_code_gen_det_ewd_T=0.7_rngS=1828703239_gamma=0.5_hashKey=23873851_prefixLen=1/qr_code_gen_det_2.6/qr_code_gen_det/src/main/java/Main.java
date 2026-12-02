import java.util.ArrayList;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = (MATRIX_SIZE * MATRIX_SIZE) / 8 - 2; // 2 for header and checksum

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output or IO side effects
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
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
                throw new IllegalArgumentException("Payload exceeds maximum capacity");
            }

            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            checksum %= 256;

            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = (byte) checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            int index = 0;
            for (byte b : packet) {
                for (int i = 7; i >= 0; i--) {
                    bits[index++] = ((b >> i) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bit array length must be multiple of 8");
            }

            byte[] bytes = new byte[bits.length / 8];
            int index = 0;
            for (int i = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b <<= 1;
                    if (bits[index++]) {
                        b |= 1;
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            reserveZone(m, 0, 0);
            reserveZone(m, 0, 14);
            reserveZone(m, 14, 0);
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, 14);
            pattern.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bits.length) {
                throw new IllegalArgumentException("Insufficient data cells for given bits");
            }

            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bitCount) {
                throw new IllegalArgumentException("Insufficient data cells for given bit count");
            }

            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private void reserveZone(boolean[][] m, int rowStart, int colStart) {
            for (int row = rowStart - 2; row <= rowStart + 8; row++) {
                for (int col = colStart - 2; col <= colStart + 8; col++) {
                    if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                        m[row][col] = true;
                    }
                }
            }
        }

        private boolean isReserved(int row, int col) {
            return (row < 7 && col < 7) || (row < 7 && col >= MATRIX_SIZE - 7) || (row >= MATRIX_SIZE - 7 && col < 7);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            int[] sizes = {7, 5, 3, 1};
            int[] colors = {1, 0, 1, 0};

            for (int i = 0; i < sizes.length; i++) {
                int halfSize = sizes[i] / 2;
                int color = colors[i];
                for (int r = row - halfSize; r <= row + halfSize; r++) {
                    for (int c = col - halfSize; c <= col + halfSize; c++) {
                        if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                            m[r][c] = (color == 1);
                        }
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            int[] sizes = {7, 5, 3, 1};
            int[] colors = {1, 0, 1, 0};

            for (int i = 0; i < sizes.length; i++) {
                int halfSize = sizes[i] / 2;
                int color = colors[i];
                for (int r = row - halfSize; r <= row + halfSize; r++) {
                    for (int c = col - halfSize; c <= col + halfSize; c++) {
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
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 2; r <= row + 8; r++) {
                for (int c = col - 2; c <= col + 8; c++) {
                    if (row - 7 <= r && r < row + 7 && col - 7 <= c && c < col + 7) {
                        continue;
                    }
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 3, 3) &&
                   pattern.validate(m, 3, MATRIX_SIZE - 4) &&
                   pattern.validate(m, MATRIX_SIZE - 4, 3) &&
                   isQuietZoneValid(m, 3, 3) &&
                   isQuietZoneValid(m, 3, MATRIX_SIZE - 4) &&
                   isQuietZoneValid(m, MATRIX_SIZE - 4, 3);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            List<int[]> cells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
            int bitCount = (cells.size() / 8) * 8; // Full bytes only
            if (bitCount < 2) {
                return false;
            }

            boolean[] bits = matrixGenerator.readBits(m, bitCount);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int expectedLength = bytes[0] & 0xFF;
            if (expectedLength != bytes.length - 2) {
                return false;
            }

            int calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += (bytes[i] & 0xFF);
            }
            calculatedChecksum %= 256;

            int checksum = bytes[bytes.length - 1] & 0xFF;
            return calculatedChecksum == checksum;
        }

        private boolean isQuietZoneValid(boolean[][] m, int row, int col) {
            FinderPattern pattern = new FinderPattern();
            List<int[]> quietZone = pattern.quietZoneCells(row, col);
            for (int[] cell : quietZone) {
                int r = cell[0];
                int c = cell[1];
                if (m[r][c]) {
                    return false;
                }
            }
            return true;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            List<int[]> cells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
            int bitCount = (cells.size() / 8) * 8; // Full bytes only
            if (bitCount < 2) {
                throw new IllegalArgumentException("Insufficient data cells for header and checksum");
            }

            boolean[] bits = matrixGenerator.readBits(m, bitCount);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            if (length != bytes.length - 2) {
                throw new IllegalArgumentException("Header length mismatch");
            }

            int calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += (bytes[i] & 0xFF);
            }
            calculatedChecksum %= 256;

            int checksum = bytes[bytes.length - 1] & 0xFF;
            if (calculatedChecksum != checksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}