import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);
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
        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String payload = detectPayload(matrix);
        // This method should be side-effect free, thus no print statements or other output.
        assert ascii.length() == 21 * 22 : "ASCII rendering should have 21 lines"; // Simple sanity check
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        int len = payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
            checksum &= 0xFF; // Ensure it remains a single byte
        }
        byte[] packet = new byte[2 + len];
        packet[0] = (byte) len;
        System.arraycopy(payload, 0, packet, 1, len);
        packet[len + 1] = checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        int bitIndex = 0;
        for (byte b : packet) {
            for (int i = 7; i >= 0; i--) {
                bits[bitIndex++] = ((b >> i) & 1) == 1;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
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
    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true; // Top left
                m[i][m.length - 7 + j] = true; // Top right
                m[m.length - 7 + i][j] = true; // Bottom left
            }
            m[i][7] = false;
            m[i][m.length - 8] = false;
            m[m.length - 7 + i][7] = false;
            m[7][i] = false;
            m[m.length - 8][i] = false;
            m[7][m.length - 7 + i] = false;
            m[m.length - 8][m.length - 7 + i] = false;
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            finderPattern.apply(m, pos[0], pos[1]);
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!(i < 7 && (j < 7 || j > size - 8))
                    && !(i > size - 8 && (j < 7))
                    && !((i == 6 || i == 7 || i == 8) && (j == 6 || j == 7 || j == 8))) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                int x = i - row;
                int y = j - col;
                if (x >= 2 && x <= 4 && y >= 2 && y <= 4) {
                    m[i][j] = false; // Inner white
                } else if (x >= 1 && x <= 5 && y >= 1 && y <= 5) {
                    m[i][j] = true; // Middle black
                } else {
                    m[i][j] = false; // Quiet zone
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        FinderPattern template = new FinderPattern();
        boolean[][] expected = new boolean[7][7];
        template.apply(expected, 0, 0);
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (m[row + i][col + j] != expected[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if ((i < row || i > row + 6 || j < col || j > col + 6)) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    boolean isValid(boolean[][] m) {
        return checkDimensions(m)
                && checkFindersAndQuietZones(m)
                && checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            if (!finderPattern.validate(m, pos[0], pos[1])) {
                return false;
            }
            for (int[] quietPos : finderPattern.quietZoneCells(pos[0], pos[1])) {
                if (quietPos[0] >= 0 && quietPos[0] < m.length && quietPos[1] >= 0 && quietPos[1] < m.length) {
                    if (m[quietPos[0]][quietPos[1]]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 9);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int len = bytes[0] & 0xFF;
        if (len > 16) {
            return false;
        }
        int expectedChecksum = bytes[1 + len] & 0xFF;
        int actualChecksum = 0;
        for (int i = 1; i <= len; i++) {
            actualChecksum += bytes[i];
            actualChecksum &= 0xFF;
        }
        return actualChecksum == expectedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 9);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int len = bytes[0] & 0xFF;
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + len);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}