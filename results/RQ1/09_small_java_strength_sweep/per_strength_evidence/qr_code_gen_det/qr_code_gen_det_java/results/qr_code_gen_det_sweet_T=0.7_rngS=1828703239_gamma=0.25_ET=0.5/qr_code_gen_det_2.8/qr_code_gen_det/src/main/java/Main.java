
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to bits
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place bits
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
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        // Example usage for testing purposes
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = (byte) Arrays.stream(payload).sum();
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
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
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
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < FINDER_SIZE + QUIET_ZONE_SIZE * 2; y++) {
            for (int x = 0; x < FINDER_SIZE + QUIET_ZONE_SIZE * 2; x++) {
                if (y < FINDER_SIZE + QUIET_ZONE_SIZE || x < FINDER_SIZE + QUIET_ZONE_SIZE) {
                    m[y][x] = true;
                }
                if (y >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE || x >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE) {
                    m[y][x] = true;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - FINDER_SIZE - QUIET_ZONE_SIZE);
        fp.apply(m, SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }

    private boolean isReserved(int row, int col) {
        // Check top-left finder pattern and quiet zone
        if ((row < FINDER_SIZE + QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE)
            || (row < FINDER_SIZE + QUIET_ZONE_SIZE && col >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)
            || (row >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE)) {
            return true;
        }
        return false;
    }
}

class FinderPattern {
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int[][] FINDER_PATTERN_TEMPLATE = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
    };

    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE; x++) {
                m[row + y][col + x] = FINDER_PATTERN_TEMPLATE[y][x] == 1;
            }
        }
        // Reserve quiet zone
        for (int y = row - QUIET_ZONE_SIZE; y <= row + FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = col - QUIET_ZONE_SIZE; x <= col + FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                if (y < 0 || y >= m.length || x < 0 || x >= m[y].length) continue;
                if (y < row || y > row + FINDER_SIZE - 1 || x < col || x > col + FINDER_SIZE - 1) {
                    m[y][x] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE; x++) {
                if (m[row + y][col + x] != (FINDER_PATTERN_TEMPLATE[y][x] == 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - QUIET_ZONE_SIZE; y <= row + FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = col - QUIET_ZONE_SIZE; x <= col + FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                if (y < row || y > row + FINDER_SIZE - 1 || x < col || x > col + FINDER_SIZE - 1) {
                    cells.add(new int[]{y, x});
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
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21); // Read all bits for simplicity
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte expectedLength = bytes[0];
        byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = (byte) Arrays.stream(payload).sum();
        return expectedLength == payload.length && checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21); // Read all bits for simplicity
        byte[] bytes = encoder.fromBitsToBytes(bits);
        byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}