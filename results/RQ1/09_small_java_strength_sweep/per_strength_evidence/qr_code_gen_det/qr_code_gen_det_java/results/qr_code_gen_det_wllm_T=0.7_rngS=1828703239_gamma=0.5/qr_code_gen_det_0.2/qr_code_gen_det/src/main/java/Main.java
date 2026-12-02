import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String rendered = renderAscii(matrix);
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
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 3; i++) {
            int row = (i == 2) ? MATRIX_SIZE - FINDER_SIZE : 0;
            int col = (i % 2 == 1) ? MATRIX_SIZE - FINDER_SIZE : 0;
            for (int r = row - QUIET_ZONE; r <= row + FINDER_SIZE + QUIET_ZONE - 1; r++) {
                for (int c = col - QUIET_ZONE; c <= col + FINDER_SIZE + QUIET_ZONE - 1; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        m[r][c] = true; // Reserve as white
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, MATRIX_SIZE - FINDER_SIZE);
        fp.apply(m, MATRIX_SIZE - FINDER_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReserved(r, c)) {
                    order.add(new int[]{r, c});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int row, int col) {
        for (int i = 0; i < 3; i++) {
            int fRow = (i == 2) ? MATRIX_SIZE - FINDER_SIZE : 0;
            int fCol = (i % 2 == 1) ? MATRIX_SIZE - FINDER_SIZE : 0;
            if (Math.abs(row - fRow) <= FINDER_SIZE + QUIET_ZONE - 1 &&
                Math.abs(col - fCol) <= FINDER_SIZE + QUIET_ZONE - 1) {
                return true;
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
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
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                int absR = row + r;
                int absC = col + c;
                if (absR >= 0 && absR < m.length && absC >= 0 && absC < m[0].length) {
                    m[absR][absC] = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) ||
                                   (r == 1 || r == SIZE - 2 || c == 1 || c == SIZE - 2) ||
                                   (r == 3 && c == 3);
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                int absR = row + r;
                int absC = col + c;
                if (absR >= 0 && absR < m.length && absC >= 0 && absC < m[0].length) {
                    boolean expected = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) ||
                                      (r == 1 || r == SIZE - 2 || c == 1 || c == SIZE - 2) ||
                                      (r == 3 && c == 3);
                    if (m[absR][absC] != expected) {
                        return false;
                    }
                }
            }
        }
        for (int[] pos : quietZoneCells(row, col)) {
            if (m[pos[0]][pos[1]]) {
                return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE - 1; r++) {
            for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE - 1; c++) {
                if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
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
    private final ModuleMatrix moduleMatrix = new ModuleMatrix();
    private final FinderPattern finderPattern = new FinderPattern();

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE &&
               m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_SIZE) &&
               finderPattern.validate(m, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_SIZE, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        List<int[]> order = matrixModule.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        boolean[] bits = matrixModule.readBits(m, order.size());
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false;
        }
        int length = bytes[0] & 0xFF;
        if (length + 2 > bytes.length) {
            return false;
        }
        byte checksum = 0;
        for (int i = 1; i < length + 1; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;
        return checksum == (bytes[length + 1] & 0xFF);
    }
}

class Detector {
    private final ModuleMatrix moduleMatrix = new ModuleMatrix();
    private final BitEncoder encoder = new BitEncoder();

    public String decode(boolean[][] m) {
        List<int[]> order = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        boolean[] bits = moduleMatrix.readBits(m, order.size());
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid payload");
        }
        int length = bytes[0] & 0xFF;
        if (length + 2 > bytes.length) {
            throw new IllegalArgumentException("Invalid payload length");
        }
        byte checksum = 0;
        for (int i = 1; i < length + 1; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;
        if (checksum != (bytes[length + 1] & 0xFF)) {
            throw new IllegalArgumentException("Checksum mismatch");
        }
        return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}