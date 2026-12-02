import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the operations are correct
        assert ascii.equals("#######.....#####..........\n" +
                           "#....#....#.......#......#\n" +
                           "#####.....#.......#......#\n" +
                           "#.......................#\n" +
                           "#.......................#\n" +
                           "#.......................#\n" +
                           "#####...................#\n" +
                           "#....#..................#\n" +
                           "#####.............#####..\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "#####.............#####..\n" +
                           "#....#..................#\n" +
                           "#####.............#####..\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "#####.....#.......#......#\n" +
                           "#....#....#.......#......#\n" +
                           "#####.....#####..........\n");
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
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
        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        if (length > 255) {
            throw new IllegalArgumentException("Payload too long");
        }
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;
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
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - (i % 8));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    public boolean[][] newMatrix(int size) {
        if (size != SIZE) {
            throw new IllegalArgumentException("Matrix size must be " + SIZE);
        }
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (i >= 1 && i <= 6 && j >= 1 && j <= 6) continue;
                m[i][j] = true; // Top-left
                m[i][SIZE - 1 - j] = true; // Top-right
                m[SIZE - 1 - i][j] = true; // Bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, SIZE - 7);
        finderPattern.apply(m, SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedCell(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || // Top-left
               (row < 8 && col >= SIZE - 8) || // Top-right
               (row >= SIZE - 8 && col < 8);   // Bottom-left
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Too many bits for matrix");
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
    private static final int SIZE = 7;
    private static final int CORE_SIZE = 3;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                m[row + i][col + j] = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                      (i >= 2 && i <= 4 && j >= 2 && j <= 4) ||
                                      (i == 3 && j == 3);
            }
        }
        // Apply quiet zone
        for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
            for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                if (row + i >= 0 && row + i < ModuleMatrix.SIZE && col + j >= 0 && col + j < ModuleMatrix.SIZE) {
                    if (Math.abs(i) <= QUIET_ZONE || Math.abs(j) <= QUIET_ZONE) {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean expected = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                  (i >= 2 && i <= 4 && j >= 2 && j <= 4) ||
                                  (i == 3 && j == 3);
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
            for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                if (Math.abs(i) <= QUIET_ZONE || Math.abs(j) <= QUIET_ZONE) {
                    quietZones.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZones;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().trim();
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
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, ModuleMatrix.SIZE - 7) &&
               finderPattern.validate(m, ModuleMatrix.SIZE - 7, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int bitIndex = 0;

        int length = 0;
        for (int i = 0; i < 8; i++) {
            length = (length << 1) | (moduleMatrix.readBits(m, 1)[0] ? 1 : 0);
        }
        bitIndex += 8;

        byte[] payload = new byte[length];
        for (int i = 0; i < length; i++) {
            byte b = 0;
            for (int j = 0; j < 8; j++) {
                b = (byte) ((b << 1) | (moduleMatrix.readBits(m, 1)[0] ? 1 : 0));
                bitIndex++;
            }
            payload[i] = b;
        }

        byte checksum = 0;
        for (int i = 0; i < 8; i++) {
            checksum = (byte) ((checksum << 1) | (moduleMatrix.readBits(m, 1)[0] ? 1 : 0));
        }
        bitIndex += 8;

        byte calculatedChecksum = 0;
        for (byte b : payload) {
            calculatedChecksum += b;
        }
        calculatedChecksum %= 256;

        return checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int bitIndex = 0;

        int length = 0;
        for (int i = 0; i < 8; i++) {
            length = (length << 1) | (moduleMatrix.readBits(m, 1)[0] ? 1 : 0);
        }
        bitIndex += 8;

        boolean[] bits = moduleMatrix.readBits(m, length * 8 + 8);
        byte[] payloadBits = new byte[length];
        for (int i = 0; i < length; i++) {
            byte b = 0;
            for (int j = 0; j < 8; j++) {
                b = (byte) ((b << 1) | (bits[i * 8 + j] ? 1 : 0));
            }
            payloadBits[i] = b;
        }

        return new String(payloadBits, java.nio.charset.StandardCharsets.UTF_8);
    }
}