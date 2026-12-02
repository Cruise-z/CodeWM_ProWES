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
        // This method should be side-effect free, thus no print statements or other output.
        // The values of ascii, isValid, and payload can be checked in the tests.
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        int len = payload.length;
        if (len > 255) {
            throw new IllegalArgumentException("Payload too large");
        }
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
            checksum &= 0xFF;
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) len;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = (byte) checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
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
                m[i][j] = true;
                m[i][SIZE - 7 + j] = true;
                m[SIZE - 7 + i][j] = true;
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, SIZE - 7}, {SIZE - 7, 0}}) {
            finderPattern.apply(m, pos[0], pos[1]);
        }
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

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space for data");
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

    private boolean isInFinderZone(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= 14) || (row >= 14 && col < 7);
    }

    private boolean isQuietZone(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col >= 13) || (row >= 13 && col < 8)
                || (row == 6 && col < 6) || (row == 6 && col >= 15) || (row >= 15 && col == 6);
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = !((i == 1 || i == 5) && (j == 1 || j == 5));
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (m[row + i][col + j] != !((i == 1 || i == 5) && (j == 1 || j == 5))) {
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
                if ((i < 0 || i > 6 || j < 0 || j > 6) && isValidCoordinate(row + i, col + j)) {
                    quietZones.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZones;
    }

    private boolean isValidCoordinate(int row, int col) {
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            if (!finderPattern.validate(m, pos[0], pos[1])) {
                return false;
            }
            for (int[] quietPos : finderPattern.quietZoneCells(pos[0], pos[1])) {
                if (m[quietPos[0]][quietPos[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        boolean[] bits = moduleMatrix.readBits(m, 21 * 21 - 57 * 2);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int expectedLength = bytes[0] & 0xFF;
        if (expectedLength != bytes.length - 2) {
            return false;
        }
        int checksum = 0;
        for (int i = 0; i < expectedLength; i++) {
            checksum += bytes[i + 1] & 0xFF;
            checksum &= 0xFF;
        }
        return checksum == (bytes[expectedLength + 1] & 0xFF);
    }
}

class Detector {
    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        boolean[] bits = moduleMatrix.readBits(m, 21 * 21 - 57 * 2);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid payload length");
        }
        int expectedLength = bytes[0] & 0xFF;
        if (expectedLength != bytes.length - 2) {
            throw new IllegalArgumentException("Mismatched payload length and actual content");
        }
        byte[] payload = Arrays.copyOfRange(bytes, 1, expectedLength + 1);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}