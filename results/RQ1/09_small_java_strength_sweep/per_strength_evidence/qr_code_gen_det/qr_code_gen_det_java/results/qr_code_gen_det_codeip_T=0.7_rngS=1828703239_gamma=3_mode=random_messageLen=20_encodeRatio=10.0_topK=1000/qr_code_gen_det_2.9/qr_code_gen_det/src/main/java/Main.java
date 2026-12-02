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

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

        return matrix;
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

    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte lengthByte = (byte) payload.length;
        byte checksum = calculateChecksum(payload);

        byte[] packet = new byte[payload.length + 2];
        packet[0] = lengthByte;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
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
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= (1 << (7 - i % 8));
            }
        }
        return bytes;
    }

    private byte calculateChecksum(byte[] data) {
        int checksum = 0;
        for (byte b : data) {
            checksum += (b & 0xFF);
        }
        return (byte) (checksum % CHECKSUM_MODULO);
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                m[y][x] = true;
            }
        }
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                m[y][MATRIX_SIZE - 8 + x] = true;
            }
        }
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                m[MATRIX_SIZE - 8 + y][x] = true;
            }
        }
        // Clear quiet zones
        for (int x = 7; x <= 8; x++) {
            for (int y = 7; y <= 8; y++) {
                m[y][x] = false;
            }
        }
        for (int x = MATRIX_SIZE - 8; x <= MATRIX_SIZE - 7; x++) {
            for (int y = 7; y <= 8; y++) {
                m[y][x] = false;
            }
        }
        for (int x = 7; x <= 8; x++) {
            for (int y = MATRIX_SIZE - 8; y <= MATRIX_SIZE - 7; y++) {
                m[y][x] = false;
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        new FinderPattern().apply(m, 0, 0);
        new FinderPattern().apply(m, 0, MATRIX_SIZE - 7);
        new FinderPattern().apply(m, MATRIX_SIZE - 7, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    coordinates.add(new int[]{y, x});
                }
            }
        }
        return coordinates;
    }

    private boolean isReserved(int x, int y) {
        // Check if the cell is part of a finder pattern or quiet zone
        return (x < 8 && y < 8) ||
               (x > MATRIX_SIZE - 8 && y < 8) ||
               (x < 8 && y > MATRIX_SIZE - 8);
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            if (i >= dataCells.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            int[] coordinate = dataCells.get(i);
            m[coordinate[0]][coordinate[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= dataCells.size()) {
                throw new IllegalArgumentException("Bit read out of bounds");
            }
            int[] coordinate = dataCells.get(i);
            bits[i] = m[coordinate[0]][coordinate[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int PATTERN_SIZE = 7;

    void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < PATTERN_SIZE; y++) {
            for (int x = 0; x < PATTERN_SIZE; x++) {
                m[row + y][col + x] = getTemplatePixel(y, x);
            }
        }
        // Ensure quiet zone around the pattern
        for (int y = -1; y <= PATTERN_SIZE; y++) {
            for (int x = -1; x <= PATTERN_SIZE; x++) {
                if (y < 0 || x < 0 || y >= PATTERN_SIZE || x >= PATTERN_SIZE) {
                    m[row + y][col + x] = false;
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < PATTERN_SIZE; y++) {
            for (int x = 0; x < PATTERN_SIZE; x++) {
                if (m[row + y][col + x] != getTemplatePixel(y, x)) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = -1; y <= PATTERN_SIZE; y++) {
            for (int x = -1; x <= PATTERN_SIZE; x++) {
                if (y < 0 || x < 0 || y >= PATTERN_SIZE || x >= PATTERN_SIZE) {
                    cells.add(new int[]{row + y, col + x});
                }
            }
        }
        return cells;
    }

    private boolean getTemplatePixel(int y, int x) {
        // Outer black border (7x7)
        if (y == 0 || y == 6 || x == 0 || x == 6) {
            return true;
        }
        // Inner white circle (5x5)
        if (y == 1 || y == 5 || x == 1 || x == 5) {
            return false;
        }
        // Middle black square (3x3)
        if (y == 2 || y == 4 || x == 2 || x == 4) {
            return true;
        }
        // Center white dot (1x1)
        return false;
    }
}

class Renderer {
    private static final char TRUE_CHAR = '#';
    private static final char FALSE_CHAR = '.';

    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? TRUE_CHAR : FALSE_CHAR);
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    private static final int HEADER_BYTE_COUNT = 1;
    private static final int CHECKSUM_BYTE_COUNT = 1;

    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE &&
               Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finder = new FinderPattern();
        return finder.validate(m, 0, 0) &&
               finder.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
               finder.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0) &&
               Arrays.asList(finder.quietZoneCells(0, 0)).stream().allMatch(c -> !m[c[0]][c[1]]) &&
               Arrays.asList(finder.quietZoneCells(0, ModuleMatrix.MATRIX_SIZE - 7)).stream().allMatch(c -> !m[c[0]][c[1]]) &&
               Arrays.asList(finder.quietZoneCells(ModuleMatrix.MATRIX_SIZE - 7, 0)).stream().allMatch(c -> !m[c[0]][c[1]]);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitCount = dataCells.size();
        boolean[] bits = moduleMatrix.readBits(m, bitCount);

        byte[] packet = new BitEncoder().fromBitsToBytes(bits);
        byte expectedLength = packet[0];
        byte expectedChecksum = packet[packet.length - 1];

        byte[] payload = Arrays.copyOfRange(packet, HEADER_BYTE_COUNT, packet.length - CHECKSUM_BYTE_COUNT);
        byte calculatedChecksum = new BitEncoder().calculateChecksum(payload);

        return expectedLength == payload.length &&
               expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    private static final int HEADER_BYTE_COUNT = 1;
    private static final int CHECKSUM_BYTE_COUNT = 1;

    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitCount = dataCells.size();
        boolean[] bits = moduleMatrix.readBits(m, bitCount);

        byte[] packet = new BitEncoder().fromBitsToBytes(bits);
        byte expectedLength = packet[0];
        byte expectedChecksum = packet[packet.length - 1];

        byte[] payload = Arrays.copyOfRange(packet, HEADER_BYTE_COUNT, packet.length - CHECKSUM_BYTE_COUNT);
        byte calculatedChecksum = new BitEncoder().calculateChecksum(payload);

        if (expectedLength != payload.length || expectedChecksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}