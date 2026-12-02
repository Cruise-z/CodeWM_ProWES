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
            throw new IllegalArgumentException("Payload exceeds maximum size of " + MAX_PAYLOAD_SIZE + " bytes.");
        }
        return bytes;
    }

    byte[] buildPacket(byte[] payload) {
        if (payload.length > MAX_PAYLOAD_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum size of " + MAX_PAYLOAD_SIZE + " bytes.");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = (byte) (calculateChecksum(payload));
        return packet;
    }

    int calculateChecksum(byte[] bytes) {
        int checksum = 0;
        for (byte b : bytes) {
            checksum += (b & 0xFF);
        }
        return checksum % 256;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 0x01) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        int length = bits.length / 8;
        byte[] bytes = new byte[length];
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + j] ? 1 : 0));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;

    boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[MATRIX_SIZE][MATRIX_SIZE];
        return matrix;
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
            }
        }
        for (int i = 0; i < 7; i++) {
            for (int j = MATRIX_SIZE - 7; j < MATRIX_SIZE; j++) {
                m[i][j] = true;
            }
        }
        for (int i = MATRIX_SIZE - 7; i < MATRIX_SIZE; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
            }
        }
        // Apply quiet zone
        applyQuietZone(m, 0, 0);
        applyQuietZone(m, 0, MATRIX_SIZE - 7);
        applyQuietZone(m, MATRIX_SIZE - 7, 0);
    }

    private void applyQuietZone(boolean[][] m, int row, int col) {
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                    if (i < row || i > row + 6 || j < col || j > col + 6) {
                        m[i][j] = false;
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, MATRIX_SIZE - 7);
        finderPattern.apply(m, MATRIX_SIZE - 7, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (isReservedCell(i, j)) {
                    continue;
                }
                cells.add(new int[]{i, j});
            }
        }
        return cells;
    }

    private boolean isReservedCell(int row, int col) {
        // Check finder patterns and quiet zones
        return (row < 7 && col < 7) ||
               (row < 7 && col >= MATRIX_SIZE - 7) ||
               (row >= MATRIX_SIZE - 7 && col < 7);
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload exceeds the capacity of the matrix.");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int INNER_SIZE = 5;
    private static final int CORE_SIZE = 3;

    void apply(boolean[][] m, int row, int col) {
        // Outer black border
        for (int i = row; i < row + SIZE; i++) {
            for (int j = col; j < col + SIZE; j++) {
                m[i][j] = true;
            }
        }
        // Inner white ring
        for (int i = row + 1; i < row + 1 + INNER_SIZE; i++) {
            for (int j = col + 1; j < col + 1 + INNER_SIZE; j++) {
                m[i][j] = false;
            }
        }
        // Black core
        for (int i = row + 2; i < row + 2 + CORE_SIZE; i++) {
            for (int j = col + 2; j < col + 2 + CORE_SIZE; j++) {
                m[i][j] = true;
            }
        }
        // White center
        m[row + 3][col + 3] = false;
    }

    boolean validate(boolean[][] m, int row, int col) {
        // Validate outer black border
        for (int i = row; i < row + SIZE; i++) {
            for (int j = col; j < col + SIZE; j++) {
                if (i == row || i == row + SIZE - 1 || j == col || j == col + SIZE - 1) {
                    if (!m[i][j]) {
                        return false;
                    }
                } else {
                    if (m[i][j]) {
                        return false;
                    }
                }
            }
        }
        // Validate inner white ring
        for (int i = row + 1; i < row + 1 + INNER_SIZE; i++) {
            for (int j = col + 1; j < col + 1 + INNER_SIZE; j++) {
                if (m[i][j]) {
                    return false;
                }
            }
        }
        // Validate black core
        for (int i = row + 2; i < row + 2 + CORE_SIZE; i++) {
            for (int j = col + 2; j < col + 2 + CORE_SIZE; j++) {
                if (!m[i][j]) {
                    return false;
                }
            }
        }
        // Validate white center
        if (m[row + 3][col + 3]) {
            return false;
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i >= 0 && i < ModuleMatrix.MATRIX_SIZE && j >= 0 && j < ModuleMatrix.MATRIX_SIZE) {
                    if (i < row || i > row + 6 || j < col || j > col + 6) {
                        quietZone.add(new int[]{i, j});
                    }
                }
            }
        }
        return quietZone;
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
    private static final int MATRIX_SIZE = 21;

    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, MATRIX_SIZE - 7) &&
               finderPattern.validate(m, MATRIX_SIZE - 7, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 256 * 8); // Read up to 256 bytes of data
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int expectedLength = bytes[0] & 0xFF;
        if (expectedLength + 2 != bytes.length) {
            return false;
        }
        byte[] payload = new byte[expectedLength];
        System.arraycopy(bytes, 1, payload, 0, expectedLength);
        int calculatedChecksum = encoder.calculateChecksum(payload);
        int receivedChecksum = bytes[expectedLength + 1] & 0xFF;
        return calculatedChecksum == receivedChecksum;
    }
}

class Detector {
    private static final int MATRIX_SIZE = 21;

    String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 256 * 8); // Read up to 256 bytes of data
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid matrix: insufficient data to decode payload.");
        }
        int payloadLength = bytes[0] & 0xFF;
        if (payloadLength + 2 != bytes.length) {
            throw new IllegalArgumentException("Invalid matrix: payload length mismatch.");
        }
        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}