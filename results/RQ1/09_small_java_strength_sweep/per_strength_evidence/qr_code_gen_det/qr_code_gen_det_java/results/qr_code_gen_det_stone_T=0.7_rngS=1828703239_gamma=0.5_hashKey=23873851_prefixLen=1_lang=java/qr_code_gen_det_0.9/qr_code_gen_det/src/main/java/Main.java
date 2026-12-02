import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixGenerator = new ModuleMatrix();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixGenerator.newMatrix(21);
        matrixGenerator.reserveFinderZones(matrix);
        matrixGenerator.placeFinderPatterns(matrix);
        matrixGenerator.writeBits(matrix, bits);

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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        if (length > 253) { // 255 - 1 (header) - 1 (checksum)
            throw new IllegalArgumentException("Payload too large");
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
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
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
    private static final int[][] FINDER_POSITIONS = {{0, 0}, {0, 14}, {14, 0}};

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int[] pos : FINDER_POSITIONS) {
            for (int row = pos[0] - 2; row <= pos[0] + 8; row++) {
                for (int col = pos[1] - 2; col <= pos[1] + 8; col++) {
                    if (row >= 0 && row < SIZE && col >= 0 && col < SIZE) {
                        m[row][col] = true; // Reserve as true to mark as reserved
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        for (int[] pos : FINDER_POSITIONS) {
            pattern.apply(m, pos[0], pos[1]);
        }
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    cells.add(new int[]{row, col});
                }
            }
        }
        return cells;
    }

    private boolean isReserved(int row, int col) {
        for (int[] pos : FINDER_POSITIONS) {
            int r = pos[0];
            int c = pos[1];
            if ((row >= r - 2 && row <= r + 8 && col >= c - 2 && col <= c + 8) ||
                (row >= r - 1 && row <= r + 7 && col >= c - 1 && col <= c + 7) ||
                (row >= r && row <= r + 5 && col >= c && col <= c + 6) ||
                (row >= r + 2 && row <= r + 4 && col >= c + 2 && col <= c + 4)) {
                return true;
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] TEMPLATE = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };

    public void apply(boolean[][] m, int row, int col) {
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                m[row + r][col + c] = TEMPLATE[r][c];
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (m[row + r][col + c] != TEMPLATE[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if ((r < row || r > row + 6 || c < col || c > col + 6) &&
                    r >= 0 && r < 21 && c >= 0 && c < 21) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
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
    private ModuleMatrix matrixUtil = new ModuleMatrix();
    private FinderPattern finderPattern = new FinderPattern();

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        for (int[] pos : ModuleMatrix.FINDER_POSITIONS) {
            if (!finderPattern.validate(m, pos[0], pos[1])) {
                return false;
            }
            for (int[] cell : finderPattern.quietZoneCells(pos[0], pos[1])) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixUtil.dataCellsOrder(21);
        boolean[] bits = new boolean[Math.min(256 * 8, cells.size())]; // Max possible header + checksum + payload
        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int length = bytes[0] & 0xFF;
        if (length > bytes.length - 2) {
            return false;
        }
        byte checksum = 0;
        for (int i = 0; i < length; i++) {
            checksum += bytes[i + 1];
        }
        checksum %= 256;
        return checksum == (bytes[length + 1] & 0xFF);
    }
}

class Detector {
    private BitEncoder encoder = new BitEncoder();
    private ModuleMatrix matrixUtil = new ModuleMatrix();

    public String decode(boolean[][] m) {
        List<int[]> cells = matrixUtil.dataCellsOrder(21);
        boolean[] bits = matrixUtil.readBits(m, 256 * 8); // Max possible header + checksum + payload
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        int length = bytes[0] & 0xFF;
        if (length > bytes.length - 2) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        byte checksum = 0;
        for (int i = 0; i < length; i++) {
            checksum += payload[i];
        }
        checksum %= 256;
        if (checksum != (bytes[length + 1] & 0xFF)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}