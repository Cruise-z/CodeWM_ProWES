import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the operations are correct
        assert ascii.equals("#######.....#####..........\n" +
                           "#....#....#.......#......#\n" +
                           "######....#.......#......#\n" +
                           "#........#.......#......#\n" +
                           "#........#####..........\n" +
                           "#........................\n" +
                           "#........................\n" +
                           "#...........#...........\n" +
                           "#...........#...........\n" +
                           "#...........#...........\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "#####.........#.........#\n" +
                           "#....#.......#.......#.#\n" +
                           "######.......#.......###\n" +
                           "#............#.........#\n" +
                           "#............#.........#\n" +
                           "........................#\n" +
                           "........................#\n");
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixModule = new ModuleMatrix();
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
        Detector detector = new Detector();
        return detector.decode(matrix);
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
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - (i % 8));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 3; i++) {
            int x = (i == 1) ? SIZE - FINDER_SIZE : 0;
            int y = (i == 2) ? SIZE - FINDER_SIZE : 0;
            for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_SIZE + QUIET_ZONE_SIZE; dx++) {
                for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_SIZE + QUIET_ZONE_SIZE; dy++) {
                    int nx = x + dx;
                    int ny = y + dy;
                    if (nx >= 0 && nx < SIZE && ny >= 0 && ny < SIZE) {
                        m[nx][ny] = true;
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, SIZE - FINDER_SIZE);
        finderPattern.apply(m, SIZE - FINDER_SIZE, 0);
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

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space to encode bits");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(SIZE);
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        int quietZoneSize = QUIET_ZONE_SIZE + FINDER_SIZE;
        return (row < quietZoneSize && col < quietZoneSize) ||
               (row < quietZoneSize && col >= SIZE - quietZoneSize) ||
               (row >= SIZE - quietZoneSize && col < quietZoneSize);
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int OUTER_BORDER_WIDTH = 1;
    private static final int INNER_WHITE_RING_WIDTH = 1;
    private static final int CORE_BLACK_SQUARE_SIZE = 3;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                m[row + i][col + j] = isOuterBorder(i, j) || isCore(i, j);
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (m[row + i][col + j] != (isOuterBorder(i, j) || isCore(i, j))) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        int quietZoneSize = QUIET_ZONE_SIZE + SIZE;
        for (int i = -quietZoneSize; i <= quietZoneSize; i++) {
            for (int j = -quietZoneSize; j <= quietZoneSize; j++) {
                if ((i < -QUIET_ZONE_SIZE || i >= SIZE + quietZoneSize || j < -QUIET_ZONE_SIZE || j >= SIZE + quietZoneSize)) {
                    quietZone.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZone;
    }

    private boolean isOuterBorder(int row, int col) {
        return row == 0 || col == 0 || row == SIZE - 1 || col == SIZE - 1;
    }

    private boolean isCore(int row, int col) {
        return (row >= OUTER_BORDER_WIDTH && row < SIZE - OUTER_BORDER_WIDTH &&
                col >= OUTER_BORDER_WIDTH && col < SIZE - OUTER_BORDER_WIDTH &&
                !(row >= OUTER_BORDER_WIDTH + INNER_WHITE_RING_WIDTH && row < SIZE - OUTER_BORDER_WIDTH - INNER_WHITE_RING_WIDTH &&
                  col >= OUTER_BORDER_WIDTH + INNER_WHITE_RING_WIDTH && col < SIZE - OUTER_BORDER_WIDTH - INNER_WHITE_RING_WIDTH));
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
        return sb.toString().trim();
    }
}

class Validator {
    private static final int HEADER_LENGTH = 1;
    private static final int CHECKSUM_LENGTH = 1;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, ModuleMatrix.SIZE - FinderPattern.SIZE) &&
               finderPattern.validate(m, ModuleMatrix.SIZE - FinderPattern.SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixModule.dataCellsOrder(ModuleMatrix.SIZE);
        boolean[] bits = matrixModule.readBits(m, HEADER_LENGTH + CHECKSUM_LENGTH + encoder.fromBitsToBytes(order).length * 8);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int expectedLength = Byte.toUnsignedInt(bytes[0]);
        if (expectedLength > bytes.length - HEADER_LENGTH - CHECKSUM_LENGTH) {
            return false;
        }

        byte checksum = 0;
        for (int i = 0; i < expectedLength; i++) {
            checksum += bytes[HEADER_LENGTH + i];
        }
        checksum %= 256;

        return checksum == bytes[bytes.length - 1];
    }
}

class Detector {
    private static final int HEADER_LENGTH = 1;
    private static final int CHECKSUM_LENGTH = 1;

    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixModule.dataCellsOrder(ModuleMatrix.SIZE);
        boolean[] bits = matrixModule.readBits(m, HEADER_LENGTH + CHECKSUM_LENGTH + encoder.fromBitsToBytes(order).length * 8);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int payloadLength = Byte.toUnsignedInt(bytes[0]);
        byte[] payload = Arrays.copyOfRange(bytes, HEADER_LENGTH, HEADER_LENGTH + payloadLength);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}