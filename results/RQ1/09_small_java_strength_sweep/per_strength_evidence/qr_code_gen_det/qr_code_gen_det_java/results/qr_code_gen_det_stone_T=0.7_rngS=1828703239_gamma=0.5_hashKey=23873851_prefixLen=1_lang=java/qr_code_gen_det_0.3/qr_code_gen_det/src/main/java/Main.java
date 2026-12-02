import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = calculateChecksum(payload);
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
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
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int FINDER_PATTERN_SIZE = 7;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < FINDER_PATTERN_SIZE + 2 * QUIET_ZONE_SIZE; i++) {
            for (int j = 0; j < FINDER_PATTERN_SIZE + 2 * QUIET_ZONE_SIZE; j++) {
                if (i < FINDER_PATTERN_SIZE && j < FINDER_PATTERN_SIZE) {
                    continue;
                }
                if (i >= SIZE - FINDER_PATTERN_SIZE && j < FINDER_PATTERN_SIZE) {
                    continue;
                }
                if (i < FINDER_PATTERN_SIZE && j >= SIZE - FINDER_PATTERN_SIZE) {
                    continue;
                }
                m[i][j] = false;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - FINDER_PATTERN_SIZE);
        fp.apply(m, SIZE - FINDER_PATTERN_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int row, int col) {
        int offset = FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE;
        return (row < offset && col < offset) ||
               (row < offset && col >= size - offset) ||
               (row >= size - offset && col < offset);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = order.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coord = order.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean isBlack = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                  (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) ||
                                  (i == 3 && j == 3);
                m[row + i][col + j] = isBlack;
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean expected = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                   (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) ||
                                   (i == 3 && j == 3);
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = -1; i <= SIZE; i++) {
            for (int j = -1; j <= SIZE; j++) {
                if ((i == -1 || i == SIZE) || (j == -1 || j == SIZE)) {
                    quietZones.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZones;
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
    private static final int SIZE = 21;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && m[0].length == SIZE;
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, SIZE - fp.SIZE) &&
               fp.validate(m, SIZE - fp.SIZE, 0) &&
               checkQuietZones(m, 0, 0) &&
               checkQuietZones(m, 0, SIZE - fp.SIZE) &&
               checkQuietZones(m, SIZE - fp.SIZE, 0);
    }

    private boolean checkQuietZones(boolean[][] m, int row, int col) {
        FinderPattern fp = new FinderPattern();
        for (int[] qzCell : fp.quietZoneCells(row, col)) {
            if (qzCell[0] >= 0 && qzCell[0] < SIZE && qzCell[1] >= 0 && qzCell[1] < SIZE) {
                if (m[qzCell[0]][qzCell[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        List<int[]> order = matrixModule.dataCellsOrder(SIZE);
        boolean[] bits = matrixModule.readBits(m, order.size());

        byte[] packet = encoder.fromBitsToBytes(bits);
        if (packet.length < 2) {
            return false;
        }

        int expectedLength = packet[0] & 0xFF;
        int checksumIndex = packet.length - 1;
        byte expectedChecksum = packet[checksumIndex];

        byte[] payload = new byte[expectedLength];
        System.arraycopy(packet, 1, payload, 0, expectedLength);

        byte calculatedChecksum = encoder.calculateChecksum(payload);
        return expectedLength == payload.length && expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    private static final int HEADER_LENGTH = 1;
    private static final int CHECKSUM_LENGTH = 1;

    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        List<int[]> order = matrixModule.dataCellsOrder(ModuleMatrix.SIZE);
        boolean[] bits = matrixModule.readBits(m, order.size());

        byte[] packet = encoder.fromBitsToBytes(bits);
        int payloadLength = packet[0] & 0xFF;
        byte[] payload = new byte[payloadLength];
        System.arraycopy(packet, HEADER_LENGTH, payload, 0, payloadLength);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}