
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

        // Reserve and place finder patterns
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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedMatrix = renderAscii(matrix);

        System.out.println("Encoded Matrix:\n" + renderedMatrix);

        boolean valid = validate(matrix);
        System.out.println("Valid matrix: " + valid);

        String detectedPayload = detectPayload(matrix);
        System.out.println("Detected payload: " + detectedPayload);

        // Ensure the detected payload matches the original
        assert detectedPayload.equals(fixturePayload) : "Detected payload does not match the original";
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
                bits.add(((b >> shift) & 1) == 1);
            }
        }
        return convertToBooleanArray(bits);
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        List<Byte> bytes = new ArrayList<>();
        for (int i = 0; i < bits.length / 8; i++) {
            byte b = 0;
            for (int shift = 0; shift < 8; shift++) {
                b |= (bits[i * 8 + shift] ? 1 : 0) << (7 - shift);
            }
            bytes.add(b);
        }
        return convertToByteArray(bytes);
    }

    private byte[] concatenate(byte[]... arrays) {
        int length = 0;
        for (byte[] array : arrays) {
            length += array.length;
        }
        byte[] result = new byte[length];
        int index = 0;
        for (byte[] array : arrays) {
            System.arraycopy(array, 0, result, index, array.length);
            index += array.length;
        }
        return result;
    }
    
    private boolean[] convertToBooleanArray(List<Boolean> list) {
        return list.stream().map(Boolean::booleanValue).toArray(boolean[]::new);
    }
    
    private byte[] convertToByteArray(List<Byte> list) {
        return list.stream().map(Byte::byteValue).toArray(byte[]::new);
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int y : new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}) {
            for (int x : new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}) {
                if (isFinderZoneCell(y, x) || isReservedQuietZoneCell(y, x)) {
                    matrix[y][x] = true; // Reserve as white, will set actual color later
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix) {
        FinderPattern pattern = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            pattern.apply(matrix, pos[0], pos[1]);
        }
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isFinderZoneCell(y, x) && !isReservedQuietZoneCell(y, x)) {
                    cells.add(new int[]{y, x});
                }
            }
        }
        return cells;
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length && i < cells.size(); i++) {
            matrix[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
        }
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload overflowed the matrix");
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        List<Boolean> bits = new ArrayList<>(bitCount);
        for (int i = 0; i < bitCount; i++) {
            if (i >= cells.size()) {
                throw new IllegalArgumentException("Requesting more bits than matrix can hold");
            }
            bits.add(matrix[cells.get(i)[0]][cells.get(i)[1]]);
        }
        return bits.stream().map(Boolean::booleanValue).toArray(boolean[]::new);
    }

    private boolean isFinderZoneCell(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= MATRIX_SIZE - 7) || (col < 7 && row >= MATRIX_SIZE - 7);
    }

    private boolean isReservedQuietZoneCell(int row, int col) {
        return (isQuietZone(row, col, 0, 0) || isQuietZone(row, col, 0, 14) || isQuietZone(row, col, 14, 0));
    }

    private boolean isQuietZone(int row, int col, int topLeftRow, int topLeftCol) {
        return Math.abs(row - topLeftRow) < 8 && Math.abs(col - topLeftCol) < 8;
    }
}

class FinderPattern {
    public static final int[][] FINDER_PATTERN_TEMPLATE = {
        {1, 1, 1, 1, 1, 1, 1},
        {1, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 1, 0, 1},
        {1, 0, 1, 1, 1, 0, 1},
        {1, 0, 1, 1, 1, 0, 1},
        {1, 0, 0, 0, 0, 0, 1},
        {1, 1, 1, 1, 1, 1, 1}
    };
    public static final int TEMPLATE_SIZE = FINDER_PATTERN_TEMPLATE.length;

    public void apply(boolean[][] matrix, int row, int col) {
        for (int y = 0; y < TEMPLATE_SIZE; y++) {
            for (int x = 0; x < TEMPLATE_SIZE; x++) {
                if (FINDER_PATTERN_TEMPLATE[y][x] == 1) {
                    matrix[row + y][col + x] = true; // Black
                } else {
                    matrix[row + y][col + x] = false; // White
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
        for (int y = row - 1; y < row + TEMPLATE_SIZE + 1; y++) {
            for (int x = col - 1; x < col + TEMPLATE_SIZE + 1; x++) {
                if (y < 0 || x < 0 || y >= ModuleMatrix.MATRIX_SIZE || x >= ModuleMatrix.MATRIX_SIZE
                        || (y < row + TEMPLATE_SIZE && x < col + TEMPLATE_SIZE
                                && (y < row || x < col || y >= row + 7 || x >= col + 7))) {
                    cells.add(new int[]{y, x});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    public String toAscii(boolean[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean b : row) {
                sb.append(b ? "#" : ".");
            }
            sb.append("\n");
        }
        return sb.toString().trim(); // Trim removes the final newline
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
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            if (!pattern.validate(matrix, pos[0], pos[1])) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<Integer> dataCellsIndices = new ArrayList<>();

        // Extract payload bytes, including length and checksum bytes
        List<Integer> bytes = new ArrayList<>();
        for (int bitIndex = 0; bitIndex < matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).size(); bitIndex += 8) {
            boolean[] byteBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                byteBits[i] = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).get(bitIndex + i)[1];
            }
            bytes.add(BitEncoder.convertToByteArray(new Boolean[]{byteBits[0], byteBits[1], byteBits[2], byteBits[3], byteBits[4], byteBits[5], byteBits[6], byteBits[7]})[0] & 0xFF);
        }
        // Validate header length
        int declaredPayloadLength = bytes.get(0);
        // Validate checksum
        int computedChecksum = bytes.subList(1, 1 + declaredPayloadLength).stream()
                                    .mapToInt(i -> i)
                                    .sum() % 256;
        return computedChecksum == bytes.get(declaredPayloadLength + 1);       
    }
    
    public static int computeChecksum(List<Integer> bytes) {
        return bytes.stream()
                    .mapToInt(i -> i)
                    .sum() % 256;
    }
    
    public static boolean[] convertToBooleanArray(Boolean[] array) {
        return Arrays.stream(array)
                     .map(Boolean::booleanValue)
                     .toArray(boolean[]::new);
    }
}

class Detector {
    public static final int HEADER_BYTE_SIZE = 1; // Length
    public static final int PAYLOAD_HEADER_OFFSET = HEADER_BYTE_SIZE;
    public static final int CHECKSUM_BYTE_SIZE = 1;

    public String decode(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<Integer> dataCellsIndices = new ArrayList<>();

        // Extract payload bytes, including length and checksum bytes
        List<Integer> bytes = new ArrayList<>();
        for (int bitIndex = 0; bitIndex < matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).size(); bitIndex += 8) {
            boolean[] byteBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                byteBits[i] = matrix[matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).get(bitIndex + i)[0]]
                                    [matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).get(bitIndex + i)[1]];
            }
            bytes.add(BitEncoder.convertToByteArray(new Boolean[]{byteBits[0], byteBits[1], byteBits[2], byteBits[3], byteBits[4], byteBits[5], byteBits[6], byteBits[7]})[0] & 0xFF);
        }
        // Validate header length
        int declaredPayloadLength = bytes.get(0);
        // Validate checksum
        int computedChecksum = bytes.subList(PAYLOAD_HEADER_OFFSET, PAYLOAD_HEADER_OFFSET + declaredPayloadLength).stream()
                                    .mapToInt(i -> i)
                                    .sum() % 256;
        
        // Extract payload bytes (excluding the length and checksum bytes)
        List<Integer> extractedPayloadBytes = bytes.subList(PAYLOAD_HEADER_OFFSET, PAYLOAD_HEADER_OFFSET + declaredPayloadLength);

        // Verify the checksum matches
        if (computedChecksum != bytes.get(declaredPayloadLength + 1)) {
            throw new IllegalArgumentException("Invalid matrix checksum mismatch");
        }
        // Decode payload bytes to text
        return new String(extractedPayloadBytes.stream()
                                             .mapInt(i -> (int) i)
                                             .toArray(), StandardCharsets.UTF_8);
    }
}