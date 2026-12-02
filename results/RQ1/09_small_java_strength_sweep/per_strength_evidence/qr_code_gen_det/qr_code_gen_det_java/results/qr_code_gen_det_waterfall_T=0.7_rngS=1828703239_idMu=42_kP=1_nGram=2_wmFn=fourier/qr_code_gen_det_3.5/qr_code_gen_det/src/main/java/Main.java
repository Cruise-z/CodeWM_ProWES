import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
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
    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                m[x][y] = true;
                m[x][m.length - 7 + y] = true;
                m[m.length - 7 + x][y] = true;
            }
        }
        for (int x = 1; x < 6; x++) {
            for (int y = 1; y < 6; y++) {
                m[x][y] = false;
                m[x][m.length - 6 + y] = false;
                m[m.length - 6 + x][y] = false;
            }
        }
        for (int x = 2; x < 5; x++) {
            for (int y = 2; y < 5; y++) {
                m[x][y] = true;
                m[x][m.length - 5 + y] = true;
                m[m.length - 5 + x][y] = true;
            }
        }
        for (int x = 3; x < 4; x++) {
            for (int y = 3; y < 4; y++) {
                m[x][y] = false;
                m[x][m.length - 4 + y] = false;
                m[m.length - 4 + x][y] = false;
            }
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                m[7 + dx][7 + dy] = false;
                m[7 + dx][m.length - 8 + dy] = false;
                m[m.length - 8 + dx][7 + dy] = false;
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, m.length - 7);
        fp.apply(m, m.length - 7, 0);
    }

    List<int[]> dataCellsOrder(int size) {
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

    private boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) ||
               (row < 7 && col > 13) ||
               (row > 13 && col < 7) ||
               (Math.abs(row - 13) <= 1 && Math.abs(col - 13) <= 1) ||
               (row == 6 && col == 7) ||
               (row == 6 && col == 13) ||
               (row == 13 && col == 7);
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Bit count exceeds matrix capacity");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                m[row + 6 + dx][col + 6 + dy] = false;
            }
        }
        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                m[row + 5 + dx][col + 5 + dy] = true;
            }
        }
        for (int dx = -3; dx <= 3; dx++) {
            for (int dy = -3; dy <= 3; dy++) {
                m[row + 4 + dx][col + 4 + dy] = false;
            }
        }
        m[row + 5][col + 5] = true;
    }

    boolean validate(boolean[][] m, int row, int col) {
        return m[row][col] &&
               !m[row + 1][col] &&
               !m[row + 2][col] &&
                m[row + 3][col] &&
                m[row + 4][col] &&
                m[row + 5][col] &&
                m[row + 6][col] &&
                m[row][col + 1] &&
                m[row + 6][col + 1] &&
                m[row][col + 2] &&
                m[row + 6][col + 2] &&
                m[row][col + 3] &&
                m[row + 1][col + 3] &&
                m[row + 2][col + 3] &&
                m[row + 3][col + 3] &&
                m[row + 4][col + 3] &&
                m[row + 5][col + 3] &&
                m[row + 6][col + 3] &&
                m[row][col + 4] &&
                m[row + 6][col + 4] &&
                m[row][col + 5] &&
                m[row + 6][col + 5] &&
                m[row][col + 6] &&
                m[row + 6][col + 6];
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int dx = -1; dx <= 7; dx++) {
            for (int dy = -1; dy <= 7; dy++) {
                if (dx < 0 || dx > 6 || dy < 0 || dy > 6) {
                    quietZone.add(new int[]{row - 1 + dx, col - 1 + dy});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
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
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        if (!fp.validate(m, 0, 0) || !fp.validate(m, 0, m.length - 7) || !fp.validate(m, m.length - 7, 0)) {
            return false;
        }
        for (int[] pos : fp.quietZoneCells(0, 0)) {
            if (isWithinBounds(m, pos[0], pos[1]) && m[pos[0]][pos[1]]) {
                return false;
            }
        }
        for (int[] pos : fp.quietZoneCells(0, m.length - 7)) {
            if (isWithinBounds(m, pos[0], pos[1]) && m[pos[0]][pos[1]]) {
                return false;
            }
        }
        for (int[] pos : fp.quietZoneCells(m.length - 7, 0)) {
            if (isWithinBounds(m, pos[0], pos[1]) && m[pos[0]][pos[1]]) {
                return false;
            }
        }
        return true;
    }

    private boolean isWithinBounds(boolean[][] m, int row, int col) {
        return row >= 0 && row < m.length && col >= 0 && col < m.length;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 20 * 16); // Maximum payload bits for a 21x21 matrix excluding headers and checksums
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte length = bytes[0];
        byte expectedChecksum = bytes[length + 1];
        byte actualChecksum = 0;
        for (int i = 1; i <= length; i++) {
            actualChecksum += bytes[i];
        }
        return length == bytes.length - 2 && actualChecksum == expectedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 20 * 16); // Maximum payload bits for a 21x21 matrix excluding headers and checksums
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        byte length = bytes[0];
        return new String(Arrays.copyOfRange(bytes, 1, 1 + length), java.nio.charset.StandardCharsets.UTF_8);
    }
}

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder be = new BitEncoder();
        byte[] payloadBytes = be.utf8Bytes(payload);
        byte[] packet = be.buildPacket(payloadBytes);
        boolean[] bits = be.toBitsMSB(packet);
        ModuleMatrix mm = new ModuleMatrix();
        boolean[][] matrix = mm.newMatrix(21);
        mm.reserveFinderZones(matrix);
        mm.placeFinderPatterns(matrix);
        mm.writeBits(matrix, bits);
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
        String detected = detectPayload(matrix);
    }
}