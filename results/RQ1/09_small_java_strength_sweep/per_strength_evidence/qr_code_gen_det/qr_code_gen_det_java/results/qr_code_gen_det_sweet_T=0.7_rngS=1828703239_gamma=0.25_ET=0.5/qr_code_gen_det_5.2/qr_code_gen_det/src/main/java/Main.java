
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
                if (!isReservedOrUsedFinderZone(size, y, x)) {
                    order.add(new int[]{y, x});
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

    private boolean isReservedOrUsedFinderZone(int size, int y, int x) {
        // Check top-left 9x9 block (including quiet zones)
        if (((-1 <= y && y <= 7) && (-1 <= x && x <= 7)) ||
            // Check top-right 9x9 block (including quiet zones)
            ((-1 <= y && y <= 7) && (6 <= x && x <= 16)) ||
            // Check bottom-left 9x9 block (including quiet zones)
            ((6 <= y && y <= 16) && (-1 <= x && x <= 7))) {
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

    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black
        for (int y = 0; y < FINDER_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE; x++) {
                m[row + y][col + x] = (y == 0 || y == FINDER_SIZE - 1 || x == 0 || x == FINDER_SIZE - 1);
            }
        }
        // 5x5 inner white
        for (int y = 1; y < FINDER_SIZE - 1; y++) {
            for (int x = 1; x < FINDER_SIZE - 1; x++) {
                m[row + y][col + x] = (y == 1 || y == FINDER_SIZE - 2 || x == 1 || x == FINDER_SIZE - 2);
            }
        }
        // 3x3 black
        for (int y = 2; y < FINDER_SIZE - 2; y++) {
            for (int x = 2; x < FINDER_SIZE - 2; x++) {
                m[row + y][col + x] = (y == 2 || y == FINDER_SIZE - 3 || x == 2 || x == FINDER_SIZE - 3);
            }
        }
        // 1x1 white
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Implement exact template validation here
        // Check top-left 9x9 block (including quiet zones)
        for (int y = 0; y < FINDER_SIZE + 2; y++) {
            for (int x = 0; x < FINDER_SIZE + 2; x++) {
                // Calculate quiet zone and template values
                boolean expected = (y == 0 || y == FINDER_SIZE + 1 || x == 0 || x == FINDER_SIZE + 1 ||
                                    (y == 1 && (x < 6 || x > 9)) || (y == FINDER_SIZE && (x < 6 || x > 9)) ||
                                    (x == 1 && (y < 6 || y > 9)) || (x == FINDER_SIZE && (y < 6 || y > 9)));
                // Check template values
                if (((-1 <= y && y <= 7) && (-1 <= x && x <= 7)) &&
                    ((expected ? (m[row + y - 1][col + x - 1] != m[row + y + 1][col + x + 1]) : true))) {
                    // Check template values
                    expected = (y == 0 || y == FINDER_SIZE + 1 || x == 0 || x == FINDER_SIZE + 1 ||
                                (y == 1 && (x < 6 || x > 9)) || (y == FINDER_SIZE && (x < 6 || x > 9)) ||
                                (x == 1 && (y < 6 || y > 9)) || (x == FINDER_SIZE && (y < 6 || y > 9)));

                    // Check template values
                    if (((-1 <= y && y <= 7) && (-1 <= x && x <= 7)) &&
                        m[row + y - 1][col + x - 1] != expected) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        // 9x9 block (including quiet zones)
        List<int[]> qzCells = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                qzCells.add(new int[]{y, x});
            }
        }
        return qzCells;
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
        return sb.toString().trim();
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
        ModuleMatrix matrixModule = new ModuleMatrix();
        // Read data cells after skipping reserved ones
        boolean[] encodedBits = matrixModule.readBits(m, (21 * 21) - matrixModule.dataCellsOrder(21).size());
        BitEncoder encoder = new BitEncoder();
        byte[] encodedBytes = encoder.fromBitsToBytes(encodedBits);
        // Extract header, payload, and checksum
        int headerLength = encodedBytes[0];
        // Check the checksum
        return headerLength == encodedBytes.length - 2
            && Arrays.stream(Arrays.copyOfRange(encodedBytes, 1, 1 + headerLength)).sum() % 256 == encodedBytes[encodedBytes.length - 1];
    }
}

class Detector {
    public String decode(boolean[][] m) {
        // Check validity first
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        // Decode matrix to ASCII
        ModuleMatrix matrixModule = new ModuleMatrix();
        // Read data cells after skipping reserved ones
        boolean[] encodedBits = matrixModule.readBits(m, (21 * 21) - matrixModule.dataCellsOrder(21).size());
        BitEncoder encoder = new BitEncoder();
        byte[] encodedBytes = encoder.fromBitsToBytes(encodedBits);
        // Extract header, payload, and checksum
        int headerLength = encodedBytes[0];
        // Decode to ASCII
        return new String(Arrays.copyOfRange(encodedBytes, 1, 1 + headerLength), java.nio.charset.StandardCharsets.UTF_8);
    }
}