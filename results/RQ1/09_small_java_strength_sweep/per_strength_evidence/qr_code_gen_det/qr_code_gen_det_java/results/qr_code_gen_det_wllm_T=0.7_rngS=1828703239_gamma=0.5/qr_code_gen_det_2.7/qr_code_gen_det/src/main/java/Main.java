
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        // Encode payload to bits
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place finder patterns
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
        // Example usage of the API
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String renderedMatrix = renderAscii(matrix);

        // Validate and detect payload
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no external I/O
        // System.out.println(renderedMatrix);
        // System.out.println("Valid: " + valid);
        // System.out.println("Detected Payload: " + detectedPayload);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload overflow");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = (byte) (calculateChecksum(payload));
        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i += 8) {
            for (int j = 0; j < 8; j++) {
                if (bits[i + j]) {
                    bytes[i / 8] |= 0x80 >> j;
                }
            }
        }
        return bytes;
    }

    private int calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return sum % 256;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                if (!(y == 6 || x == 6)) {
                    setCell(matrix, 0, 0, y, x, true);
                    setCell(matrix, 0, 14, y, x, true);
                    setCell(matrix, 14, 0, y, x, true);
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix, FinderPattern finderPattern) {
        finderPattern.apply(matrix, 0, 0);
        finderPattern.apply(matrix, 0, 14);
        finderPattern.apply(matrix, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isFinderOrReserved(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length && i < order.size(); i++) {
            int[] cell = order.get(i);
            matrix[cell[1]][cell[0]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount && i < order.size(); i++) {
            int[] cell = order.get(i);
            bits[i] = matrix[cell[1]][cell[0]];
        }
        return bits;
    }

    private boolean isFinderOrReserved(int x, int y) {
        return (x <= 7 && y <= 7) || (x >= 14 && y <= 7) || (x <= 7 && y >= 14);
    }

    private void setCell(boolean[][] matrix, int baseX, int baseY, int offsetX, int offsetY, boolean value) {
        matrix[baseY + offsetY][baseX + offsetX] = value;
    }
}

class FinderPattern {
    public static final int FINDER_SIZE = 7;

    public void apply(boolean[][] matrix, int row, int col) {
        for (int y = 0; y < FINDER_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE; x++) {
                if (((y == 0 || y == 6) && (x >= 0 && x <= 6))
                        || ((x == 0 || x == 6) && (y >= 0 && y <= 6))
                        || (y == 2 || y == 4)
                        || (x == 2 || x == 4)) {
                    matrix[row + y][col + x] = true; // Black
                } else {
                    matrix[row + y][col + x] = false; // White
                }
            }
        }
    }

    public boolean validate(boolean[][] matrix, int row, int col) {
        for (int y = 0; y < FINDER_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE; x++) {
                if (((y == 0 || y == 6) && (x >= 0 && x <= 6))
                        || ((x == 0 || x == 6) && (y >= 0 && y <= 6))
                        || (y == 2 || y == 4)
                        || (x == 2 || x == 4)) {
                    if (!matrix[row + y][col + x]) {
                        return false;
                    }
                } else if (matrix[row + y][col + x]) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if (y < row || y > row + 6 || x < col || x > col + 6) {
                    cells.add(new int[]{x, y});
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
            for (boolean cell : row) {
                sb.append(cell ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().trim();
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
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(matrix, 0, 0)
                && finderPattern.validate(matrix, 0, 14)
                && finderPattern.validate(matrix, 14, 0)
                && checkQuietZones(matrix, 0, 0)
                && checkQuietZones(matrix, 0, 14)
                && checkQuietZones(matrix, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int header = matrixHelper.readBits(matrix, 9)[0];

        // Extract payload and checksum bits
        boolean[] payloadBits = matrixHelper.readBits(matrix, 9 + (header * 8) + 8);
        byte[] payloadBytes = encoder.fromBitsToBytes(Arrays.copyOfRange(payloadBits, 9, 9 + (header * 8)));
        int calculatedChecksum = encoder.calculateChecksum(payloadBytes);

        // Extract checksum bits
        int extractedChecksum = 0;
        for (int i = 0; i < 8; i++) {
            if (payloadBits[9 + (header * 8) + i]) {
                extractedChecksum |= 0x80 >> i;
            }
        }

        return header == payloadBytes.length && calculatedChecksum == extractedChecksum;
    }

    private boolean checkQuietZones(boolean[][] matrix, int row, int col) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] cell : finderPattern.quietZoneCells(row, col)) {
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
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        boolean[] payloadBits = matrixHelper.readBits(matrix, 9 + 256 * 8 + 8); // Max payload
        byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
        int header = payloadBytes[0];

        // Validate header length
        if (header < 0 || header > 255 || header > payloadBytes.length - 2) {
            throw new IllegalArgumentException("Invalid header length");
        }

        // Extract payload and checksum
        byte[] extractedPayload = Arrays.copyOfRange(payloadBytes, 1, 1 + header);
        int extractedChecksum = payloadBytes[1 + header] & 0xFF;
        int calculatedChecksum = encoder.calculateChecksum(extractedPayload);

        // Validate checksum
        if (extractedChecksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(extractedPayload, StandardCharsets.UTF_8);
    }
}