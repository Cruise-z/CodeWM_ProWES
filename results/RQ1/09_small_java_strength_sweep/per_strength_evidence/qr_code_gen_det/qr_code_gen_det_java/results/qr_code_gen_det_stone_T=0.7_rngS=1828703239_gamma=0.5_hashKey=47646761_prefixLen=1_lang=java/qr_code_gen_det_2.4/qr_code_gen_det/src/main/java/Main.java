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
                           "#####.....#.......#......#\n" +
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
                           "#....#.......#.......####\n" +
                           "#####.......#####.......#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n");
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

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
        int length = payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += b & 0xFF;
        }
        return (byte) (sum % 256);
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
        int byteLength = (bits.length + 7) / 8;
        byte[] bytes = new byte[byteLength];
        for (int i = 0; i < bits.length; i++) {
            bytes[i / 8] |= (bits[i] ? 1 : 0) << (7 - i % 8);
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int[][] FINDER_PATTERN = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
    };

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][SIZE - 7 + j] = true;
                m[SIZE - 7 + i][j] = true;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, SIZE - 7}, {SIZE - 7, 0}}) {
            int row = pos[0];
            int col = pos[1];
            finderPattern.apply(m, row, col);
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
        return (row < 8 && col < 8) || (row < 8 && col >= SIZE - 8) || (row >= SIZE - 8 && col < 8);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflows capacity.");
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
            {true,  true,  true,  true,  true,  true,  true},
            {true,  false, false, false, false, false, true},
            {true,  false, true,  true,  true,  false, true},
            {true,  false, true,  true,  true,  false, true},
            {true,  false, true,  true,  true,  false, true},
            {true,  false, false, false, false, false, true},
            {true,  true,  true,  true,  true,  true,  true}
    };

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                m[row + i][col + j] = TEMPLATE[i][j];
            }
        }
        for (int[] qzPos : quietZoneCells(row, col)) {
            m[qzPos[0]][qzPos[1]] = false;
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
        for (int[] qzPos : quietZoneCells(row, col)) {
            if (m[qzPos[0]][qzPos[1]] != false) {
                return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = row - QUIET_ZONE_SIZE; i <= row + SIZE + QUIET_ZONE_SIZE - 1; i++) {
            for (int j = col - QUIET_ZONE_SIZE; j <= col + SIZE + QUIET_ZONE_SIZE - 1; j++) {
                if (i < 0 || i >= ModuleMatrix.SIZE || j < 0 || j >= ModuleMatrix.SIZE) {
                    continue;
                }
                if (i < row || i >= row + SIZE || j < col || j >= col + SIZE) {
                    cells.add(new int[]{i, j});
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
    private final ModuleMatrix moduleMatrix = new ModuleMatrix();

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
        for (int[] pos : new int[][]{{0, 0}, {0, ModuleMatrix.SIZE - 7}, {ModuleMatrix.SIZE - 7, 0}}) {
            int row = pos[0];
            int col = pos[1];
            if (!finderPattern.validate(m, row, col)) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        BitEncoder bitEncoder = new BitEncoder();
        boolean[] bits = moduleMatrix.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        int expectedLength = bytes[0] & 0xFF;
        if (bytes.length < expectedLength + 2) {
            return false;
        }

        byte checksum = bytes[expectedLength + 1];
        byte calculatedChecksum = bitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, expectedLength + 1));

        return checksum == calculatedChecksum;
    }
}

class Detector {
    private final ModuleMatrix moduleMatrix = new ModuleMatrix();
    private final BitEncoder bitEncoder = new BitEncoder();

    public String decode(boolean[][] m) {
        if (!validateMatrix(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] bits = moduleMatrix.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte checksum = bytes[length + 1];

        byte[] payload = Arrays.copyOfRange(bytes, 1, length + 1);
        byte calculatedChecksum = bitEncoder.calculateChecksum(payload);

        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }

    private boolean validateMatrix(boolean[][] m) {
        Validator validator = new Validator();
        return validator.isValid(m);
    }
}