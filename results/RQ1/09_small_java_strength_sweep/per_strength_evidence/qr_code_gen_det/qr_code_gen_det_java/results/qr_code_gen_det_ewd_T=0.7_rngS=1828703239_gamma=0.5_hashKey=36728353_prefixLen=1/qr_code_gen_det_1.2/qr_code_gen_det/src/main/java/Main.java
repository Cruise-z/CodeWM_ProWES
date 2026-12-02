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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        checksum %= 256;

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = (byte) checksum;
        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        int index = 0;
        for (byte b : packet) {
            for (int i = 7; i >= 0; i--) {
                bits[index++] = ((b >> i) & 1) == 1;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        int length = bits.length / 8;
        byte[] bytes = new byte[length];
        for (int i = 0; i < length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + j] ? 1 : 0));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        int offset = FINDER_SIZE + QUIET_ZONE;
        markReserved(m, 0, 0, offset, offset);
        markReserved(m, 0, SIZE - offset, offset, offset);
        markReserved(m, SIZE - offset, 0, offset, offset);
    }

    private static void markReserved(boolean[][] m, int startRow, int startCol, int rows, int cols) {
        for (int i = startRow; i < startRow + rows; i++) {
            for (int j = startCol; j < startCol + cols; j++) {
                m[i][j] = true; // Mark reserved cells
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, SIZE - FINDER_SIZE - QUIET_ZONE);
        FinderPattern.apply(m, SIZE - FINDER_SIZE - QUIET_ZONE, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        int offset = FINDER_SIZE + QUIET_ZONE;
        return (row < offset && col < offset) ||
               (row < offset && col > SIZE - offset) ||
               (row > SIZE - offset && col < offset);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Too many bits for the matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE = 1;

    static void apply(boolean[][] m, int row, int col) {
        applyTemplate(m, row, col, true); // Outer border
        applyTemplate(m, row + 1, col + 1, false); // Inner ring
        applyTemplate(m, row + 2, col + 2, true); // Core
        m[row + 3][col + 3] = false; // Center
    }

    private static void applyTemplate(boolean[][] m, int row, int col, boolean value) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                m[row + i][col + j] = value;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        return validateTemplate(m, row, col, true) &&
               validateTemplate(m, row + 1, col + 1, false) &&
               validateTemplate(m, row + 2, col + 2, true) &&
               !m[row + 3][col + 3];
    }

    private static boolean validateTemplate(boolean[][] m, int row, int col, boolean value) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (m[row + i][col + j] != value) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = row - QUIET_ZONE; i <= row + SIZE + QUIET_ZONE; i++) {
            for (int j = col - QUIET_ZONE; j <= col + SIZE + QUIET_ZONE; j++) {
                if (i < 0 || i >= ModuleMatrix.SIZE || j < 0 || j >= ModuleMatrix.SIZE) {
                    continue;
                }
                if (!(i >= row && i <= row + SIZE - 1 && j >= col && j <= col + SIZE - 1)) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < m.length; row++) {
            for (int col = 0; col < m[row].length; col++) {
                sb.append(m[row][col] ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        int offset = ModuleMatrix.FINDER_SIZE + ModuleMatrix.QUIET_ZONE;
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, ModuleMatrix.SIZE - offset) &&
               FinderPattern.validate(m, ModuleMatrix.SIZE - offset, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, ModuleMatrix.SIZE - offset) &&
               checkQuietZone(m, ModuleMatrix.SIZE - offset, 0);
    }

    private static boolean checkQuietZone(boolean[][] m, int row, int col) {
        List<int[]> quietZone = FinderPattern.quietZoneCells(row, col);
        for (int[] pos : quietZone) {
            if (m[pos[0]][pos[1]]) {
                return false;
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        int expectedChecksum = bytes[length + 1] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += bytes[i] & 0xFF;
        }
        calculatedChecksum %= 256;
        return expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}