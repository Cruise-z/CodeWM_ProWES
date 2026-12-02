import java.util.ArrayList;
import java.util.List;

class Main {
    public static final String FIXTURE_PAYLOAD = "HELLO";

    public static void main(String[] args) {
        try {
            boolean[][] matrix = encodeToMatrix(FIXTURE_PAYLOAD);
            String ascii = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String decodedPayload = detectPayload(matrix);
            // Ensure no side-effects; just run the pipeline to demonstrate correctness
        } catch (IllegalArgumentException e) {
            // Expected exception handling
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.getBytes().length > 19) {
            throw new IllegalArgumentException("Payload too large");
        }

        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }
}

class BitEncoder {
    public static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public static byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    public static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    public static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i += 8) {
            for (int j = 0; j < 8; j++) {
                bytes[i / 8] |= (bits[i + j] ? 1 : 0) << (7 - j);
            }
        }
        return bytes;
    }

    private static byte calculateChecksum(byte[] payload) {
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return checksum;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        reserveQuietZone(m, 0, 0);
        reserveQuietZone(m, 0, MATRIX_SIZE - 7);
        reserveQuietZone(m, MATRIX_SIZE - 7, 0);
    }

    public void placeFinderPatterns(boolean[][] m) {
        applyPattern(m, 0, 0);
        applyPattern(m, 0, MATRIX_SIZE - 7);
        applyPattern(m, MATRIX_SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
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

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bitCount) {
            throw new IllegalArgumentException("Insufficient bits available to read");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReserved(int row, int col) {
        return (row >= 0 && row < 7 && col >= 0 && col < 7) || // Top-left finder
               (row >= 0 && row < 7 && col >= MATRIX_SIZE - 7) || // Top-right finder
               (row >= MATRIX_SIZE - 7 && row < MATRIX_SIZE && col >= 0 && col < 7); // Bottom-left finder
    }

    private void reserveQuietZone(boolean[][] m, int row, int col) {
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                    m[i][j] = false;
                }
            }
        }
    }

    private void applyPattern(boolean[][] m, int row, int col) {
        applyPatternBlock(m, row, col, 7, true); // Outer border
        applyPatternBlock(m, row + 1, col + 1, 5, false); // Inner white ring
        applyPatternBlock(m, row + 2, col + 2, 3, true); // Inner black core
        m[row + 3][col + 3] = false; // Center
    }

    private void applyPatternBlock(boolean[][] m, int row, int col, int size, boolean value) {
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                    m[i][j] = value;
                }
            }
        }
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        ModuleMatrix.applyPatternBlock(m, row, col, 7, true); // Outer border
        ModuleMatrix.applyPatternBlock(m, row + 1, col + 1, 5, false); // Inner white ring
        ModuleMatrix.applyPatternBlock(m, row + 2, col + 2, 3, true); // Inner black core
        m[row + 3][col + 3] = false; // Center
    }

    public boolean validate(boolean[][] m, int row, int col) {
        return ModuleMatrix.applyPatternBlockMatches(m, row, col, 7, true) && // Outer border
               ModuleMatrix.applyPatternBlockMatches(m, row + 1, col + 1, 5, false) && // Inner white ring
               ModuleMatrix.applyPatternBlockMatches(m, row + 2, col + 2, 3, true) && // Inner black core
               !m[row + 3][col + 3]; // Center
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if ((i < row || i > row + 6 || j < col || j > col + 6) && 
                    i >= 0 && i < ModuleMatrix.MATRIX_SIZE && 
                    j >= 0 && j < ModuleMatrix.MATRIX_SIZE) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    public static String toAscii(boolean[][] m) {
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
    public static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && 
               checkFindersAndQuietZones(m) && 
               checkHeaderAndChecksum(m);
    }

    public static boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && 
               m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    public static boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && 
               fp.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) && 
               fp.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
    }

    public static boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] headerAndPayloadWithChecksum = mm.readBits(m, 19 * 8 + 16);
        byte length = (byte) BitEncoder.fromBitsToBytes(headerAndPayloadWithChecksum)[0];
        byte expectedChecksum = (byte) BitEncoder.fromBitsToBytes(headerAndPayloadWithChecksum)[length + 1];
        byte actualChecksum = BitEncoder.calculateChecksum(BitEncoder.fromBitsToBytes(headerAndPayloadWithChecksum, 1, length));
        return length <= 19 && expectedChecksum == actualChecksum;
    }
}

class Detector {
    public static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] headerAndPayloadWithChecksum = mm.readBits(m, 19 * 8 + 16);
        byte length = (byte) BitEncoder.fromBitsToBytes(headerAndPayloadWithChecksum)[0];
        byte[] payloadBytes = BitEncoder.fromBitsToBytes(headerAndPayloadWithChecksum, 1, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}