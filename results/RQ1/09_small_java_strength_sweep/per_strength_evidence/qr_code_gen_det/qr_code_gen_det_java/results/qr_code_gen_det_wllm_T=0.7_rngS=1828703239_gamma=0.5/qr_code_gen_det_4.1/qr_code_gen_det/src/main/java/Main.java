
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        // Encode payload
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Initialize and prepare matrix
        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);

        // Write payload into matrix
        matrixHelper.writeBits(matrix, bits);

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
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        // Example usage of the functions
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String renderedMatrix = renderAscii(matrix);

        System.out.println("Encoded Matrix: ");
        System.out.println(renderedMatrix);

        System.out.println("Validating: " + validate(matrix));

        String detectedPayload = detectPayload(matrix);
        System.out.println("Detected Payload: " + detectedPayload);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        // Length + payload + checksum
        int length = payload.length;
        byte checksum = computeChecksum(payload);
        return concatByteArrays(new byte[]{(byte) length}, concatByteArrays(payload, new byte[]{checksum}));
    }

    public boolean[] toBitsMSB(byte[] packet) {
        List<Boolean> bitsList = new ArrayList<>();
        for (byte b : packet) {
            for (int shift = 7; shift >= 0; shift--) {
                bitsList.add(((b >> shift) & 0x01) == 0x01);
            }
        }
        return bitsList.stream().mapToBoolean(Boolean::booleanValue).toArray();
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[(bits.length + 7) / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 0x80 >>> (i % 8);
            }
        }
        return bytes;
    }

    private byte computeChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (int) b & 0xFF;
        }
        return (byte) (sum % 256);
    }

    private byte[] concatByteArrays(byte[] a, byte[] b) {
        byte[] c = new byte[a.length + b.length];
        System.arraycopy(a, 0, c, 0, a.length);
        System.arraycopy(b, 0, c, a.length, b.length);
        return c;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int y : new int[]{0, 0, 0, 0, 0, 0, 0, 20, 20, 20, 20, 20, 20, 20}) {
            for (int x : new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}) {
                if (!((x <= 6 && y <= 6) || (x <= 6 && y >= 14) || (x >= 14 && y <= 6))) {
                    continue;
                }
                matrix[x][y] = true; // Reserve cells
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix) {
        FinderPattern fpHelper = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            fpHelper.apply(matrix, pos[0], pos[1]);
        }
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    cells.add(new int[]{x, y});
                }
            }
        }
        return cells;
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length && i < order.size(); i++) {
            matrix[order.get(i)[1]][order.get(i)[0]] = bits[i];
        }
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflows capacity.");
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Requesting more bits than matrix can hold.");
            }
            bits[i] = matrix[order.get(i)[1]][order.get(i)[0]];
        }
        return bits;
    }

    private boolean isReserved(int x, int y) {
        // Reserved for finder pattern and quiet zones
        return withinBounds(x - 4, y - 4, 0, 0) ||
               withinBounds(x - 4, y - 4, 0, 14) ||
               withinBounds(x - 4, y - 4, 14, 0);
    }

    private boolean withinBounds(int x, int y, int topLeftX, int topLeftY) {
        return x >= topLeftX - 2 && x < topLeftX + 9 && y >= topLeftY - 2 && y < topLeftY + 9;
    }
}

class FinderPattern {
    public static final int TEMPLATE_SIZE = 7;

    public static final int[][] FINDER_PATTERN_TEMPLATE = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
    };

    public void apply(boolean[][] matrix, int row, int col) {
        for (int y = 0; y < TEMPLATE_SIZE; y++) {
            for (int x = 0; x < TEMPLATE_SIZE; x++) {
                if (FINDER_PATTERN_TEMPLATE[y][x] == 1) {
                    matrix[row + y][col + x] = true;
                }
            }
        }
    }

    public boolean validate(boolean[][] matrix, int row, int col) {
        for (int y = 0; y < TEMPLATE_SIZE; y++) {
            for (int x = 0; x < TEMPLATE_SIZE; x++) {
                if (matrix[row + y][col + x] != (FINDER_PATTERN_TEMPLATE[y][x] == 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - 2; y < row + 9; y++) {
            for (int x = col - 2; x < col + 9; x++) {
                if (!(x >= row && x < row + 7 && y >= col && y < col + 7)) {
                    cells.add(new int[]{x, y});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    public static final char TRUE_CHAR = '#';
    public static final char FALSE_CHAR = '.';

    public String toAscii(boolean[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean val : row) {
                sb.append(val ? TRUE_CHAR : FALSE_CHAR);
            }
            sb.append('\n');
        }
        return sb.toString().trim(); // Trim last newline
    }
}

class Validator {
    public static final int MATRIX_SIZE = 21;

    public boolean isValid(boolean[][] matrix) {
        return checkDimensions(matrix) &&
               checkFindersAndQuietZones(matrix) &&
               checkHeaderAndChecksum(matrix);
    }

    public boolean checkDimensions(boolean[][] matrix) {
        return matrix.length == MATRIX_SIZE &&
               Arrays.stream(matrix).allMatch(row -> row.length == MATRIX_SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] matrix) {
        FinderPattern fpHelper = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            if (!fpHelper.validate(matrix, pos[0], pos[1])) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] headerAndData = matrixHelper.readBits(matrix, 256 * 8); // Read max possible bits (256 bytes)
        byte[] headerAndDataBytes = encoder.fromBitsToBytes(headerAndData);

        // Extract header and payload
        int header = (headerAndDataBytes[0] & 0xFF);
        byte[] payload = new byte[header];
        System.arraycopy(headerAndDataBytes, 1, payload, 0, header);
        byte checksumReceived = headerAndDataBytes[header + 1];

        // Validate checksum
        return encoder.computeChecksum(payload) == checksumReceived;
    }
}

class Detector {
    public static final int HEADER_BYTE_SIZE = 1;
    public static final int CHECKSUM_BYTE_SIZE = 1;

    public String decode(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        Validator validator = new Validator();

        // Validate matrix
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        // Read payload
        boolean[] payloadBits = matrixHelper.readBits(matrix, 256 * 8); // Read max possible bits (256 bytes)
        byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
        int header = payloadBytes[0] & 0xFF;
        byte[] payload = new byte[header];
        System.arraycopy(payloadBytes, 1, payload, 0, header);
        String payloadText = new String(payload, StandardCharsets.UTF_8);

        return payloadText;
    }
}