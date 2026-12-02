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
            throw new IllegalArgumentException("Payload overflow or corruption detected");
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
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String renderedMatrix = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String decodedPayload = detectPayload(matrix);
            // No side effects, just ensuring the methods work as expected
        } catch (IllegalArgumentException e) {
            // Exception handling as per the requirement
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
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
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
                bytes[i / 8] |= 0x80 >> (i % 8);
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
        reserveSquare(m, 0, 0);
        reserveSquare(m, 0, MATRIX_SIZE - 7);
        reserveSquare(m, MATRIX_SIZE - 7, 0);
    }

    private static void reserveSquare(boolean[][] m, int startRow, int startCol) {
        for (int i = -QUIET_ZONE_SIZE; i < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                if (i >= 0 && i < FINDER_PATTERN_SIZE && j >= 0 && j < FINDER_PATTERN_SIZE) {
                    continue; // Finder pattern area
                }
                if (startRow + i >= 0 && startRow + i < MATRIX_SIZE
                        && startCol + j >= 0 && startCol + j < MATRIX_SIZE) {
                    m[startRow + i][startCol + j] = true;
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        applyTemplate(m, 0, 0); // Top-left corner
        applyTemplate(m, 0, MATRIX_SIZE - 7); // Top-right corner
        applyTemplate(m, MATRIX_SIZE - 7, 0); // Bottom-left corner
    }

    private static void applyTemplate(boolean[][] m, int startRow, int startCol) {
        final boolean[][] pattern = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        for (int i = 0; i < FINDER_PATTERN_SIZE; i++) {
            for (int j = 0; j < FINDER_PATTERN_SIZE; j++) {
                m[startRow + i][startCol + j] = pattern[i][j];
            }
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        return (row >= 0 && row < 7 && col >= 0 && col < 7) // Top-left finder
            || (row >= 0 && row < 7 && col >= MATRIX_SIZE - 7) // Top-right finder
            || (row >= MATRIX_SIZE - 7 && col >= 0 && col < 7) // Bottom-left finder
            || (Math.abs(row - 7) < 1 && Math.abs(col - 7) < 1)
            || (Math.abs(row - 7) < 1 && Math.abs(col - 14) < 1)
            || (Math.abs(row - 14) < 1 && Math.abs(col - 7) < 1);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Insufficient space in matrix to accommodate all bits");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Requested to read more bits than matrix contains");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        ModuleMatrix.applyTemplate(m, row, col);
    }

    static boolean validate(boolean[][] m, int row, int col) {
        final boolean[][] expectedPattern = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (m[row + i][col + j] != expectedPattern[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -1; i < 8; i++) {
            for (int j = -1; j < 8; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                    continue; // Finder pattern area
                }
                quietZone.add(new int[]{row + i, col + j});
            }
        }
        return quietZone;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                if (m[i][j]) {
                    sb.append('#');
                } else {
                    sb.append('.');
                }
            }
            sb.append('\n');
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
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0)
            && FinderPattern.validate(m, 0, 14)
            && FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerAndPayloadBits = ModuleMatrix.readBits(m, 177);
        byte[] headerAndPayloadBytes = BitEncoder.fromBitsToBytes(headerAndPayloadBits);
        byte expectedLength = headerAndPayloadBytes[0];
        byte calculatedChecksum = 0;
        for (int i = 1; i < headerAndPayloadBytes.length - 1; i++) {
            calculatedChecksum += headerAndPayloadBytes[i];
        }
        byte actualChecksum = headerAndPayloadBytes[headerAndPayloadBytes.length - 1];
        return expectedLength == headerAndPayloadBytes.length - 2
            && calculatedChecksum == actualChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkDimensions(m)) {
            throw new IllegalArgumentException("Invalid matrix dimensions");
        }
        if (!Validator.checkFindersAndQuietZones(m)) {
            throw new IllegalArgumentException("Invalid finder patterns or quiet zones");
        }

        boolean[] payloadBits = ModuleMatrix.readBits(m, 176);
        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);

        byte length = payloadBytes[0];
        byte calculatedChecksum = 0;
        byte actualChecksum = payloadBytes[length + 1];
        byte[] payloadData = new byte[length];

        System.arraycopy(payloadBytes, 1, payloadData, 0, length);
        for (byte b : payloadData) {
            calculatedChecksum += b;
        }

        if (calculatedChecksum != actualChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(payloadData, java.nio.charset.StandardCharsets.UTF_8);
    }
}