import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRendering = renderAscii(matrix);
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
        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixGenerator = new ModuleMatrix();
        boolean[][] matrix = matrixGenerator.newMatrix(21);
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
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            int byteLength = (bits.length + 7) / 8;
            byte[] bytes = new byte[byteLength];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 1 << (7 - (i % 8));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int x = 0; x < SIZE; x++) {
                for (int y = 0; y < SIZE; y++) {
                    if (isReserved(x, y)) {
                        m[x][y] = true;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, 14);
            finderPattern.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int x = 0; x < size; x++) {
                for (int y = 0; y < size; y++) {
                    if (!isReserved(x, y)) {
                        order.add(new int[]{x, y});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity.");
            }

            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReserved(int x, int y) {
            return (x <= 7 && y <= 7) ||
                   (x >= 14 && y <= 7) ||
                   (x <= 7 && y >= 14);
        }
    }

    private static class FinderPattern {
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int x = row - QUIET_ZONE; x <= row + FINDER_SIZE + QUIET_ZONE; x++) {
                for (int y = col - QUIET_ZONE; y <= col + FINDER_SIZE + QUIET_ZONE; y++) {
                    if (x >= 0 && x < m.length && y >= 0 && y < m[0].length) {
                        int dx = x - row;
                        int dy = y - col;
                        if (dx >= 0 && dx < FINDER_SIZE && dy >= 0 && dy < FINDER_SIZE) {
                            m[x][y] = !((dx == 1 || dx == 5) && (dy == 1 || dy == 5)) &&
                                      !((dx == 2 || dx == 4) && (dy == 2 || dy == 4)) &&
                                      !(dx == 3 && dy == 3);
                        } else {
                            m[x][y] = false;
                        }
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int x = row; x < row + FINDER_SIZE; x++) {
                for (int y = col; y < col + FINDER_SIZE; y++) {
                    int dx = x - row;
                    int dy = y - col;
                    boolean expected = !((dx == 1 || dx == 5) && (dy == 1 || dy == 5)) &&
                                        !((dx == 2 || dx == 4) && (dy == 2 || dy == 4)) &&
                                        !(dx == 3 && dy == 3);
                    if (m[x][y] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int x = row - QUIET_ZONE; x <= row + FINDER_SIZE + QUIET_ZONE; x++) {
                for (int y = col - QUIET_ZONE; y <= col + FINDER_SIZE + QUIET_ZONE; y++) {
                    if (x >= 0 && x < ModuleMatrix.SIZE && y >= 0 && y < ModuleMatrix.SIZE) {
                        int dx = x - row;
                        int dy = y - col;
                        if (dx < 0 || dx >= FINDER_SIZE || dy < 0 || dy >= FINDER_SIZE) {
                            quietZone.add(new int[]{x, y});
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) &&
                   finderPattern.validate(m, 0, 14) &&
                   finderPattern.validate(m, 14, 0) &&
                   isQuietZoneClear(m, 0, 0) &&
                   isQuietZoneClear(m, 0, 14) &&
                   isQuietZoneClear(m, 14, 0);
        }

        private boolean isQuietZoneClear(boolean[][] m, int row, int col) {
            FinderPattern finderPattern = new FinderPattern();
            for (int[] pos : finderPattern.quietZoneCells(row, col)) {
                if (m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            int bitCount = m.length * m[0].length - matrixGenerator.dataCellsOrder(m.length).size();
            boolean[] bits = matrixGenerator.readBits(m, bitCount);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }

            int expectedLength = bytes[0] & 0xFF;
            int expectedChecksum = bytes[bytes.length - 1] & 0xFF;
            int calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i] & 0xFF;
            }
            calculatedChecksum %= 256;

            return bytes.length - 2 == expectedLength && expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }

            ModuleMatrix matrixGenerator = new ModuleMatrix();
            int bitCount = matrixGenerator.dataCellsOrder(m.length).size();
            boolean[] bits = matrixGenerator.readBits(m, bitCount);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}