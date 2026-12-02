
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix, finderPattern);
        moduleMatrix.writeBits(matrix, bits);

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
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes.");
        }
        byte[] header = new byte[]{(byte) payload.length};
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        byte[] packet = new byte[header.length + payload.length + 1];
        System.arraycopy(header, 0, packet, 0, header.length);
        System.arraycopy(payload, 0, packet, header.length, payload.length);
        packet[packet.length - 1] = checksum;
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
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if ((i < FINDER_SIZE + QUIET_ZONE && j < FINDER_SIZE + QUIET_ZONE) ||
                    (i < FINDER_SIZE + QUIET_ZONE && j >= SIZE - (FINDER_SIZE + QUIET_ZONE)) ||
                    (i >= SIZE - (FINDER_SIZE + QUIET_ZONE) && j < FINDER_SIZE + QUIET_ZONE)) {
                    m[i][j] = true;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - FINDER_SIZE);
        fp.apply(m, SIZE - FINDER_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity.");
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

    private boolean isReserved(int row, int col) {
        return (row < FINDER_SIZE + QUIET_ZONE && col < FINDER_SIZE + QUIET_ZONE) ||
               (row < FINDER_SIZE + QUIET_ZONE && col >= SIZE - (FINDER_SIZE + QUIET_ZONE)) ||
               (row >= SIZE - (FINDER_SIZE + QUIET_ZONE) && col < FINDER_SIZE + QUIET_ZONE);
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int CORE_SIZE = 3;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                m[row + i][col + j] = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                      (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) ||
                                      (i >= 2 && i <= 4 && j >= 2 && j <= 4);
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean expected = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                  (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) ||
                                  (i >= 2 && i <= 4 && j >= 2 && j <= 4);
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -1; i <= SIZE; i++) {
            for (int j = -1; j <= SIZE; j++) {
                if (i < 0 || i > SIZE - 1 || j < 0 || j > SIZE - 1) {
                    cells.add(new int[]{row + i, col + j});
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
        return sb.toString().trim();
    }
}

class Validator {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, SIZE - FINDER_SIZE) &&
               fp.validate(m, SIZE - FINDER_SIZE, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, SIZE - FINDER_SIZE) &&
               checkQuietZone(m, SIZE - FINDER_SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 256 * 8); // Read maximum possible bits
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int header = bytes[0] & 0xFF;
        int checksumExpected = bytes[header + 1] & 0xFF;
        int checksumActual = 0;
        for (int i = 0; i < header; i++) {
            checksumActual += bytes[i + 1];
        }
        checksumActual &= 0xFF;
        return header == bytes.length - 2 && checksumExpected == checksumActual;
    }

    private boolean checkQuietZone(boolean[][] m, int row, int col) {
        FinderPattern fp = new FinderPattern();
        for (int[] cell : fp.quietZoneCells(row, col)) {
            if (cell[0] >= 0 && cell[0] < SIZE && cell[1] >= 0 && cell[1] < SIZE) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
        }
        return true;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 256 * 8); // Read maximum possible bits
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        int header = bytes[0] & 0xFF;
        return new String(bytes, 1, header, java.nio.charset.StandardCharsets.UTF_8);
    }
}