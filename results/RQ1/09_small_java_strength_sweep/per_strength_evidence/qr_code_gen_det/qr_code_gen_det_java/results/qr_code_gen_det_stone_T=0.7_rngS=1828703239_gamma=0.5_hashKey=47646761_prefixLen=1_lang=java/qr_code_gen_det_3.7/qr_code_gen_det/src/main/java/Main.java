import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixModule = new ModuleMatrix();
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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String payload = detectPayload(matrix);
        assert ascii != null && isValid && payload.equals(fixture);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
        return packet;
    }

    private byte calculateChecksum(byte[] data) {
        int sum = 0;
        for (byte b : data) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            byte b = packet[i];
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((b >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= (1 << (7 - (i % 8)));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : getFinderPatternPositions()) {
            int quietZoneSize = 1;
            for (int[] quietPos : finderPattern.quietZoneCells(pos[0], pos[1], quietZoneSize)) {
                m[quietPos[0]][quietPos[1]] = false;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : getFinderPatternPositions()) {
            finderPattern.apply(m, pos[0], pos[1]);
        }
    }

    private List<int[]> getFinderPatternPositions() {
        return Arrays.asList(new int[]{0, 0}, new int[]{0, 14}, new int[]{14, 0});
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedCell(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        for (int[] pos : getFinderPatternPositions()) {
            if (Math.abs(row - pos[0]) <= 6 && Math.abs(col - pos[1]) <= 6) {
                return true;
            }
            if (Math.abs(row - pos[0]) <= 7 && Math.abs(col - pos[1]) <= 7 && (row - pos[0]) * (col - pos[1]) < 0) {
                return true;  // Quiet zones between finders
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int PATTERN_SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                m[row + i][col + j] = ((i == 0 || i == 6 || j == 0 || j == 6) ||
                        (i == 1 && j >= 1 && j <= 5) ||
                        (j == 1 && i >= 1 && i <= 5) ||
                        (i == 3 && j == 3));
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                boolean expected = ((i == 0 || i == 6 || j == 0 || j == 6) ||
                        (i == 1 && j >= 1 && j <= 5) ||
                        (j == 1 && i >= 1 && i <= 5) ||
                        (i == 3 && j == 3));
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col, int quietZoneSize) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = -quietZoneSize; i <= PATTERN_SIZE + quietZoneSize; i++) {
            for (int j = -quietZoneSize; j <= PATTERN_SIZE + quietZoneSize; j++) {
                if (Math.abs(i) <= quietZoneSize || i < 0 || i >= PATTERN_SIZE || Math.abs(j) <= quietZoneSize || j < 0 || j >= PATTERN_SIZE) {
                    quietZones.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZones;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        return quietZoneCells(row, col, 1);
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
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
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            if (!finderPattern.validate(m, pos[0], pos[1])) {
                return false;
            }
            for (int[] quietPos : finderPattern.quietZoneCells(pos[0], pos[1], 1)) {
                if (quietPos[0] >= 0 && quietPos[0] < 21 && quietPos[1] >= 0 && quietPos[1] < 21 && m[quietPos[0]][quietPos[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 53);
        byte[] data = encoder.fromBitsToBytes(bits);

        if (data.length < 2) {
            return false;
        }

        int expectedLength = Byte.toUnsignedInt(data[0]);
        byte checksum = data[data.length - 1];

        byte[] payload = Arrays.copyOfRange(data, 1, data.length - 1);
        if (payload.length != expectedLength) {
            return false;
        }

        byte calculatedChecksum = encoder.calculateChecksum(payload);
        return checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 53);
        byte[] data = encoder.fromBitsToBytes(bits);

        int length = Byte.toUnsignedInt(data[0]);
        byte[] payload = Arrays.copyOfRange(data, 1, length + 1);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}