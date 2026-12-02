import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        try {
            String payload = "HELLO";
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String decodedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle potential exceptions during encoding, validation, or decoding
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(payloadBytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix(21);
        moduleMatrix.reserveFinderZones();
        moduleMatrix.placeFinderPatterns();
        moduleMatrix.writeBits(bits);

        return moduleMatrix.getMatrix();
    }

    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = computeChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    private byte computeChecksum(byte[] data) {
        int checksum = 0;
        for (byte b : data) {
            checksum += b & 0xFF;
        }
        return (byte) (checksum % 256);
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - i % 8);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int FINDER_PATTERN_SIZE = 7;
    private static final int RESERVED_CELL_COUNT = 85;

    private boolean[][] matrix;

    ModuleMatrix(int size) {
        if (size != SIZE) {
            throw new IllegalArgumentException("Matrix size must be " + SIZE);
        }
        this.matrix = new boolean[size][size];
    }

    boolean[][] getMatrix() {
        return matrix;
    }

    void reserveFinderZones() {
        for (int i = 0; i <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE * 2; i++) {
            for (int j = 0; j <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE * 2; j++) {
                if (i >= QUIET_ZONE_SIZE && i <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE &&
                    j >= QUIET_ZONE_SIZE && j <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE) continue;

                setCell(i, j, true);
                setCell(SIZE - 1 - i, j, true);
                setCell(i, SIZE - 1 - j, true);
            }
        }
    }

    private void setCell(int row, int col, boolean value) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) return;
        matrix[row][col] = value;
    }

    void placeFinderPatterns() {
        new FinderPattern(FINDER_PATTERN_SIZE, QUIET_ZONE_SIZE).apply(matrix, 0, 0);
        new FinderPattern(FINDER_PATTERN_SIZE, QUIET_ZONE_SIZE).apply(matrix, 0, SIZE - 7 - 1);
        new FinderPattern(FINDER_PATTERN_SIZE, QUIET_ZONE_SIZE).apply(matrix, SIZE - 7 - 1, 0);
    }

    List<int[]> dataCellsOrder() {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (!isReservedCell(i, j)) {
                    coordinates.add(new int[]{i, j});
                }
            }
        }
        return coordinates;
    }

    private boolean isReservedCell(int row, int col) {
        return (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE * 2 && col <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE * 2) ||
               (row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE * 2 && col >= SIZE - 7 - 1 - QUIET_ZONE_SIZE * 2) ||
               (row >= SIZE - 7 - 1 - QUIET_ZONE_SIZE * 2 && col <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE * 2);
    }

    void writeBits(boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder();
        if (bits.length > (SIZE * SIZE - RESERVED_CELL_COUNT)) {
            throw new IllegalArgumentException("Payload exceeds capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            matrix[coordinates.get(i)[0]][coordinates.get(i)[1]] = bits[i];
        }
    }

    boolean[] readBits(int bitCount) {
        List<int[]> coordinates = dataCellsOrder();
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = matrix[coordinates.get(i)[0]][coordinates.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] TEMPLATE = {
        { true, true, true, true, true, true, true },
        { true, false, false, false, false, false, true },
        { true, false, true, true, true, false, true },
        { true, false, true, true, true, false, true },
        { true, false, true, true, true, false, true },
        { true, false, false, false, false, false, true },
        { true, true, true, true, true, true, true }
    };

    private final int size;
    private final int quietZoneSize;

    FinderPattern(int size, int quietZoneSize) {
        this.size = size;
        this.quietZoneSize = quietZoneSize;
    }

    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                m[row + i][col + j] = TEMPLATE[i][j];
            }
        }
        for (int i : quietZoneCells(row, col)) {
            m[i / SIZE][i % SIZE] = false;
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (m[row + i][col + j] != TEMPLATE[i][j]) {
                    return false;
                }
            }
        }
        for (int i : quietZoneCells(row, col)) {
            if (m[i / SIZE][i % SIZE]) {
                return false;
            }
        }
        return true;
    }

    List<Integer> quietZoneCells(int row, int col) {
        List<Integer> quietZone = new ArrayList<>();
        for (int i = row - quietZoneSize - 1; i <= row + size + quietZoneSize - 1; i++) {
            for (int j = col - quietZoneSize - 1; j <= col + size + quietZoneSize - 1; j++) {
                if (i < row - quietZoneSize || i >= row + size + quietZoneSize || j < col - quietZoneSize || j >= col + size + quietZoneSize) {
                    if (i >= 0 && j >= 0 && i < ModuleMatrix.SIZE && j < ModuleMatrix.SIZE) {
                        quietZone.add(i * ModuleMatrix.SIZE + j);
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
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern(ModuleMatrix.FINDER_PATTERN_SIZE, ModuleMatrix.QUIET_ZONE_SIZE);
        return fp.validate(m, 0, 0) && fp.validate(m, 0, ModuleMatrix.SIZE - 7 - 1) && fp.validate(m, ModuleMatrix.SIZE - 7 - 1, 0);
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix(ModuleMatrix.SIZE);
        moduleMatrix.setMatrix(m);
        byte[] bytes = new BitEncoder().fromBitsToBytes(moduleMatrix.readBits(m.length * m[0].length - ModuleMatrix.RESERVED_CELL_COUNT));
        byte expectedLength = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte computedChecksum = new BitEncoder().computeChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));

        return (expectedLength == bytes.length - 2) && (checksum == computedChecksum);
    }

    private void setMatrix(boolean[][] matrix) {
        this.matrix = matrix;
    }
}

class Detector {
    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid QR Code matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix(ModuleMatrix.SIZE);
        moduleMatrix.setMatrix(m);
        byte[] bytes = new BitEncoder().fromBitsToBytes(moduleMatrix.readBits(m.length * m[0].length - ModuleMatrix.RESERVED_CELL_COUNT));
        byte expectedLength = bytes[0];
        byte checksum = bytes[bytes.length - 1];

        byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }

    private void setMatrix(boolean[][] matrix) {
        this.matrix = matrix;
    }
}