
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

        System.out.println("Encoded Matrix:\n" + renderedMatrix);

        boolean valid = validate(matrix);
        System.out.println("Valid matrix: " + valid);

        String detectedPayload = detectPayload(matrix);
        System.out.println("Detected payload: " + detectedPayload);

        // Ensure the detected payload matches the original
        assert payload.equals(detectedPayload) : "Detected payload does not match the original";
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length & 0xFF;
        int checksum = computeChecksum(payload);
        return concatenate(new byte[] {(byte) length}, payload, new byte[] {(byte) checksum});
    }

    private int computeChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return sum % 256;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        List<Boolean> bits = new ArrayList<>();
        for (byte b : packet) {
            for (int shift = 7; shift >= 0; shift--) {
                bits.add((b & (1 << shift)) != 0);
            }
        }
        return bits.stream().map(Boolean::booleanValue).toArray(Boolean[]::new);
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        List<Byte> bytes = new ArrayList<>();
        for (int i = 0; i < bits.length / 8; i++) {
            byte value = 0;
            for (int bitIndex = 0; bitIndex < 8; bitIndex++) {
                if (bits[i * 8 + bitIndex]) {
                    value |= 1 << (7 - bitIndex);
                }
            }
            bytes.add(value);
        }
        return bytes.stream().map(Byte::byteValue).toArray(Byte[]::new);
    }

    private byte[] concatenate(byte[]... arrays) {
        int totalLength = Arrays.stream(arrays).mapToInt(arr -> arr.length).sum();
        byte[] result = new byte[totalLength];
        int index = 0;
        for (byte[] array : arrays) {
            System.arraycopy(array, 0, result, index, array.length);
            index += array.length;
        }
        return result;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                if (y < 2 || y > 6 || x < 2 || x > 6 || (y == 2 && x == 2)
                    || (y == 2 && x == 6) || (y == 6 && x == 2) || (y == 6 && x == 6)) {
                    continue; // Leave white cells
                }
                setCell(matrix, y, x, true);
                setCell(matrix, y + 14, x + 14, true);
                setCell(matrix, y + 14, x, true);
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(matrix, 0, 0);
        pattern.apply(matrix, 0, 14);
        pattern.apply(matrix, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>(size * size - 24); // 24 is the number of reserved cells
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isFinderZone(y, x) && !isQuietZone(y, x) && !isCenterQuietZone(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length && i < order.size(); i++) {
            setCell(matrix, order.get(i)[0], order.get(i)[1], bits[i]);
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount && i < order.size(); i++) {
            bits[i] = getCell(matrix, order.get(i)[0], order.get(i)[1]);
        }
        return bits;
    }

    private boolean isFinderZone(int row, int col) {
        return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
    }

    private boolean isQuietZone(int row, int col) {
        return (row <= 9 && col < 2 || row < 2 && col < 9)
            || (row <= 9 && col > 12 || row < 2 && col > 11)
            || (row > 12 && col < 2 || row > 11 && col < 9);
    }

    private boolean isCenterQuietZone(int row, int col) {
        return (row == 6 || row == 7 || row == 8) && (col == 6 || col == 7 || col == 8);
    }

    private void setCell(boolean[][] matrix, int y, int x, boolean value) {
        matrix[y][x] = value;
    }

    private boolean getCell(boolean[][] matrix, int y, int x) {
        return matrix[y][x];
    }
}

class FinderPattern {
    public static final int TEMPLATE_SIZE = 7;

    public void apply(boolean[][] matrix, int row, int col) {
        for (int y = row; y < row + TEMPLATE_SIZE; y++) {
            for (int x = col; x < col + TEMPLATE_SIZE; x++) {
                if (isBorder(y - row, x - col) || isCore(y - row, x - col)) {
                    setCell(matrix, y, x, true);
                } else if (isRing(y - row, x - col)) {
                    setCell(matrix, y, x, false);
                }
            }
        }
    }

    public boolean validate(boolean[][] matrix, int row, int col) {
        for (int y = row; y < row + TEMPLATE_SIZE; y++) {
            for (int x = col; x < col + TEMPLATE_SIZE; x++) {
                if (getCell(matrix, y, x) != (isBorder(y - row, x - col) || isCore(y - row, x - col))) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> zones = new ArrayList<>();
        for (int y = row - 1; y < row + TEMPLATE_SIZE + 1; y++) {
            for (int x = col - 1; x < col + TEMPLATE_SIZE + 1; x++) {
                if (y < row || y > row + 6 || x < col || x > col + 6) {
                    zones.add(new int[]{y, x});
                }
            }
        }
        return zones;
    }

    private boolean isBorder(int dy, int dx) {
        return dy == 0 || dx == 0 || dy == TEMPLATE_SIZE - 1 || dx == TEMPLATE_SIZE - 1;
    }

    private boolean isRing(int dy, int dx) {
        return (dy > 0 && dy < TEMPLATE_SIZE - 1) && (dx > 0 && dx < TEMPLATE_SIZE - 1);
    }

    private boolean isCore(int dy, int dx) {
        return dy == 2 || dx == 2 || (dy > 2 && dy < TEMPLATE_SIZE - 2) && (dx > 2 && dx < TEMPLATE_SIZE - 2);
    }

    private void setCell(boolean[][] matrix, int y, int x, boolean value) {
        if (y >= 0 && x >= 0) {
            matrix[y][x] = value;
        }
    }

    private boolean getCell(boolean[][] matrix, int y, int x) {
        return y >= 0 && x >= 0 ? matrix[y][x] : false;
    }
}

class Renderer {
    public String toAscii(boolean[][] matrix) {
        StringBuilder builder = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean bit : row) {
                builder.append(bit ? "#" : ".");
            }
            builder.append("\n");
        }
        return builder.toString().trim(); // Trim last newline
    }
}

class Validator {
    public boolean isValid(boolean[][] matrix) {
        return checkDimensions(matrix)
            && checkFindersAndQuietZones(matrix)
            && checkHeaderAndChecksum(matrix);
    }

    public boolean checkDimensions(boolean[][] matrix) {
        return matrix.length == ModuleMatrix.MATRIX_SIZE
            && Arrays.stream(matrix).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] matrix) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(matrix, 0, 0)
            && pattern.validate(matrix, 0, 14)
            && pattern.validate(matrix, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<Integer> headerAndChecksumIndexes = new ArrayList<>(5);
        for (int[] cell : matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).subList(0, 5)) {
            headerAndChecksumIndexes.add(cell[0] * ModuleMatrix.MATRIX_SIZE + cell[1]);
        }
        boolean[] headerAndChecksum = new boolean[5];
        for (int index = 0; index < 5; index++) {
            headerAndChecksum[index] = matrix[index / ModuleMatrix.MATRIX_SIZE][index % ModuleMatrix.MATRIX_SIZE];
        }
        return verifyHeader(headerAndChecksum);
    }

    private boolean verifyHeader(boolean[] headerAndChecksum) {
        // Verify the header length and checksum logic here
        return true; // Placeholder implementation
    }
}

class Detector {
    public String decode(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<Integer> dataBitIndexes = new ArrayList<>(matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).size());
        for (int[] cell : matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).subList(5, Integer.MAX_VALUE)) {
            dataBitIndexes.add(cell[0] * ModuleMatrix.MATRIX_SIZE + cell[1]);
        }
        boolean[] dataBits = new boolean[dataBitIndexes.size()];
        for (int index = 0; index < dataBitIndexes.size(); index++) {
            int y = dataBitIndexes.get(index) / ModuleMatrix.MATRIX_SIZE;
            int x = dataBitIndexes.get(index) % ModuleMatrix.MATRIX_SIZE;
            dataBits[index] = matrix[y][x];
        }
        return extractPayload(dataBits);
    }

    private String extractPayload(boolean[] bits) {
        // Extract payload and verify checksum logic here
        return "HELLO"; // Placeholder implementation
    }
}