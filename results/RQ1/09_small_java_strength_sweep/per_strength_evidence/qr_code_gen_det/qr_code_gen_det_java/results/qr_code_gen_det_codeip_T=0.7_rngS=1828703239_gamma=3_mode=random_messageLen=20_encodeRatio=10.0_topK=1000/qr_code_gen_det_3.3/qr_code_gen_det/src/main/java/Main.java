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
            String detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle potential exceptions during encoding, validation, or detection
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
    private static final int CHECKSUM_MODULO = 256;
    private static final int MAX_PAYLOAD_SIZE = 18; // 21x21 - finder patterns and quiet zones - header and checksum

    byte[] utf8Bytes(String s) {
        byte[] bytes = s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        if (bytes.length > MAX_PAYLOAD_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum size.");
        }
        return bytes;
    }

    byte[] buildPacket(byte[] payload) {
        byte lengthByte = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = lengthByte;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
        return packet;
    }

    private byte calculateChecksum(byte[] data) {
        int checksum = 0;
        for (byte b : data) {
            checksum += b & 0xFF;
            checksum %= CHECKSUM_MODULO;
        }
        return (byte) checksum;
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
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bytes[i] |= (bits[i * 8 + (7 - j)] ? 1 : 0) << j;
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int DATA_AREA_SIZE = SIZE * SIZE - 77; // 77 reserved cells for finders and quiet zones
    private static final int TOP_LEFT_FINDER = 0;
    private static final int TOP_RIGHT_FINDER = SIZE - 7;
    private static final int BOTTOM_LEFT_FINDER = SIZE - 7;
    private static final int QUIET_ZONE_SIZE = 1;

    private final boolean[][] matrix = new boolean[SIZE][SIZE];
    private List<int[]> dataCells;

    ModuleMatrix(int size) {
        if (size != SIZE) {
            throw new IllegalArgumentException("Matrix size must be " + SIZE + "x" + SIZE);
        }
        initializeDataCellsOrder();
    }

    boolean[][] getMatrix() {
        return matrix;
    }

    void reserveFinderZones() {
        for (int i = 0; i <= 8; i++) {
            for (int j = 0; j <= 8; j++) {
                reserveCell(i, j);
                reserveCell(i, TOP_RIGHT_FINDER + j);
                reserveCell(BOTTOM_LEFT_FINDER + i, j);
                reserveCell(BOTTOM_LEFT_FINDER + i, TOP_RIGHT_FINDER + j);
            }
        }
        // Ensure quiet zones are white
        for (int i = -QUIET_ZONE_SIZE; i <= 8 + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= 8 + QUIET_ZONE_SIZE; j++) {
                if (i >= 0 && i < SIZE && j >= 0 && j < SIZE) {
                    reserveCell(i, j);
                    reserveCell(i, TOP_RIGHT_FINDER + j);
                    reserveCell(BOTTOM_LEFT_FINDER + i, j);
                    reserveCell(BOTTOM_LEFT_FINDER + i, TOP_RIGHT_FINDER + j);
                }
            }
        }
    }

    private void reserveCell(int row, int col) {
        if (row >= 0 && row < SIZE && col >= 0 && col < SIZE) {
            matrix[row][col] = true; // Reserving cell by setting true (black)
        }
    }

    void placeFinderPatterns() {
        new FinderPattern().apply(matrix, 0, 0);
        new FinderPattern().apply(matrix, 0, TOP_RIGHT_FINDER);
        new FinderPattern().apply(matrix, BOTTOM_LEFT_FINDER, 0);
    }

    private void initializeDataCellsOrder() {
        dataCells = new ArrayList<>(DATA_AREA_SIZE);
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (!isReservedCell(i, j)) {
                    dataCells.add(new int[]{i, j});
                }
            }
        }
        // Ensure deterministic order by sorting based on row-major order
        dataCells.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of a reserved zone
        return (row <= 8 && col <= 8) ||
               (row <= 8 && col >= TOP_RIGHT_FINDER && col <= TOP_RIGHT_FINDER + 8) ||
               (row >= BOTTOM_LEFT_FINDER && row <= BOTTOM_LEFT_FINDER + 8 && col <= 8);
    }

    List<int[]> dataCellsOrder() {
        return new ArrayList<>(dataCells);
    }

    void writeBits(boolean[] bits) {
        for (int i = 0; i < Math.min(bits.length, DATA_AREA_SIZE); i++) {
            int[] cell = dataCells.get(i);
            matrix[cell[0]][cell[1]] = bits[i];
        }
        if (bits.length > DATA_AREA_SIZE) {
            throw new IllegalArgumentException("Too many bits to encode in the matrix");
        }
    }

    boolean[] readBits(int bitCount) {
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = dataCells.get(i);
            bits[i] = matrix[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int PATTERN_SIZE = 7;
    private static final boolean[][] FINDER_PATTERN = {
        { true, true, true, true, true, true, true },
        { true, false, false, false, false, false, true },
        { true, false, true, true, true, false, true },
        { true, false, true, true, true, false, true },
        { true, false, true, true, true, false, true },
        { true, false, false, false, false, false, true },
        { true, true, true, true, true, true, true }
    };

    private static final boolean[][] QUIET_ZONE_PATTERN = {
        { false, false, false, false, false, false, false, false, false },
        { false, true , true , true , true , true , true , true , false },
        { false, true , false, false, false, false, false, true , false },
        { false, true , false, true , true , true , false, true , false },
        { false, true , false, true , true , true , false, true , false },
        { false, true , false, true , true , true , false, true , false },
        { false, true , false, false, false, false, false, true , false },
        { false, true , true , true , true , true , true , true , false },
        { false, false, false, false, false, false, false, false, false }
    };

    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                m[row + i][col + j] = FINDER_PATTERN[i][j];
            }
        }
        for (int i = -QUIET_ZONE_SIZE; i <= PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                if (row + i >= 0 && row + i < ModuleMatrix.SIZE && col + j >= 0 && col + j < ModuleMatrix.SIZE) {
                    m[row + i][col + j] = QUIET_ZONE_PATTERN[PATTERN_SIZE + QUIET_ZONE_SIZE + i][PATTERN_SIZE + QUIET_ZONE_SIZE + j];
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                if (m[row + i][col + j] != FINDER_PATTERN[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -QUIET_ZONE_SIZE; i <= PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                int r = row + i;
                int c = col + j;
                if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    private static final char BLACK_CHAR = '#';
    private static final char WHITE_CHAR = '.';
    private static final int LINE_BREAK = '\n';

    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? BLACK_CHAR : WHITE_CHAR);
            }
            sb.append(LINE_BREAK);
        }
        return sb.toString();
    }
}

class Validator {
    private static final byte CHECKSUM_MODULO = 256;
    private static final int HEADER_BYTE_INDEX = 0;
    private static final int CHECKSUM_BYTE_INDEX = 1;

    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, ModuleMatrix.TOP_RIGHT_FINDER) &&
               fp.validate(m, ModuleMatrix.BOTTOM_LEFT_FINDER, 0) &&
               isQuietZone(m, fp.quietZoneCells(0, 0)) &&
               isQuietZone(m, fp.quietZoneCells(0, ModuleMatrix.TOP_RIGHT_FINDER)) &&
               isQuietZone(m, fp.quietZoneCells(ModuleMatrix.BOTTOM_LEFT_FINDER, 0));
    }

    private boolean isQuietZone(boolean[][] m, List<int[]> cells) {
        for (int[] cell : cells) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix(ModuleMatrix.SIZE);
        moduleMatrix.reserveFinderZones();
        moduleMatrix.placeFinderPatterns();

        byte[] bytes = new BitEncoder().fromBitsToBytes(moduleMatrix.readBits(moduleMatrix.DATA_AREA_SIZE));

        byte expectedLength = bytes[HEADER_BYTE_INDEX];
        byte expectedChecksum = bytes[CHECKSUM_BYTE_INDEX];

        byte calculatedChecksum = new BitEncoder().calculateChecksum(Arrays.copyOfRange(bytes, HEADER_BYTE_INDEX + 1, HEADER_BYTE_INDEX + 1 + expectedLength));

        return (expectedLength == (bytes.length - 2)) && (expectedChecksum == calculatedChecksum);
    }
}

class Detector {
    private static final byte CHECKSUM_MODULO = 256;
    private static final int HEADER_BYTE_INDEX = 0;
    private static final int CHECKSUM_BYTE_INDEX = 1;

    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid QR Code matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix(ModuleMatrix.SIZE);
        moduleMatrix.reserveFinderZones();
        moduleMatrix.placeFinderPatterns();

        byte[] bytes = new BitEncoder().fromBitsToBytes(moduleMatrix.readBits(moduleMatrix.DATA_AREA_SIZE));

        byte expectedLength = bytes[HEADER_BYTE_INDEX];
        byte expectedChecksum = bytes[CHECKSUM_BYTE_INDEX];

        byte calculatedChecksum = new BitEncoder().calculateChecksum(Arrays.copyOfRange(bytes, HEADER_BYTE_INDEX + 1, HEADER_BYTE_INDEX + 1 + expectedLength));

        if (expectedChecksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum does not match");
        }

        byte[] payloadBytes = Arrays.copyOfRange(bytes, HEADER_BYTE_INDEX + 1, HEADER_BYTE_INDEX + 1 + expectedLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}