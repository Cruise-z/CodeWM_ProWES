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
                if (isInBounds(i, 0, j, 0)) m[i][j] = false;  // Top left
                if (isInBounds(i, 0, j, SIZE - 7)) m[i][j + SIZE - 7] = false;  // Top right
                if (isInBounds(i, SIZE - 7, j, 0)) m[i + SIZE - 7][j] = false;  // Bottom left
            }
        }
    }

    private boolean isInBounds(int row, int rowBase, int col, int colBase) {
        return (row + rowBase >= 0 && row + rowBase < SIZE &&
                col + colBase >= 0 && col + colBase < SIZE);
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
                if (!isReservedCell(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) ||  // Top left
               (row < 7 && col > 13) || // Top right
               (row > 13 && col < 7) || // Bottom left
               (Math.abs(row - 10) <= 1 && Math.abs(col - 10) <= 1);  // Center
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload too large for matrix");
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
    private static final int SIZE = 7;

    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if ((i == 0 || i == 6 || j == 0 || j == 6) ||
                        (2 <= i && i <= 4 && 2 <= j && j <= 4)) {
                    m[row + i][col + j] = true;
                } else {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) ||
                                    (2 <= i && i <= 4 && 2 <= j && j <= 4);
                if (m[row + i][col + j] != expected) {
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
                if (isInBounds(i, 0, j, 0)) quietZones.add(new int[]{i, j});  // Top left
                if (isInBounds(i, 0, j, SIZE - 7)) quietZones.add(new int[]{i, SIZE - 7 + j});  // Top right
                if (isInBounds(i, SIZE - 7, j, 0)) quietZones.add(new int[]{SIZE - 7 + i, j});  // Bottom left
            }
        }
        return quietZones;
    }

    private boolean isInBounds(int row, int rowBase, int col, int colBase) {
        return (row + rowBase >= 0 && row + rowBase < 21 &&
                col + colBase >= 0 && col + colBase < 21);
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
        return sb.toString().trim();
    }
}

class Validator {
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, 14) &&
               finderPattern.validate(m, 14, 0);
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 53); // Subtract reserved cells
        byte[] data = encoder.fromBitsToBytes(bits);

        int expectedLength = data[0] & 0xFF;
        if (expectedLength > data.length - 2) {
            return false;
        }

        byte checksum = data[data.length - 1];
        byte calculatedChecksum = encoder.calculateChecksum(Arrays.copyOfRange(data, 1, 1 + expectedLength));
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
        BitEncoder encoder = new BitEncoder();

        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 53); // Subtract reserved cells
        byte[] data = encoder.fromBitsToBytes(bits);

        int length = data[0] & 0xFF;
        byte checksum = data[data.length - 1];

        byte[] payload = Arrays.copyOfRange(data, 1, 1 + length);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}