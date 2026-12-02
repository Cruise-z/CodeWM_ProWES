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
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = computeChecksum(payload);
        return packet;
    }

    private byte computeChecksum(byte[] bytes) {
        int checksum = 0;
        for (byte b : bytes) {
            checksum += b & 0xFF;
        }
        return (byte) (checksum % 256);
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;
    private static final int[] FINDER_PATTERN_POSITIONS = {0, 7, 14};

    boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        return matrix;
    }

    void reserveFinderZones(boolean[][] m) {
        for (int pos : FINDER_PATTERN_POSITIONS) {
            for (int i = pos - 2; i <= pos + 2; i++) {
                for (int j = pos - 2; j <= pos + 2; j++) {
                    if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                        m[i][j] = true; // Mark reserved area as black
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        for (int pos : FINDER_PATTERN_POSITIONS) {
            for (int qPos : FINDER_PATTERN_POSITIONS) {
                if ((pos == 0 && qPos == 0) || (pos == 0 && qPos == 14) || (pos == 14 && qPos == 0)) {
                    pattern.apply(m, pos, qPos);
                }
            }
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedCell(i, j)) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }

    private boolean isReservedCell(int row, int col) {
        for (int pos : FINDER_PATTERN_POSITIONS) {
            if (Math.abs(row - pos) <= 2 && Math.abs(col - pos) <= 2) {
                return true;
            }
        }
        return false;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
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
    private static final int CORE_SIZE = 3;
    private static final int QUIET_ZONE = 1;

    void apply(boolean[][] m, int row, int col) {
        // Draw the 7x7 outer black border
        for (int i = row; i < row + SIZE; i++) {
            for (int j = col; j < col + SIZE; j++) {
                m[i][j] = true;
            }
        }

        // Draw the 5x5 inner white ring
        for (int i = row + 1; i < row + SIZE - 1; i++) {
            for (int j = col + 1; j < col + SIZE - 1; j++) {
                m[i][j] = false;
            }
        }

        // Draw the 3x3 black core
        for (int i = row + 2; i < row + SIZE - 2; i++) {
            for (int j = col + 2; j < col + SIZE - 2; j++) {
                m[i][j] = true;
            }
        }

        // Draw the 1x1 white center
        m[row + 3][col + 3] = false;

        // Enforce the 1-cell wide quiet zone around the finder pattern
        for (int i = row - QUIET_ZONE; i <= row + SIZE + QUIET_ZONE; i++) {
            for (int j = col - QUIET_ZONE; j <= col + SIZE + QUIET_ZONE; j++) {
                if (i < 0 || i >= m.length || j < 0 || j >= m[i].length) {
                    continue;
                }
                if (Math.abs(i - (row + 3)) > 3 || Math.abs(j - (col + 3)) > 3) {
                    m[i][j] = false;
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        // Validate the 7x7 outer black border
        for (int i = row; i < row + SIZE; i++) {
            for (int j = col; j < col + SIZE; j++) {
                if (i < 0 || i >= m.length || j < 0 || j >= m[i].length) {
                    return false;
                }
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

        // Validate the 3x3 black core
        for (int i = row + 2; i < row + SIZE - 2; i++) {
            for (int j = col + 2; j < col + SIZE - 2; j++) {
                if (i < 0 || i >= m.length || j < 0 || j >= m[i].length) {
                    return false;
                }
                if (!m[i][j]) {
                    return false;
                }
            }
        }

        // Validate the 1x1 white center
        if (row + 3 < 0 || row + 3 >= m.length || col + 3 < 0 || col + 3 >= m[row + 3].length) {
            return false;
        }
        if (m[row + 3][col + 3]) {
            return false;
        }

        // Validate quiet zone
        for (int i = row - QUIET_ZONE; i <= row + SIZE + QUIET_ZONE; i++) {
            for (int j = col - QUIET_ZONE; j <= col + SIZE + QUIET_ZONE; j++) {
                if (i < 0 || i >= m.length || j < 0 || j >= m[i].length) {
                    continue;
                }
                if (Math.abs(i - (row + 3)) > 3 || Math.abs(j - (col + 3)) > 3) {
                    if (m[i][j]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - QUIET_ZONE; i <= row + SIZE + QUIET_ZONE; i++) {
            for (int j = col - QUIET_ZONE; j <= col + SIZE + QUIET_ZONE; j++) {
                if (Math.abs(i - (row + 3)) > 3 || Math.abs(j - (col + 3)) > 3) {
                    quietZone.add(new int[]{i, j});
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
        FinderPattern pattern = new FinderPattern();
        for (int pos : ModuleMatrix.FINDER_PATTERN_POSITIONS) {
            for (int qPos : ModuleMatrix.FINDER_PATTERN_POSITIONS) {
                if ((pos == 0 && qPos == 0) || (pos == 0 && qPos == 14) || (pos == 14 && qPos == 0)) {
                    if (!pattern.validate(m, pos, qPos)) {
                        return false;
                    }
                    for (int[] cell : pattern.quietZoneCells(pos, qPos)) {
                        if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m[cell[0]].length) {
                            if (m[cell[0]][cell[1]]) {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 256 * 8); // Assuming the worst case scenario for testing
        byte[] packet = encoder.fromBitsToBytes(bits);
        if (packet.length < 2) {
            return false;
        }
        int declaredLength = packet[0] & 0xFF;
        if (declaredLength + 2 > packet.length) {
            return false;
        }
        byte[] payload = new byte[declaredLength];
        System.arraycopy(packet, 1, payload, 0, declaredLength);
        byte checksum = packet[declaredLength + 1];
        return checksum == encoder.computeChecksum(payload);
    }
}

class Detector {
    private static final int MATRIX_SIZE = 21;

    String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 256 * 8); // Assuming the worst case scenario for testing
        byte[] packet = encoder.fromBitsToBytes(bits);
        if (packet.length < 2) {
            throw new IllegalArgumentException("Corrupted data: insufficient bytes for header and checksum");
        }
        int declaredLength = packet[0] & 0xFF;
        if (declaredLength + 2 > packet.length) {
            throw new IllegalArgumentException("Corrupted data: payload exceeds declared length");
        }
        byte[] payload = new byte[declaredLength];
        System.arraycopy(packet, 1, payload, 0, declaredLength);
        byte checksum = packet[declaredLength + 1];
        if (checksum != encoder.computeChecksum(payload)) {
            throw new IllegalArgumentException("Corrupted data: invalid checksum");
        }
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}