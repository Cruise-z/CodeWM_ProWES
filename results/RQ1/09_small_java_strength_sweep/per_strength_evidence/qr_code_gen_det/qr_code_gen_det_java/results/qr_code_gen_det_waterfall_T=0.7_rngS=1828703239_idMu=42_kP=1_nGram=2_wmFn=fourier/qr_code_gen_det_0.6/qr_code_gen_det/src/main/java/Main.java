import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixBuilder = new ModuleMatrix();
        boolean[][] matrix = matrixBuilder.newMatrix(21);
        matrixBuilder.reserveFinderZones(matrix);
        matrixBuilder.placeFinderPatterns(matrix);
        matrixBuilder.writeBits(matrix, bits);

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
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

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
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_PATTERN_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        for (boolean[] row : matrix) {
            java.util.Arrays.fill(row, false);
        }
        return matrix;
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int x = 0; x < FINDER_PATTERN_SIZE; x++) {
            for (int y = 0; y < FINDER_PATTERN_SIZE; y++) {
                setIfInBounds(m, x, y, true);
                setIfInBounds(m, x, MATRIX_SIZE - FINDER_PATTERN_SIZE + y, true);
                setIfInBounds(m, MATRIX_SIZE - FINDER_PATTERN_SIZE + x, y, true);
            }
        }
        addQuietZone(m, 0, 0);
        addQuietZone(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE);
        addQuietZone(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
    }

    private void setIfInBounds(boolean[][] m, int x, int y, boolean value) {
        if (x >= 0 && x < MATRIX_SIZE && y >= 0 && y < MATRIX_SIZE) {
            m[x][y] = value;
        }
    }

    private void addQuietZone(boolean[][] m, int startX, int startY) {
        for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; dx++) {
            for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; dy++) {
                if ((dx < 0 || dx >= FINDER_PATTERN_SIZE || dy < 0 || dy >= FINDER_PATTERN_SIZE)
                        && (startX + dx >= 0 && startX + dx < MATRIX_SIZE && startY + dy >= 0 && startY + dy < MATRIX_SIZE)) {
                    m[startX + dx][startY + dy] = false;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE);
        pattern.apply(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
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

    private boolean isReserved(int x, int y) {
        return isFinderPattern(x, y) || isQuietZone(x, y);
    }

    private boolean isFinderPattern(int x, int y) {
        return isInBounds(x, y, 0, 0) || isInBounds(x, y, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE)
                || isInBounds(x, y, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
    }

    private boolean isQuietZone(int x, int y) {
        return isInBounds(x, y, -QUIET_ZONE_SIZE, -QUIET_ZONE_SIZE, FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)
                || isInBounds(x, y, -QUIET_ZONE_SIZE, MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE, FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)
                || isInBounds(x, y, MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE, -QUIET_ZONE_SIZE, FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE);
    }

    private boolean isInBounds(int x, int y, int startX, int startY, int size) {
        return x >= startX && x < startX + size && y >= startY && y < startY + size;
    }

    private boolean isInBounds(int x, int y, int startX, int startY) {
        return isInBounds(x, y, startX, startY, FINDER_PATTERN_SIZE);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int INNER_WHITE_RING_SIZE = 5;
    private static final int INNER_BLACK_CORE_SIZE = 3;

    public void apply(boolean[][] m, int row, int col) {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                boolean value = (x == 0 || x == SIZE - 1 || y == 0 || y == SIZE - 1) ||
                                (x >= 2 && x <= 4 && y >= 2 && y <= 4) ||
                                (x >= 1 && x <= 5 && y >= 1 && y <= 5);
                m[row + x][col + y] = value;
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                boolean expected = (x == 0 || x == SIZE - 1 || y == 0 || y == SIZE - 1) ||
                                  (x >= 2 && x <= 4 && y >= 2 && y <= 4) ||
                                  (x >= 1 && x <= 5 && y >= 1 && y <= 5);
                if (m[row + x][col + y] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int x = -1; x <= SIZE; x++) {
            for (int y = -1; y <= SIZE; y++) {
                if ((x < 0 || x >= SIZE || y < 0 || y >= SIZE) &&
                    row + x >= 0 && row + x < ModuleMatrix.MATRIX_SIZE &&
                    col + y >= 0 && col + y < ModuleMatrix.MATRIX_SIZE) {
                    quietZone.add(new int[]{row + x, col + y});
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
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(m, 0, 0) &&
               pattern.validate(m, 0, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_PATTERN_SIZE) &&
               pattern.validate(m, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_PATTERN_SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixBuilder = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixBuilder.readBits(m, 16);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte checksum = bytes[length + 1];

        byte calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            calculatedChecksum += bytes[i + 1];
        }
        calculatedChecksum %= 256;

        return length <= ModuleMatrix.MATRIX_SIZE * ModuleMatrix.MATRIX_SIZE / 8 - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix matrixBuilder = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        boolean[] bits = matrixBuilder.readBits(m, 16);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}