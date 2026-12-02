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
        // This method should be side effect free, thus no print statements etc.
        assert ascii != null && isValid && payload.equals(fixture);
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - (i % 8));
            }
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
                m[i][m[0].length - 7 + j] = true;  // Top right
                m[m.length - 7 + i][j] = true;  // Bottom left
            }
        }
        for (int i = 1; i <= 6; i++) {
            m[i][7] = false;  // Top left
            m[i][m[0].length - 8] = false;  // Top right
            m[m.length - 8][i] = false;  // Bottom left
        }
        for (int i = 2; i <= 5; i++) {
            m[i][8] = true;  // Top left
            m[i][m[0].length - 9] = true;  // Top right
            m[m.length - 9][i] = true;  // Bottom left
        }
        for (int i = 3; i <= 4; i++) {
            m[i][9] = false;  // Top left
            m[i][m[0].length - 10] = false;  // Top right
            m[m.length - 10][i] = false;  // Bottom left
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : Arrays.asList(new int[]{0, 0}, new int[]{0, SIZE - 7}, new int[]{SIZE - 7, 0})) {
            finderPattern.apply(m, pos[0], pos[1]);
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!(isReservedCell(i, j))) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(m.length);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Not enough space to encode all bits");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = cells.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = cells.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col >= m.length - 8) || (row >= m.length - 8 && col < 8);
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = (i == 0 || i == 6 || j == 0 || j == 6 || (i >= 2 && i <= 4 && j >= 2 && j <= 4)) && (i != 3 || j != 3);
            }
        }
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i < 0 || i > 6 || j < 0 || j > 6) && (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length)) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean expected = (i == 0 || i == 6 || j == 0 || j == 6 || (i >= 2 && i <= 4 && j >= 2 && j <= 4)) && (i != 3 || j != 3);
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i < 0 || i > 6 || j < 0 || j > 6) && (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length)) {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i < 0 || i > 6 || j < 0 || j > 6) && (row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21)) {
                    cells.add(new int[]{row + i, col + j});
                }
            }
        }
        return cells;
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, 21 - 7) &&
               finderPattern.validate(m, 21 - 7, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 9 * 8);  // Read first 9 bytes (1 length, 6 payload, 2 checksum)
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int expectedLength = bytes[0] & 0xFF;
        if (expectedLength > 6) {
            return false;
        }
        int expectedChecksum = bytes[7] & 0xFF;
        byte checksum = 0;
        for (int i = 1; i <= expectedLength; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;
        return checksum == expectedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 9 * 8);  // Read first 9 bytes (1 length, 6 payload, 2 checksum)
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int expectedLength = bytes[0] & 0xFF;
        if (expectedLength > 6) {
            throw new IllegalArgumentException("Invalid payload length");
        }
        byte checksum = 0;
        for (int i = 1; i <= expectedLength; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;
        if (checksum != (bytes[7] & 0xFF)) {
            throw new IllegalArgumentException("Invalid checksum");
        }
        return new String(bytes, 1, expectedLength, java.nio.charset.StandardCharsets.UTF_8);
    }
}