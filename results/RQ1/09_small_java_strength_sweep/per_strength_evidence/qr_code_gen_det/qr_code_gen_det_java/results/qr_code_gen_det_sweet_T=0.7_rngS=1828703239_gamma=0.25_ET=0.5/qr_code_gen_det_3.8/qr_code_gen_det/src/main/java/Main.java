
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
                            m[y + dy][x + dx] = false; // Reserve cells as white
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
        // Place bottom-left finder pattern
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

    private boolean isReserved(int row, int col) {
        // Check if cell is within finder pattern or quiet zone
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                if (Math.abs(row - y) <= 4 && Math.abs(col - x) <= 4) {
                    return true;
                }
            }
        }
        return Math.abs(row - 14) <= 4 && col == 0; // Bottom-left finder pattern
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
}

class FinderPattern {
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black
        for (int dy = 0; dy < FINDER_SIZE; dy++) {
            for (int dx = 0; dx < FINDER_SIZE; dx++) {
                m[row + dy][col + dx] = (dy % 6 == 0 || dx % 6 == 0 || (dy > 1 && dy < 6 && dx > 1 && dx < 6));
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Check the outer black frame of the finder pattern
        for (int dy = 0; dy < FINDER_SIZE; dy++) {
            for (int dx = 0; dx < FINDER_SIZE; dx++) {
                boolean expected = (dy % 6 == 0 || dx % 6 == 0 || (dy > 1 && dy < 6 && dx > 1 && dx < 6));
                if (m[row + dy][col + dx] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZoneCells = new ArrayList<>();
        // 1-cell quiet zone around the 7x7 finder pattern
        for (int dy = -QUIET_ZONE; dy <= FINDER_SIZE + QUIET_ZONE - 1; dy++) {
            for (int dx = -QUIET_ZONE; dx <= FINDER_SIZE + QUIET_ZONE - 1; dx++) {
                if ((dy < 0 || dy >= FINDER_SIZE || dx < 0 || dx >= FINDER_SIZE)) {
                    // Outside the core pattern
                    int y = row + dy;
                    int x = col + dx;
                    if (y >= 0 && y < ModuleMatrix.SIZE && x >= 0 && x < ModuleMatrix.SIZE) {
                        quietZoneCells.add(new int[]{y, x});
                    }
                }
            }
        }
        return quietZoneCells;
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
        return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                if (!fp.validate(m, y, x)) {
                    return false;
                }
                // Check quiet zones
                for (int[] cell : fp.quietZoneCells(y, x)) {
                    if (m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
        }
        // Check bottom-left finder pattern
        return fp.validate(m, 14, 0) && fp.quietZoneCells(14, 0).stream().noneMatch(c -> m[c[0]][c[1]]);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixModule.dataCellsOrder(ModuleMatrix.SIZE);
        // Extract header and payload
        boolean[] headerAndPayloadBits = matrixModule.readBits(m, order.size());
        byte[] headerAndPayloadBytes = encoder.fromBitsToBytes(headerAndPayloadBits);
        // Decode header and payload
        byte header = headerAndPayloadBytes[0];
        byte[] payloadBytes = Arrays.copyOfRange(headerAndPayloadBytes, 1, headerAndPayloadBytes.length - 1);
        byte checksum = headerAndPayloadBytes[headerAndPayloadBytes.length - 1];
        // Verify payload length
        if (payloadBytes.length != header) {
            return false;
        }
        // Verify checksum
        return checksum == (byte) Arrays.stream(payloadBytes).sum();
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        // Extract header and payload
        List<int[]> order = matrixModule.dataCellsOrder(ModuleMatrix.SIZE);
        boolean[] headerAndPayloadBits = matrixModule.readBits(m, order.size());
        byte[] headerAndPayloadBytes = encoder.fromBitsToBytes(headerAndPayloadBits);
        // Decode header and payload
        byte header = headerAndPayloadBytes[0];
        byte[] payloadBytes = Arrays.copyOfRange(headerAndPayloadBytes, 1, headerAndPayloadBytes.length - 1);
        // Verify payload length
        if (payloadBytes.length != header) {
            throw new IllegalArgumentException("Payload length mismatch");
        }
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}