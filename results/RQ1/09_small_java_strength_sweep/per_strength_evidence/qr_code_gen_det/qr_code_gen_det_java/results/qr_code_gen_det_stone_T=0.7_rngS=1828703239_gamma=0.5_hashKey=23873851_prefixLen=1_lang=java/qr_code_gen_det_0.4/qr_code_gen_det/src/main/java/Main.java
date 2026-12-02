import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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
        for (int x = 0; x < FINDER_SIZE + 2 * QUIET_ZONE_SIZE; x++) {
            for (int y = 0; y < FINDER_SIZE + 2 * QUIET_ZONE_SIZE; y++) {
                if (x < FINDER_SIZE + QUIET_ZONE_SIZE && y < FINDER_SIZE + QUIET_ZONE_SIZE ||
                    x >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && y < FINDER_SIZE + QUIET_ZONE_SIZE ||
                    x < FINDER_SIZE + QUIET_ZONE_SIZE && y >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE) {
                    m[x][y] = true;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, SIZE - FINDER_SIZE);
        finderPattern.apply(m, SIZE - FINDER_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (!isReserved(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int x, int y) {
        return (x < FINDER_SIZE + QUIET_ZONE_SIZE && y < FINDER_SIZE + QUIET_ZONE_SIZE) ||
               (x >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && y < FINDER_SIZE + QUIET_ZONE_SIZE) ||
               (x < FINDER_SIZE + QUIET_ZONE_SIZE && y >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            m[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final boolean[][] TEMPLATE = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                m[row + i][col + j] = TEMPLATE[i][j];
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (m[row + i][col + j] != TEMPLATE[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - 1; i <= row + SIZE; i++) {
            for (int j = col - 1; j <= col + SIZE; j++) {
                if ((i < row || i > row + SIZE - 1) || (j < col || j > col + SIZE - 1)) {
                    quietZone.add(new int[]{i, j});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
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
               finderPattern.validate(m, SIZE - FINDER_SIZE, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, SIZE - FINDER_SIZE) &&
               checkQuietZone(m, SIZE - FINDER_SIZE, 0);
    }

    private boolean checkQuietZone(boolean[][] m, int row, int col) {
        FinderPattern finderPattern = new FinderPattern();
        List<int[]> quietZone = finderPattern.quietZoneCells(row, col);
        for (int[] cell : quietZone) {
            if (cell[0] >= 0 && cell[0] < SIZE && cell[1] >= 0 && cell[1] < SIZE && m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, 256);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int payloadLength = bytes[0] & 0xFF;
        if (bytes.length < payloadLength + 2) {
            return false;
        }
        byte calculatedChecksum = encoder.calculateChecksum(java.util.Arrays.copyOfRange(bytes, 1, payloadLength + 1));
        return calculatedChecksum == bytes[payloadLength + 1];
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, 256);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        int payloadLength = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}