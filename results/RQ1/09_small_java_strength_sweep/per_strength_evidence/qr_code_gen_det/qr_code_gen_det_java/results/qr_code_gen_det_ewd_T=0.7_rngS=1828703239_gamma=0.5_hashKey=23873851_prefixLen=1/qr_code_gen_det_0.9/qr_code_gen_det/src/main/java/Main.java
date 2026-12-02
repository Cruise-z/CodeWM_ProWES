import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixGenerator = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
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
    private static final int FINDER_SIZE = 7;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int x = -QUIET_ZONE_SIZE; x <= FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
            for (int y = -QUIET_ZONE_SIZE; y <= FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                if (isValidCoordinate(x, y)) {
                    m[x][y] = true;
                }
            }
        }
        for (int x = SIZE - FINDER_SIZE - QUIET_ZONE_SIZE; x <= SIZE + QUIET_ZONE_SIZE; x++) {
            for (int y = -QUIET_ZONE_SIZE; y <= FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
                if (isValidCoordinate(x, y)) {
                    m[x][y] = true;
                }
            }
        }
        for (int x = -QUIET_ZONE_SIZE; x <= FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
            for (int y = SIZE - FINDER_SIZE - QUIET_ZONE_SIZE; y <= SIZE + QUIET_ZONE_SIZE; y++) {
                if (isValidCoordinate(x, y)) {
                    m[x][y] = true;
                }
            }
        }
    }

    private boolean isValidCoordinate(int x, int y) {
        return x >= 0 && x < SIZE && y >= 0 && y < SIZE;
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, SIZE - FINDER_SIZE);
        finderPattern.apply(m, SIZE - FINDER_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReservedCell(row, col)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < FINDER_SIZE + QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE) ||
               (row < FINDER_SIZE + QUIET_ZONE_SIZE && col >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE) ||
               (row >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(SIZE);
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int CORE_SIZE = 3;
    private static final int INNER_RING_SIZE = 5;
    private static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if ((r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) ||
                    (r == 1 || r == SIZE - 2 || c == 1 || c == SIZE - 2) ||
                    (r >= 2 && r <= SIZE - 3 && c >= 2 && c <= SIZE - 3)) {
                    m[row + r][col + c] = true;
                } else {
                    m[row + r][col + c] = false;
                }
            }
        }

        for (int r = -QUIET_ZONE_SIZE; r <= SIZE + QUIET_ZONE_SIZE; r++) {
            for (int c = -QUIET_ZONE_SIZE; c <= SIZE + QUIET_ZONE_SIZE; c++) {
                if (isValidCoordinate(row + r, col + c) && (r < 0 || r >= SIZE || c < 0 || c >= SIZE)) {
                    m[row + r][col + c] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                boolean expected = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) ||
                                  (r == 1 || r == SIZE - 2 || c == 1 || c == SIZE - 2) ||
                                  (r >= 2 && r <= SIZE - 3 && c >= 2 && c <= SIZE - 3);
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }

        for (int r = -QUIET_ZONE_SIZE; r <= SIZE + QUIET_ZONE_SIZE; r++) {
            for (int c = -QUIET_ZONE_SIZE; c <= SIZE + QUIET_ZONE_SIZE; c++) {
                if (isValidCoordinate(row + r, col + c)) {
                    if ((r < 0 || r >= SIZE || c < 0 || c >= SIZE) && m[row + r][col + c]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    private boolean isValidCoordinate(int row, int col) {
        return row >= 0 && row < ModuleMatrix.SIZE && col >= 0 && col < ModuleMatrix.SIZE;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -QUIET_ZONE_SIZE; r <= SIZE + QUIET_ZONE_SIZE; r++) {
            for (int c = -QUIET_ZONE_SIZE; c <= SIZE + QUIET_ZONE_SIZE; c++) {
                if (isValidCoordinate(row + r, col + c) && (r < 0 || r >= SIZE || c < 0 || c >= SIZE)) {
                    quietZone.add(new int[]{row + r, col + c});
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
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && m[0].length == SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, SIZE - FINDER_SIZE) &&
               finderPattern.validate(m, SIZE - FINDER_SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrix = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrix.readBits(m, 256);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int payloadLength = bytes[0] & 0xFF;
        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);
        byte checksum = bytes[payloadLength + 1];

        return encoder.calculateChecksum(payload) == checksum;
    }
}

class Detector {
    private static final int SIZE = 21;

    public String decode(boolean[][] m) {
        ModuleMatrix matrix = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrix.readBits(m, 256);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int payloadLength = bytes[0] & 0xFF;
        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}