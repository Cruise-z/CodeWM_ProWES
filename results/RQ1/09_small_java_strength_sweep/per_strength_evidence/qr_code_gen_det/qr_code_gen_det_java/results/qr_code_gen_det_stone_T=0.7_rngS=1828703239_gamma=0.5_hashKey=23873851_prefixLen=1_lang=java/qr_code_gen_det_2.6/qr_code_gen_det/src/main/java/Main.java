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
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                if (x < FINDER_SIZE || x >= MATRIX_SIZE - FINDER_SIZE || y < FINDER_SIZE || y >= MATRIX_SIZE - FINDER_SIZE) {
                    m[y][x] = false; // Reserve for finder pattern and quiet zone
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, MATRIX_SIZE - FINDER_SIZE);
        finderPattern.apply(m, MATRIX_SIZE - FINDER_SIZE, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> dataCells = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (isReservedCell(x, y)) continue;
                dataCells.add(new int[]{y, x});
            }
        }
        return dataCells;
    }

    private boolean isReservedCell(int x, int y) {
        return (x < FINDER_SIZE + QUIET_ZONE_SIZE && y < FINDER_SIZE + QUIET_ZONE_SIZE) ||
               (x < FINDER_SIZE + QUIET_ZONE_SIZE && y >= MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE) ||
               (x >= MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && y < FINDER_SIZE + QUIET_ZONE_SIZE);
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Payload exceeds available data cells");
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

    void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                int absY = row + y;
                int absX = col + x;
                if (absY >= m.length || absX >= m[0].length) continue;
                boolean color = ((y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1) && !(y == 1 && x == 1) && !(y == 1 && x == SIZE - 2) && !(y == SIZE - 2 && x == 1) && !(y == SIZE - 2 && x == SIZE - 2)) ||
                                ((y == 2 || y == SIZE - 3) && (x == 2 || x == 3 || x == 4)) ||
                                (y == 3 && (x == 3));
                m[absY][absX] = color;
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                int absY = row + y;
                int absX = col + x;
                if (absY >= m.length || absX >= m[0].length) continue;
                boolean color = ((y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1) && !(y == 1 && x == 1) && !(y == 1 && x == SIZE - 2) && !(y == SIZE - 2 && x == 1) && !(y == SIZE - 2 && x == SIZE - 2)) ||
                                ((y == 2 || y == SIZE - 3) && (x == 2 || x == 3 || x == 4)) ||
                                (y == 3 && (x == 3));
                if (m[absY][absX] != color) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = -1; y <= SIZE; y++) {
            for (int x = -1; x <= SIZE; x++) {
                if (y >= 0 && y < SIZE && x >= 0 && x < SIZE) continue; // Skip the finder pattern itself
                quietZone.add(new int[]{row + y, col + x});
            }
        }
        return quietZone;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < m.length; y++) {
            for (int x = 0; x < m[0].length; x++) {
                sb.append(m[y][x] ? '#' : '.');
            }
            if (y < m.length - 1) {
                sb.append('\n');
            }
        }
        return sb.toString();
    }
}

class Validator {
    private static final int MATRIX_SIZE = 21;
    private static final int HEADER_LENGTH = 1;
    private static final int CHECKSUM_LENGTH = 1;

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
               finderPattern.validate(m, 0, MATRIX_SIZE - FinderPattern.SIZE) &&
               finderPattern.validate(m, MATRIX_SIZE - FinderPattern.SIZE, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> dataCells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
        int bitCount = HEADER_LENGTH * 8 + CHECKSUM_LENGTH * 8;
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        int declaredLength = bytes[0] & 0xFF;
        int calculatedChecksum = encoder.calculateChecksum(bytes, 0, declaredLength);
        int providedChecksum = bytes[declaredLength + 1] & 0xFF;
        return calculatedChecksum == providedChecksum;
    }

    private int calculateChecksum(byte[] bytes, int offset, int length) {
        int checksum = 0;
        for (int i = offset; i < offset + length; i++) {
            checksum += bytes[i] & 0xFF;
        }
        return checksum % 256;
    }
}

class Detector {
    private static final int MATRIX_SIZE = 21;
    private static final int HEADER_LENGTH = 1;
    private static final int CHECKSUM_LENGTH = 1;

    String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> dataCells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
        int bitCount = HEADER_LENGTH * 8 + CHECKSUM_LENGTH * 8;
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        int declaredLength = bytes[0] & 0xFF;
        int calculatedChecksum = encoder.calculateChecksum(bytes, 0, declaredLength);
        int providedChecksum = bytes[declaredLength + 1] & 0xFF;
        if (calculatedChecksum != providedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }
        return new String(bytes, 1, declaredLength, java.nio.charset.StandardCharsets.UTF_8);
    }

    private int calculateChecksum(byte[] bytes, int offset, int length) {
        int checksum = 0;
        for (int i = offset; i < offset + length; i++) {
            checksum += bytes[i] & 0xFF;
        }
        return checksum % 256;
    }
}