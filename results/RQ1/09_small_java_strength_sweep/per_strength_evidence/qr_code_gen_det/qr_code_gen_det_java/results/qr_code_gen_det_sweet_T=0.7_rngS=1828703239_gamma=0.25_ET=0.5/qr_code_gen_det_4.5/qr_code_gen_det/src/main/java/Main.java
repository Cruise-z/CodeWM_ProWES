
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
                        if (y + dy >= 0 && y + dy < SIZE && x + dx >= 0 && x + dx < SIZE) {
                            m[y + dy][x + dx] = (dy == 0 || dy == 6 || dx == 0 || dx == 6) || (dy > 1 && dy < 5 && dx > 1 && dx < 5);
                        }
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
        // Place bottom-left finder pattern at (14,0)
        fp.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                // Skip reserved finder pattern and quiet zone cells
                if (!isReserved(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (order.size() < bits.length) {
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
        // Check if the cell is part of a finder pattern or quiet zone
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Check top-left, top-right, bottom-left patterns plus bottom-left again
                if (Math.abs(row - y) <= 4 && Math.abs(col - x) <= 4) {
                    return true;
                }
            }
        }
        return false;
    }
}

class FinderPattern {
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] m, int row, int col) {
        // Place a 7x7 finder pattern at the center
        for (int dy = -3; dy <= 3; dy++) {
            for (int dx = -3; dx <= 3; dx++) {
                m[row + dy][col + dx] = (Math.abs(dy) == 3 || Math.abs(dx) == 3) || (Math.abs(dy) == 1 && Math.abs(dx) <= 1) || (Math.abs(dy) <= 1 && Math.abs(dx) == 1);
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Check the center cell
        return m[row][col]
                // Check the outer black frame
                && Arrays.stream(new int[]{-3, 3}).allMatch(dy -> Arrays.stream(new int[]{-3, -2, -1, 1, 2, 3}).allMatch(dx -> m[row + dy][col + dx]))
                // Check the white inner space
                && Arrays.stream(new int[]{-2, -1, 1, 2}).allMatch(dy -> Arrays.stream(new int[]{-2, -1, 1, 2}).allMatch(dx -> !m[row + dy][col + dx]))
                // Check the black inner dot
                && Arrays.stream(new int[]{-1, 0, 1}).allMatch(dy -> Arrays.stream(new int[]{-1, 0, 1}).allMatch(dx -> m[row + dy][col + dx]));
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietCells = new ArrayList<>();
        for (int dy = -3 - QUIET_ZONE_SIZE; dy <= 3 + QUIET_ZONE_SIZE; dy++) {
            for (int dx = -3 - QUIET_ZONE_SIZE; dx <= 3 + QUIET_ZONE_SIZE; dx++) {
                if (Math.abs(dy) > 3 || Math.abs(dx) > 3) {
                    quietCells.add(new int[]{row + dy, col + dx});
                }
            }
        }
        return quietCells;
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        // Check top-left, top-right, bottom-left patterns plus bottom-left again
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                if (!fp.validate(m, y, x)) {
                    return false;
                }
            }
        }
        // Check quiet zones
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                for (int[] cell : fp.quietZoneCells(y, x)) {
                    if (cell[0] >= 0 && cell[0] < SIZE && cell[1] >= 0 && cell[1] < SIZE && m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        // Read payload data and convert it back to bytes
        boolean[] bits = matrixModule.readBits(m, (SIZE * SIZE) - matrixModule.dataCellsOrder(SIZE).size());
        byte[] payloadBytes = encoder.fromBitsToBytes(bits);

        // Extract header and payload
        byte header = payloadBytes[0];
        byte[] payload = Arrays.copyOfRange(payloadBytes, 1, payloadBytes.length - 1);
        byte checksum = payloadBytes[payloadBytes.length - 1];

        // Calculate expected checksum
        byte expectedChecksum = (byte) Arrays.stream(payload).sum();

        return header == payload.length && checksum == expectedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        // Check validity first
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        // Extract data and convert it back to text
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        // Read payload data and convert it back to bytes
        boolean[] bits = matrixModule.readBits(m, (MODULE_MATRIX_SIZE * MODULE_MATRIX_SIZE) - matrixModule.dataCellsOrder(MODULE_MATRIX_SIZE).size());
        byte[] payloadBytes = encoder.fromBitsToBytes(bits);

        // Extract header and payload
        byte header = payloadBytes[0];
        byte[] payload = Arrays.copyOfRange(payloadBytes, 1, payloadBytes.length - 1);

        // Decode to string
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }

    private static final int MODULE_MATRIX_SIZE = 21;
}