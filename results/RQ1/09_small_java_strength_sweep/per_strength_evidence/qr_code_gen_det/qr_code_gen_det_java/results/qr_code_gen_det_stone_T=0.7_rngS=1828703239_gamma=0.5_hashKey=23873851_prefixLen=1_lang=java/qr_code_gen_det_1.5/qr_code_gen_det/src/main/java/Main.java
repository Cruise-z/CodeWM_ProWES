import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixGenerator = new ModuleMatrix();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixGenerator.newMatrix(21);
        matrixGenerator.reserveFinderZones(matrix);
        matrixGenerator.placeFinderPatterns(matrix);
        matrixGenerator.writeBits(matrix, bits);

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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;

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
    private static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                m[x][y] = true;
                m[x][MATRIX_SIZE - 7 + y] = true;
                m[MATRIX_SIZE - 7 + x][y] = true;
            }
        }

        List<int[]> quietZone = new FinderPattern().quietZoneCells(0, 0);
        quietZone.addAll(new FinderPattern().quietZoneCells(0, MATRIX_SIZE - 7));
        quietZone.addAll(new FinderPattern().quietZoneCells(MATRIX_SIZE - 7, 0));

        for (int[] cell : quietZone) {
            m[cell[0]][cell[1]] = false;
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, MATRIX_SIZE - 7);
        pattern.apply(m, MATRIX_SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReservedCell(row, col)) {
                    cells.add(new int[]{row, col});
                }
            }
        }
        return cells;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= MATRIX_SIZE - 7) || (row >= MATRIX_SIZE - 7 && col < 7);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Payload overflows matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = dataCells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = dataCells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int PATTERN_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int x = 0; x < PATTERN_SIZE; x++) {
            for (int y = 0; y < PATTERN_SIZE; y++) {
                m[row + x][col + y] = (x == 0 || x == 6 || y == 0 || y == 6) || (x == 3 && y == 3);
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int x = 0; x < PATTERN_SIZE; x++) {
            for (int y = 0; y < PATTERN_SIZE; y++) {
                boolean expected = (x == 0 || x == 6 || y == 0 || y == 6) || (x == 3 && y == 3);
                if (m[row + x][col + y] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int x = row - QUIET_ZONE; x <= row + PATTERN_SIZE + QUIET_ZONE; x++) {
            for (int y = col - QUIET_ZONE; y <= col + PATTERN_SIZE + QUIET_ZONE; y++) {
                if (x >= 0 && x < ModuleMatrix.MATRIX_SIZE && y >= 0 && y < ModuleMatrix.MATRIX_SIZE) {
                    if ((x < row || x >= row + PATTERN_SIZE || y < col || y >= col + PATTERN_SIZE)) {
                        quietZone.add(new int[]{x, y});
                    }
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < m.length; row++) {
            for (int col = 0; col < m[row].length; col++) {
                sb.append(m[row][col] ? '#' : '.');
            }
            if (row < m.length - 1) {
                sb.append('\n');
            }
        }
        return sb.toString();
    }
}

class Validator {
    private static final int MATRIX_SIZE = 21;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(m, 0, 0) && pattern.validate(m, 0, MATRIX_SIZE - 7) && pattern.validate(m, MATRIX_SIZE - 7, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> dataCells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = matrixGenerator.readBits(m, dataCells.size());

        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }

        byte length = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;

        return length == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    private static final int MATRIX_SIZE = 21;

    public String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> dataCells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = matrixGenerator.readBits(m, dataCells.size());

        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid payload");
        }

        byte length = bytes[0];
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}