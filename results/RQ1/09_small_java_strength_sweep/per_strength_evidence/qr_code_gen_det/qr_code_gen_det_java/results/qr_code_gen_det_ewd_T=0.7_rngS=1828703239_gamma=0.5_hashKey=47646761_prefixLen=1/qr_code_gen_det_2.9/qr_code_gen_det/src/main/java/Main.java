
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[][] matrix = matrixModule.newMatrix(21);

        // Encode payload
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Reserve finder zones and place finder patterns
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);

        // Write bits to matrix
        matrixModule.writeBits(matrix, bits);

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
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    static class BitEncoder {
        private static final int CHECKSUM_SIZE = 1;

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            int bitLength = packet.length * 8;
            boolean[] bits = new boolean[bitLength];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                byte byteValue = 0;
                for (int j = 0; j < 8; j++) {
                    byteValue |= (bits[i + j] ? 1 : 0) << (7 - j);
                }
                bytes[i / 8] = byteValue;
            }
            return bytes;
        }

        private byte calculateChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum & 0xFF);
        }
    }

    static class ModuleMatrix {
        private static final int SIZE = 21;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int x = 0 + j;
                    int y = 0 + i;
                    if (isInBounds(x, y, SIZE)) m[y][x] = true;

                    x = SIZE - 8 + j;
                    y = 0 + i;
                    if (isInBounds(x, y, SIZE)) m[y][x] = true;

                    x = 0 + j;
                    y = SIZE - 8 + i;
                    if (isInBounds(x, y, SIZE)) m[y][x] = true;
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, SIZE - 7);
            finderPattern.apply(m, SIZE - 7, 0);
        }

        List<int[]> dataCellsOrder(int size) {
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

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Requested bits exceed available capacity");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int x = 0 + j;
                    int y = 0 + i;
                    if (isInBounds(x, y, SIZE) && Math.abs(row - y) <= 8 && Math.abs(col - x) <= 8) return true;

                    x = SIZE - 8 + j;
                    y = 0 + i;
                    if (isInBounds(x, y, SIZE) && Math.abs(row - y) <= 8 && Math.abs(col - x) <= 8) return true;

                    x = 0 + j;
                    y = SIZE - 8 + i;
                    if (isInBounds(x, y, SIZE) && Math.abs(row - y) <= 8 && Math.abs(col - x) <= 8) return true;
                }
            }
            return false;
        }

        private boolean isInBounds(int x, int y, int size) {
            return x >= 0 && x < size && y >= 0 && y < size;
        }
    }

    static class FinderPattern {
        private static final int SIZE = 7;
        private static final boolean[][] TEMPLATE = {
            {true,  true,  true,  true,  true,  true,  true },
            {true,  false, false, false, false, false, true },
            {true,  false,  true,  true,  true,  false, true },
            {true,  false,  true,  false,  true,  false, true },
            {true,  false,  true,  true,  true,  false, true },
            {true,  false, false, false, false, false, true },
            {true,  true,  true,  true,  true,  true,  true },
        };

        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    int x = col + j;
                    int y = row + i;
                    if (isInBounds(x, y, ModuleMatrix.SIZE)) m[y][x] = TEMPLATE[i][j];
                }
            }
            // Apply quiet zone
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int x = col - 1 + j;
                    int y = row - 1 + i;
                    if (isInBounds(x, y, ModuleMatrix.SIZE) && (Math.abs(y - row) >= 8 || Math.abs(x - col) >= 8)) m[y][x] = false;
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    int x = col + j;
                    int y = row + i;
                    if (isInBounds(x, y, ModuleMatrix.SIZE) && m[y][x] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            // Validate quiet zone
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int x = col - 1 + j;
                    int y = row - 1 + i;
                    if (isInBounds(x, y, ModuleMatrix.SIZE) && (Math.abs(y - row) >= 8 || Math.abs(x - col) >= 8) && m[y][x] != false) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    int x = col - 1 + j;
                    int y = row - 1 + i;
                    if (isInBounds(x, y, ModuleMatrix.SIZE) && (Math.abs(y - row) >= 8 || Math.abs(x - col) >= 8)) {
                        cells.add(new int[]{y, x});
                    }
                }
            }
            return cells;
        }

        private boolean isInBounds(int x, int y, int size) {
            return x >= 0 && x < size && y >= 0 && y < size;
        }
    }

    static class Renderer {
        private static final char BLACK_CHAR = '#';
        private static final char WHITE_CHAR = '.';
        private static final char NEW_LINE = '\n';

        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    sb.append(m[r][c] ? BLACK_CHAR : WHITE_CHAR);
                }
                sb.append(NEW_LINE);
            }
            return sb.toString();
        }
    }

    static class Validator {
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();
        private static final FinderPattern FINDER_PATTERN = new FinderPattern();

        boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                && checkFindersAndQuietZones(m)
                && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            int[][] positions = {{0, 0}, {0, ModuleMatrix.SIZE - FinderPattern.SIZE}, {ModuleMatrix.SIZE - FinderPattern.SIZE, 0}};
            for (int[] pos : positions) {
                if (!FINDER_PATTERN.validate(m, pos[0], pos[1])) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            BitEncoder encoder = new BitEncoder();
            int bitCount = ModuleMatrix.SIZE * ModuleMatrix.SIZE - MODULE_MATRIX.dataCellsOrder(ModuleMatrix.SIZE).size();
            if (bitCount < encoder.CHECKSUM_SIZE + 1) {
                return false;
            }
            boolean[] bits = MODULE_MATRIX.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE - encoder.CHECKSUM_SIZE);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < encoder.CHECKSUM_SIZE + 1) {
                return false;
            }
            int expectedLength = bytes[0];
            int actualLength = bytes.length - encoder.CHECKSUM_SIZE;
            if (expectedLength != actualLength) {
                return false;
            }
            byte checksum = bytes[bytes.length - encoder.CHECKSUM_SIZE];
            byte calculatedChecksum = encoder.calculateChecksum(Arrays.copyOf(bytes, bytes.length - encoder.CHECKSUM_SIZE));
            return checksum == calculatedChecksum;
        }
    }

    static class Detector {
        private static final BitEncoder ENCODER = new BitEncoder();
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();

        String decode(boolean[][] m) {
            int bitCount = ModuleMatrix.SIZE * ModuleMatrix.SIZE - MODULE_MATRIX.dataCellsOrder(ModuleMatrix.SIZE).size();
            if (bitCount < ENCODER.CHECKSUM_SIZE + 1) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = MODULE_MATRIX.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE - ENCODER.CHECKSUM_SIZE);
            byte[] bytes = ENCODER.fromBitsToBytes(bits);
            if (bytes.length < ENCODER.CHECKSUM_SIZE + 1) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            int expectedLength = bytes[0];
            int actualLength = bytes.length - ENCODER.CHECKSUM_SIZE;
            if (expectedLength != actualLength) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            byte checksum = bytes[bytes.length - ENCODER.CHECKSUM_SIZE];
            byte calculatedChecksum = ENCODER.calculateChecksum(Arrays.copyOf(bytes, bytes.length - ENCODER.CHECKSUM_SIZE));
            if (checksum != calculatedChecksum) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            return new String(bytes, 1, expectedLength, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}