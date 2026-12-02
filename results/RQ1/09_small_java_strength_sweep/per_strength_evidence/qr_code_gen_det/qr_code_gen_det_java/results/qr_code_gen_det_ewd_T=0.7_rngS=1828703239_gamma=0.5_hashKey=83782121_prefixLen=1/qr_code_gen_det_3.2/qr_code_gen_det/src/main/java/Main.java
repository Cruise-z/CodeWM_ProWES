import java.util.ArrayList;
import java.util.List;

class Main {
    public static final String FIXTURE_PAYLOAD = "HELLO";
    public static final int MATRIX_SIZE = 21;
    public static final int FINDER_SIZE = 7;
    public static final int QUIET_ZONE_SIZE = 1;
    public static final int HEADER_LENGTH_SIZE = 1;
    public static final int CHECKSUM_SIZE = 1;

    public static void main(String[] args) {
        try {
            boolean[][] matrix = encodeToMatrix(FIXTURE_PAYLOAD);
            String ascii = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String payload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exception as per requirements, though not printing to console in compliance with guidelines
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = utf8Bytes(payload);
        byte[] packet = buildPacket(utf8Bytes);
        boolean[] bits = toBitsMSB(packet);
        
        if (bits.length > getDataCapacity()) {
            throw new IllegalArgumentException("Payload overflow");
        }

        boolean[][] matrix = newMatrix(MATRIX_SIZE);
        reserveFinderZones(matrix);
        placeFinderPatterns(matrix);
        writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return Detector.decode(matrix);
    }

    private static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    private static byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = (byte) (sum(payload) % 256);
        
        byte[] packet = new byte[payload.length + HEADER_LENGTH_SIZE + CHECKSUM_SIZE];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, HEADER_LENGTH_SIZE, payload.length);
        packet[payload.length + HEADER_LENGTH_SIZE] = checksum;

        return packet;
    }

    private static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * Byte.SIZE];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < Byte.SIZE; j++) {
                bits[i * Byte.SIZE + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    private static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] packet = new byte[bits.length / Byte.SIZE];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < Byte.SIZE; j++) {
                if (bits[i * Byte.SIZE + j]) {
                    packet[i] |= (0x80 >> j);
                }
            }
        }
        return packet;
    }

    private static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    private static void reserveFinderZones(boolean[][] m) {
        ModuleMatrix.reserveFinderZones(m);
    }

    private static void placeFinderPatterns(boolean[][] m) {
        ModuleMatrix.placeFinderPatterns(m);
    }

    private static void writeBits(boolean[][] m, boolean[] bits) {
        ModuleMatrix.writeBits(m, bits);
    }

    private static int getDataCapacity() {
        return (MATRIX_SIZE * MATRIX_SIZE - 3 * ((FINDER_SIZE + 2 * QUIET_ZONE_SIZE) * (FINDER_SIZE + 2 * QUIET_ZONE_SIZE)) - HEADER_LENGTH_SIZE - CHECKSUM_SIZE);
    }

    private static int sum(byte[] array) {
        int sum = 0;
        for (byte b : array) {
            sum += (b & 0xFF);
        }
        return sum;
    }


}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return Main.utf8Bytes(s);
    }

    static byte[] buildPacket(byte[] payload) {
        return Main.buildPacket(payload);
    }

    static boolean[] toBitsMSB(byte[] packet) {
        return Main.toBitsMSB(packet);
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        return Main.fromBitsToBytes(bits);
    }
}

class ModuleMatrix {
    static void reserveFinderZones(boolean[][] m) {
        reserveZone(m, 0, 0);
        reserveZone(m, 0, 14);
        reserveZone(m, 14, 0);
    }

    static void reserveZone(boolean[][] m, int row, int col) {
        for (int i = row - QUIET_ZONE_SIZE; i < row + FINDER_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = col - QUIET_ZONE_SIZE; j < col + FINDER_SIZE + QUIET_ZONE_SIZE; j++) {
                if (i >= 0 && i < m.length && j >= 0 && j < m[0].length) {
                    m[i][j] = true;
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        applyTemplate(m, 0, 0);
        applyTemplate(m, 0, 14);
        applyTemplate(m, 14, 0);
    }

    static void applyTemplate(boolean[][] m, int row, int col) {
        FinderPattern.apply(m, row, col);
    }

    static List<int[]> dataCellsOrder(int size) {
        return dataCellsOrder(size, 0, 0);
    }

    private static List<int[]> dataCellsOrder(int size, int startRow, int startCol) {
        List<int[]> order = new ArrayList<>();
        for (int i = startRow; i < size; i++) {
            for (int j = startCol; j < size; j++) {
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        return (row <= 7 && col <= 7) || (row <= 7 && col >= 14) || (row >= 14 && col <= 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Not enough cells to write bits");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bitCount) {
            throw new IllegalArgumentException("Not enough cells to read bits");
        }
        boolean[] result = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            result[i] = m[pos[0]][pos[1]];
        }
        return result;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        applySquare(m, row, col, 7, true); // Outer black border
        applySquare(m, row + 1, col + 1, 5, false); // Inner white ring
        applySquare(m, row + 2, col + 2, 3, true); // Inner black ring
        m[row + 3][col + 3] = false; // Center white pixel
    }

    private static void applySquare(boolean[][] m, int row, int col, int size, boolean value) {
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                m[i][j] = value;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        return validateSquare(m, row, col, 7, true)
                && validateSquare(m, row + 1, col + 1, 5, false)
                && validateSquare(m, row + 2, col + 2, 3, true)
                && m[row + 3][col + 3] == false;
    }

    private static boolean validateSquare(boolean[][] m, int row, int col, int size, boolean value) {
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                if (m[i][j] != value) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - QUIET_ZONE_SIZE; i < row + FINDER_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = col - QUIET_ZONE_SIZE; j < col + FINDER_SIZE + QUIET_ZONE_SIZE; j++) {
                if (i >= 0 && i < m.length && j >= 0 && j < m[0].length &&
                    (i < row || i >= row + FINDER_SIZE || j < col || j >= col + FINDER_SIZE)) {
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
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m)
                && checkFindersAndQuietZones(m)
                && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0)
                && FinderPattern.validate(m, 0, 14)
                && FinderPattern.validate(m, 14, 0)
                && areQuietZonesValid(m);
    }

    private static boolean areQuietZonesValid(boolean[][] m) {
        return areQuietZoneValid(m, 0, 0)
                && areQuietZoneValid(m, 0, 14)
                && areQuietZoneValid(m, 14, 0);
    }

    private static boolean areQuietZoneValid(boolean[][] m, int row, int col) {
        List<int[]> quietZone = FinderPattern.quietZoneCells(row, col);
        for (int[] pos : quietZone) {
            if (m[pos[0]][pos[1]]) {
                return false;
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        if (m.length < HEADER_LENGTH_SIZE + CHECKSUM_SIZE) {
            return false;
        }
        boolean[] headerAndPayloadWithChecksum = ModuleMatrix.readBits(m, m.length - HEADER_LENGTH_SIZE + CHECKSUM_SIZE);
        byte length = (byte) fromBooleanArray(headerAndPayloadWithChecksum, 0, HEADER_LENGTH_SIZE);
        if (length > (headerAndPayloadWithChecksum.length - HEADER_LENGTH_SIZE - CHECKSUM_SIZE)) {
            return false;
        }
        byte expectedChecksum = (byte) sum(fromBitsToBytes(headerAndPayloadWithChecksum, HEADER_LENGTH_SIZE, length));
        byte actualChecksum = (byte) fromBooleanArray(headerAndPayloadWithChecksum, HEADER_LENGTH_SIZE + length, CHECKSUM_SIZE);

        return expectedChecksum == actualChecksum;
    }

    private static byte fromBooleanArray(boolean[] arr, int start, int length) {
        byte result = 0;
        for (int i = 0; i < length; i++) {
            if (arr[start + i]) {
                result |= (0x80 >>> i);
            }
        }
        return result;
    }

    private static byte[] fromBitsToBytes(boolean[] arr, int start, int length) {
        byte[] result = new byte[length];
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < Byte.SIZE; j++) {
                if (start + i * Byte.SIZE + j < arr.length && arr[start + i * Byte.SIZE + j]) {
                    result[i] |= (0x80 >>> j);
                }
            }
        }
        return result;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] headerAndPayloadWithChecksum = ModuleMatrix.readBits(m, m.length - HEADER_LENGTH_SIZE + CHECKSUM_SIZE);
        byte length = (byte) fromBooleanArray(headerAndPayloadWithChecksum, 0, HEADER_LENGTH_SIZE);
        byte[] payload = fromBitsToBytes(headerAndPayloadWithChecksum, HEADER_LENGTH_SIZE, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }

    private static byte fromBooleanArray(boolean[] arr, int start, int length) {
        byte result = 0;
        for (int i = 0; i < length; i++) {
            if (arr[start + i]) {
                result |= (0x80 >>> i);
            }
        }
        return result;
    }

    private static byte[] fromBitsToBytes(boolean[] arr, int start, int length) {
        byte[] result = new byte[length];
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < Byte.SIZE; j++) {
                if (start + i * Byte.SIZE + j < arr.length && arr[start + i * Byte.SIZE + j]) {
                    result[i] |= (0x80 >>> j);
                }
            }
        }
        return result;
    }
}