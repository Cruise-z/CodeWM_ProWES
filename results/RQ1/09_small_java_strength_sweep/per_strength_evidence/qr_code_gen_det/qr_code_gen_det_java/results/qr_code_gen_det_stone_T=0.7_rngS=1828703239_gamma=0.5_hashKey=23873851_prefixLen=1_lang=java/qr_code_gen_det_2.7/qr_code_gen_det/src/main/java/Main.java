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
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        return (byte) (checksum % 256);
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 1 << (7 - j);
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDERS_COUNT = 3;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < FINDERS_COUNT; i++) {
            int row = (i == 2) ? MATRIX_SIZE - FINDER_SIZE : 0;
            int col = (i == 1) ? MATRIX_SIZE - FINDER_SIZE : 0;
            for (int r = row - QUIET_ZONE_SIZE; r <= row + FINDER_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = col - QUIET_ZONE_SIZE; c <= col + FINDER_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        m[r][c] = false;
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        int[] finderPositions = {0, MATRIX_SIZE - FINDER_SIZE};
        for (int row : finderPositions) {
            for (int col : finderPositions) {
                finderPattern.apply(m, row, col);
            }
        }
        // Place bottom left finder pattern
        finderPattern.apply(m, MATRIX_SIZE - FINDER_SIZE, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> dataCells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReservedCell(row, col)) {
                    dataCells.add(new int[]{row, col});
                }
            }
        }
        return dataCells;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col > 14) || (row > 14 && col < 7) ||
               (row > 6 && row < 14 && (col == 6 || col == 14)) || (row == 6 && (col > 6 && col < 14));
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        if (dataCells.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflows matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = dataCells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = dataCells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int INNER_WHITE_SIZE = 5;
    private static final int CORE_BLACK_SIZE = 3;

    void apply(boolean[][] m, int row, int col) {
        // Draw outer black border
        for (int r = row; r < row + SIZE; r++) {
            for (int c = col; c < col + SIZE; c++) {
                m[r][c] = true;
            }
        }
        // Draw inner white ring
        for (int r = row + 1; r < row + 1 + INNER_WHITE_SIZE; r++) {
            for (int c = col + 1; c < col + 1 + INNER_WHITE_SIZE; c++) {
                m[r][c] = false;
            }
        }
        // Draw black core
        for (int r = row + 2; r < row + 2 + CORE_BLACK_SIZE; r++) {
            for (int c = col + 2; c < col + 2 + CORE_BLACK_SIZE; c++) {
                m[r][c] = true;
            }
        }
        // Draw white center
        m[row + 3][col + 3] = false;
    }

    boolean validate(boolean[][] m, int row, int col) {
        // Check outer black border
        for (int r = row; r < row + SIZE; r++) {
            for (int c = col; c < col + SIZE; c++) {
                if ((r == row || r == row + SIZE - 1 || c == col || c == col + SIZE - 1) && !m[r][c]) {
                    return false;
                }
            }
        }
        // Check inner white ring
        for (int r = row + 1; r < row + 1 + INNER_WHITE_SIZE; r++) {
            for (int c = col + 1; c < col + 1 + INNER_WHITE_SIZE; c++) {
                if (m[r][c]) {
                    return false;
                }
            }
        }
        // Check black core
        for (int r = row + 2; r < row + 2 + CORE_BLACK_SIZE; r++) {
            for (int c = col + 2; c < col + 2 + CORE_BLACK_SIZE; c++) {
                if (!m[r][c]) {
                    return false;
                }
            }
        }
        // Check white center
        return !m[row + 3][col + 3];
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + SIZE; r++) {
            for (int c = col - 1; c <= col + SIZE; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21 && !((r >= row && r < row + SIZE) && (c >= col && c < col + SIZE))) {
                    quietZone.add(new int[]{r, c});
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
        int[] finderPositions = {0, MATRIX_SIZE - FinderPattern.SIZE};
        for (int row : finderPositions) {
            for (int col : finderPositions) {
                if (!finderPattern.validate(m, row, col)) {
                    return false;
                }
            }
        }
        // Check bottom left finder pattern
        if (!finderPattern.validate(m, MATRIX_SIZE - FinderPattern.SIZE, 0)) {
            return false;
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        int bitCount = 256; // Assuming the worst case for testing purposes
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte expectedLength = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = encoder.calculateChecksum(java.util.Arrays.copyOfRange(bytes, 1, bytes.length - 1));
        return expectedLength == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    private static final int PAYLOAD_OFFSET = 2;
    private static final int CHECKSUM_OFFSET = 255;

    String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        int bitCount = 256; // Assuming the worst case for testing purposes
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            throw new IllegalArgumentException("Malformed payload");
        }
        byte length = bytes[0];
        byte[] payloadBytes = java.util.Arrays.copyOfRange(bytes, PAYLOAD_OFFSET, PAYLOAD_OFFSET + length);
        byte checksum = bytes[CHECKSUM_OFFSET - 2]; // Adjusted for the offset
        byte calculatedChecksum = encoder.calculateChecksum(payloadBytes);
        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}