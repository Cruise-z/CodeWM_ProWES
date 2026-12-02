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
               (row < 8 && col > MATRIX_SIZE - 8) ||  // Top-right finder
               (row > MATRIX_SIZE - 8 && col < 8);   // Bottom-left finder
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataOrder = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < Math.min(bits.length, dataOrder.size()); i++) {
            int[] coordinate = dataOrder.get(i);
            m[coordinate[0]][coordinate[1]] = bits[i];
        }
        if (bits.length > dataOrder.size()) {
            throw new IllegalArgumentException("Payload overflow exceeds matrix capacity.");
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> dataOrder = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bitCount; i++) {
            if (i >= dataOrder.size()) {
                throw new IllegalArgumentException("Attempted to read past available data bits.");
            }
            int[] coordinate = dataOrder.get(i);
            bits[i] = m[coordinate[0]][coordinate[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] FINDER_PATTERN = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };

    void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_PATTERN.length; y++) {
            for (int x = 0; x < FINDER_PATTERN[y].length; x++) {
                m[row + y][col + x] = FINDER_PATTERN[y][x];
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_PATTERN.length; y++) {
            for (int x = 0; x < FINDER_PATTERN[y].length; x++) {
                if (m[row + y][col + x] != FINDER_PATTERN[y][x]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if ((y < 0 || x < 0 || y >= FINDER_PATTERN.length || x >= FINDER_PATTERN[y].length) ||
                    !FINDER_PATTERN[y][x]) {
                    quietZone.add(new int[]{row + y, col + x});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    private static final char BLACK_CHAR = '#';
    private static final char WHITE_CHAR = '.';
    private static final String NEWLINE = "\n";

    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? BLACK_CHAR : WHITE_CHAR);
            }
            sb.append(NEWLINE);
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
               isQuietZoneValid(finder, m, 0, 0) &&
               isQuietZoneValid(finder, m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
               isQuietZoneValid(finder, m, ModuleMatrix.MATRIX_SIZE - 7, 0);
    }

    private boolean isQuietZoneValid(FinderPattern finder, boolean[][] m, int row, int col) {
        for (int[] cell : finder.quietZoneCells(row, col)) {
            if (cell[0] >= 0 && cell[0] < ModuleMatrix.MATRIX_SIZE &&
                cell[1] >= 0 && cell[1] < ModuleMatrix.MATRIX_SIZE &&
                m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        int bitCount = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).size();
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);

        byte expectedLength = bytes[0];
        byte expectedChecksum = bytes[bytes.length - 1];
        byte calculatedChecksum = new BitEncoder().calculateChecksum(Arrays.copyOfRange(bytes, HEADER_BYTE_COUNT, bytes.length - CHECKSUM_BYTE_COUNT));

        return (expectedLength + HEADER_BYTE_COUNT + CHECKSUM_BYTE_COUNT == bytes.length) &&
               (expectedChecksum == calculatedChecksum);
    }
}

class Detector {
    private static final int HEADER_BYTE_COUNT = 1;
    private static final int CHECKSUM_BYTE_COUNT = 1;

    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid QR Code matrix.");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        int bitCount = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).size();
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);

        byte payloadLength = bytes[0];
        byte[] payloadBytes = Arrays.copyOfRange(bytes, HEADER_BYTE_COUNT, bytes.length - CHECKSUM_BYTE_COUNT);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}