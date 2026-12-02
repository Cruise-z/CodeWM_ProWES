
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
        FinderPattern fp = new FinderPattern();
        for (int y : new int[]{0, 0, 14}) {
            for (int x : new int[]{0, 14, 0}) {
                fp.apply(matrix, y, x);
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
        for (int i = 0; i < bits.length; i++) {
            setWithBoundsCheck(matrix, order.get(i)[0], order.get(i)[1], bits[i]);
        }
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity.");
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = matrix[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        for (int y : new int[]{0, 7, 14}) {
            for (int x : new int[]{0, 7, 14}) {
                if (Math.abs(y - y) <= 7 && Math.abs(col - x) <= 7) {
                    return true;
                }
            }
        }
        return false;
    }

    private void setWithBoundsCheck(boolean[][] matrix, int y, int x, boolean value) {
        if (y >= 0 && y < matrix.length && x >= 0 && x < matrix[y].length) {
            matrix[y][x] = value;
        }
    }
}

class FinderPattern {

    private static final int FP_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    private static final int[][] FP_TEMPLATE = new int[][]{
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
    };

    public void apply(boolean[][] matrix, int row, int col) {
        for (int y = 0; y < FP_SIZE; y++) {
            for (int x = 0; x < FP_SIZE; x++) {
                setWithBoundsCheck(matrix, row + y, col + x, FP_TEMPLATE[y][x] == 1);
            }
        }
        // Apply quiet zones
        for (int y : quietZoneCells(row, col)) {
            setWithBoundsCheck(matrix, y[0], y[1], false);
        }
    }

    public boolean validate(boolean[][] matrix, int row, int col) {
        for (int y = 0; y < FP_SIZE; y++) {
            for (int x = 0; x < FP_SIZE; x++) {
                if (getWithBoundsCheck(matrix, row + y, col + x) != (FP_TEMPLATE[y][x] == 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = row - QUIET_ZONE_SIZE; y < row + FP_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = col - QUIET_ZONE_SIZE; x < col + FP_SIZE + QUIET_ZONE_SIZE; x++) {
                if (y < row || y >= row + FP_SIZE || x < col || x >= col + FP_SIZE) {
                    quietZone.add(new int[]{y, x});
                }
            }
        }
        return quietZone;
    }

    private boolean getWithBoundsCheck(boolean[][] matrix, int y, int x) {
        return y >= 0 && y < matrix.length && x >= 0 && x < matrix[y].length ? matrix[y][x] : false;
    }

    private void setWithBoundsCheck(boolean[][] matrix, int y, int x, boolean value) {
        if (y >= 0 && y < matrix.length && x >= 0 && x < matrix[y].length) {
            matrix[y][x] = value;
        }
    }
}

class Renderer {

    public String toAscii(boolean[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean pixel : row) {
                sb.append(pixel ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {

    public boolean isValid(boolean[][] matrix) {
        return checkDimensions(matrix)
               && checkFindersAndQuietZones(matrix)
               && checkHeaderAndChecksum(matrix);
    }

    public boolean checkDimensions(boolean[][] matrix) {
        return matrix.length == 21 && Arrays.stream(matrix).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] matrix) {
        FinderPattern fp = new FinderPattern();
        for (int y : new int[]{0, 0, 14}) {
            for (int x : new int[]{0, 14, 0}) {
                if (!fp.validate(matrix, y, x)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        boolean[] headerAndPayloadBits = moduleMatrix.readBits(matrix, 96); // 96 bits = 12 bytes = 1 header + 9 payload + 1 checksum
        byte[] headerAndPayloadBytes = encoder.fromBitsToBytes(headerAndPayloadBits);
        int length = Byte.toUnsignedInt(headerAndPayloadBytes[0]);
        byte[] payloadBytes = Arrays.copyOfRange(headerAndPayloadBytes, 1, 1 + length);
        byte checksumReceived = headerAndPayloadBytes[1 + length];

        byte checksumExpected = (byte) Arrays.stream(payloadBytes).sum();
        return length == payloadBytes.length && checksumReceived == checksumExpected;
    }
}

class Detector {

    public String decode(boolean[][] matrix) {
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        boolean[] payloadBits = moduleMatrix.readBits(matrix, 96); // 96 bits = 12 bytes = 1 header + 9 payload + 1 checksum
        byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
        return new String(Arrays.copyOfRange(payloadBytes, 1, payloadBytes.length - 1), StandardCharsets.UTF_8);
    }

    private boolean validate(boolean[][] matrix) {
        Validator validator = new Validator();
        return validator.isValid(matrix);
    }
}