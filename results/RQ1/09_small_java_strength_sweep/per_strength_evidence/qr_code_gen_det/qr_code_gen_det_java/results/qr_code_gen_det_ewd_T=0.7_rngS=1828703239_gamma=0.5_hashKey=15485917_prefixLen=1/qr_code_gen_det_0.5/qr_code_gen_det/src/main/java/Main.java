import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure all operations are deterministic and side-effect-free
        if (!isValid || !detectedPayload.equals(fixture)) {
            throw new IllegalStateException("QR Code operations failed validation or detection.");
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload == null || payload.length() > 255) {
            throw new IllegalArgumentException("Payload must be non-null and no longer than 255 characters.");
        }

        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixHelper = new ModuleMatrix();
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
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            int index = 0;
            for (byte b : packet) {
                for (int i = 7; i >= 0; i--) {
                    bits[index++] = ((b >> i) & 1) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        b |= 1 << (7 - j);
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;
        private static final int[] FINDER_PATTERN_POSITIONS = {0, 14};

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int pos : FINDER_PATTERN_POSITIONS) {
                for (int i = -1; i <= 7; i++) {
                    for (int j = -1; j <= 7; j++) {
                        if (pos + i >= 0 && pos + i < MATRIX_SIZE && pos + j >= 0 && pos + j < MATRIX_SIZE) {
                            m[pos + i][pos + j] = true;
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finder = new FinderPattern();
            for (int x : FINDER_PATTERN_POSITIONS) {
                for (int y : FINDER_PATTERN_POSITIONS) {
                    finder.apply(m, x, y);
                }
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        private boolean isReservedCell(int row, int col) {
            for (int pos : FINDER_PATTERN_POSITIONS) {
                if (Math.abs(row - pos) <= 7 && Math.abs(col - pos) <= 7) {
                    return true;
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix.");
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
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < ModuleMatrix.MATRIX_SIZE && c >= 0 && c < ModuleMatrix.MATRIX_SIZE) {
                        m[r][c] = isFinderCell(i + QUIET_ZONE, j + QUIET_ZONE);
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r < 0 || r >= ModuleMatrix.MATRIX_SIZE || c < 0 || c >= ModuleMatrix.MATRIX_SIZE) {
                        return false;
                    }
                    if (m[r][c] != isFinderCell(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean isFinderCell(int i, int j) {
            if (i >= 0 && i < SIZE && j >= 0 && j < SIZE) {
                if (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) {
                    return true; // Outer border
                }
                if (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) {
                    return false; // Inner ring
                }
                if (i == 2 || i == SIZE - 3 || j == 2 || j == SIZE - 3) {
                    return true; // Inner core
                }
                if (i == 3 && j == 3) {
                    return false; // Center dot
                }
            }
            return false;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietCells = new ArrayList<>();
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    if ((i <= -1 || i >= SIZE) && (j <= -1 || j >= SIZE)) {
                        quietCells.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietCells;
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
            return sb.toString().trim();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finder = new FinderPattern();
            for (int pos : ModuleMatrix.FINDER_PATTERN_POSITIONS) {
                if (!finder.validate(m, pos, pos)) {
                    return false;
                }
                for (int[] qz : finder.quietZoneCells(pos, pos)) {
                    if (qz[0] >= 0 && qz[0] < ModuleMatrix.MATRIX_SIZE && qz[1] >= 0 && qz[1] < ModuleMatrix.MATRIX_SIZE && m[qz[0]][qz[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }
            int expectedLength = bytes[0] & 0xFF;
            int checksum = bytes[bytes.length - 1] & 0xFF;
            int calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i] & 0xFF;
            }
            calculatedChecksum %= 256;

            return expectedLength == bytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid QR Code matrix.");
            }

            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                throw new IllegalArgumentException("Corrupted QR Code matrix.");
            }

            int length = bytes[0] & 0xFF;
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}