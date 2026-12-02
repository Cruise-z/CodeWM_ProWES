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
                if (isReservedCell(i, j)) continue;
                cells.add(new int[]{i, j});
            }
        }
        return cells;
    }

    private boolean isReservedCell(int row, int col) {
        for (int pos : FINDER_PATTERN_POSITIONS) {
            if (row >= pos - 2 && row <= pos + 2 && col >= pos - 2 && col <= pos + 2) {
                return true;
            }
        }
        return false;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        if (cells.size() < bits.length) {
            throw new IllegalArgumentException("Insufficient data cells");
        }
        for (int i = 0; i < bits.length; i++) {
            m[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[cells.get(i)[0]][cells.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean value = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) ||
                                (i == 3 && j == 3);
                m[row + i - 3][col + j - 3] = value;
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean value = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) ||
                                (i == 3 && j == 3);
                if (m[row + i - 3][col + j - 3] != value) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) continue; // Skip the finder pattern itself
                cells.add(new int[]{row + i - 3, col + j - 3});
            }
        }
        return cells;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j] ? '#' : '.');
            }
            if (i < m.length - 1) {
                sb.append('\n');
            }
        }
        return sb.toString();
    }
}

class Validator {
    private final static int MATRIX_SIZE = 21;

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
                        if (cell[0] >= 0 && cell[0] < MATRIX_SIZE && cell[1] >= 0 && cell[1] < MATRIX_SIZE) {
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
        boolean[] bits = matrixGenerator.readBits(m, MATRIX_SIZE * MATRIX_SIZE);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int expectedLength = bytes[0] & 0xFF;
        int actualLength = bytes.length - 2;
        if (expectedLength != actualLength) {
            return false;
        }
        byte[] payload = new byte[actualLength];
        System.arraycopy(bytes, 1, payload, 0, actualLength);
        byte checksum = bytes[bytes.length - 1];
        return checksum == encoder.computeChecksum(payload);
    }
}

class Detector {
    private final static int MATRIX_SIZE = 21;

    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, MATRIX_SIZE * MATRIX_SIZE);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            throw new IllegalArgumentException("Corrupted data");
        }
        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}