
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

        // Create matrix
        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix, finderPattern);

        // Write bits to matrix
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

        return detector.decode(matrix, validator);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the operations are correct
        assert asciiRendering.equals("#.....#.....#.....#\n" +
                                      "#......#####......#\n" +
                                      "#......#.....#....#\n" +
                                      "#......#.....#....#\n" +
                                      "#......#####......#\n" +
                                      "......#.....#.....#\n" +
                                      "......#.....#.....#\n" +
                                      "......#.....#.....#\n" +
                                      "......#####......#\n" +
                                      "#......#####......#\n" +
                                      "#......#.....#.....#\n" +
                                      "#......#.....#.....#\n" +
                                      "#......#####......#\n" +
                                      "#.....#.....#.....#\n" +
                                      "#.....#.....#.....#\n" +
                                      "#.....#.....#.....#\n" +
                                      "#.....#####......#\n" +
                                      ".......#.....#.....#\n" +
                                      ".......#.....#.....#\n" +
                                      ".......#.....#.....#\n" +
                                      ".................");

        assert isValid;
        assert detectedPayload.equals(payload);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 251) { // 251 to leave room for length and checksum byte
            throw new IllegalArgumentException("Payload overflow");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = computeChecksum(payload);
        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] & (0x80 >> j)) != 0);
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] packet = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            packet[i / 8] |= (bits[i] ? (0x80 >> (i % 8)) : 0);
        }
        return packet;
    }

    private byte computeChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += b & 0xFF;
            sum %= 256;
        }
        return (byte) sum;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                matrix[y][x] = true;    // Top-left
                matrix[y][MATRIX_SIZE - 7 + x] = true; // Top-right
                matrix[MATRIX_SIZE - 7 + y][x] = true; // Bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix, FinderPattern finderPattern) {
        finderPattern.apply(matrix, 0, 0);
        finderPattern.apply(matrix, 0, MATRIX_SIZE - 7);
        finderPattern.apply(matrix, MATRIX_SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isFinderOrQuietZone(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Not enough space to write data bits");
        }
        for (int i = 0; i < bits.length; i++) {
            matrix[order.get(i)[1]][order.get(i)[0]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = matrix[order.get(i)[1]][order.get(i)[0]];
        }
        return bits;
    }

    private boolean isFinderOrQuietZone(int x, int y) {
        return (x <= 7 && y <= 7) || (x >= MATRIX_SIZE - 7 && y <= 7) || (x <= 7 && y >= MATRIX_SIZE - 7);
    }
}

class FinderPattern {
    public static final int PATTERN_SIZE = 7;

    public void apply(boolean[][] matrix, int row, int col) {
        for (int y = row; y < row + PATTERN_SIZE; y++) {
            for (int x = col; x < col + PATTERN_SIZE; x++) {
                if (((y - row) == 0 || (y - row) == 6 || (x - col) == 0 || (x - col) == 6 || 
                     ((y - row == 2 || y - row == 4) && (x - col >= 2 && x - col <= 4)) ||
                     ((x - col == 2 || x - col == 4) && (y - row >= 2 && y - row <= 4)) ||
                     ((x - col == 3) && (y - row == 3)))) {
                    matrix[y][x] = true;
                } else {
                    matrix[y][x] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] matrix, int row, int col) {
        for (int y = row; y < row + PATTERN_SIZE; y++) {
            for (int x = col; x < col + PATTERN_SIZE; x++) {
                if (matrix[y][x] != getTemplateValue(x - col, y - row)) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = row - 1; y < row + PATTERN_SIZE + 1; y++) {
            for (int x = col - 1; x < col + PATTERN_SIZE + 1; x++) {
                if (!((x >= col && x < col + PATTERN_SIZE) && (y >= row && y < row + PATTERN_SIZE))) {
                    quietZone.add(new int[]{x, y});
                }
            }
        }
        return quietZone;
    }

    private boolean getTemplateValue(int x, int y) {
        return ((x == 0 || x == 6 || y == 0 || y == 6 || 
                ((x == 2 || x == 4) && (y >= 2 && y <= 4)) ||
                ((y == 2 || y == 4) && (x >= 2 && x <= 4)) ||
                ((x == 3) && (y == 3)));
    }
}

class Renderer {
    public String toAscii(boolean[][] matrix) {
        StringBuilder ascii = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean cell : row) {
                ascii.append(cell ? "#" : ".");
            }
            ascii.append("\n");
        }
        return ascii.toString().trim(); // Trim to remove the last newline
    }
}

class Validator {
    public boolean isValid(boolean[][] matrix) {
        return checkDimensions(matrix) &&
               checkFindersAndQuietZones(matrix) &&
               checkHeaderAndChecksum(matrix);
    }

    public boolean checkDimensions(boolean[][] matrix) {
        return matrix.length == ModuleMatrix.MATRIX_SIZE &&
               Arrays.stream(matrix).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] matrix) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(matrix, 0, 0) &&
               pattern.validate(matrix, 0, ModuleMatrix.MATRIX_SIZE - FinderPattern.PATTERN_SIZE) &&
               pattern.validate(matrix, ModuleMatrix.MATRIX_SIZE - FinderPattern.PATTERN_SIZE, 0) &&
               checkQuietZones(matrix, 0, 0) &&
               checkQuietZones(matrix, 0, ModuleMatrix.MATRIX_SIZE - FinderPattern.PATTERN_SIZE) &&
               checkQuietZones(matrix, ModuleMatrix.MATRIX_SIZE - FinderPattern.PATTERN_SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        boolean[] headerBits = new boolean[8];
        System.arraycopy(matrixHelper.readBits(matrix, 9), 0, headerBits, 0, 8);
        byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
        int payloadLength = headerBytes[0];

        // Read payload and checksum bits
        boolean[] payloadBits = new boolean[8 * (payloadLength + 1)];
        System.arraycopy(matrixHelper.readBits(matrix, 9), 9, payloadBits, 0, 8 * (payloadLength + 1));
        byte[] payloadAndChecksumBytes = encoder.fromBitsToBytes(payloadBits);
        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(payloadAndChecksumBytes, 0, payloadBytes, 0, payloadLength);
        byte checksumByte = payloadAndChecksumBytes[payloadAndChecksumBytes.length - 1];

        return encoder.computeChecksum(payloadBytes) == checksumByte;
    }

    private boolean checkQuietZones(boolean[][] matrix, int row, int col) {
        FinderPattern pattern = new FinderPattern();
        List<int[]> quietZoneCells = pattern.quietZoneCells(row, col);
        for (int[] cell : quietZoneCells) {
            if (cell[0] >= 0 && cell[0] < matrix.length && cell[1] >= 0 && cell[1] < matrix.length) {
                if (matrix[cell[1]][cell[0]]) {
                    return false;
                }
            }
        }
        return true;
    }
}

class Detector {
    public String decode(boolean[][] matrix, Validator validator) {
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);

        // Read payload and checksum bits
        boolean[] headerBits = new boolean[8];
        System.arraycopy(matrixHelper.readBits(matrix, 9), 0, headerBits, 0, 8);
        byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
        int payloadLength = headerBytes[0];

        // Read payload and checksum bits
        boolean[] payloadBits = new boolean[8 * (payloadLength + 1)];
        System.arraycopy(matrixHelper.readBits(matrix, 9), 9, payloadBits, 0, 8 * (payloadLength + 1));
        byte[] payloadAndChecksumBytes = encoder.fromBitsToBytes(payloadBits);
        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(payloadAndChecksumBytes, 0, payloadBytes, 0, payloadLength);

        return new String(payloadBytes, StandardCharsets.UTF_8);
    }
}