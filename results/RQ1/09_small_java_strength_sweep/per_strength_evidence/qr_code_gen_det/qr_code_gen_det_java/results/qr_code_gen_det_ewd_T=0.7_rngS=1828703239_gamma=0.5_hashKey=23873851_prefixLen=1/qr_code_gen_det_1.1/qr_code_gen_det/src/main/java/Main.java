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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    private static final int MAX_PAYLOAD_LENGTH = 255; // 1 byte for length

    byte[] utf8Bytes(String s) {
        byte[] bytes = s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        if (bytes.length > MAX_PAYLOAD_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }
        return bytes;
    }

    byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = computeChecksum(payload);
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = (byte) checksum;
        return packet;
    }

    private int computeChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
        }
        return checksum % 256;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] & (1 << (7 - j))) != 0);
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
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
    private static final int FINDERS_COUNT = 3;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int[][] FINDER_POSITIONS = {{0, 0}, {0, 14}, {14, 0}};

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int[] position : FINDER_POSITIONS) {
            int row = position[0];
            int col = position[1];
            for (int r = row - QUIET_ZONE_SIZE; r <= row + 7 + QUIET_ZONE_SIZE; r++) {
                for (int c = col - QUIET_ZONE_SIZE; c <= col + 7 + QUIET_ZONE_SIZE; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        m[r][c] = true; // Mark reserved
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] position : FINDER_POSITIONS) {
            finderPattern.apply(m, position[0], position[1]);
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReservedCell(r, c)) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
    }

    private boolean isReservedCell(int row, int col) {
        for (int[] pos : FINDER_POSITIONS) {
            int r = pos[0];
            int c = pos[1];
            if (row >= r - QUIET_ZONE_SIZE && row <= r + 7 + QUIET_ZONE_SIZE &&
                col >= c - QUIET_ZONE_SIZE && col <= c + 7 + QUIET_ZONE_SIZE) {
                return true;
            }
        }
        return false;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        if (cells.size() < bits.length) {
            throw new IllegalArgumentException("Not enough space in matrix for the payload");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    void apply(boolean[][] m, int row, int col) {
        // Draw the 7x7 finder pattern
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                m[row + r][col + c] = !((r == 0 || r == 6 || c == 0 || c == 6) ^ (r == 1 || r == 5 || c == 1 || c == 5));
            }
        }
        // Center dot
        m[row + 3][col + 3] = true;
    }

    boolean validate(boolean[][] m, int row, int col) {
        // Validate the 7x7 finder pattern
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                boolean expected = !((r == 0 || r == 6 || c == 0 || c == 6) ^ (r == 1 || r == 5 || c == 1 || c == 5));
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        // Validate center dot
        return m[row + 3][col + 3];
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7 + 1; r++) {
            for (int c = col - 1; c <= col + 7 + 1; c++) {
                if (r < row || r > row + 7 || c < col || c > col + 7) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < m.length; r++) {
            for (int c = 0; c < m[r].length; c++) {
                sb.append(m[r][c] ? '#' : '.');
            }
            if (r < m.length - 1) {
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

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : ModuleMatrix.FINDER_POSITIONS) {
            if (!finderPattern.validate(m, pos[0], pos[1])) {
                return false;
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixGenerator.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitCount = encoder.buildPacket(new byte[0]).length * 8; // Assume max length
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int length = bytes[0] & 0xFF;
        int checksum = bytes[bytes.length - 1] & 0xFF;
        int calculatedChecksum = encoder.computeChecksum(java.util.Arrays.copyOfRange(bytes, 1, bytes.length - 1));
        return length == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixGenerator.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int bitCount = encoder.buildPacket(new byte[0]).length * 8; // Assume max length
        boolean[] bits = matrixGenerator.readBits(m, bitCount);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        return new String(java.util.Arrays.copyOfRange(bytes, 1, 1 + length), java.nio.charset.StandardCharsets.UTF_8);
    }
}