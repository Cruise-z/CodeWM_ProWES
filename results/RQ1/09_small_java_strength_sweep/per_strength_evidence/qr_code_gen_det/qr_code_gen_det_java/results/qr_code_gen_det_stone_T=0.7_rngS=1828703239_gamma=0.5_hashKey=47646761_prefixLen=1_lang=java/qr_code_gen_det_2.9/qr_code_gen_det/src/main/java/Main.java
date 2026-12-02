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
        String detectedPayload = detectPayload(matrix);
        assert ascii != null && isValid && detectedPayload.equals(fixture);
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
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

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i += 8) {
            byte b = 0;
            for (int j = 0; j < 8; j++) {
                b |= (bits[i + j] ? 1 : 0) << (7 - j);
            }
            bytes[i / 8] = b;
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;  // Top left
                m[i][SIZE - 7 + j] = true;  // Top right
                m[SIZE - 7 + i][j] = true;  // Bottom left
            }
        }
        clearQuietZones(m);
    }

    private void clearQuietZones(boolean[][] m) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (isInBounds(i, j)) m[i][j] = false;  // Top left
                if (isInBounds(i, SIZE - 7 + j)) m[i][SIZE - 7 + j] = false;  // Top right
                if (isInBounds(SIZE - 7 + i, j)) m[SIZE - 7 + i][j] = false;  // Bottom left
            }
        }
    }

    private boolean isInBounds(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, SIZE - 7);
        finderPattern.apply(m, SIZE - 7, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!(isInFinderZone(i, j) || isQuietZone(i, j))) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private boolean isInFinderZone(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= SIZE - 7) || (row >= SIZE - 7 && col < 7);
    }

    private boolean isQuietZone(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col >= SIZE - 8) || (row >= SIZE - 8 && col < 8);
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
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
    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean color = (i == 0 || i == 6 || j == 0 || j == 6) || // outer border
                              (2 <= i && i <= 4 && 2 <= j && j <= 4) || // inner ring
                              (i == 3 && j == 3); // center
                m[row + i][col + j] = color;
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean expectedColor = (i == 0 || i == 6 || j == 0 || j == 6) || // outer border
                                         (2 <= i && i <= 4 && 2 <= j && j <= 4) || // inner ring
                                         (i == 3 && j == 3); // center
                if (m[row + i][col + j] != expectedColor) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i < 0 || i > 6 || j < 0 || j > 6) && isInBounds(row + i, col + j)) {
                    quietZones.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZones;
    }

    private boolean isInBounds(int row, int col) {
        return row >= 0 && row < 21 && col >= 0 && col < 21;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, 21 - 7) &&
               finderPattern.validate(m, 21 - 7, 0) &&
               areQuietZonesWhite(m, 0, 0) &&
               areQuietZonesWhite(m, 0, 21 - 7) &&
               areQuietZonesWhite(m, 21 - 7, 0);
    }

    private boolean areQuietZonesWhite(boolean[][] m, int row, int col) {
        List<int[]> quietZones = new FinderPattern().quietZoneCells(row, col);
        for (int[] pos : quietZones) {
            if (m[pos[0]][pos[1]]) {
                return false;
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 192);  // 21*21 - 56 = 192 usable bits
        BitEncoder encoder = new BitEncoder();
        byte[] data = encoder.fromBitsToBytes(bits);

        int expectedLength = Byte.toUnsignedInt(data[0]);
        if (data.length < expectedLength + 2) {
            return false;
        }

        byte checksum = data[expectedLength + 1];
        byte calculatedChecksum = encoder.calculateChecksum(Arrays.copyOfRange(data, 1, expectedLength + 1));

        return checksum == calculatedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 192);  // 21*21 - 56 = 192 usable bits
        BitEncoder encoder = new BitEncoder();
        byte[] data = encoder.fromBitsToBytes(bits);

        int length = Byte.toUnsignedInt(data[0]);
        byte checksum = data[length + 1];

        if (checksum != encoder.calculateChecksum(Arrays.copyOfRange(data, 1, length + 1))) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(Arrays.copyOfRange(data, 1, length + 1), java.nio.charset.StandardCharsets.UTF_8);
    }
}