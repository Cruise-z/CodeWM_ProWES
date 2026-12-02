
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
        // Example usage for deterministic flow
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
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
        // Packet structure: [length:1 byte][payload:n bytes][checksum:1 byte]
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = (byte) Arrays.stream(payload).sum(); // Checksum calculation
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
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i += 8) {
            for (int j = 0; j < 8; j++) {
                if (bits[i + j]) {
                    bytes[i / 8] |= 1 << (7 - j);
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
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Reserve 9x9 block (including quiet zones)
                for (int dy = -1; dy <= 7; dy++) {
                    for (int dx = -1; dx <= 7; dx++) {
                        setCellIfInBounds(m, y + dy, x + dx, true);
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                fp.apply(m, y, x);
            }
        }
        // Place centered bottom-left finder pattern
        fp.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReservedOrQuietZoneCell(y, x)) {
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

    private boolean isReservedOrQuietZoneCell(int y, int x) {
        // Check top-left 9x9 block (including quiet zones)
        if ((Math.abs(y - 4) <= 4 && Math.abs(x - 4) <= 4)) {
            return true;
        }
        // Check top-right 9x9 block (including quiet zones)
        if ((Math.abs(y - 4) <= 4 && Math.abs(x - 14 + 4) <= 4)) {
            return true;
        }
        // Check bottom-left 9x9 block (including quiet zones)
        if ((Math.abs(y - 14 + 4) <= 4 && Math.abs(x - 4) <= 4)) {
            return true;
        }
        return false;
    }

    private void setCellIfInBounds(boolean[][] m, int y, int x, boolean value) {
        if (y >= 0 && y < m.length && x >= 0 && x < m[y].length) {
            m[y][x] = value;
        }
    }
}

class FinderPattern {
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black
        for (int dy = 0; dy < FINDER_SIZE; dy++) {
            for (int dx = 0; dx < FINDER_SIZE; dx++) {
                m[row + dy][col + dx] = true;
            }
        }
        // 5x5 inner white
        for (int dy = 1; dy < FINDER_SIZE - 1; dy++) {
            for (int dx = 1; dx < FINDER_SIZE - 1; dx++) {
                m[row + dy][col + dx] = false;
            }
        }
        // 3x3 black
        for (int dy = 2; dy < FINDER_SIZE - 2; dy++) {
            for (int dx = 2; dx < FINDER_SIZE - 2; dx++) {
                m[row + dy][col + dx] = true;
            }
        }
        // 1x1 white
        m[row + 3][col + 3] = false;

        // Reserve quiet zones
        for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dy++) {
            for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dx++) {
                setCellIfInBounds(m, row + dy, col + dx, (Math.abs(dy) == QUIET_ZONE_SIZE || Math.abs(dx) == QUIET_ZONE_SIZE));
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Check the outer black
        for (int dy = 0; dy < FINDER_SIZE; dy++) {
            for (int dx = 0; dx < FINDER_SIZE; dx++) {
                if (m[row + dy][col + dx] != (dy % 2 == 0 || dx % 2 == 0)) {
                    return false;
                }
            }
        }
        // Check the inner white
        for (int dy = 1; dy < FINDER_SIZE - 1; dy++) {
            for (int dx = 1; dx < FINDER_SIZE - 1; dx++) {
                if (m[row + dy][col + dx] != (dy % 2 == 1 && dx % 2 == 1)) {
                    return false;
                }
            }
        }
        // Check the center black
        for (int dy = 2; dy < FINDER_SIZE - 2; dy++) {
            for (int dx = 2; dx < FINDER_SIZE - 2; dx++) {
                if (m[row + dy][col + dx] != (dy % 2 == 0 || dx % 2 == 0)) {
                    return false;
                }
            }
        }
        // Check the center white
        return !m[row + 3][col + 3];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dy++) {
            for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dx++) {
                cells.add(new int[]{row + dy, col + dx});
            }
        }
        return cells;
    }

    private void setCellIfInBounds(boolean[][] m, int y, int x, boolean value) {
        if (y >= 0 && y < m.length && x >= 0 && x < m[y].length) {
            m[y][x] = value;
        }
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
    private static final int MIN_MATRIX_SIZE = 21;
    private static final int MAX_MATRIX_SIZE = 21;
    private static final int FINDER_PATTERN_COORDS[][] = {{0, 0}, {0, 14}, {14, 0}};
    private static final int FINDER_PATTERN_SIZE = 7;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == MIN_MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == MAX_MATRIX_SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (int[] coords : FINDER_PATTERN_COORDS) {
            if (!fp.validate(m, coords[0], coords[1])) {
                return false;
            }
        }
        // Check that reserved quiet zones are white
        for (int[] coords : FINDER_PATTERN_COORDS) {
            for (int[] cell : fp.quietZoneCells(coords[0], coords[1])) {
                if (isInReservedOrQuietZone(cell[0], cell[1])) {
                    // Check that the non-finder cells of the quiet zones are white
                    if (m[cell[0]][cell[1]] && Arrays.stream(FINDER_PATTERN_COORDS).noneMatch(c -> c[0] == cell[0] && c[1] == cell[1])) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, (MAX_MATRIX_SIZE * MAX_MATRIX_SIZE) - reservedCellsCount());
        BitEncoder encoder = new BitEncoder();

        // Extract header which is first 8 bits (one byte)
        boolean[] headerBits = Arrays.copyOfRange(bits, 0, 8);
        byte headerByte = encoder.fromBitsToBytes(headerBits)[0];

        // Extract checksum: last 8 bits (one byte)
        boolean[] checksumBits = Arrays.copyOfRange(bits, bits.length - 8, bits.length);
        byte extractedChecksum = encoder.fromBitsToBytes(checksumBits)[0];

        // Calculate content bits (excluding header and checksum)
        boolean[] contentBits = Arrays.copyOfRange(bits, 8, bits.length - 8);
        byte[] contentBytes = encoder.fromBitsToBytes(contentBits);

        // Calculate content length
        int actualContentLength = bits.length / 8 - 2; // subtract header and checksum length
        // Verify payload length
        if (headerByte != actualContentLength) {
            return false;
        }

        // Calculate provided payload
        String payloadProvided = new String(contentBytes, java.nio.charset.StandardCharsets.UTF_8);

        // Calculate provided payload sum
        long calculateChecksum = payloadProvided.chars().sum() % 256;
        return extractedChecksum == calculateChecksum;
    }

    private boolean isInReservedOrQuietZone(int y, int x) {
        for (int[] coords : FINDER_PATTERN_COORDS) {
            for (int dy = -1; dy <= FINDER_PATTERN_SIZE; dy++) {
                for (int dx = -1; dx <= FINDER_PATTERN_SIZE; dx++) {
                    if (y == coords[0] + dy && x == coords[1] + dx) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private int reservedCellsCount() {
        // 9x9 blocks in corners plus center
        return 9 * 9 * 3;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        // Decode matrix to boolean bits array
        ModuleMatrix matrixModule = new ModuleMatrix();
        int bitCount = (m.length * m.length) - reservedCellsCount();
        boolean[] bits = matrixModule.readBits(m, bitCount);

        // Extract header which is first 8 bits (one byte)
        boolean[] headerBits = Arrays.copyOfRange(bits, 0, 8);
        BitEncoder encoder = new BitEncoder();
        byte headerByte = encoder.fromBitsToBytes(headerBits)[0];

        // Extract checksum: last 8 bits (one byte)
        boolean[] checksumBits = Arrays.copyOfRange(bits, bits.length - 8, bits.length);
        byte extractedChecksum = encoder.fromBitsToBytes(checksumBits)[0];

        // Extract data excluding header and checksum
        boolean[] contentBits = Arrays.copyOfRange(bits, 8, bits.length - 8);
        byte[] contentBytes = encoder.fromBitsToBytes(contentBits);

        // Verify payload length
        String payloadProvided = new String(contentBytes, java.nio.charset.StandardCharsets.UTF_8);

        // Calculate provided payload sum
        long calculateChecksum = payloadProvided.chars().sum() % 256;
        if (extractedChecksum != calculateChecksum) {
            throw new IllegalArgumentException("Invalid checksum in payload");
        }

        // Verify payload
        if (headerByte != payloadProvided.length()) {
            throw new IllegalArgumentException("Invalid payload length");
        }

        return payloadProvided;
    }

    private int reservedCellsCount() {
        // 9x9 blocks in corners plus center
        return 9 * 9 * 3;
    }
}