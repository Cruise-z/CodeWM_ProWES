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
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;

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
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (i >= 1 && i <= 7 && j >= 1 && j <= 7) continue;
                m[i][j] = true;
                m[i][m.length - 8 + j] = true;
                m[m.length - 8 + i][j] = true;
            }
        }
        // Reserve Quiet Zones
        for (int i = -1; i < 8; i++) {
            for (int j = -1; j < 8; j++) {
                if (i >= 0 && i <= 6 && j >= 0 && j <= 6) continue;
                if (i >= m.length - 8 && i <= m.length - 1 && j >= 0 && j <= 6) continue;
                if (i >= 0 && i <= 6 && j >= m.length - 8 && j <= m.length - 1) continue;
                if (i >= 0 && i < m.length && j >= 0) m[i][j] = false;
                if (i >= 0 && i < m.length && j < m.length) m[i][j] = false;
                if (i >= 0 && i < m.length && j >= m.length - 8) m[i][j] = false;
                if (i >= m.length - 8 && i < m.length && j >= 0) m[i][j] = false;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, 14);
        fp.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if ((i < 9 && j < 9) || (i < 9 && j >= 12 && j < 21) || (i >= 12 && i < 21 && j < 9)) {
                    continue;
                }
                order.add(new int[]{i, j});
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space for all bits");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = ((i % 6 == 0 || j % 6 == 0) || (i >= 2 && i <= 4 && j >= 2 && j <= 4)) ? true : false;
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        boolean valid = true;
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean expected = ((i % 6 == 0 || j % 6 == 0) || (i >= 2 && i <= 4 && j >= 2 && j <= 4)) ? true : false;
                valid &= m[row + i][col + j] == expected;
            }
        }
        return valid;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = -1; i < 8; i++) {
            for (int j = -1; j < 8; j++) {
                if (i >= 0 && i <= 6 && j >= 0 && j <= 6) continue;
                quietZones.add(new int[]{row + i, col + j});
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
        BitEncoder encoder = new BitEncoder();

        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 9 * 9 * 3);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false;
        }

        int expectedLength = bytes[0] & 0xFF;
        int actualLength = bytes.length - 2;
        byte expectedChecksum = bytes[expectedLength + 1];

        if (actualLength != expectedLength) {
            return false;
        }

        byte checksum = 0;
        for (int i = 1; i <= expectedLength; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;

        return checksum == expectedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 9 * 9 * 3);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payload = Arrays.copyOfRange(bytes, 1, length + 1);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}