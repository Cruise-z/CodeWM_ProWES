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
        assert ascii.equals("#######.....#####..........\n#.....#.....#...#..........\n######......###..........##\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n#.......................#\n######################...");
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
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
        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too long");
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

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 0x80 >> (i % 8);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][SIZE - 7 + j] = true;
                m[SIZE - 7 + i][j] = true;
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : Arrays.asList(new int[]{0, 0}, new int[]{0, SIZE - 7}, new int[]{SIZE - 7, 0})) {
            finderPattern.apply(m, pos[0], pos[1]);
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!(isReservedCell(i, j))) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col >= SIZE - 8) || (row >= SIZE - 8 && col < 8);
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space to write all bits");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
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
    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = ((i == 0 || i == 6 || j == 0 || j == 6) || (2 <= i && i <= 4 && 2 <= j && j <= 4));
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] pos : quietZoneCells) {
            m[pos[0]][pos[1]] = false;
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean expected = ((i == 0 || i == 6 || j == 0 || j == 6) || (2 <= i && i <= 4 && 2 <= j && j <= 4));
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] pos : quietZoneCells) {
            if (m[pos[0]][pos[1]]) {
                return false;
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietCells = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i < 0 || i > 6 || j < 0 || j > 6) && (row + i >= 0 && row + i < ModuleMatrix.SIZE && col + j >= 0 && col + j < ModuleMatrix.SIZE)) {
                    quietCells.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietCells;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().trim();
    }
}

class Validator {
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) && finderPattern.validate(m, 0, ModuleMatrix.SIZE - 7) && finderPattern.validate(m, ModuleMatrix.SIZE - 7, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        boolean[] bits = matrixGenerator.readBits(m, 21 * 21 - 6 * 7 * 7 + 6 * 5 * 5 - 6 * 3 * 3 + 6 * 1 * 1 + 6 * 6 * 6 - 6 * 5 * 5 + 6 * 3 * 3 - 6 * 1 * 1);
        BitEncoder encoder = new BitEncoder();
        byte[] dataBytes = encoder.fromBitsToBytes(bits);

        if (dataBytes.length < 2) {
            return false;
        }
        byte length = dataBytes[0];
        byte checksum = dataBytes[dataBytes.length - 1];

        if (dataBytes.length != length + 2) {
            return false;
        }

        byte calculatedChecksum = 0;
        for (int i = 1; i < dataBytes.length - 1; i++) {
            calculatedChecksum += dataBytes[i];
        }
        calculatedChecksum %= 256;

        return checksum == calculatedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        boolean[] bits = matrixGenerator.readBits(m, 21 * 21 - 6 * 7 * 7 + 6 * 5 * 5 - 6 * 3 * 3 + 6 * 1 * 1 + 6 * 6 * 6 - 6 * 5 * 5 + 6 * 3 * 3 - 6 * 1 * 1);
        BitEncoder encoder = new BitEncoder();
        byte[] dataBytes = encoder.fromBitsToBytes(bits);

        if (dataBytes.length < 2) {
            throw new IllegalArgumentException("Invalid data length");
        }
        byte length = dataBytes[0];
        byte checksum = dataBytes[dataBytes.length - 1];

        if (dataBytes.length != length + 2) {
            throw new IllegalArgumentException("Length mismatch");
        }

        byte[] payload = Arrays.copyOfRange(dataBytes, 1, dataBytes.length - 1);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}