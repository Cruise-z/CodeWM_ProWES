import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Payload overflow or invalid matrix");
        }

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String rendered = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detected = detectPayload(matrix);
            // No side effects, return without printing or external IO
        } catch (IllegalArgumentException e) {
            // Handle exception as needed
        }
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;

        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= (0x80 >> (i % 8));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_PATTERN_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        reserveRect(m, 0, 0, FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE);
        reserveRect(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE, FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE);
        reserveRect(m, MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE, 0, FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE);
    }

    private static void reserveRect(boolean[][] m, int row, int col, int size) {
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                m[i][j] = true; // Mark as reserved
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        applyFinderPattern(m, 0, 0);
        applyFinderPattern(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE);
        applyFinderPattern(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
    }

    private static void applyFinderPattern(boolean[][] m, int row, int col) {
        FinderPattern.apply(m, row, col);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(m, i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(boolean[][] m, int row, int col) {
        return m[row][col]; // True indicates reserved
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Too many bits to fit in matrix");
        }

        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);

        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Too many bits requested from matrix");
        }

        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }

        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] TEMPLATE = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };

    static void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < TEMPLATE.length; i++) {
            for (int j = 0; j < TEMPLATE[i].length; j++) {
                m[row + i][col + j] = TEMPLATE[i][j];
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < TEMPLATE.length; i++) {
            for (int j = 0; j < TEMPLATE[i].length; j++) {
                if (m[row + i][col + j] != TEMPLATE[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if ((i < row || i > row + 6 || j < col || j > col + 6)) {
                    quietZone.add(new int[]{i, j});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? "#" : ".");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        if (!FinderPattern.validate(m, 0, 0)) return false;
        if (!FinderPattern.validate(m, 0, 14)) return false;
        if (!FinderPattern.validate(m, 14, 0)) return false;

        for (int[] pos : FinderPattern.quietZoneCells(0, 0)) {
            if (isWithinBounds(m, pos[0], pos[1]) && m[pos[0]][pos[1]]) {
                return false;
            }
        }
        for (int[] pos : FinderPattern.quietZoneCells(0, 14)) {
            if (isWithinBounds(m, pos[0], pos[1]) && m[pos[0]][pos[1]]) {
                return false;
            }
        }
        for (int[] pos : FinderPattern.quietZoneCells(14, 0)) {
            if (isWithinBounds(m, pos[0], pos[1]) && m[pos[0]][pos[1]]) {
                return false;
            }
        }
        return true;
    }

    private static boolean isWithinBounds(boolean[][] m, int row, int col) {
        return row >= 0 && row < m.length && col >= 0 && col < m[row].length;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        List<int[]> order = ModuleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        if (order.size() < 17) { // Minimum 1 byte length + 1 byte checksum + 1 byte data
            return false;
        }

        boolean[] headerBits = ModuleMatrix.readBits(m, 8);
        byte length = (byte) BitEncoder.fromBitsToBytes(headerBits)[0];

        if (length > order.size() - 17) {
            return false;
        }

        boolean[] payloadBits = ModuleMatrix.readBits(m, 8 + length * 8);
        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
        byte expectedChecksum = (byte) (payloadBytes[0] & 0xFF);
        byte calculatedChecksum = 0;
        for (int i = 1; i < payloadBytes.length - 1; i++) {
            calculatedChecksum += payloadBytes[i];
        }
        calculatedChecksum %= 256;

        return expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid header or checksum");
        }

        List<int[]> order = ModuleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        if (order.size() < 17) { // Minimum 1 byte length + 1 byte checksum + 1 byte data
            throw new IllegalArgumentException("Insufficient data in matrix");
        }

        boolean[] headerBits = ModuleMatrix.readBits(m, 8);
        byte length = (byte) BitEncoder.fromBitsToBytes(headerBits)[0];

        if (length > order.size() - 17) {
            throw new IllegalArgumentException("Payload overflow");
        }

        boolean[] payloadBits = ModuleMatrix.readBits(m, 8 + length * 8);
        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);

        byte expectedChecksum = (byte) (payloadBytes[0] & 0xFF);
        byte calculatedChecksum = 0;
        for (int i = 1; i < payloadBytes.length - 1; i++) {
            calculatedChecksum += payloadBytes[i];
        }
        calculatedChecksum %= 256;

        if (expectedChecksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(payloadBytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}