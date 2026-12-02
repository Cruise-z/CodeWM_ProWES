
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
        byte length = (byte) payload.length;
        byte checksum = (byte) Arrays.stream(payload).sum();
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
        return packet;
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
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < FINDER_SIZE +QUIET_ZONE_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                m[y][x] = (y < FINDER_SIZE && x < FINDER_SIZE) || (y == FINDER_SIZE - 1 && x < FINDER_SIZE - 1)
                        || (y == FINDER_SIZE - 2 && x == FINDER_SIZE - 2) || (y == FINDER_SIZE - 4 && x == FINDER_SIZE - 4);
            }
        }
        for (int y = 0; y < FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = SIZE - FINDER_SIZE - QUIET_ZONE_SIZE; x < SIZE; x++) {
                m[y][x] = (y < FINDER_SIZE && x >= SIZE - FINDER_SIZE) || (y == FINDER_SIZE - 1 && x > SIZE - FINDER_SIZE - 1)
                        || (y == FINDER_SIZE - 2 && x == SIZE - FINDER_SIZE - 2) || (y == FINDER_SIZE - 4 && x == SIZE - FINDER_SIZE - 4);
            }
        }
        for (int y = SIZE - FINDER_SIZE - QUIET_ZONE_SIZE; y < SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                m[y][x] = (y >= SIZE - FINDER_SIZE && x < FINDER_SIZE) || (y == SIZE - FINDER_SIZE - 1 && x < FINDER_SIZE - 1)
                        || (y == SIZE - FINDER_SIZE - 2 && x == FINDER_SIZE - 2) || (y == SIZE - FINDER_SIZE - 4 && x == FINDER_SIZE - 4);
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - FINDER_SIZE - QUIET_ZONE_SIZE);
        fp.apply(m, SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(y, x)) {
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

    private boolean isReserved(int row, int col) {
        return (row < FINDER_SIZE + QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE)
                || (row < FINDER_SIZE + QUIET_ZONE_SIZE && col >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)
                || (row >= SIZE - FINDER_SIZE - QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE);
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[row + y][col + x] = (y == 0 || y == 6 || x == 0 || x == 6) || (y == 1 || y == 5 || x == 1 || x == 5);
                m[row + y][col + x] &= !(y == 2 || y == 4 || x == 2 || x == 4);
                m[row + y][col + x] |= (y == 3 && x == 3);
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                boolean expected = (y == 0 || y == 6 || x == 0 || x == 6) || (y == 1 || y == 5 || x == 1 || x == 5);
                expected &= !(y == 2 || y == 4 || x == 2 || x == 4);
                expected |= (y == 3 && x == 3);
                if (m[row + y][col + x] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if ((y < row || y > row + 6 || x < col || x > col + 6) && y >= 0 && y < ModuleMatrix.SIZE && x >= 0 && x < ModuleMatrix.SIZE) {
                    quietZone.add(new int[]{y, x});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean pixel : row) {
                sb.append(pixel ? '#' : '.');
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
        return fp.validate(m, 0, 0) && fp.validate(m, 0, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE_SIZE)
                && fp.validate(m, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE_SIZE, 0)
                && Arrays.stream(fp.quietZoneCells(0, 0)).allMatch(p -> !m[p[0]][p[1]])
                && Arrays.stream(fp.quietZoneCells(0, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE_SIZE)).allMatch(p -> !m[p[0]][p[1]])
                && Arrays.stream(fp.quietZoneCells(ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE - ModuleMatrix.QUIET_ZONE_SIZE, 0)).allMatch(p -> !m[p[0]][p[1]]);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, (ModuleMatrix.SIZE * ModuleMatrix.SIZE) - matrixModule.dataCellsOrder(ModuleMatrix.SIZE).size());
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte length = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
        return length == payload.length && checksum == (byte) Arrays.stream(payload).sum();
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!validate(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, (ModuleMatrix.SIZE * ModuleMatrix.SIZE) - matrixModule.dataCellsOrder(ModuleMatrix.SIZE).size());
        byte[] bytes = encoder.fromBitsToBytes(bits);
        return new String(Arrays.copyOfRange(bytes, 1, bytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
    }

    private boolean validate(boolean[][] m) {
        Validator validator = new Validator();
        return validator.isValid(m);
    }
}