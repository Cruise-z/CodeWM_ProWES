import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixGenerator = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }

        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = calculateChecksum(payload);
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int FINDER_SIZE = 7;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        int quietZone = QUIET_ZONE_SIZE;
        int finderSize = FINDER_SIZE;

        for (int row = -quietZone; row <= finderSize + quietZone; row++) {
            for (int col = -quietZone; col <= finderSize + quietZone; col++) {
                if (isValidCoordinate(row, col)) {
                    m[row][col] = true;
                }
            }
        }

        for (int row = SIZE - finderSize - quietZone; row <= SIZE + quietZone; row++) {
            for (int col = -quietZone; col <= finderSize + quietZone; col++) {
                if (isValidCoordinate(row, col)) {
                    m[row][col] = true;
                }
            }
        }

        for (int row = -quietZone; row <= finderSize + quietZone; row++) {
            for (int col = SIZE - finderSize - quietZone; col <= SIZE + quietZone; col++) {
                if (isValidCoordinate(row, col)) {
                    m[row][col] = true;
                }
            }
        }
    }

    private boolean isValidCoordinate(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, SIZE - FINDER_SIZE);
        finderPattern.apply(m, SIZE - FINDER_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        int finderSize = FINDER_SIZE;
        int quietZone = QUIET_ZONE_SIZE;

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (isReservedCell(row, col, finderSize, quietZone)) {
                    continue;
                }
                cells.add(new int[]{row, col});
            }
        }
        return cells;
    }

    private boolean isReservedCell(int row, int col, int finderSize, int quietZone) {
        int quietZoneOffset = finderSize + quietZone;
        return (row < quietZoneOffset && col < quietZoneOffset) ||
               (row < quietZoneOffset && col >= size - quietZoneOffset) ||
               (row >= size - quietZoneOffset && col < quietZoneOffset);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload too large");
        }

        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];

        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }

        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        int quietZone = 1;

        // Draw the 7x7 outer black border
        for (int r = row; r < row + SIZE; r++) {
            for (int c = col; c < col + SIZE; c++) {
                if (isValidCoordinate(m, r, c)) {
                    m[r][c] = true;
                }
            }
        }

        // Draw the 5x5 inner white ring
        for (int r = row + 1; r < row + SIZE - 1; r++) {
            for (int c = col + 1; c < col + SIZE - 1; c++) {
                if (isValidCoordinate(m, r, c)) {
                    m[r][c] = false;
                }
            }
        }

        // Draw the 3x3 black core
        for (int r = row + 2; r < row + SIZE - 2; r++) {
            for (int c = col + 2; c < col + SIZE - 2; c++) {
                if (isValidCoordinate(m, r, c)) {
                    m[r][c] = true;
                }
            }
        }

        // Draw the 1x1 white center
        m[row + 3][col + 3] = false;

        // Reserve quiet zone around the finder pattern
        for (int r = row - quietZone; r < row + SIZE + quietZone; r++) {
            for (int c = col - quietZone; c < col + SIZE + quietZone; c++) {
                if (isValidCoordinate(m, r, c) && (r < row || r >= row + SIZE || c < col || c >= col + SIZE)) {
                    m[r][c] = false;
                }
            }
        }
    }

    private boolean isValidCoordinate(boolean[][] m, int row, int col) {
        return row >= 0 && row < m.length && col >= 0 && col < m[row].length;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        int quietZone = 1;

        // Check the 7x7 outer black border
        for (int r = row; r < row + SIZE; r++) {
            for (int c = col; c < col + SIZE; c++) {
                if (isValidCoordinate(m, r, c) && !m[r][c]) {
                    return false;
                }
            }
        }

        // Check the 5x5 inner white ring
        for (int r = row + 1; r < row + SIZE - 1; r++) {
            for (int c = col + 1; c < col + SIZE - 1; c++) {
                if (isValidCoordinate(m, r, c) && m[r][c]) {
                    return false;
                }
            }
        }

        // Check the 3x3 black core
        for (int r = row + 2; r < row + SIZE - 2; r++) {
            for (int c = col + 2; c < col + SIZE - 2; c++) {
                if (isValidCoordinate(m, r, c) && !m[r][c]) {
                    return false;
                }
            }
        }

        // Check the 1x1 white center
        if (isValidCoordinate(m, row + 3, col + 3) && m[row + 3][col + 3]) {
            return false;
        }

        // Check quiet zone around the finder pattern
        for (int r = row - quietZone; r < row + SIZE + quietZone; r++) {
            for (int c = col - quietZone; c < col + SIZE + quietZone; c++) {
                if (isValidCoordinate(m, r, c) && (r < row || r >= row + SIZE || c < col || c >= col + SIZE) && m[r][c]) {
                    return false;
                }
            }
        }

        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        int quietZone = 1;

        for (int r = row - quietZone; r < row + SIZE + quietZone; r++) {
            for (int c = col - quietZone; c < col + SIZE + quietZone; c++) {
                if ((r < row || r >= row + SIZE || c < col || c >= col + SIZE)) {
                    cells.add(new int[]{r, c});
                }
            }
        }

        return cells;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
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
    private static final int SIZE = 21;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int FINDER_SIZE = 7;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && m[0].length == SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, SIZE - FINDER_SIZE) &&
               finderPattern.validate(m, SIZE - FINDER_SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixGenerator.dataCellsOrder(SIZE);

        int headerByteCount = 1;
        int checksumByteCount = 1;
        int payloadByteCount = m.length * m[0].length / 8 - headerByteCount - checksumByteCount;

        boolean[] headerBits = new boolean[headerByteCount * 8];
        boolean[] payloadBits = new boolean[payloadByteCount * 8];
        boolean[] checksumBits = new boolean[checksumByteCount * 8];

        int bitIndex = 0;
        for (int i = 0; i < headerBits.length; i++, bitIndex++) {
            int[] cell = cells.get(bitIndex);
            headerBits[i] = m[cell[0]][cell[1]];
        }

        for (int i = 0; i < payloadBits.length; i++, bitIndex++) {
            int[] cell = cells.get(bitIndex);
            payloadBits[i] = m[cell[0]][cell[1]];
        }

        for (int i = 0; i < checksumBits.length; i++, bitIndex++) {
            int[] cell = cells.get(bitIndex);
            checksumBits[i] = m[cell[0]][cell[1]];
        }

        byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
        byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
        byte[] checksumBytes = encoder.fromBitsToBytes(checksumBits);

        int expectedLength = headerBytes[0] & 0xFF;
        if (expectedLength != payloadBytes.length) {
            return false;
        }

        byte expectedChecksum = encoder.calculateChecksum(payloadBytes);
        byte actualChecksum = checksumBytes[0];
        return expectedChecksum == actualChecksum;
    }
}

class Detector {
    private static final int SIZE = 21;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int FINDER_SIZE = 7;

    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixGenerator.dataCellsOrder(SIZE);

        int headerByteCount = 1;
        int checksumByteCount = 1;
        int payloadByteCount = m.length * m[0].length / 8 - headerByteCount - checksumByteCount;

        boolean[] headerBits = new boolean[headerByteCount * 8];
        boolean[] payloadBits = new boolean[payloadByteCount * 8];
        boolean[] checksumBits = new boolean[checksumByteCount * 8];

        int bitIndex = 0;
        for (int i = 0; i < headerBits.length; i++, bitIndex++) {
            int[] cell = cells.get(bitIndex);
            headerBits[i] = m[cell[0]][cell[1]];
        }

        for (int i = 0; i < payloadBits.length; i++, bitIndex++) {
            int[] cell = cells.get(bitIndex);
            payloadBits[i] = m[cell[0]][cell[1]];
        }

        for (int i = 0; i < checksumBits.length; i++, bitIndex++) {
            int[] cell = cells.get(bitIndex);
            checksumBits[i] = m[cell[0]][cell[1]];
        }

        byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
        byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
        byte[] checksumBytes = encoder.fromBitsToBytes(checksumBits);

        int payloadLength = headerBytes[0] & 0xFF;
        byte expectedChecksum = encoder.calculateChecksum(payloadBytes);
        byte actualChecksum = checksumBytes[0];

        if (payloadLength != payloadBytes.length || expectedChecksum != actualChecksum) {
            throw new IllegalArgumentException("Invalid payload");
        }

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}