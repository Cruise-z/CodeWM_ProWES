
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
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
        Validator validator = new Validator();
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedMatrix = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no output
        // System.out.println(renderedMatrix);
        // System.out.println(isValid);
        // System.out.println(detectedPayload);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = computeChecksum(payload);
        return packet;
    }

    private byte computeChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += b & 0xFF;
        }
        return (byte) (sum % 256);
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
                if (bits[i * 8 + j]) {
                    bytes[i] |= 1 << (7 - j);
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[y][x] = true; // Top-left
                m[y][m.length - 7 + x] = true; // Top-right
                m[m.length - 7 + y][x] = true; // Bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
        fp.apply(m, 0, 0);
        fp.apply(m, 0, m.length - 7);
        fp.apply(m, m.length - 7, 0);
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

    private boolean isReserved(int x, int y) {
        return (x <= 6 && y <= 6) || (x >= 14 && y <= 6) || (x <= 6 && y >= 14);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            int[] pos = order.get(i);
            m[pos[1]][pos[0]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            int[] pos = order.get(i);
            bits[i] = m[pos[1]][pos[0]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // Outer black border
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                m[y][x] = true;
            }
        }
        // Inner white ring
        for (int y = row + 1; y < row + 6; y++) {
            for (int x = col + 1; x < col + 6; x++) {
                m[y][x] = false;
            }
        }
        // Inner black core
        for (int y = row + 2; y < row + 5; y++) {
            for (int x = col + 2; x < col + 5; x++) {
                m[y][x] = true;
            }
        }
        // White center
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate outer black border
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                if (y == row || y == row + 6 || x == col || x == col + 6) {
                    if (!m[y][x]) {
                        return false;
                    }
                } else if (y == row + 1 || y == row + 5 || x == col + 1 || x == col + 5) {
                    if (m[y][x]) {
                        return false;
                    }
                } else if (y == row + 2 || y == row + 4 || x == col + 2 || x == col + 4) {
                    if (!m[y][x]) {
                        return false;
                    }
                } else if (y == row + 3 && x == col + 3) {
                    if (m[y][x]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if (y < row || y > row + 6 || x < col || x > col + 6) {
                    quietZone.add(new int[]{x, y});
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
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 256 * 8); // Read max possible bits (256 bytes)
        byte[] bytes = be.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        int expectedChecksum = bytes[length + 1] & 0xFF;
        int computedChecksum = be.computeChecksum(Arrays.copyOfRange(bytes, 1, length + 1));

        return length <= 255 && expectedChecksum == computedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        Validator v = new Validator();

        if (!v.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Header or checksum mismatch");
        }

        boolean[] bits = mm.readBits(m, 256 * 8); // Read max possible bits (256 bytes)
        byte[] bytes = be.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}