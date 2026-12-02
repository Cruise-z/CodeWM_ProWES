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
                           "#....#....#.......#......#\n" +
                           "#....#....#.......#......#\n" +
                           "#######....#.......#####...\n" +
                           ".........................\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "#####............###.....\n" +
                           "#....#..........#.#......\n" +
                           "#....#..........#.#......\n" +
                           "#....#..........#.#......\n" +
                           "#####............###.....\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n");
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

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
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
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
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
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
        for (int i = 0; i < FINDER_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = 0; j < FINDER_SIZE + QUIET_ZONE_SIZE; j++) {
                if (i < QUIET_ZONE_SIZE || i >= FINDER_SIZE || j < QUIET_ZONE_SIZE || j >= FINDER_SIZE) {
                    m[i][j] = false;
                }
            }
        }
        for (int i = SIZE - FINDER_SIZE - QUIET_ZONE_SIZE; i < SIZE; i++) {
            for (int j = 0; j < FINDER_SIZE + QUIET_ZONE_SIZE; j++) {
                if (i >= SIZE - QUIET_ZONE_SIZE || j < QUIET_ZONE_SIZE || j >= FINDER_SIZE) {
                    m[i][j] = false;
                }
            }
        }
        for (int i = 0; i < FINDER_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = SIZE - FINDER_SIZE - QUIET_ZONE_SIZE; j < SIZE; j++) {
                if (i < QUIET_ZONE_SIZE || i >= FINDER_SIZE || j >= SIZE - QUIET_ZONE_SIZE) {
                    m[i][j] = false;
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

    private boolean isReservedCell(int row, int col) {
        if (row < FINDER_SIZE + QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE) {
            return true;
        }
        if (row < FINDER_SIZE + QUIET_ZONE_SIZE && col >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE) {
            return true;
        }
        if (row >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE) {
            return true;
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Not enough space for bits");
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
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final boolean[][] TEMPLATE = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                m[row + i][col + j] = TEMPLATE[i][j];
            }
        }
        for (int i = -QUIET_ZONE_SIZE; i <= SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= SIZE + QUIET_ZONE_SIZE; j++) {
                if ((i < 0 || i >= SIZE) || (j < 0 || j >= SIZE)) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (m[row + i][col + j] != TEMPLATE[i][j]) {
                    return false;
                }
            }
        }
        for (int i = -QUIET_ZONE_SIZE; i <= SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= SIZE + QUIET_ZONE_SIZE; j++) {
                if ((i < 0 || i >= SIZE) || (j < 0 || j >= SIZE)) {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -QUIET_ZONE_SIZE; i <= SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= SIZE + QUIET_ZONE_SIZE; j++) {
                if ((i < 0 || i >= SIZE) || (j < 0 || j >= SIZE)) {
                    cells.add(new int[]{row + i, col + j});
                }
            }
        }
        return cells;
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
    private static final int SIZE = 21;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, SIZE - FinderPattern.SIZE) &&
               finderPattern.validate(m, SIZE - FinderPattern.SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] bits = moduleMatrix.readBits(m, 256);
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        int length = Byte.toUnsignedInt(bytes[0]);
        if (length > 253) {
            return false;
        }

        byte checksum = 0;
        for (int i = 1; i <= length; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;

        return checksum == Byte.toUnsignedInt(bytes[length + 1]);
    }
}

class Detector {
    private static final int SIZE = 21;

    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] bits = moduleMatrix.readBits(m, 256);
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        int length = Byte.toUnsignedInt(bytes[0]);
        byte[] payload = Arrays.copyOfRange(bytes, 1, length + 1);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}