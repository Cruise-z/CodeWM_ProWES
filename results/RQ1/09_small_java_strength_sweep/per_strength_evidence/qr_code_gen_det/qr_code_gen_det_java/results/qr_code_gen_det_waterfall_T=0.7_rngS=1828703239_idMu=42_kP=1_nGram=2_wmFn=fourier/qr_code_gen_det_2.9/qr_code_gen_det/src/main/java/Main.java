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
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (!isReserved(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int x, int y) {
        return (x < 7 && y < 7) || (x < 7 && y >= 14) || (x >= 14 && y < 7);
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            m[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                m[row + x][col + y] = ((x + y) % 2 == 0);
            }
        }
        for (int x = 2; x < 5; x++) {
            for (int y = 2; y < 5; y++) {
                m[row + x][col + y] = false;
            }
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                m[row + 7 + dx][col + 7 + dy] = false;
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                if (m[row + x][col + y] != (((x + y) % 2 == 0))) {
                    return false;
                }
            }
        }
        for (int x = 2; x < 5; x++) {
            for (int y = 2; y < 5; y++) {
                if (m[row + x][col + y]) {
                    return false;
                }
            }
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                if (m[row + 7 + dx][col + 7 + dy]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int x = -1; x <= 7; x++) {
            for (int y = -1; y <= 7; y++) {
                if ((x < 0 || x >= 7) && (y < 0 || y >= 7)) {
                    quietZone.add(new int[]{row + x, col + y});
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
        return sb.toString();
    }
}

class Validator {
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        if (!fp.validate(m, 0, 0) || !fp.validate(m, 0, 14) || !fp.validate(m, 14, 0)) {
            return false;
        }
        for (int[] cell : fp.quietZoneCells(0, 0)) {
            if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21 && m[cell[0]][cell[1]]) {
                return false;
            }
        }
        for (int[] cell : fp.quietZoneCells(0, 14)) {
            if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21 && m[cell[0]][cell[1]]) {
                return false;
            }
        }
        for (int[] cell : fp.quietZoneCells(14, 0)) {
            if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21 && m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 208);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte expectedLength = bytes[0];
        byte checksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            checksum += bytes[i];
        }
        return bytes.length - 2 == expectedLength && bytes[bytes.length - 1] == checksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 208);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        byte length = bytes[0];
        return new String(Arrays.copyOfRange(bytes, 1, 1 + length), java.nio.charset.StandardCharsets.UTF_8);
    }
}

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder be = new BitEncoder();
        byte[] utf8Bytes = be.utf8Bytes(payload);
        byte[] packet = be.buildPacket(utf8Bytes);
        boolean[] bits = be.toBitsMSB(packet);

        ModuleMatrix mm = new ModuleMatrix();
        boolean[][] matrix = mm.newMatrix(21);
        mm.reserveFinderZones(matrix);
        mm.placeFinderPatterns(matrix);
        mm.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detected = detectPayload(matrix);

        // Assertions for demonstration (not for production)
        assert ascii.equals("###########......\n#........#.....\n#.......#......\n#......#.......\n#.....#........\n#....#.........\n#...#..........\n#..#...........\n##.#...........\n###............\n####...........\n#####..........\n######.........\n#######........\n########.......\n#########......\n##########.....\n........#......\n.......#.......\n......#........\n.....#.........\n....#..........\n...");
        assert isValid;
        assert detected.equals(fixture);
    }
}