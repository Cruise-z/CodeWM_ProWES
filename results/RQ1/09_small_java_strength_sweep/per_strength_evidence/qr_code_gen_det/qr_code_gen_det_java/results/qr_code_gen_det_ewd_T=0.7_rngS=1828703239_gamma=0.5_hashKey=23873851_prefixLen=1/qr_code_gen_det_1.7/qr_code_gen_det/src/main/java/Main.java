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
                    value |= 0x01;
                }
            }
            bytes[i] = value;
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;
    private static final int[] FINDER_POSITIONS = {0, 7, 14};

    boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrix[i][j] = false;
            }
        }
        return matrix;
    }

    void reserveFinderZones(boolean[][] m) {
        for (int pos : FINDER_POSITIONS) {
            for (int i = pos - 1; i <= pos + 7; i++) {
                for (int j = pos - 1; j <= pos + 7; j++) {
                    if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                        m[i][j] = true;
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int pos : FINDER_POSITIONS) {
            if (pos == FINDER_POSITIONS[FINDER_POSITIONS.length - 1]) {
                // Bottom left, don't place the top-right quiet zone
                finderPattern.apply(m, pos, pos, false);
            } else {
                finderPattern.apply(m, pos, pos, true);
            }
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        boolean[][] reserved = new boolean[size][size];
        reserveFinderZones(reserved);

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!reserved[row][col]) {
                    cells.add(new int[]{row, col});
                }
            }
        }
        return cells;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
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
    private static final int QUIET_ZONE = 1;

    void apply(boolean[][] m, int row, int col, boolean placeQuietZone) {
        // Draw the 7x7 finder pattern
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean color = ((i % 2) == 0) ^ ((j % 2) == 0);
                if (row + i < m.length && col + j < m[row].length) {
                    m[row + i][col + j] = color;
                }
            }
        }

        // Draw the quiet zone around the finder pattern
        if (placeQuietZone) {
            List<int[]> quietZoneCells = quietZoneCells(row, col);
            for (int[] cell : quietZoneCells) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m[cell[0]].length) {
                    m[cell[0]][cell[1]] = false;
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        // Validate the 7x7 finder pattern and quiet zone
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean color = ((i % 2) == 0) ^ ((j % 2) == 0);
                if (row + i < m.length && col + j < m[row].length && m[row + i][col + j] != color) {
                    return false;
                }
            }
        }

        // Validate quiet zone around the finder pattern
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] cell : quietZoneCells) {
            if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m[cell[0]].length && m[cell[0]][cell[1]]) {
                return false;
            }
        }

        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = row - QUIET_ZONE - 1; i <= row + SIZE + QUIET_ZONE; i++) {
            for (int j = col - QUIET_ZONE - 1; j <= col + SIZE + QUIET_ZONE; j++) {
                cells.add(new int[]{i, j});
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
    private static final int MATRIX_SIZE = 21;
    private static final int[] FINDER_POSITIONS = {0, 7, 14};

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
        for (int pos : FINDER_POSITIONS) {
            if (pos == FINDER_POSITIONS[FINDER_POSITIONS.length - 1]) {
                // Bottom left, don't check the top-right quiet zone
                if (!finderPattern.validate(m, pos, pos, false)) {
                    return false;
                }
            } else {
                if (!finderPattern.validate(m, pos, pos, true)) {
                    return false;
                }
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
        int headerLength = 8; // 1 byte for header
        int checksumLength = 8; // 1 byte for checksum

        if (cells.size() < headerLength + checksumLength) {
            return false;
        }

        boolean[] headerBits = new boolean[headerLength];
        boolean[] checksumBits = new boolean[checksumLength];
        for (int i = 0; i < headerLength; i++) {
            int[] cell = cells.get(i);
            headerBits[i] = m[cell[0]][cell[1]];
        }

        int payloadLength = encoder.fromBitsToBytes(headerBits)[0] & 0xFF;
        int bitCount = (1 + payloadLength + 1) * 8;

        if (cells.size() < bitCount) {
            return false;
        }

        boolean[] allBits = matrixGenerator.readBits(m, bitCount);
        boolean[] payloadBits = new boolean[payloadLength * 8];
        System.arraycopy(allBits, headerLength, payloadBits, 0, payloadBits.length);
        System.arraycopy(allBits, bitCount - checksumLength, checksumBits, 0, checksumBits.length);

        byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
        byte[] checksumBytes = encoder.fromBitsToBytes(checksumBits);
        byte calculatedChecksum = 0;
        for (byte b : payloadBytes) {
            calculatedChecksum += (b & 0xFF);
            calculatedChecksum %= 256;
        }

        return calculatedChecksum == (checksumBytes[0] & 0xFF);
    }
}

class Detector {
    private static final int MATRIX_SIZE = 21;

    String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);

        int bitCount = matrixGenerator.dataCellsOrder(MATRIX_SIZE).size();
        boolean[] allBits = matrixGenerator.readBits(m, bitCount);

        int headerLength = 8; // 1 byte for header
        boolean[] headerBits = new boolean[headerLength];
        System.arraycopy(allBits, 0, headerBits, 0, headerBits.length);

        byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
        int payloadLength = headerBytes[0] & 0xFF;

        boolean[] payloadBits = new boolean[payloadLength * 8];
        System.arraycopy(allBits, headerLength, payloadBits, 0, payloadBits.length);

        byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}