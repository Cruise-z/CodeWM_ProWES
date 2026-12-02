import java.util.ArrayList;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = (MATRIX_SIZE * MATRIX_SIZE) / 8 - 2; // 2 for header and checksum

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output or IO side effects
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum allowed length.");
        }

        BitEncoder encoder = new BitEncoder();
        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixGenerator = new ModuleMatrix(MATRIX_SIZE);
        boolean[][] matrix = matrixGenerator.newMatrix();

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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        Detector detector = new Detector(matrix);
        return detector.decode();
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = calculateChecksum(payload);
        return packet;
    }

    private byte calculateChecksum(byte[] bytes) {
        int checksum = 0;
        for (byte b : bytes) {
            checksum += (int) (b & 0xFF);
        }
        return (byte) (checksum % 256);
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            int offset = i * 8;
            for (int j = 7; j >= 0; j--) {
                bits[offset + 7 - j] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            int offset = i * 8;
            int value = 0;
            for (int j = 0; j < 8; j++) {
                value |= (bits[offset + j] ? 1 : 0) << (7 - j);
            }
            bytes[i] = (byte) value;
        }
        return bytes;
    }
}

class ModuleMatrix {
    private final int size;
    private final List<int[]> reservedCells;

    ModuleMatrix(int size) {
        this.size = size;
        this.reservedCells = new ArrayList<>();
    }

    boolean[][] newMatrix() {
        boolean[][] matrix = new boolean[size][size];
        return matrix;
    }

    void reserveFinderZones(boolean[][] m) {
        int[] corners = {0, size - 7};
        for (int x : corners) {
            for (int y : corners) {
                for (int i = -1; i <= 7; i++) {
                    for (int j = -1; j <= 7; j++) {
                        if (x + i >= 0 && x + i < size && y + j >= 0 && y + j < size) {
                            reservedCells.add(new int[]{x + i, y + j});
                        }
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        int[] corners = {0, size - 7};
        FinderPattern pattern = new FinderPattern();
        for (int x : corners) {
            for (int y : corners) {
                pattern.apply(m, x, y);
            }
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        boolean[][] reserved = new boolean[size][size];
        for (int[] cell : reservedCells) {
            reserved[cell[0]][cell[1]] = true;
        }

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!reserved[row][col]) {
                    order.add(new int[]{row, col});
                }
            }
        }

        return order;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(size);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds available data cells");
        }

        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(size);
        boolean[] bits = new boolean[bitCount];

        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }

        return bits;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        int[][] template = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = template[i][j] == 1;
            }
        }

        List<int[]> quietZone = quietZoneCells(row, col);
        for (int[] cell : quietZone) {
            if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length) {
                m[cell[0]][cell[1]] = false;
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        int[][] template = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };

        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (m[row + i][col + j] != (template[i][j] == 1)) {
                    return false;
                }
            }
        }

        List<int[]> quietZone = quietZoneCells(row, col);
        for (int[] cell : quietZone) {
            if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length && m[cell[0]][cell[1]]) {
                return false;
            }
        }

        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i < 0 || i >= 7) || (j < 0 || j >= 7)) {
                    cells.add(new int[]{row + i, col + j});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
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
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == Main.MATRIX_SIZE && allRowsSameLength(m, Main.MATRIX_SIZE);
    }

    private boolean allRowsSameLength(boolean[][] m, int expectedLength) {
        for (boolean[] row : m) {
            if (row.length != expectedLength) {
                return false;
            }
        }
        return true;
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        int[] corners = {0, Main.MATRIX_SIZE - 7};
        FinderPattern pattern = new FinderPattern();
        for (int x : corners) {
            for (int y : corners) {
                if (!pattern.validate(m, x, y)) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix(Main.MATRIX_SIZE);
        int bitCount = (Main.MATRIX_SIZE * Main.MATRIX_SIZE) - matrixGenerator.reservedCells.size() - 2;
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);
        int payloadLength = bytes[0] & 0xFF;
        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);
        byte checksum = bytes[payloadLength + 1];

        byte calculatedChecksum = encoder.calculateChecksum(payload);
        return payloadLength <= Main.PAYLOAD_MAX_LENGTH && calculatedChecksum == checksum;
    }
}

class Detector {
    private final boolean[][] matrix;
    private final int matrixSize;

    Detector(boolean[][] matrix) {
        this.matrix = matrix;
        this.matrixSize = matrix.length;
    }

    String decode() {
        ModuleMatrix matrixGenerator = new ModuleMatrix(matrixSize);
        int bitCount = (matrixSize * matrixSize) - matrixGenerator.reservedCells.size() - 2;
        boolean[] bits = matrixGenerator.readBits(matrix, bitCount);
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);
        int payloadLength = bytes[0] & 0xFF;
        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}