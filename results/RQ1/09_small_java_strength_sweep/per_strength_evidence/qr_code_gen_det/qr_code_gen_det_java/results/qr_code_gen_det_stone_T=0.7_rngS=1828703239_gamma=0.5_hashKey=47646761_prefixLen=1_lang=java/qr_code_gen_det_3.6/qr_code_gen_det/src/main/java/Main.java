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
            if (Math.abs(row - pos[0]) <= 7 && Math.abs(col - pos[1]) <= 7) {
                return true;
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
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
    private static final int SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if ((i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                        (i >= 2 && i <= 4 && j >= 2 && j <= 4)) {
                    m[row + i][col + j] = true;
                } else {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean expected = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                        (i >= 2 && i <= 4 && j >= 2 && j <= 4);
                if (expected != m[row + i][col + j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col, int quietZoneSize) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -quietZoneSize; i <= SIZE + quietZoneSize; i++) {
            for (int j = -quietZoneSize; j <= SIZE + quietZoneSize; j++) {
                if (Math.abs(i) > 6 || Math.abs(j) > 6) {
                    cells.add(new int[]{row + i, col + j});
                }
            }
        }
        return cells;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        return quietZoneCells(row, col, 1);
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().trim();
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
        for (int[] pos : getFinderPatternPositions()) {
            if (!finderPattern.validate(m, pos[0], pos[1])) {
                return false;
            }
            for (int[] quietPos : finderPattern.quietZoneCells(pos[0], pos[1], 1)) {
                if (quietPos[0] >= 0 && quietPos[0] < m.length && quietPos[1] >= 0 && quietPos[1] < m[0].length) {
                    if (m[quietPos[0]][quietPos[1]]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private List<int[]> getFinderPatternPositions() {
        return Arrays.asList(new int[]{0, 0}, new int[]{0, 14}, new int[]{14, 0});
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 57 * 2);  // 57 cells are reserved for finder patterns and quiet zones
        byte[] data = encoder.fromBitsToBytes(bits);

        if (data.length < 2) {
            return false;
        }

        int expectedLength = data[0] & 0xFF;
        byte checksum = data[data.length - 1];

        if (data.length - 2 != expectedLength) {
            return false;
        }

        byte calculatedChecksum = encoder.calculateChecksum(Arrays.copyOfRange(data, 1, data.length - 1));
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
        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 57 * 2);  // 57 cells are reserved for finder patterns and quiet zones
        byte[] data = encoder.fromBitsToBytes(bits);

        if (data.length < 2) {
            throw new IllegalArgumentException("Invalid data");
        }

        int length = data[0] & 0xFF;
        byte checksum = data[data.length - 1];

        if (data.length - 2 != length) {
            throw new IllegalArgumentException("Invalid data length");
        }

        byte calculatedChecksum = encoder.calculateChecksum(Arrays.copyOfRange(data, 1, data.length - 1));
        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Invalid checksum");
        }

        return new String(Arrays.copyOfRange(data, 1, data.length - 1), java.nio.charset.StandardCharsets.UTF_8);
    }
}