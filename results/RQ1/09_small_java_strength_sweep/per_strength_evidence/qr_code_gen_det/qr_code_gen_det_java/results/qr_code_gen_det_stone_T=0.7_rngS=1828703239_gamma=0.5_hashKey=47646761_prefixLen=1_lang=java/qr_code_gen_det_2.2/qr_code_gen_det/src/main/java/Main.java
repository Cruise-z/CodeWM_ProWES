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
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        if (length > 255) {
            throw new IllegalArgumentException("Payload too long");
        }
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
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
    private static final int QUIET_ZONE = 1;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 3; i++) {
            int x = i == 1 ? SIZE - FINDER_SIZE : 0;
            int y = i == 2 ? SIZE - FINDER_SIZE : 0;
            for (int dy = 0; dy < FINDER_SIZE + 2 * QUIET_ZONE; dy++) {
                for (int dx = 0; dx < FINDER_SIZE + 2 * QUIET_ZONE; dx++) {
                    if (y + dy < SIZE && x + dx < SIZE) {
                        m[y + dy][x + dx] = true;
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finder = new FinderPattern();
        for (int i = 0; i < 3; i++) {
            int x = i == 1 ? SIZE - FINDER_SIZE : 0;
            int y = i == 2 ? SIZE - FINDER_SIZE : 0;
            finder.apply(m, y + QUIET_ZONE, x + QUIET_ZONE);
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
        return (row < FINDER_SIZE + QUIET_ZONE && col < FINDER_SIZE + QUIET_ZONE) ||
               (row < FINDER_SIZE + QUIET_ZONE && col >= SIZE - FINDER_SIZE - QUIET_ZONE) ||
               (row >= SIZE - FINDER_SIZE - QUIET_ZONE && col < FINDER_SIZE + QUIET_ZONE);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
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
    private static final int OUTER_RING = 1;
    private static final int INNER_WHITE_RING = 3;
    private static final int CORE_BLACK_SQUARE = 5;
    private static final int CENTER_WHITE_DOT = 7;

    public void apply(boolean[][] m, int row, int col) {
        for (int dy = 0; dy < SIZE; dy++) {
            for (int dx = 0; dx < SIZE; dx++) {
                if (dy == 0 || dy == SIZE - 1 || dx == 0 || dx == SIZE - 1) {
                    m[row + dy][col + dx] = true;
                } else if (dy == OUTER_RING || dy == SIZE - OUTER_RING - 1 || dx == OUTER_RING || dx == SIZE - OUTER_RING - 1) {
                    m[row + dy][col + dx] = false;
                } else if (dy == INNER_WHITE_RING || dy == SIZE - INNER_WHITE_RING - 1 || dx == INNER_WHITE_RING || dx == SIZE - INNER_WHITE_RING - 1) {
                    m[row + dy][col + dx] = true;
                } else if (dy == CORE_BLACK_SQUARE || dy == SIZE - CORE_BLACK_SQUARE - 1 || dx == CORE_BLACK_SQUARE || dx == SIZE - CORE_BLACK_SQUARE - 1) {
                    m[row + dy][col + dx] = false;
                } else {
                    m[row + dy][col + dx] = true;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int dy = 0; dy < SIZE; dy++) {
            for (int dx = 0; dx < SIZE; dx++) {
                if (dy == 0 || dy == SIZE - 1 || dx == 0 || dx == SIZE - 1) {
                    if (!m[row + dy][col + dx]) return false;
                } else if (dy == 1 || dy == SIZE - 2 || dx == 1 || dx == SIZE - 2) {
                    if (m[row + dy][col + dx]) return false;
                } else if (dy == 2 || dy == SIZE - 3 || dx == 2 || dx == SIZE - 3) {
                    if (!m[row + dy][col + dx]) return false;
                } else if (dy == 3 || dy == SIZE - 4 || dx == 3 || dx == SIZE - 4) {
                    if (m[row + dy][col + dx]) return false;
                } else {
                    if (!m[row + dy][col + dx]) return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZoneCells = new ArrayList<>();
        for (int dy = -1; dy <= SIZE; dy++) {
            for (int dx = -1; dx <= SIZE; dx++) {
                if ((dy < 0 || dy >= SIZE) || (dx < 0 || dx >= SIZE)) {
                    quietZoneCells.add(new int[]{row + dy, col + dx});
                }
            }
        }
        return quietZoneCells;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    private static final int SIZE = 21;
    private static final int HEADER_LENGTH = 1;
    private static final int CHECKSUM_LENGTH = 1;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finder = new FinderPattern();
        for (int i = 0; i < 3; i++) {
            int x = i == 1 ? SIZE - FinderPattern.SIZE : 0;
            int y = i == 2 ? SIZE - FinderPattern.SIZE : 0;
            if (!finder.validate(m, y, x)) {
                return false;
            }
            for (int[] quietPos : finder.quietZoneCells(y, x)) {
                if (quietPos[0] >= 0 && quietPos[0] < SIZE && quietPos[1] >= 0 && quietPos[1] < SIZE) {
                    if (m[quietPos[0]][quietPos[1]]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixBuilder = new ModuleMatrix();
        boolean[] bits = matrixBuilder.readBits(m, SIZE * SIZE);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int expectedLength = Byte.toUnsignedInt(bytes[0]);
        if (expectedLength > bytes.length - HEADER_LENGTH - CHECKSUM_LENGTH) {
            return false;
        }

        byte checksum = 0;
        for (int i = 1; i < expectedLength + HEADER_LENGTH; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;

        return checksum == Byte.toUnsignedInt(bytes[expectedLength + HEADER_LENGTH]);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixBuilder = new ModuleMatrix();
        boolean[] bits = matrixBuilder.readBits(m, SIZE * SIZE);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int length = Byte.toUnsignedInt(bytes[0]);
        byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + length);

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}