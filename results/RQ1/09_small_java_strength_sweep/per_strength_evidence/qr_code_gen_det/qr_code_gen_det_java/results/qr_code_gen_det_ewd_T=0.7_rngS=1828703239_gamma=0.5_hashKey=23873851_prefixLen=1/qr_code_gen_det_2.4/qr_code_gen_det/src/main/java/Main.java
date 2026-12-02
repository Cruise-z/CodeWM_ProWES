import java.util.ArrayList;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = (MATRIX_SIZE * MATRIX_SIZE) / 8 - 2; // 2 for header and checksum

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output or IO side effects
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum allowed length.");
        }

        BitEncoder encoder = new BitEncoder();
        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixGenerator = new ModuleMatrix(MATRIX_SIZE);
        boolean[][] matrix = matrixGenerator.newMatrix();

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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        Detector detector = new Detector(matrix);
        return detector.decode();
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = calculateChecksum(payload);
        return packet;
    }

    private byte calculateChecksum(byte[] bytes) {
        int checksum = 0;
        for (byte b : bytes) {
            checksum += (int) (b & 0xFF);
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
                bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE;
    private static final int[] FINDER_POSITIONS;
    private static final int QUIET_ZONE_SIZE;

    static {
        SIZE = 21;
        FINDER_POSITIONS = new int[]{0, SIZE - 7};
        QUIET_ZONE_SIZE = 1;
    }

    private final int size;

    ModuleMatrix(int size) {
        this.size = size;
    }

    boolean[][] newMatrix() {
        boolean[][] matrix = new boolean[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrix[i][j] = false;
            }
        }
        return matrix;
    }

    void reserveFinderZones(boolean[][] m) {
        for (int pos : FINDER_POSITIONS) {
            for (int i = pos - QUIET_ZONE_SIZE; i <= pos + 7 + QUIET_ZONE_SIZE; i++) {
                for (int j = pos - QUIET_ZONE_SIZE; j <= pos + 7 + QUIET_ZONE_SIZE; j++) {
                    if (i >= 0 && i < size && j >= 0 && j < size) {
                        m[i][j] = true;
                    }
                }
            }
        }

        // Mark quiet zones explicitly
        for (int pos : FINDER_POSITIONS) {
            for (int i = pos - QUIET_ZONE_SIZE; i <= pos + 7 + QUIET_ZONE_SIZE; i++) {
                for (int j = pos - QUIET_ZONE_SIZE; j <= pos + 7 + QUIET_ZONE_SIZE; j++) {
                    if (i < pos || i >= pos + 7 + 1 || j < pos || j >= pos + 7 + 1) {
                        if (i >= 0 && i < size && j >= 0 && j < size) {
                            m[i][j] = false;
                        }
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        for (int row : FINDER_POSITIONS) {
            for (int col : FINDER_POSITIONS) {
                pattern.apply(m, row, col);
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
        for (int pos : FINDER_POSITIONS) {
            if ((row >= pos - QUIET_ZONE_SIZE && row < pos + 7 + 1 + QUIET_ZONE_SIZE) &&
                (col >= pos - QUIET_ZONE_SIZE && col < pos + 7 + 1 + QUIET_ZONE_SIZE)) {
                return true;
            }
        }
        return false;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(size);
        int bitIndex = 0;
        for (int[] cell : cells) {
            if (bitIndex < bits.length) {
                m[cell[0]][cell[1]] = bits[bitIndex++];
            } else {
                break;
            }
        }

        if (bitIndex < bits.length) {
            throw new IllegalArgumentException("Payload exceeds data matrix capacity.");
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(size);
        boolean[] bits = new boolean[bitCount];
        int bitIndex = 0;
        for (int[] cell : cells) {
            if (bitIndex < bitCount) {
                bits[bitIndex++] = m[cell[0]][cell[1]];
            } else {
                break;
            }
        }
        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] TEMPLATE;
    private static final int SIZE;
    private static final int INNER_SIZE;
    private static final int CORE_SIZE;

    static {
        SIZE = 7;
        INNER_SIZE = 5;
        CORE_SIZE = 3;
        TEMPLATE = new boolean[SIZE][SIZE];

        // Outer layer
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                TEMPLATE[i][j] = true;
            }
        }

        // Inner layer
        for (int i = 1; i < SIZE - 1; i++) {
            for (int j = 1; j < SIZE - 1; j++) {
                TEMPLATE[i][j] = false;
            }
        }

        // Core layer
        for (int i = 2; i < SIZE - 2; i++) {
            for (int j = 2; j < SIZE - 2; j++) {
                TEMPLATE[i][j] = true;
            }
        }

        // Center point
        TEMPLATE[SIZE / 2][SIZE / 2] = false;
    }

    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                int r = row + i;
                int c = col + j;
                if (r < m.length && c < m[0].length) {
                    m[r][c] = TEMPLATE[i][j];
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                int r = row + i;
                int c = col + j;
                if (r < m.length && c < m[0].length && m[r][c] != TEMPLATE[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        int quietZoneSize = ModuleMatrix.QUIET_ZONE_SIZE;
        for (int i = row - quietZoneSize; i < row + SIZE + quietZoneSize; i++) {
            for (int j = col - quietZoneSize; j < col + SIZE + quietZoneSize; j++) {
                if ((i < row || i >= row + SIZE) || (j < col || j >= col + SIZE)) {
                    if (i >= 0 && i < ModuleMatrix.SIZE && j >= 0 && j < ModuleMatrix.SIZE) {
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
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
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
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        for (int row : ModuleMatrix.FINDER_POSITIONS) {
            for (int col : ModuleMatrix.FINDER_POSITIONS) {
                if (!pattern.validate(m, row, col)) {
                    return false;
                }
                List<int[]> quietZone = pattern.quietZoneCells(row, col);
                for (int[] cell : quietZone) {
                    if (m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix(ModuleMatrix.SIZE);
        boolean[] bits = matrixGenerator.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int expectedLength = bytes[0] & 0xFF;
        int checksumIndex = bytes.length - 1;
        byte[] payloadBytes = new byte[expectedLength];
        System.arraycopy(bytes, 1, payloadBytes, 0, expectedLength);

        byte calculatedChecksum = encoder.calculateChecksum(payloadBytes);
        byte providedChecksum = bytes[checksumIndex];

        return calculatedChecksum == providedChecksum;
    }
}

class Detector {
    private final boolean[][] matrix;
    private final ModuleMatrix matrixGenerator;

    Detector(boolean[][] matrix) {
        this.matrix = matrix;
        this.matrixGenerator = new ModuleMatrix(ModuleMatrix.SIZE);
    }

    String decode() {
        boolean[] bits = matrixGenerator.readBits(matrix, ModuleMatrix.SIZE * ModuleMatrix.SIZE);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}