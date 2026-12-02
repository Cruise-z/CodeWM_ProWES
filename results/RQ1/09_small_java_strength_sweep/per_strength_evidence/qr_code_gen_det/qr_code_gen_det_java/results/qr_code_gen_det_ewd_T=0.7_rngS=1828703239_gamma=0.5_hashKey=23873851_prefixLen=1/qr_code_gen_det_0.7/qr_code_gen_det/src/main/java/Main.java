import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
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
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = calculateChecksum(payload);
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int FINDER_SIZE = 7;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int x = -QUIET_ZONE_SIZE; x <= FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
            for (int y = -QUIET_ZONE_SIZE; y <= FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                int[] topLeft = {0, 0};
                int[] topRight = {0, SIZE - FINDER_SIZE - 1};
                int[] bottomLeft = {SIZE - FINDER_SIZE - 1, 0};

                if (isWithinBounds(topLeft[0] + x, topLeft[1] + y)) {
                    m[topLeft[0] + x][topLeft[1] + y] = false;
                }
                if (isWithinBounds(topRight[0] + x, topRight[1] + y)) {
                    m[topRight[0] + x][topRight[1] + y] = false;
                }
                if (isWithinBounds(bottomLeft[0] + x, bottomLeft[1] + y)) {
                    m[bottomLeft[0] + x][bottomLeft[1] + y] = false;
                }
            }
        }
    }

    private boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, SIZE - FINDER_SIZE - 1);
        finderPattern.apply(m, SIZE - FINDER_SIZE - 1, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReservedCell(row, col)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        int[] topLeft = {0, 0};
        int[] topRight = {0, SIZE - FINDER_SIZE - 1};
        int[] bottomLeft = {SIZE - FINDER_SIZE - 1, 0};

        return isWithinFinderPattern(row, col, topLeft) ||
               isWithinFinderPattern(row, col, topRight) ||
               isWithinFinderPattern(row, col, bottomLeft) ||
               isWithinQuietZone(row, col, topLeft) ||
               isWithinQuietZone(row, col, topRight) ||
               isWithinQuietZone(row, col, bottomLeft);
    }

    private boolean isWithinFinderPattern(int row, int col, int[] center) {
        return Math.abs(row - center[0]) <= FINDER_SIZE / 2 &&
               Math.abs(col - center[1]) <= FINDER_SIZE / 2;
    }

    private boolean isWithinQuietZone(int row, int col, int[] center) {
        return Math.abs(row - center[0]) <= FINDER_SIZE / 2 + QUIET_ZONE_SIZE &&
               Math.abs(col - center[1]) <= FINDER_SIZE / 2 + QUIET_ZONE_SIZE;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        applyTemplate(m, row, col, true, new int[][]{
            {0, 0}, {0, 1}, {0, 2}, {0, 3}, {0, 4}, {0, 5}, {0, 6},
            {1, 0}, {1, 6},
            {2, 0}, {2, 6},
            {3, 0}, {3, 3}, {3, 6},
            {4, 0}, {4, 6},
            {5, 0}, {5, 6},
            {6, 0}, {6, 1}, {6, 2}, {6, 3}, {6, 4}, {6, 5}, {6, 6}
        });
        applyTemplate(m, row + 1, col + 1, false, new int[][]{
            {0, 0}, {0, 1}, {0, 2},
            {1, 0}, {1, 2},
            {2, 0}, {2, 1}, {2, 2}
        });
        m[row + 3][col + 3] = true;
    }

    private void applyTemplate(boolean[][] m, int row, int col, boolean value, int[][] positions) {
        for (int[] pos : positions) {
            int r = row + pos[0];
            int c = col + pos[1];
            if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                m[r][c] = value;
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        return validateTemplate(m, row, col, true, new int[][]{
            {0, 0}, {0, 1}, {0, 2}, {0, 3}, {0, 4}, {0, 5}, {0, 6},
            {1, 0}, {1, 6},
            {2, 0}, {2, 6},
            {3, 0}, {3, 3}, {3, 6},
            {4, 0}, {4, 6},
            {5, 0}, {5, 6},
            {6, 0}, {6, 1}, {6, 2}, {6, 3}, {6, 4}, {6, 5}, {6, 6}
        }) && !validateTemplate(m, row + 1, col + 1, false, new int[][]{
            {0, 0}, {0, 1}, {0, 2},
            {1, 0}, {1, 2},
            {2, 0}, {2, 1}, {2, 2}
        });
    }

    private boolean validateTemplate(boolean[][] m, int row, int col, boolean value, int[][] positions) {
        for (int[] pos : positions) {
            int r = row + pos[0];
            int c = col + pos[1];
            if (r < 0 || r >= m.length || c < 0 || c >= m[r].length || m[r][c] != value) {
                return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + SIZE; r++) {
            for (int c = col - 1; c <= col + SIZE; c++) {
                if (r < 0 || r >= ModuleMatrix.SIZE || c < 0 || c >= ModuleMatrix.SIZE) {
                    continue;
                }
                if ((r < row || r > row + SIZE - 1 || c < col || c > col + SIZE - 1) && m[r][c]) {
                    return null; // Invalid quiet zone
                }
                if ((r < row || r > row + SIZE - 1 || c < col || c > col + SIZE - 1)) {
                    quietZone.add(new int[]{r, c});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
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

class Validator {
    private static final int SIZE = 21;
    private static final int HEADER_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && m[0].length == SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, SIZE - FinderPattern.SIZE - 1) &&
               finderPattern.validate(m, SIZE - FinderPattern.SIZE - 1, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        List<int[]> dataOrder = matrixModule.dataCellsOrder(SIZE);
        int bitCount = (HEADER_SIZE + CHECKSUM_SIZE) * 8;
        if (dataOrder.size() < bitCount) {
            return false;
        }

        boolean[] bits = matrixModule.readBits(m, bitCount);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int expectedLength = bytes[0] & 0xFF;
        int expectedChecksum = bytes[bytes.length - 1] & 0xFF;
        byte[] payload = new byte[expectedLength];
        System.arraycopy(bytes, 1, payload, 0, expectedLength);

        int actualChecksum = encoder.calculateChecksum(payload);
        return expectedLength <= payload.length && expectedChecksum == actualChecksum;
    }
}

class Detector {
    private static final int HEADER_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        List<int[]> dataOrder = matrixModule.dataCellsOrder(ModuleMatrix.SIZE);
        int bitCount = (HEADER_SIZE + CHECKSUM_SIZE) * 8;
        boolean[] bits = matrixModule.readBits(m, bitCount);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int payloadLength = bytes[0] & 0xFF;
        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);

        int checksum = bytes[bytes.length - 1] & 0xFF;
        if (checksum != encoder.calculateChecksum(payload)) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}