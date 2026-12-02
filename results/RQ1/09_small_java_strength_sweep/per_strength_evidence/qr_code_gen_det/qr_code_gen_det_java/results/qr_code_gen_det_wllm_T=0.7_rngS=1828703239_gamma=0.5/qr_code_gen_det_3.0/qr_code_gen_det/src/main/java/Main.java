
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

        // Write payload bits to matrix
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
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedMatrix = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no external output
        // System.out.println(renderedMatrix); // Commented out for no external output
        // System.out.println("Valid: " + valid); // Commented out for no external output
        // System.out.println("Detected: " + detectedPayload); // Commented out for no external output
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        byte[] header = {(byte) payload.length};
        byte checksum = calculateChecksum(payload);
        return concatenate(header, payload, checksum);
    }

    private byte calculateChecksum(byte[] payload) {
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return checksum;
    }

    private byte[] concatenate(byte[] header, byte[] payload, byte checksum) {
        byte[] packet = new byte[header.length + payload.length + 1];
        System.arraycopy(header, 0, packet, 0, header.length);
        System.arraycopy(payload, 0, packet, header.length, payload.length);
        packet[packet.length - 1] = checksum;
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
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 0x80 >> (i % 8);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            for (int r = corner[0] - 2; r <= corner[0] + 2; r++) {
                for (int c = corner[1] - 2; c <= corner[1] + 2; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        matrix[r][c] = true; // Reserve as black
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix) {
        FinderPattern fp = new FinderPattern();
        for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            fp.apply(matrix, corner[0], corner[1]);
        }
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReserved(r, c)) {
                    order.add(new int[]{r, c});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            matrix[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            bits[i] = matrix[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }

    private boolean isReserved(int row, int col) {
        return isWithinFinderPattern(row, col, 0, 0) ||
               isWithinFinderPattern(row, col, 0, 14) ||
               isWithinFinderPattern(row, col, 14, 0) ||
               isWithinQuietZone(row, col, 0, 0) ||
               isWithinQuietZone(row, col, 0, 14) ||
               isWithinQuietZone(row, col, 14, 0);
    }

    private boolean isWithinFinderPattern(int row, int col, int baseRow, int baseCol) {
        return Math.abs(row - baseRow) < 4 && Math.abs(col - baseCol) < 4;
    }

    private boolean isWithinQuietZone(int row, int col, int baseRow, int baseCol) {
        return Math.abs(row - baseRow) < 5 && Math.abs(col - baseCol) < 5 &&
               !(Math.abs(row - baseRow) < 4 && Math.abs(col - baseCol) < 4);
    }
}

class FinderPattern {
    public static final int FINDER_SIZE = 7;

    public void apply(boolean[][] matrix, int row, int col) {
        // Outer black border
        fillRect(matrix, row, col, 0, 0, 6, 6, true);
        // Inner white ring
        fillRect(matrix, row, col, 1, 1, 4, 4, false);
        // Inner black core
        fillRect(matrix, row, col, 2, 2, 2, 2, true);
        // White center
        fillRect(matrix, row, col, 3, 3, 0, 0, false);
    }

    public boolean validate(boolean[][] matrix, int row, int col) {
        // Validate outer black border
        if (!isUniformRect(matrix, row, col, 0, 0, 6, 6, true)) {
            return false;
        }
        // Validate inner white ring
        if (!isUniformRect(matrix, row, col, 1, 1, 4, 4, false)) {
            return false;
        }
        // Validate inner black core
        if (!isUniformRect(matrix, row, col, 2, 2, 2, 2, true)) {
            return false;
        }
        // Validate white center
        return isUniformRect(matrix, row, col, 3, 3, 0, 0, false);
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 4; r <= row + 4; r++) {
            for (int c = col - 4; c <= col + 4; c++) {
                if (Math.abs(r - row) > 2 || Math.abs(c - col) > 2) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
    }

    private void fillRect(boolean[][] matrix, int baseRow, int baseCol, int offX, int offY, int width, int height, boolean value) {
        for (int r = baseRow + offY; r <= baseRow + offY + height; r++) {
            for (int c = baseCol + offX; c <= baseCol + offX + width; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    matrix[r][c] = value;
                }
            }
        }
    }

    private boolean isUniformRect(boolean[][] matrix, int baseRow, int baseCol, int offX, int offY, int width, int height, boolean value) {
        for (int r = baseRow + offY; r <= baseRow + offY + height; r++) {
            for (int c = baseCol + offX; c <= baseCol + offX + width; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21 && matrix[r][c] != value) {
                    return false;
                }
            }
        }
        return true;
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
        return sb.toString().trim(); // Trim last newline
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
        FinderPattern fp = new FinderPattern();
        for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            if (!fp.validate(matrix, corner[0], corner[1])) {
                return false;
            }
            for (int[] qz : fp.quietZoneCells(corner[0], corner[1])) {
                if (matrix[qz[0]][qz[1]] == true) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitCount = order.size() - 8 - 2; // header(8) + checksum(2)
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                return false;
            }
            bits[i] = matrix[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] payloadBytes = encoder.fromBitsToBytes(bits);
        if (payloadBytes.length == 0) {
            return false;
        }
        byte expectedLength = payloadBytes[0];
        if (payloadBytes.length - 1 != expectedLength) {
            return false;
        }
        byte[] payload = Arrays.copyOfRange(payloadBytes, 1, 1 + expectedLength);
        byte checksum = payloadBytes[expectedLength + 1];
        return encoder.calculateChecksum(payload) == checksum;
    }
}

class Detector {
    public String decode(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitCount = order.size() - 8 - 2; // header(8) + checksum(2)
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            bits[i] = matrix[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] payloadBytes = encoder.fromBitsToBytes(bits);
        if (payloadBytes.length == 0) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        byte expectedLength = payloadBytes[0];
        if (payloadBytes.length - 1 != expectedLength) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        byte[] payload = Arrays.copyOfRange(payloadBytes, 1, 1 + expectedLength);
        return new String(payload, StandardCharsets.UTF_8);
    }
}