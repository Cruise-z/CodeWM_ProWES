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
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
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
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    static final int SIZE = 21;
    static final int FINDER_SIZE = 7;
    static final int QUIET_ZONE = 1;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 3; i++) {
            int x = i == 1 ? SIZE - FINDER_SIZE : 0;
            int y = i == 2 ? SIZE - FINDER_SIZE : 0;
            for (int row = y; row < y + FINDER_SIZE + 2 * QUIET_ZONE; row++) {
                for (int col = x; col < x + FINDER_SIZE + 2 * QUIET_ZONE; col++) {
                    if (row >= y + QUIET_ZONE && row < y + FINDER_SIZE + QUIET_ZONE &&
                        col >= x + QUIET_ZONE && col < x + FINDER_SIZE + QUIET_ZONE) {
                        continue;
                    }
                    m[row][col] = true;
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, SIZE - FINDER_SIZE);
        FinderPattern.apply(m, SIZE - FINDER_SIZE, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (isReserved(row, col)) {
                    continue;
                }
                order.add(new int[]{row, col});
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        int[] topRight = {0, SIZE - FINDER_SIZE};
        int[] bottomLeft = {SIZE - FINDER_SIZE, 0};

        return (row < FINDER_SIZE + QUIET_ZONE && col < FINDER_SIZE + QUIET_ZONE) ||
               (row < FINDER_SIZE + QUIET_ZONE && col >= topRight[1] - QUIET_ZONE && col < topRight[1] + FINDER_SIZE + QUIET_ZONE) ||
               (row >= bottomLeft[0] - QUIET_ZONE && row < bottomLeft[0] + FINDER_SIZE + QUIET_ZONE && col < FINDER_SIZE + QUIET_ZONE);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Too many bits to fit in matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Too many bits requested from matrix");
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
        int size = ModuleMatrix.FINDER_SIZE;
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                boolean value = ((i - row) % 2 == 0 && (j - col) % 2 == 0) ||
                              ((i - row) % 2 != 0 && (j - col) % 2 != 0 && Math.abs(i - row) <= 2 && Math.abs(j - col) <= 2) ||
                              (Math.abs(i - row) == 1 && Math.abs(j - col) == 1);
                m[i][j] = value;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = ModuleMatrix.FINDER_SIZE;
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                boolean expected = ((i - row) % 2 == 0 && (j - col) % 2 == 0) ||
                                 ((i - row) % 2 != 0 && (j - col) % 2 != 0 && Math.abs(i - row) <= 2 && Math.abs(j - col) <= 2) ||
                                 (Math.abs(i - row) == 1 && Math.abs(j - col) == 1);
                if (m[i][j] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        int size = ModuleMatrix.FINDER_SIZE;
        int quietZoneSize = ModuleMatrix.QUIET_ZONE;
        for (int i = row - quietZoneSize; i < row + size + quietZoneSize; i++) {
            for (int j = col - quietZoneSize; j < col + size + quietZoneSize; j++) {
                if (i >= row && i < row + size && j >= col && j < col + size) {
                    continue;
                }
                quietZone.add(new int[]{i, j});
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
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE) &&
               FinderPattern.validate(m, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 256);
        byte[] packet = BitEncoder.fromBitsToBytes(bits);
        if (packet.length < 2) {
            return false;
        }
        byte expectedLength = packet[0];
        if (expectedLength > packet.length - 2) {
            return false;
        }
        byte calculatedChecksum = BitEncoder.calculateChecksum(java.util.Arrays.copyOfRange(packet, 1, 1 + expectedLength));
        return calculatedChecksum == packet[1 + expectedLength];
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
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid header or checksum");
        }

        boolean[] bits = ModuleMatrix.readBits(m, 256);
        byte[] packet = BitEncoder.fromBitsToBytes(bits);
        byte length = packet[0];
        byte[] payloadBytes = java.util.Arrays.copyOfRange(packet, 1, 1 + length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}