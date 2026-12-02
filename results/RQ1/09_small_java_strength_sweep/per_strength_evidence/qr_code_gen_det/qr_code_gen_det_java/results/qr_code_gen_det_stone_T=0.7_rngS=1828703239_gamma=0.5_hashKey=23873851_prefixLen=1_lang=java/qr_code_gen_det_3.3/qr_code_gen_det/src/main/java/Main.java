import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixGenerator = new ModuleMatrix();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    private static final int MAX_PAYLOAD_SIZE = 255; // Maximum payload size considering 1 byte for length and 1 byte for checksum

    byte[] utf8Bytes(String s) {
        byte[] bytes = s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        if (bytes.length > MAX_PAYLOAD_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum capacity");
        }
        return bytes;
    }

    byte[] buildPacket(byte[] payload) {
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = computeChecksum(payload);
        return packet;
    }

    private byte computeChecksum(byte[] bytes) {
        int checksum = 0;
        for (byte b : bytes) {
            checksum += b & 0xFF;
        }
        return (byte) (checksum % 256);
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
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
    private static final int MATRIX_SIZE = 21;
    private static final int[] FINDER_CORNER_X = {0, 0, 14};
    private static final int[] FINDER_CORNER_Y = {0, 14, 0};

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < FINDER_CORNER_X.length; i++) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(FINDER_CORNER_X[i], FINDER_CORNER_Y[i])) {
                setMatrixCell(m, cell[0], cell[1], false);
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        for (int i = 0; i < FINDER_CORNER_X.length; i++) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, FINDER_CORNER_X[i], FINDER_CORNER_Y[i]);
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (isReservedCell(x, y)) continue;
                cells.add(new int[]{x, y});
            }
        }
        return cells;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        if (cells.size() < bits.length) {
            throw new IllegalArgumentException("Payload exceeds data matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            setMatrixCell(m, cell[0], cell[1], bits[i]);
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = getMatrixCell(m, cell[0], cell[1]);
        }
        return bits;
    }

    private void setMatrixCell(boolean[][] m, int x, int y, boolean value) {
        if (x >= 0 && y >= 0 && x < MATRIX_SIZE && y < MATRIX_SIZE) {
            m[y][x] = value;
        }
    }

    private boolean getMatrixCell(boolean[][] m, int x, int y) {
        if (x >= 0 && y >= 0 && x < MATRIX_SIZE && y < MATRIX_SIZE) {
            return m[y][x];
        }
        return false;
    }

    private boolean isReservedCell(int x, int y) {
        for (int i = 0; i < FINDER_CORNER_X.length; i++) {
            FinderPattern fp = new FinderPattern();
            if (fp.validate(new boolean[MATRIX_SIZE][MATRIX_SIZE], FINDER_CORNER_X[i], FINDER_CORNER_Y[i], x, y)) {
                return true;
            }
        }
        return false;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUITE_ZONE = 1;

    void apply(boolean[][] m, int row, int col) {
        for (int y = row - QUITE_ZONE; y <= row + SIZE + QUITE_ZONE; y++) {
            for (int x = col - QUITE_ZONE; x <= col + SIZE + QUITE_ZONE; x++) {
                if (x >= row - QUITE_ZONE && x <= row + QUITE_ZONE ||
                    y >= col - QUITE_ZONE && y <= col + QUITE_ZONE ||
                    x >= row + SIZE - QUITE_ZONE && x <= row + SIZE + QUITE_ZONE ||
                    y >= col + SIZE - QUITE_ZONE && y <= col + SIZE + QUITE_ZONE) {
                    setMatrixCell(m, x, y, false);
                } else if ((x >= row && x <= row + 6 && y >= col && y <= col + 6) &&
                           !((x >= row + 2 && x <= row + 4 && y >= col + 2 && y <= col + 4) ||
                              (x == row + 3 && y == col + 3))) {
                    setMatrixCell(m, x, y, true);
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int y = row - QUITE_ZONE; y <= row + SIZE + QUITE_ZONE; y++) {
            for (int x = col - QUITE_ZONE; x <= col + SIZE + QUITE_ZONE; x++) {
                if (!getMatrixCell(m, x, y) && (x >= row - QUITE_ZONE && x <= row + QUITE_ZONE ||
                                              y >= col - QUITE_ZONE && y <= col + QUITE_ZONE ||
                                              x >= row + SIZE - QUITE_ZONE && x <= row + SIZE + QUITE_ZONE ||
                                              y >= col + SIZE - QUITE_ZONE && y <= col + SIZE + QUITE_ZONE)) {
                    return false;
                }
                if (getMatrixCell(m, x, y) && (x >= row && x <= row + 6 && y >= col && y <= col + 6) &&
                                   !((x >= row + 2 && x <= row + 4 && y >= col + 2 && y <= col + 4) ||
                                     (x == row + 3 && y == col + 3))) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean validate(boolean[][] m, int row, int col, int x, int y) {
        for (int cy = row - QUITE_ZONE; cy <= row + SIZE + QUITE_ZONE; cy++) {
            for (int cx = col - QUITE_ZONE; cx <= col + SIZE + QUITE_ZONE; cx++) {
                if (cx == x && cy == y) {
                    return true;
                }
            }
        }
        return false;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - QUITE_ZONE; y <= row + SIZE + QUITE_ZONE; y++) {
            for (int x = col - QUITE_ZONE; x <= col + SIZE + QUITE_ZONE; x++) {
                if (x == row - QUITE_ZONE || x == row + SIZE + QUITE_ZONE ||
                    y == col - QUITE_ZONE || y == col + SIZE + QUITE_ZONE) {
                    cells.add(new int[]{x, y});
                }
            }
        }
        return cells;
    }

    private void setMatrixCell(boolean[][] m, int x, int y, boolean value) {
        if (x >= 0 && y >= 0 && x < m.length && y < m[0].length) {
            m[y][x] = value;
        }
    }

    private boolean getMatrixCell(boolean[][] m, int x, int y) {
        if (x >= 0 && y >= 0 && x < m.length && y < m[0].length) {
            return m[y][x];
        }
        return false;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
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
    private final ModuleMatrix matrixGenerator = new ModuleMatrix();

    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && allRowsSameLength(m, 21);
    }

    private boolean allRowsSameLength(boolean[][] m, int expectedLength) {
        for (boolean[] row : m) {
            if (row.length != expectedLength) {
                return false;
            }
        }
        return true;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (int i = 0; i < matrixGenerator.FINDER_CORNER_X.length; i++) {
            if (!fp.validate(m, matrixGenerator.FINDER_CORNER_Y[i], matrixGenerator.FINDER_CORNER_X[i])) {
                return false;
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        int bitCount = (matrixGenerator.MATRIX_SIZE * matrixGenerator.MATRIX_SIZE) - getReservedCellCount(m) * 8;
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        byte[] packet = encoder.fromBitsToBytes(bits);

        if (packet.length < 2) {
            return false;
        }

        int declaredSize = packet[0] & 0xFF;
        int checksumIndex = packet.length - 1;
        byte[] actualData = new byte[declaredSize];
        System.arraycopy(packet, 1, actualData, 0, declaredSize);

        return packet[checksumIndex] == encoder.computeChecksum(actualData);
    }

    private int getReservedCellCount(boolean[][] m) {
        int count = 0;
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        for (int i = 0; i < matrixGenerator.FINDER_CORNER_X.length; i++) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(matrixGenerator.FINDER_CORNER_X[i], matrixGenerator.FINDER_CORNER_Y[i])) {
                count++;
            }
        }
        return count;
    }
}

class Detector {
    private final ModuleMatrix matrixGenerator = new ModuleMatrix();

    String decode(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        int bitCount = (matrixGenerator.MATRIX_SIZE * matrixGenerator.MATRIX_SIZE) - getReservedCellCount(m) * 8;
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        byte[] packet = encoder.fromBitsToBytes(bits);

        if (packet.length < 2) {
            throw new IllegalArgumentException("Payload corrupted");
        }

        int declaredSize = packet[0] & 0xFF;
        int checksumIndex = packet.length - 1;
        byte[] actualData = new byte[declaredSize];
        System.arraycopy(packet, 1, actualData, 0, declaredSize);

        if (encoder.computeChecksum(actualData) != packet[checksumIndex]) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(actualData, java.nio.charset.StandardCharsets.UTF_8);
    }

    private int getReservedCellCount(boolean[][] m) {
        int count = 0;
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        for (int i = 0; i < matrixGenerator.FINDER_CORNER_X.length; i++) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(matrixGenerator.FINDER_CORNER_X[i], matrixGenerator.FINDER_CORNER_Y[i])) {
                count++;
            }
        }
        return count;
    }
}