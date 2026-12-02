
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
                // Check top-left, top-right, bottom-left patterns plus quiet zones
                if (Math.abs(row - y) <= 8 && Math.abs(col - x) <= 8) {
                    return true;
                }
            }
        }
        // Check bottom-left pattern and quiet zone
        return Math.abs(row - 14) <= 8 && col <= 8;
    }
}

class FinderPattern {
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int dy = 0; dy < FINDER_SIZE; dy++) {
            for (int dx = 0; dx < FINDER_SIZE; dx++) {
                // 7x7 outer black border, 5x5 inner white ring, 3x3 black core, 1x1 white center
                m[row + dy][col + dx] = (dy == 0 || dy == 6 || dx == 0 || dx == 6) || (dy > 1 && dy < 5 && dx > 1 && dx < 5);
            }
        }
        // White quiet zone cells around the finder pattern
        for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dy++) {
            for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dx++) {
                if (Math.abs(dy) == QUIET_ZONE_SIZE || Math.abs(dx) == QUIET_ZONE_SIZE) {
                    if (row + dy >= 0 && row + dy < ModuleMatrix.SIZE && col + dx >= 0 && col + dx < ModuleMatrix.SIZE) {
                        m[row + dy][col + dx] = false;
                    }
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Check the center 3x3 black core, must be black
        for (int dy = 2; dy <= 4; dy++) {
            for (int dx = 2; dx <= 4; dx++) {
                if (!m[row + dy][col + dx]) {
                    return false;
                }
            }
        }
        // Check the outer black border, must be black
        for (int dy = 0; dy <= 6; dy++) {
            for (int dx = 0; dx <= 6; dx++) {
                if ((dy == 0 || dy == 6 || dx == 0 || dx == 6) != m[row + dy][col + dx]) {
                    return false;
                }
            }
        }
        // Check the white inner ring, must be white
        for (int dy = 1; dy <= 5; dy++) {
            for (int dx = 1; dx <= 5; dx++) {
                if (m[row + dy][col + dx]) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dy++) {
            for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dx++) {
                if (Math.abs(dy) == QUIET_ZONE_SIZE || Math.abs(dx) == QUIET_ZONE_SIZE) {
                    cells.add(new int[]{row + dy, col + dx});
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
        return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                if (!fp.validate(m, y, x)) {
                    return false;
                }
            }
        }
        // Check bottom-left finder pattern at (14,0)
        return fp.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, (ModuleMatrix.SIZE * ModuleMatrix.SIZE) - matrixModule.dataCellsOrder(ModuleMatrix.SIZE).size());
        byte[] payloadBytes = encoder.fromBitsToBytes(bits);
        // Extract header and payload
        int length = Byte.toUnsignedInt(payloadBytes[0]);
        byte[] payload = Arrays.copyOfRange(payloadBytes, 1, 1 + length);
        byte checksum = payloadBytes[1 + length];
        // Verify payload length
        if (payload.length != length) {
            return false;
        }
        // Verify checksum
        return checksum == (byte) Arrays.stream(payload).sum();
    }
}

class Detector {
    public String decode(boolean[][] m) {
        // Validate matrix before decoding
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        // Decode matrix to payload
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, (ModuleMatrix.SIZE * ModuleMatrix.SIZE) - matrixModule.dataCellsOrder(ModuleMatrix.SIZE).size());
        byte[] payloadBytes = encoder.fromBitsToBytes(bits);
        // Extract header and payload
        int length = Byte.toUnsignedInt(payloadBytes[0]);
        byte[] payload = Arrays.copyOfRange(payloadBytes, 1, 1 + length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}