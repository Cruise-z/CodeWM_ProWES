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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedAscii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        if (payload.length > 253) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    private static byte calculateChecksum(byte[] payload) {
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return checksum;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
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
    static final int MATRIX_SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][MATRIX_SIZE - 7 + j] = true;
                m[MATRIX_SIZE - 7 + i][j] = true;
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, MATRIX_SIZE - 7);
        FinderPattern.apply(m, MATRIX_SIZE - 7, 0);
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
        return (row < 7 && col < 7) || (row < 7 && col >= MATRIX_SIZE - 7) || (row >= MATRIX_SIZE - 7 && col < 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            m[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static final int PATTERN_SIZE = 7;
    static final int QUIET_ZONE_SIZE = 1;

    static void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                boolean value = (i == 0 || i == PATTERN_SIZE - 1 || j == 0 || j == PATTERN_SIZE - 1) ||
                               (i == 1 || i == PATTERN_SIZE - 2 || j == 1 || j == PATTERN_SIZE - 2) ||
                               (i == 3 && j == 3);
                m[row + i][col + j] = value;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                boolean expectedValue = (i == 0 || i == PATTERN_SIZE - 1 || j == 0 || j == PATTERN_SIZE - 1) ||
                                        (i == 1 || i == PATTERN_SIZE - 2 || j == 1 || j == PATTERN_SIZE - 2) ||
                                        (i == 3 && j == 3);
                if (m[row + i][col + j] != expectedValue) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -QUIET_ZONE_SIZE; i <= PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                if (i >= 0 && i < ModuleMatrix.MATRIX_SIZE && j >= 0 && j < ModuleMatrix.MATRIX_SIZE &&
                    (i < 0 || i >= PATTERN_SIZE || j < 0 || j >= PATTERN_SIZE)) {
                    quietZone.add(new int[]{row + i, col + j});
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
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j] ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
               FinderPattern.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0) &&
               isQuietZoneClear(m, 0, 0) && isQuietZoneClear(m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
               isQuietZoneClear(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
    }

    private static boolean isQuietZoneClear(boolean[][] m, int row, int col) {
        List<int[]> quietZone = FinderPattern.quietZoneCells(row, col);
        for (int[] cell : quietZone) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 168); // 21*21 - 14*14 finder bits
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        byte length = bytes[0];
        if (length > bytes.length - 2) {
            return false;
        }
        byte checksum = bytes[length + 1];
        byte calculatedChecksum = BitEncoder.calculateChecksum(java.util.Arrays.copyOfRange(bytes, 1, 1 + length));
        return checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Checksum mismatch");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 168); // 21*21 - 14*14 finder bits
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        byte length = bytes[0];
        byte[] payloadBytes = java.util.Arrays.copyOfRange(bytes, 1, 1 + length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}