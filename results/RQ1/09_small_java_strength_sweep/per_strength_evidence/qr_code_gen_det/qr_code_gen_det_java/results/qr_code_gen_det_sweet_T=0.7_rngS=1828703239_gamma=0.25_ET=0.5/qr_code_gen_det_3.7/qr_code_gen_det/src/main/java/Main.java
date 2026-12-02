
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
        // Packet structure: [length:1 byte][payload bytes][checksum:1 byte]
        int length = payload.length;
        byte checksum = (byte) Arrays.stream(payload).sum();
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
        return packet;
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
        // Not used in current design
        return new byte[0];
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
        for (int y = 0; y < FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                m[y][x] = true; // Reserve top-left
                m[y][SIZE - FINDER_SIZE - QUIET_ZONE_SIZE + x] = true; // Reserve top-right
                m[SIZE - FINDER_SIZE - QUIET_ZONE_SIZE + y][x] = true; // Reserve bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0); // Top-left
        fp.apply(m, 0, SIZE - FINDER_SIZE); // Top-right
        fp.apply(m, SIZE - FINDER_SIZE, 0); // Bottom-left
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[1]][cell[0]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[1]][cell[0]];
        }
        return bits;
    }

    private boolean isReserved(int x, int y) {
        return isWithinBox(x, y, 0, 0) || isWithinBox(x, y, 0, SIZE - FINDER_SIZE) || isWithinBox(x, y, SIZE - FINDER_SIZE, 0);
    }

    private boolean isWithinBox(int x, int y, int topLeftX, int topLeftY) {
        return x >= topLeftX && x < topLeftX + FINDER_SIZE + QUIET_ZONE_SIZE &&
               y >= topLeftY && y < topLeftY + FINDER_SIZE + QUIET_ZONE_SIZE;
    }
}

class FinderPattern {
    private static final int FINDER_SIZE = 7;
    private static final int CORE_SIZE = 3;
    private static final int CORE_POS = (FINDER_SIZE - CORE_SIZE) / 2;

    public void apply(boolean[][] m, int row, int col) {
        // Outer black
        for (int y = 0; y < FINDER_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE; x++) {
                m[row + y][col + x] = true;
            }
        }

        // Inner white
        for (int y = 1; y < FINDER_SIZE - 1; y++) {
            for (int x = 1; x < FINDER_SIZE - 1; x++) {
                m[row + y][col + x] = false;
            }
        }

        // Core black
        for (int y = CORE_POS; y < CORE_POS + CORE_SIZE; y++) {
            for (int x = CORE_POS; x < CORE_POS + CORE_SIZE; x++) {
                m[row + y][col + x] = true;
            }
        }

        // Center white
        m[row + CORE_POS + 1][col + CORE_POS + 1] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Check the outer black
        for (int y = 0; y < FINDER_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE; x++) {
                if (((y == 0 || y == FINDER_SIZE - 1 || x == 0 || x == FINDER_SIZE - 1) && !m[row + y][col + x]) ||
                    ((y == 1 || y == FINDER_SIZE - 2 || x == 1 || x == FINDER_SIZE - 2) && m[row + y][col + x])) {
                    return false;
                }
            }
        }

        // Check the core black
        for (int y = CORE_POS; y < CORE_POS + CORE_SIZE; y++) {
            for (int x = CORE_POS; x < CORE_POS + CORE_SIZE; x++) {
                if (!m[row + y][col + x]) {
                    return false;
                }
            }
        }

        // Check the center white
        return !m[row + CORE_POS + 1][col + CORE_POS + 1];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quiet = new ArrayList<>();
        for (int y = -1; y <= FINDER_SIZE; y++) {
            for (int x = -1; x <= FINDER_SIZE; x++) {
                if ((y < 0 || y > FINDER_SIZE - 1 || x < 0 || x > FINDER_SIZE - 1)) {
                    quiet.add(new int[]{row + y, col + x});
                }
            }
        }
        return quiet;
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
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, 21 - FinderPattern.FINDER_SIZE) &&
               fp.validate(m, 21 - FinderPattern.FINDER_SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21); // Read all bits
        byte[] packet = encoder.fromBitsToBytes(bits);
        int length = Byte.toUnsignedInt(packet[0]);
        byte checksum = packet[length + 1];

        // Calculate checksum
        byte calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += packet[i];
        }

        return length == packet.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21); // Read all bits
        byte[] packet = encoder.fromBitsToBytes(bits);
        int length = Byte.toUnsignedInt(packet[0]);

        // Extract payload
        byte[] payloadBytes = new byte[length];
        System.arraycopy(packet, 1, payloadBytes, 0, length);

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}