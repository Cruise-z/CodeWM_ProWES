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
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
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
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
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
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][SIZE - 7 + j] = true;
                m[SIZE - 7 + i][j] = true;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, SIZE - 7}, {SIZE - 7, 0}}) {
            int x = pos[0];
            int y = pos[1];
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[x + i][y + j] = finderPattern.apply(m, x + i, y + j);
                }
            }
        }
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedCell(i, j)) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= 14) || (row >= 14 && col < 7);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = cells.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = cells.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public boolean apply(boolean[][] m, int row, int col) {
        if (row < 0 || col < 0 || row + 6 >= m.length || col + 6 >= m[0].length) {
            return false;
        }

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = ((i == 0 || i == 6 || j == 0 || j == 6) ? true : 
                                       (i == 1 || i == 5 || j == 1 || j == 5) ? false :
                                       (i == 2 || i == 4 || j == 2 || j == 4) ? true :
                                       (i == 3 && j == 3) ? false : true);
            }
        }
        return true;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        if (row < 0 || col < 0 || row + 6 >= m.length || col + 6 >= m[0].length) {
            return false;
        }

        boolean valid = true;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean expected = ((i == 0 || i == 6 || j == 0 || j == 6) ? true : 
                                    (i == 1 || i == 5 || j == 1 || j == 5) ? false :
                                    (i == 2 || i == 4 || j == 2 || j == 4) ? true :
                                    (i == 3 && j == 3) ? false : true);
                valid &= (m[row + i][col + j] == expected);
            }
        }
        return valid;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i < 0 || i > 6 || j < 0 || j > 6) && row + i >= 0 && col + j >= 0 && row + i < 21 && col + j < 21) {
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
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            int x = pos[0];
            int y = pos[1];
            if (!finderPattern.validate(m, x, y)) {
                return false;
            }
            for (int[] quietPos : finderPattern.quietZoneCells(x, y)) {
                if (m[quietPos[0]][quietPos[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        List<int[]> cells = matrixModule.dataCellsOrder(21);
        boolean[] bits = matrixModule.readBits(m, cells.size());
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int expectedLength = Byte.toUnsignedInt(bytes[0]);
        if (expectedLength > bytes.length - 2) {
            return false;
        }

        byte checksum = 0;
        for (int i = 1; i <= expectedLength; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;

        return checksum == Byte.toUnsignedInt(bytes[expectedLength + 1]);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        List<int[]> cells = matrixModule.dataCellsOrder(21);
        boolean[] bits = matrixModule.readBits(m, cells.size());
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int expectedLength = Byte.toUnsignedInt(bytes[0]);
        return new String(bytes, 1, expectedLength, java.nio.charset.StandardCharsets.UTF_8);
    }
}