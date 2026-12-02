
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
                m[y][x] = (y < FINDER_SIZE || y >= SIZE - FINDER_SIZE)
                        && (x < FINDER_SIZE || x >= SIZE - FINDER_SIZE);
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
                if (!isReservedCell(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] position = order.get(i);
            m[position[0]][position[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] position = order.get(i);
            bits[i] = m[position[0]][position[1]];
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < FINDER_SIZE + QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE)
                || (row < FINDER_SIZE + QUIET_ZONE_SIZE && col >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)
                || (row >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE);
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int CORE_SIZE = 3;
    private static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                m[row + y][col + x] = (y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1)
                        || (y == 1 || y == SIZE - 2 || x == 1 || x == SIZE - 2)
                        || (y == 2 || y == SIZE - 3 || x == 2 || x == SIZE - 3)
                        || (y == 3 && x == 3);
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                boolean expected = (y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1)
                        || (y == 1 || y == SIZE - 2 || x == 1 || x == SIZE - 2)
                        || (y == 2 || y == SIZE - 3 || x == 2 || x == SIZE - 3)
                        || (y == 3 && x == 3);
                if (m[row + y][col + x] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = -QUIET_ZONE_SIZE; y < SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = -QUIET_ZONE_SIZE; x < SIZE + QUIET_ZONE_SIZE; x++) {
                if ((y < 0 || y >= SIZE || x < 0 || x >= SIZE)) {
                    quietZone.add(new int[]{row + y, col + x});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < m.length; y++) {
            for (int x = 0; x < m[y].length; x++) {
                sb.append(m[y][x] ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int CORE_SIZE = 3;
    private static final int QUIET_ZONE_SIZE = 1;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)
                && fp.validate(m, SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0)
                && checkQuietZone(m, 0, 0)
                && checkQuietZone(m, 0, SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)
                && checkQuietZone(m, SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
    }

    private boolean checkQuietZone(boolean[][] m, int row, int col) {
        FinderPattern fp = new FinderPattern();
        for (int[] cell : fp.quietZoneCells(row, col)) {
            if (cell[0] >= 0 && cell[0] < SIZE && cell[1] >= 0 && cell[1] < SIZE && m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = mm.readBits(m, mm.dataCellsOrder(SIZE).size());
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte length = bytes[0];
        byte checksum = bytes[length + 1];
        byte calculatedChecksum = (byte) Arrays.stream(bytes, 1, bytes.length - 1).sum();
        return length == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    private static final int SIZE = 21;

    public String decode(boolean[][] m) {
        if (!Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = mm.readBits(m, mm.dataCellsOrder(SIZE).size());
        byte[] bytes = encoder.fromBitsToBytes(bits);
        return new String(Arrays.copyOfRange(bytes, 1, bytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
    }
}