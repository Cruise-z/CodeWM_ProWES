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
        packet[payload.length + 1] = calculateChecksum(payload);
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
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        if (bits.length % 8 != 0) {
            throw new IllegalArgumentException("Bits length is not a multiple of 8");
        }
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= (0x80 >> j);
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                if ((x >= 0 && x < 7 && y >= 0 && y < 7) || // Top-left
                    (x >= 14 && x < 21 && y >= 0 && y < 7) || // Top-right
                    (x >= 0 && x < 7 && y >= 14 && y < 21)) { // Bottom-left
                    m[x][y] = true;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, 14);
        pattern.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (isReserved(x, y)) {
                    continue;
                }
                order.add(new int[]{x, y});
            }
        }
        return order;
    }

    private boolean isReserved(int x, int y) {
        return (x >= 0 && x < 8 && y >= 0 && y < 8) || // Top-left
               (x >= 13 && x < 21 && y >= 0 && y < 8) || // Top-right
               (x >= 0 && x < 8 && y >= 13 && y < 21); // Bottom-left
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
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
    private static final int PATTERN_SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < PATTERN_SIZE; y++) {
            for (int x = 0; x < PATTERN_SIZE; x++) {
                boolean value = (x == 0 || x == 6 || y == 0 || y == 6) ||
                                (x == 1 && (y == 1 || y == 5)) ||
                                (x == 5 && (y == 1 || y == 5)) ||
                                (x == 2 && y == 2) ||
                                (x == 4 && y == 2) ||
                                (x == 2 && y == 4) ||
                                (x == 4 && y == 4) ||
                                (x == 3 && y == 3);
                m[row + y][col + x] = value;
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < PATTERN_SIZE; y++) {
            for (int x = 0; x < PATTERN_SIZE; x++) {
                boolean expected = (x == 0 || x == 6 || y == 0 || y == 6) ||
                                  (x == 1 && (y == 1 || y == 5)) ||
                                  (x == 5 && (y == 1 || y == 5)) ||
                                  (x == 2 && y == 2) ||
                                  (x == 4 && y == 2) ||
                                  (x == 2 && y == 4) ||
                                  (x == 4 && y == 4) ||
                                  (x == 3 && y == 3);
                if (m[row + y][col + x] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if (x >= 0 && x < 7 && y >= 0 && y < 7) {
                    continue;
                }
                quietZone.add(new int[]{row + y, col + x});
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
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(m, 0, 0) &&
               pattern.validate(m, 0, 14) &&
               pattern.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        int bitCount = (21 * 21) - 3 * (7 * 7 + 1); // Total bits - finder patterns
        boolean[] bits = matrixModule.readBits(m, bitCount);
        byte[] packet = encoder.fromBitsToBytes(bits);

        if (packet.length < 2) {
            return false;
        }
        int payloadLength = packet[0] & 0xFF;
        if (packet.length != payloadLength + 2) {
            return false;
        }
        byte expectedChecksum = encoder.calculateChecksum(packet, payloadLength);
        return expectedChecksum == packet[packet.length - 1];
    }

    private byte calculateChecksum(byte[] packet, int payloadLength) {
        int sum = 0;
        for (int i = 0; i < payloadLength; i++) {
            sum += (packet[i] & 0xFF);
        }
        return (byte) (sum % 256);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        int bitCount = (21 * 21) - 3 * (7 * 7 + 1); // Total bits - finder patterns
        boolean[] bits = matrixModule.readBits(m, bitCount);
        byte[] packet = encoder.fromBitsToBytes(bits);

        if (packet.length < 2) {
            throw new IllegalArgumentException("Invalid packet length");
        }
        int payloadLength = packet[0] & 0xFF;
        if (packet.length != payloadLength + 2) {
            throw new IllegalArgumentException("Invalid packet structure");
        }
        byte[] payload = new byte[payloadLength];
        System.arraycopy(packet, 1, payload, 0, payloadLength);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}