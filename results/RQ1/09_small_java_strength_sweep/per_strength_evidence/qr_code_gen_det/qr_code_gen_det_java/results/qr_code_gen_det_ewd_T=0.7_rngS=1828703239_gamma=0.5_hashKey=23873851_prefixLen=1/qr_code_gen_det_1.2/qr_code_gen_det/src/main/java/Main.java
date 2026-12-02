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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    private static final int MAX_PAYLOAD_LENGTH = 255; // 1 byte for length

    byte[] utf8Bytes(String s) {
        byte[] bytes = s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        if (bytes.length > MAX_PAYLOAD_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }
        return bytes;
    }

    byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = computeChecksum(payload);
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = (byte) checksum;
        return packet;
    }

    private int computeChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
        }
        return checksum % 256;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] & (1 << (7 - j))) != 0);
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
    private static final int FINDERS_COUNT = 3;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int[][] FINDER_POSITIONS = {{0, 0}, {0, 14}, {14, 0}};

    boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        for (boolean[] row : matrix) {
            java.util.Arrays.fill(row, false);
        }
        return matrix;
    }

    void reserveFinderZones(boolean[][] m) {
        for (int[] pos : FINDER_POSITIONS) {
            int x = pos[0];
            int y = pos[1];
            for (int i = x - QUIET_ZONE_SIZE; i <= x + 7 + QUIET_ZONE_SIZE; i++) {
                for (int j = y - QUIET_ZONE_SIZE; j <= y + 7 + QUIET_ZONE_SIZE; j++) {
                    if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                        m[i][j] = true;
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : FINDER_POSITIONS) {
            finderPattern.apply(m, pos[0], pos[1]);
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> dataCells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    dataCells.add(new int[]{row, col});
                }
            }
        }
        return dataCells;
    }

    private boolean isReserved(int row, int col) {
        for (int[] pos : FINDER_POSITIONS) {
            int x = pos[0];
            int y = pos[1];
            if (Math.abs(x - row) <= 7 + QUIET_ZONE_SIZE && Math.abs(y - col) <= 7 + QUIET_ZONE_SIZE) {
                return true;
            }
        }
        return false;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > dataCells.size()) {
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
    private static final int PATTERN_SIZE = 7;

    void apply(boolean[][] m, int row, int col) {
        int[][] template = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };

        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                if (row + i < ModuleMatrix.MATRIX_SIZE && col + j < ModuleMatrix.MATRIX_SIZE) {
                    m[row + i][col + j] = template[i][j] == 1;
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        int[][] template = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };

        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                if (row + i < ModuleMatrix.MATRIX_SIZE && col + j < ModuleMatrix.MATRIX_SIZE) {
                    if (m[row + i][col + j] != (template[i][j] == 1)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - ModuleMatrix.QUIET_ZONE_SIZE; i <= row + PATTERN_SIZE + ModuleMatrix.QUIET_ZONE_SIZE; i++) {
            for (int j = col - ModuleMatrix.QUIET_ZONE_SIZE; j <= col + PATTERN_SIZE + ModuleMatrix.QUIET_ZONE_SIZE; j++) {
                if (i >= 0 && i < ModuleMatrix.MATRIX_SIZE && j >= 0 && j < ModuleMatrix.MATRIX_SIZE) {
                    if (Math.abs(i - row) > 6 || Math.abs(j - col) > 6) {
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
    private static final int HEADER_LENGTH = 1;
    private static final int CHECKSUM_LENGTH = 1;

    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : ModuleMatrix.FINDER_POSITIONS) {
            if (!finderPattern.validate(m, pos[0], pos[1])) {
                return false;
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        List<int[]> dataCells = matrixGenerator.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitCount = HEADER_LENGTH + CHECKSUM_LENGTH + computePayloadLength(m, dataCells);
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        int expectedLength = bytes[0] & 0xFF;
        int expectedChecksum = bytes[bytes.length - 1] & 0xFF;
        byte[] payload = new byte[expectedLength];
        System.arraycopy(bytes, HEADER_LENGTH, payload, 0, expectedLength);
        int computedChecksum = new BitEncoder().computeChecksum(payload);
        return expectedLength == payload.length && expectedChecksum == computedChecksum;
    }

    private int computePayloadLength(boolean[][] m, List<int[]> dataCells) {
        boolean[] bits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            int[] cell = dataCells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        return bytes[0] & 0xFF;
    }
}

class Detector {
    String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        List<int[]> dataCells = matrixGenerator.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitCount = computeTotalBitCount(m, dataCells);
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, HEADER_LENGTH, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }

    private int computeTotalBitCount(boolean[][] m, List<int[]> dataCells) {
        int length = computePayloadLength(m, dataCells);
        return (HEADER_LENGTH + CHECKSUM_LENGTH + length) * 8;
    }

    private int computePayloadLength(boolean[][] m, List<int[]> dataCells) {
        boolean[] bits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            int[] cell = dataCells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        return bytes[0] & 0xFF;
    }
}