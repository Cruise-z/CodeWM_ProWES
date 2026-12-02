
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No assertions or prints here, just to ensure everything runs without exceptions
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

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
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        byte[] header = new byte[]{(byte) length};
        byte checksum = (byte) Arrays.stream(payload).sum();
        return concatenate(header, concatenate(payload, new byte[]{checksum}));
    }

    private byte[] concatenate(byte[] a, byte[] b) {
        byte[] result = new byte[a.length + b.length];
        System.arraycopy(a, 0, result, 0, a.length);
        System.arraycopy(b, 0, result, a.length, b.length);
        return result;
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
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= (1 << (7 - (i % 8)));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {

    private static final int SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int y : new int[]{0, 7, 14}) {
            for (int x : new int[]{0, 7, 14}) {
                for (int dy = -1; dy <= 7; dy++) {
                    for (int dx = -1; dx <= 7; dx++) {
                        setWithBoundsCheck(matrix, y + dy, x + dx, (Math.abs(dy) == 1 && Math.abs(dx) == 1));
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix) {
        FinderPattern finderPattern = new FinderPattern();
        for (int y : new int[]{0, 0, 14}) {
            for (int x : new int[]{0, 14, 0}) {
                finderPattern.apply(matrix, y, x);
            }
        }
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReservedCell(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            setWithBoundsCheck(matrix, cell[0], cell[1], bits[i]);
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = getWithBoundsCheck(matrix, cell[0], cell[1]);
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        return (Math.abs(row - 7) < 4 && Math.abs(col - 7) < 4) ||
               (Math.abs(row - 7) < 4 && col == 0) ||
               (Math.abs(row - 7) < 4 && col == SIZE - 1) ||
               (Math.abs(col - 7) < 4 && row == 0) ||
               (Math.abs(col - 7) < 4 && row == SIZE - 1);
    }

    private void setWithBoundsCheck(boolean[][] matrix, int y, int x, boolean value) {
        if (y >= 0 && y < SIZE && x >= 0 && x < SIZE) {
            matrix[y][x] = value;
        }
    }

    private boolean getWithBoundsCheck(boolean[][] matrix, int y, int x) {
        return y >= 0 && y < SIZE && x >= 0 && x < SIZE ? matrix[y][x] : false;
    }
}

class FinderPattern {

    private static final int FINDER_SIZE = 7;

    public void apply(boolean[][] matrix, int row, int col) {
        for (int dy = -1; dy <= 7; dy++) {
            for (int dx = -1; dx <= 7; dx++) {
                setWithBoundsCheck(matrix, row + dy, col + dx, (Math.abs(dy) == 1 && Math.abs(dx) == 1));
            }
        }
        for (int dy = 0; dy < FINDER_SIZE; dy++) {
            for (int dx = 0; dx < FINDER_SIZE; dx++) {
                setWithBoundsCheck(matrix, row + dy, col + dx,
                    ((dy == 0 || dy == FINDER_SIZE - 1) || (dx == 0 || dx == FINDER_SIZE - 1)) ^ // outer black
                    ((dy > 1 && dy < FINDER_SIZE - 2) && (dx > 1 && dx < FINDER_SIZE - 2))); // inner white
            }
        }
        for (int dy = 2; dy < FINDER_SIZE - 2; dy++) {
            for (int dx = 2; dx < FINDER_SIZE - 2; dx++) {
                setWithBoundsCheck(matrix, row + dy, col + dx, (dy == 2 || dy == FINDER_SIZE - 3) || (dx == 2 || dx == FINDER_SIZE - 3)); // inner black
            }
        }
        setWithBoundsCheck(matrix, row + 3, col + 3, false); // inner white
    }

    public boolean validate(boolean[][] matrix, int row, int col) {
        for (int dy = -1; dy <= 7; dy++) {
            for (int dx = -1; dx <= 7; dx++) {
                if (((Math.abs(dy) == 1 && Math.abs(dx) == 1)) != getWithBoundsCheck(matrix, row + dy, col + dx)) {
                    return false;
                }
            }
        }
        for (int dy = 0; dy < FINDER_SIZE; dy++) {
            for (int dx = 0; dx < FINDER_SIZE; dx++) {
                boolean expected =
                    ((dy == 0 || dy == FINDER_SIZE - 1) || (dx == 0 || dx == FINDER_SIZE - 1)) ^ // outer black
                    ((dy > 1 && dy < FINDER_SIZE - 2) && (dx > 1 && dx < FINDER_SIZE - 2)); // inner white
                if (getWithBoundsCheck(matrix, row + dy, col + dx) != expected) {
                    return false;
                }
            }
        }
        for (int dy = 2; dy < FINDER_SIZE - 2; dy++) {
            for (int dx = 2; dx < FINDER_SIZE - 2; dx++) {
                boolean expected = (dy == 2 || dy == FINDER_SIZE - 3) || (dx == 2 || dx == FINDER_SIZE - 3); // inner black
                if (getWithBoundsCheck(matrix, row + dy, col + dx) != expected) {
                    return false;
                }
            }
        }
        return getWithBoundsCheck(matrix, row + 3, col + 3) == false; // inner white
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int dy = -1; dy <= 7; dy++) {
            for (int dx = -1; dx <= 7; dx++) {
                if (((Math.abs(dy) == 1 && Math.abs(dx) == 1)) && !getWithBoundsCheck(null, row + dy, col + dx)) {
                    quietZone.add(new int[]{row + dy, col + dx});
                }
            }
        }
        return quietZone;
    }

    private void setWithBoundsCheck(boolean[][] matrix, int y, int x, boolean value) {
        if (y >= 0 && y < 21 && x >= 0 && x < 21) {
            matrix[y][x] = value;
        }
    }

    private boolean getWithBoundsCheck(Boolean[][] matrix, int y, int x) {
        return y >= 0 && y < 21 && x >= 0 && x < 21 ? (matrix == null || matrix[y][x] == null) ? false : matrix[y][x] : false;
    }
}

class Renderer {

    public String toAscii(boolean[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean cell : row) {
                sb.append(cell ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().strip();
    }
}

class Validator {

    public boolean isValid(boolean[][] matrix) {
        return checkDimensions(matrix) &&
               checkFindersAndQuietZones(matrix) &&
               checkHeaderAndChecksum(matrix);
    }

    public boolean checkDimensions(boolean[][] matrix) {
        return matrix.length == 21 && Arrays.stream(matrix).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] matrix) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(matrix, 0, 0) &&
               fp.validate(matrix, 0, 14) &&
               fp.validate(matrix, 14, 0) &&
               fp.quietZoneCells(0, 0).stream().noneMatch(coords -> matrix[coords[0]][coords[1]]) &&
               fp.quietZoneCells(0, 14).stream().noneMatch(coords -> matrix[coords[0]][coords[1]]) &&
               fp.quietZoneCells(14, 0).stream().noneMatch(coords -> matrix[coords[0]][coords[1]]);
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = mm.readBits(matrix, 4096);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int length = bytes[0] & 0xFF;
        if (bytes.length < length + 2) {
            return false;
        }
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + length);
        byte checksumExpected = bytes[length + 1];
        byte checksumActual = (byte) Arrays.stream(payload).sum();
        return checksumExpected == checksumActual;
    }
}

class Detector {

    public String decode(boolean[][] matrix) {
        if (!Validator().isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = mm.readBits(matrix, 4096);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        return new String(bytes, 1, length, StandardCharsets.UTF_8);
    }

    private Validator Validator() {
        return new Validator();
    }
}