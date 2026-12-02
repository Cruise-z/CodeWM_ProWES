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
                           "#........#.......#......#\n" +
                           "#........#####..........\n" +
                           "#........#................\n" +
                           "#........#................\n" +
                           "#........#................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n" +
                           "..........................\n");
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        for (int[] pos : finderPattern.quietZoneCells(0, 0)) matrix[pos[0]][pos[1]] = false;
        for (int[] pos : finderPattern.quietZoneCells(0, 14)) matrix[pos[0]][pos[1]] = false;
        for (int[] pos : finderPattern.quietZoneCells(14, 0)) matrix[pos[0]][pos[1]] = false;

        matrixModule.writeBits(matrix, bits);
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
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        if (payload.length > 2047) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum(payload);
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i += 8) {
            byte b = 0;
            for (int j = 0; j < 8; j++) {
                b |= (bits[i + j] ? 1 : 0) << (7 - j);
            }
            bytes[i / 8] = b;
        }
        return bytes;
    }

    private byte checksum(byte[] data) {
        byte sum = 0;
        for (byte b : data) {
            sum += b;
        }
        return sum;
    }
}

class ModuleMatrix {
    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int[] pos : new FinderPattern().quietZoneCells(0, 0)) m[pos[0]][pos[1]] = false;
        for (int[] pos : new FinderPattern().quietZoneCells(0, 14)) m[pos[0]][pos[1]] = false;
        for (int[] pos : new FinderPattern().quietZoneCells(14, 0)) m[pos[0]][pos[1]] = false;
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, 14);
        finderPattern.apply(m, 14, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!(isReservedCell(i, j))) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space for all bits");
        }
        for (int i = 0; i < bits.length; i++) {
            m[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bits.length; i++) {
            bits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int i = -3; i <= 3; i++) {
            for (int j = -3; j <= 3; j++) {
                int x = row + i;
                int y = col + j;
                if (x >= 0 && x < m.length && y >= 0 && y < m[x].length) {
                    m[x][y] = Math.abs(i) % 2 == 0 && Math.abs(j) % 2 == 0;
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = -3; i <= 3; i++) {
            for (int j = -3; j <= 3; j++) {
                int x = row + i;
                int y = col + j;
                if (x >= 0 && x < m.length && y >= 0 && y < m[x].length) {
                    boolean expected = Math.abs(i) % 2 == 0 && Math.abs(j) % 2 == 0;
                    if (m[x][y] != expected) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = -4; i <= 4; i++) {
            for (int j = -4; j <= 4; j++) {
                if (Math.abs(i) == 4 || Math.abs(j) == 4) {
                    quietZones.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZones;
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
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, 14) &&
               finderPattern.validate(m, 14, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        boolean[] bits = matrixModule.readBits(m, 2048 + 16); // Maximum possible bits
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false;
        }

        int expectedLength = bytes[0] & 0xFF;
        if (expectedLength > bytes.length - 2) {
            return false;
        }

        byte checksum = bytes[expectedLength + 1];
        byte calculatedChecksum = encoder.checksum(Arrays.copyOfRange(bytes, 1, expectedLength + 1));

        return checksum == calculatedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        boolean[] bits = matrixModule.readBits(m, 2048 + 16); // Maximum possible bits
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        int expectedLength = bytes[0] & 0xFF;
        if (expectedLength > bytes.length - 2) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        byte checksum = bytes[expectedLength + 1];
        byte calculatedChecksum = encoder.checksum(Arrays.copyOfRange(bytes, 1, expectedLength + 1));

        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        return new String(bytes, 1, expectedLength, java.nio.charset.StandardCharsets.UTF_8);
    }
}