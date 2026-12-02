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
    private static final int MAX_PAYLOAD_LENGTH = 255; // 255 bytes payload

    byte[] utf8Bytes(String s) {
        byte[] bytes = s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        if (bytes.length > MAX_PAYLOAD_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }
        return bytes;
    }

    byte[] buildPacket(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
            checksum %= 256;
        }

        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = (byte) checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        int index = 0;
        for (byte b : packet) {
            for (int i = 7; i >= 0; i--) {
                bits[index++] = ((b >> i) & 1) == 1;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        int index = 0;
        for (int i = 0; i < bytes.length; i++) {
            byte value = 0;
            for (int j = 0; j < 8; j++) {
                value <<= 1;
                if (bits[index++]) {
                    value |= 1;
                }
            }
            bytes[i] = value;
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        return matrix;
    }

    void reserveFinderZones(boolean[][] m) {
        int quietZone = QUIET_ZONE_SIZE;
        int finderSize = FINDER_SIZE;

        // Top-left
        for (int row = -quietZone; row < finderSize + quietZone; row++) {
            for (int col = -quietZone; col < finderSize + quietZone; col++) {
                if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                    m[row][col] = true;
                }
            }
        }

        // Top-right
        for (int row = -quietZone; row < finderSize + quietZone; row++) {
            for (int col = MATRIX_SIZE - finderSize - quietZone; col < MATRIX_SIZE + quietZone; col++) {
                if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                    m[row][col] = true;
                }
            }
        }

        // Bottom-left
        for (int row = MATRIX_SIZE - finderSize - quietZone; row < MATRIX_SIZE + quietZone; row++) {
            for (int col = -quietZone; col < finderSize + quietZone; col++) {
                if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                    m[row][col] = true;
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, MATRIX_SIZE - FINDER_SIZE);
        finderPattern.apply(m, MATRIX_SIZE - FINDER_SIZE, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> dataCells = new ArrayList<>();
        boolean[][] reserved = new boolean[size][size];
        reserveFinderZones(reserved);

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!reserved[row][col]) {
                    dataCells.add(new int[]{row, col});
                }
            }
        }
        return dataCells;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        int bitIndex = 0;
        for (int[] cell : dataCells) {
            if (bitIndex < bits.length) {
                m[cell[0]][cell[1]] = bits[bitIndex++];
            } else {
                break;
            }
        }
        if (bitIndex < bits.length) {
            throw new IllegalArgumentException("Payload overflow");
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        int bitIndex = 0;
        for (int[] cell : dataCells) {
            if (bitIndex < bitCount) {
                bits[bitIndex++] = m[cell[0]][cell[1]];
            } else {
                break;
            }
        }
        return bits;
    }
}

class FinderPattern {
    private static final int OUTER_BORDER_SIZE = 7;
    private static final int INNER_WHITE_SIZE = 5;
    private static final int INNER_BLACK_CORE_SIZE = 3;
    private static final int CENTER_DOT_SIZE = 1;

    void apply(boolean[][] m, int row, int col) {
        int centerRow = row + 3;
        int centerCol = col + 3;

        // Draw the 7x7 outer border (black)
        for (int r = row; r < row + OUTER_BORDER_SIZE; r++) {
            for (int c = col; c < col + OUTER_BORDER_SIZE; c++) {
                m[r][c] = true;
            }
        }

        // Draw the 5x5 inner white ring
        for (int r = row + 1; r < row + OUTER_BORDER_SIZE - 1; r++) {
            for (int c = col + 1; c < col + OUTER_BORDER_SIZE - 1; c++) {
                m[r][c] = false;
            }
        }

        // Draw the 3x3 black core
        for (int r = centerRow - 1; r <= centerRow + 1; r++) {
            for (int c = centerCol - 1; c <= centerCol + 1; c++) {
                m[r][c] = true;
            }
        }

        // Draw the 1x1 white center dot
        m[centerRow][centerCol] = false;
    }

    boolean validate(boolean[][] m, int row, int col) {
        int centerRow = row + 3;
        int centerCol = col + 3;

        // Validate outer border (black)
        for (int r = row; r < row + OUTER_BORDER_SIZE; r++) {
            for (int c = col; c < col + OUTER_BORDER_SIZE; c++) {
                if (r < row + 1 || r >= row + OUTER_BORDER_SIZE - 1 ||
                    c < col + 1 || c >= col + OUTER_BORDER_SIZE - 1) {
                    if (!m[r][c]) {
                        return false;
                    }
                }
            }
        }

        // Validate inner white ring
        for (int r = row + 1; r < row + OUTER_BORDER_SIZE - 1; r++) {
            for (int c = col + 1; c < col + OUTER_BORDER_SIZE - 1; c++) {
                if (m[r][c]) {
                    return false;
                }
            }
        }

        // Validate black core
        for (int r = centerRow - 1; r <= centerRow + 1; r++) {
            for (int c = centerCol - 1; c <= centerCol + 1; c++) {
                if (!m[r][c]) {
                    return false;
                }
            }
        }

        // Validate white center dot
        return !m[centerRow][centerCol];
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        int quietZoneSize = 1;
        int finderSize = 7;

        // Add quiet zone around the 7x7 finder pattern
        for (int r = row - quietZoneSize; r < row + finderSize + quietZoneSize; r++) {
            for (int c = col - quietZoneSize; c < col + finderSize + quietZoneSize; c++) {
                if (r < row || r >= row + finderSize ||
                    c < col || c >= col + finderSize) {
                    quietZone.add(new int[]{r, c});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder ascii = new StringBuilder();
        for (int row = 0; row < m.length; row++) {
            for (int col = 0; col < m[row].length; col++) {
                ascii.append(m[row][col] ? '#' : '.');
            }
            if (row < m.length - 1) {
                ascii.append('\n');
            }
        }
        return ascii.toString();
    }
}

class Validator {
    private static final int MATRIX_SIZE = 21;

    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, MATRIX_SIZE - FinderPattern.OUTER_BORDER_SIZE) &&
               finderPattern.validate(m, MATRIX_SIZE - FinderPattern.OUTER_BORDER_SIZE, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, MATRIX_SIZE * MATRIX_SIZE);
        byte[] packet = encoder.fromBitsToBytes(bits);

        int expectedLength = packet[0] & 0xFF;
        int expectedChecksum = packet[expectedLength + 1] & 0xFF;
        int actualChecksum = 0;
        for (int i = 0; i < expectedLength; i++) {
            actualChecksum += (packet[i + 1] & 0xFF);
            actualChecksum %= 256;
        }

        return expectedLength <= MAX_PAYLOAD_LENGTH &&
               actualChecksum == expectedChecksum;
    }
}

class Detector {
    private static final int MATRIX_SIZE = 21;

    String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, MATRIX_SIZE * MATRIX_SIZE);
        byte[] packet = encoder.fromBitsToBytes(bits);

        int payloadLength = packet[0] & 0xFF;
        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(packet, 1, payloadBytes, 0, payloadLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}