import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        for (int[] position : finderPattern.quietZoneCells(0, 0)) {
            matrix[position[0]][position[1]] = false;
        }
        for (int[] position : finderPattern.quietZoneCells(0, 14)) {
            matrix[position[0]][position[1]] = false;
        }
        for (int[] position : finderPattern.quietZoneCells(14, 0)) {
            matrix[position[0]][position[1]] = false;
        }

        moduleMatrix.writeBits(matrix, bits);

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
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // This method should be side-effect-free and only serve as a test harness
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = (byte) checksum;

        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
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
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int[] position : finderPatternPositions()) {
            for (int i = position[0] - 1; i <= position[0] + 7; i++) {
                for (int j = position[1] - 1; j <= position[1] + 7; j++) {
                    if (i >= 0 && i < m.length && j >= 0 && j < m[i].length) {
                        m[i][j] = false;
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] position : finderPatternPositions()) {
            finderPattern.apply(m, position[0], position[1]);
        }
    }

    private List<int[]> finderPatternPositions() {
        return Arrays.asList(new int[]{0, 0}, new int[]{0, 14}, new int[]{14, 0});
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int x, int y) {
        // Check for reserved areas (finder patterns and quiet zones)
        for (int[] pos : finderPatternPositions()) {
            if (Math.abs(pos[0] - y) <= 7 && Math.abs(pos[1] - x) <= 7) {
                return true;
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            int[] position = order.get(i);
            m[position[1]][position[0]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Not enough data bits");
            }
            int[] position = order.get(i);
            bits[i] = m[position[1]][position[0]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                if (i >= 0 && i < m.length && j >= 0 && j < m[i].length) {
                    m[i][j] = true;
                }
            }
        }
        // 5x5 inner white ring
        for (int i = row + 1; i < row + 6; i++) {
            for (int j = col + 1; j < col + 6; j++) {
                if (i >= 0 && i < m.length && j >= 0 && j < m[i].length) {
                    m[i][j] = false;
                }
            }
        }
        // 3x3 black core
        for (int i = row + 2; i < row + 5; i++) {
            for (int j = col + 2; j < col + 5; j++) {
                if (i >= 0 && i < m.length && j >= 0 && j < m[i].length) {
                    m[i][j] = true;
                }
            }
        }
        // 1x1 white center
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Check the 7x7 template matches the expected pattern
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                if (i >= 0 && i < m.length && j >= 0 && j < m[i].length) {
                    boolean expected = !(((i - row) % 2 == 0) && ((j - col) % 2 == 0));
                    if (i >= row + 1 && i <= row + 5 && j >= col + 1 && j <= col + 5) {
                        expected = (i - row) % 2 == 0 || (j - col) % 2 == 0;
                    }
                    if (i >= row + 2 && i <= row + 4 && j >= col + 2 && j <= col + 4) {
                        expected = !(((i - row) % 2 == 0) && ((j - col) % 2 == 0));
                    }
                    if (i == row + 3 && j == col + 3) {
                        expected = false;
                    }
                    if (m[i][j] != expected) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i >= 0 && i < 21 && j >= 0 && j < 21 && (i < row || i > row + 6 || j < col || j > col + 6)) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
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
            for (int[] qz : finderPattern.quietZoneCells(pos[0], pos[1])) {
                if (m[qz[0]][qz[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        boolean[] bits = moduleMatrix.readBits(m, 21 * 21);
        byte[] packet = bitEncoder.fromBitsToBytes(bits);

        if (packet.length < 2) {
            return false;
        }
        int expectedLength = Byte.toUnsignedInt(packet[0]);
        int expectedChecksum = Byte.toUnsignedInt(packet[packet.length - 1]);

        int actualChecksum = 0;
        for (int i = 1; i < packet.length - 1; i++) {
            actualChecksum += packet[i];
        }
        actualChecksum %= 256;

        return expectedLength == packet.length - 2 && expectedChecksum == actualChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();

        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] bits = moduleMatrix.readBits(m, 21 * 21);
        byte[] packet = bitEncoder.fromBitsToBytes(bits);

        int length = Byte.toUnsignedInt(packet[0]);
        byte[] payload = Arrays.copyOfRange(packet, 1, 1 + length);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}