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
                           "#....#....#.......#......#\n" +
                           "#....#....#.......#......#\n" +
                           "#######.....#####..........\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................\n" +
                           "...........................");
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);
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
        Detector detector = new Detector();
        return detector.decode(matrix);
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
        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
        }
        checksum %= 256;

        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = (byte) checksum;
        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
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

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true; // Top left
                m[i][SIZE - 7 + j] = true; // Top right
                m[SIZE - 7 + i][j] = true; // Bottom left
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
                if (!(i < 7 && j < 7) && // Top left
                    !(i < 7 && j >= size - 7) && // Top right
                    !(i >= size - 7 && j < 7)) { // Bottom left
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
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
    private static final int SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        // Apply the finder pattern template
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if ((i == 0 || i == 6 || j == 0 || j == 6) ||
                    (i == 1 || i == 5 || j == 1 || j == 5) ||
                    (i == 2 || i == 4 || j == 2 || j == 4) ||
                    (i == 3 && j == 3)) {
                    m[row + i][col + j] = true;
                } else {
                    m[row + i][col + j] = false;
                }
            }
        }
        // Apply the quiet zone
        for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
            for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                if ((i < 0 || i >= SIZE + QUIET_ZONE || j < 0 || j >= SIZE + QUIET_ZONE)) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate the finder pattern template
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if ((i == 0 || i == 6 || j == 0 || j == 6) ||
                    (i == 1 || i == 5 || j == 1 || j == 5) ||
                    (i == 2 || i == 4 || j == 2 || j == 4) ||
                    (i == 3 && j == 3)) {
                    if (!m[row + i][col + j]) {
                        return false;
                    }
                } else {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
        }
        // Validate the quiet zone
        for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
            for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                if ((i < 0 || i >= SIZE + QUIET_ZONE || j < 0 || j >= SIZE + QUIET_ZONE)) {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZoneCells = new ArrayList<>();
        for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
            for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                if ((i < 0 || i >= SIZE + QUIET_ZONE || j < 0 || j >= SIZE + QUIET_ZONE)) {
                    quietZoneCells.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZoneCells;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j] ? '#' : '.');
            }
            if (i < m.length - 1) {
                sb.append('\n');
            }
        }
        return sb.toString();
    }
}

class Validator {
    private final BitEncoder bitEncoder = new BitEncoder();
    private final ModuleMatrix moduleMatrix = new ModuleMatrix();
    private final FinderPattern finderPattern = new FinderPattern();

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, ModuleMatrix.SIZE - FinderPattern.SIZE) &&
               finderPattern.validate(m, ModuleMatrix.SIZE - FinderPattern.SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = moduleMatrix.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false;
        }

        int expectedLength = bytes[0] & 0xFF;
        int expectedChecksum = bytes[bytes.length - 1] & 0xFF;
        byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);

        if (payload.length != expectedLength) {
            return false;
        }

        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
        }
        checksum %= 256;

        return checksum == expectedChecksum;
    }
}

class Detector {
    private final BitEncoder bitEncoder = new BitEncoder();
    private final ModuleMatrix moduleMatrix = new ModuleMatrix();

    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] bits = moduleMatrix.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid payload length");
        }

        int length = bytes[0] & 0xFF;
        byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);

        if (payload.length != length) {
            throw new IllegalArgumentException("Mismatched payload length");
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}