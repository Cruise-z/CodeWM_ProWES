import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        try {
            String payload = "HELLO";
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle potential exceptions during encoding, validation, or detection
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(payloadBytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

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
    private static final int CHECKSUM_MODULO = 256;

    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
            checksum %= CHECKSUM_MODULO;
        }
        return (byte) checksum;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + (7 - j)] ? 1 : 0));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i <= 7; i++) {
            for (int j = 0; j <= 7; j++) {
                m[i][j] = true;  // Top-left
                m[i][MATRIX_SIZE - 7 + j] = true;  // Top-right
                m[MATRIX_SIZE - 7 + i][j] = true;  // Bottom-left
            }
        }
        // Create quiet zones around finder patterns
        for (int i = -1; i <= 8; i++) {
            for (int j = -1; j <= 8; j++) {
                if (i >= 0 && i <= 7 && j >= 0 && j <= 7) continue;  // Finder pattern area
                if (i >= 0 && i <= 7 && j >= MATRIX_SIZE - 8 && j <= MATRIX_SIZE - 1) continue;  // Top-right
                if (i >= MATRIX_SIZE - 8 && i <= MATRIX_SIZE - 1 && j >= 0 && j <= 7) continue;  // Bottom-left

                if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                    m[i][j] = false;  // White quiet zone
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);      // Top-left
        finderPattern.apply(m, 0, 14);     // Top-right
        finderPattern.apply(m, 14, 0);     // Bottom-left
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(i, j)) {
                    coordinates.add(new int[]{i, j});
                }
            }
        }
        return coordinates;
    }

    private boolean isReserved(int row, int col) {
        // Check if the cell is part of a finder pattern or quiet zone
        return (row <= 7 && col <= 7) ||  // Top-left
               (row <= 7 && col >= 14) || // Top-right
               (row >= 14 && col <= 7);   // Bottom-left
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = dataCells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = dataCells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int PATTERN_SIZE = 7;
    private static final boolean[][] FINDER_PATTERN = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };

    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                m[row + i][col + j] = FINDER_PATTERN[i][j];
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN_SIZE; i++) {
            for (int j = 0; j < PATTERN_SIZE; j++) {
                if (m[row + i][col + j] != FINDER_PATTERN[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = -1; i <= 8; i++) {
            for (int j = -1; j <= 8; j++) {
                if (i < 0 || i >= PATTERN_SIZE || j < 0 || j >= PATTERN_SIZE) {
                    coordinates.add(new int[]{row + i, col + j});
                }
            }
        }
        return coordinates;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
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
    private static final int HEADER_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, 14) &&
               finderPattern.validate(m, 14, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] headerAndPayloadBits = moduleMatrix.readBits(m, (21 * 21 - 7 * 7 * 3 - 12) / 8 * 8); // Calculate bits without headers and checksum
        byte[] headerAndPayload = new BitEncoder().fromBitsToBytes(headerAndPayloadBits);
        byte expectedLength = headerAndPayload[0];
        byte expectedChecksum = headerAndPayload[expectedLength + HEADER_SIZE];

        byte calculatedChecksum = new BitEncoder().calculateChecksum(Arrays.copyOfRange(headerAndPayload, HEADER_SIZE, HEADER_SIZE + expectedLength));

        return expectedLength + HEADER_SIZE + CHECKSUM_SIZE == headerAndPayload.length &&
               calculatedChecksum == expectedChecksum;
    }
}

class Detector {
    private static final int HEADER_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    String decode(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        Validator validator = new Validator();

        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] headerAndPayloadBits = moduleMatrix.readBits(m, (21 * 21 - 7 * 7 * 3 - 12) / 8 * 8); // Calculate bits without headers and checksum
        byte[] headerAndPayload = new BitEncoder().fromBitsToBytes(headerAndPayloadBits);

        byte payloadLength = headerAndPayload[0];
        byte[] payloadBytes = Arrays.copyOfRange(headerAndPayload, HEADER_SIZE, HEADER_SIZE + payloadLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}