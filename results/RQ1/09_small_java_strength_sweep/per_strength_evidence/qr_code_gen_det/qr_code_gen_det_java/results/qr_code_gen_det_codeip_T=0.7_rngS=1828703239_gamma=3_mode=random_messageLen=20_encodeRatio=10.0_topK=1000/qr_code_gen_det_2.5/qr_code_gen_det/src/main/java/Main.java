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
        // Clear the overlap centers (white center of finders)
        for (int x = 2; x <= 4; x++) {
            for (int y = 2; y <= 4; y++) {
                m[y][x] = false;
            }
        }
        for (int x = 2; x <= 4; x++) {
            for (int y = 2; y <= 4; y++) {
                m[y][MATRIX_SIZE - 8 + x] = false;
            }
        }
        for (int x = 2; x <= 4; x++) {
            for (int y = 2; y <= 4; y++) {
                m[MATRIX_SIZE - 8 + y][x] = false;
            }
        }
        // Place quiet zones
        for (int x = -1; x <= 8; x++) {
            for (int y = -1; y <= 8; y++) {
                if (isInBounds(y, x)) {
                    m[y][x] = false;
                }
            }
        }
        for (int x = MATRIX_SIZE - 8; x <= MATRIX_SIZE + 1; x++) {
            for (int y = -1; y <= 8; y++) {
                if (isInBounds(y, x)) {
                    m[y][x] = false;
                }
            }
        }
        for (int x = -1; x <= 8; x++) {
            for (int y = MATRIX_SIZE - 8; y <= MATRIX_SIZE + 1; y++) {
                if (isInBounds(y, x)) {
                    m[y][x] = false;
                }
            }
        }
    }

    private boolean isInBounds(int row, int col) {
        return row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE;
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finder = new FinderPattern();
        finder.apply(m, 0, 0);          // Top-left
        finder.apply(m, 0, MATRIX_SIZE - 7); // Top-right
        finder.apply(m, MATRIX_SIZE - 7, 0); // Bottom-left
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(y, x)) {
                    coordinates.add(new int[]{y, x});
                }
            }
        }
        return coordinates;
    }

    private boolean isReserved(int row, int col) {
        // Check if the cell is part of a reserved zone
        return (row < 8 && col < 8) ||       // Top-left finder
               (row < 8 && col > MATRIX_SIZE - 8) || // Top-right finder
               (row > MATRIX_SIZE - 8 && col < 8);   // Bottom-left finder
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Payload overflow: Too many bits to encode in available data cells");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = dataCells.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = dataCells.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int PATTERN_SIZE = 7;

    void apply(boolean[][] m, int row, int col) {
        // Draw the outer black square
        for (int y = row; y < row + PATTERN_SIZE; y++) {
            for (int x = col; x < col + PATTERN_SIZE; x++) {
                m[y][x] = true;
            }
        }
        // Draw the inner white circle
        for (int y = row + 2; y < row + PATTERN_SIZE - 2; y++) {
            for (int x = col + 2; x < col + PATTERN_SIZE - 2; x++) {
                m[y][x] = false;
            }
        }
        // Draw the inner black core
        for (int y = row + 3; y < row + PATTERN_SIZE - 3; y++) {
            for (int x = col + 3; x < col + PATTERN_SIZE - 3; x++) {
                m[y][x] = true;
            }
        }
        // Draw the inner white center dot
        m[row + 3][col + 3] = false;
    }

    boolean validate(boolean[][] m, int row, int col) {
        // Check the outer black square
        for (int y = row; y < row + PATTERN_SIZE; y++) {
            for (int x = col; x < col + PATTERN_SIZE; x++) {
                if ((y == row || x == col || y == row + PATTERN_SIZE - 1 || x == col + PATTERN_SIZE - 1) != m[y][x]) {
                    return false;
                }
            }
        }
        // Check the inner white circle
        for (int y = row + 2; y < row + PATTERN_SIZE - 2; y++) {
            for (int x = col + 2; x < col + PATTERN_SIZE - 2; x++) {
                if (m[y][x]) {
                    return false;
                }
            }
        }
        // Check the inner black core
        for (int y = row + 3; y < row + PATTERN_SIZE - 3; y++) {
            for (int x = col + 3; x < col + PATTERN_SIZE - 3; x++) {
                if (!m[y][x]) {
                    return false;
                }
            }
        }
        // Check the inner white center dot
        return !m[row + 3][col + 3];
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = row - 1; y < row + PATTERN_SIZE + 1; y++) {
            for (int x = col - 1; x < col + PATTERN_SIZE + 1; x++) {
                if (y < row || x < col || y >= row + PATTERN_SIZE || x >= col + PATTERN_SIZE) {
                    if (isInBounds(y, x)) {
                        quietZone.add(new int[]{y, x});
                    }
                }
            }
        }
        return quietZone;
    }

    private boolean isInBounds(int row, int col) {
        return row >= 0 && row < ModuleMatrix.MATRIX_SIZE && col >= 0 && col < ModuleMatrix.MATRIX_SIZE;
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
    private static final int HEADER_BYTE_COUNT = 1;
    private static final int CHECKSUM_BYTE_COUNT = 1;

    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finder = new FinderPattern();
        return finder.validate(m, 0, 0) &&               // Top-left finder
               finder.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) && // Top-right finder
               finder.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0) && // Bottom-left finder
               isQuietZoneClear(m, 0, 0) &&                // Top-left quiet zone
               isQuietZoneClear(m, 0, ModuleMatrix.MATRIX_SIZE - 7) && // Top-right quiet zone
               isQuietZoneClear(m, ModuleMatrix.MATRIX_SIZE - 7, 0);   // Bottom-left quiet zone
    }

    private boolean isQuietZoneClear(boolean[][] m, int row, int col) {
        FinderPattern finder = new FinderPattern();
        for (int[] cell : finder.quietZoneCells(row, col)) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int payloadLength = moduleMatrix.readBits(m, HEADER_BYTE_COUNT * 8)[0] & 0xFF;
        int bitCount = payloadLength * 8 + HEADER_BYTE_COUNT * 8 + CHECKSUM_BYTE_COUNT * 8;
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        byte[] packet = new BitEncoder().fromBitsToBytes(bits);
        byte expectedChecksum = new BitEncoder().calculateChecksum(Arrays.copyOfRange(packet, HEADER_BYTE_COUNT, packet.length - CHECKSUM_BYTE_COUNT));
        return packet[packet.length - 1] == expectedChecksum;
    }
}

class Detector {
    private static final int HEADER_BYTE_COUNT = 1;
    private static final int CHECKSUM_BYTE_COUNT = 1;

    String decode(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid QR Code matrix");
        }
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int payloadLength = moduleMatrix.readBits(m, HEADER_BYTE_COUNT * 8)[0] & 0xFF;
        int bitCount = payloadLength * 8 + HEADER_BYTE_COUNT * 8 + CHECKSUM_BYTE_COUNT * 8;
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        byte[] packet = new BitEncoder().fromBitsToBytes(bits);
        byte checksum = packet[packet.length - 1];
        byte calculatedChecksum = new BitEncoder().calculateChecksum(Arrays.copyOfRange(packet, HEADER_BYTE_COUNT, packet.length - CHECKSUM_BYTE_COUNT));
        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }
        byte[] payloadBytes = Arrays.copyOfRange(packet, HEADER_BYTE_COUNT, packet.length - CHECKSUM_BYTE_COUNT);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}