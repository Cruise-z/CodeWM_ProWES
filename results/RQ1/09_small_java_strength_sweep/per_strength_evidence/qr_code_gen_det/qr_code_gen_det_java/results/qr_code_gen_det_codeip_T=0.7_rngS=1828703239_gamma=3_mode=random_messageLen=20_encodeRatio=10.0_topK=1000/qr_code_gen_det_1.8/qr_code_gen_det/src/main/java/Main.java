import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        String fixture = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(fixture);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle potential exceptions during encoding, validation, or detection
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return Detector.decode(matrix);
    }
}

class BitEncoder {
    private static final int MAX_PAYLOAD_SIZE = 18; // 21x21 - 3 finders - 8 bytes header/checksum

    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        if (payload.length > MAX_PAYLOAD_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum size.");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = calculateChecksum(payload);
        return packet;
    }

    private static byte calculateChecksum(byte[] payload) {
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return checksum;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bytes[i] |= (bits[i * 8 + (7 - j)] ? 1 : 0) << j;
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i <= 7; i++) {
            for (int j = 0; j <= 7; j++) {
                m[i][j] = true;
                m[i][MATRIX_SIZE - 7 + j] = true;
                m[MATRIX_SIZE - 7 + i][j] = true;
            }
        }
        clearQuietZones(m);
    }

    private static void clearQuietZones(boolean[][] m) {
        for (int i = 0; i <= 7; i++) {
            m[i][7] = false;
            m[7][i] = false;
            m[13][i] = false;
            m[i][13] = false;
            m[13][13] = false;
            m[13][7] = false;
            m[7][13] = false;
        }
        m[8][8] = false;
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, MATRIX_SIZE - 7);
        FinderPattern.apply(m, MATRIX_SIZE - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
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

    private static boolean isReserved(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > MATRIX_SIZE - 8) || (row > MATRIX_SIZE - 8 && col < 8);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            if (i >= coordinates.size()) {
                throw new IllegalArgumentException("Payload overflow.");
            }
            int[] pos = coordinates.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bitCount; i++) {
            if (i >= coordinates.size()) {
                throw new IllegalArgumentException("Attempt to read beyond data area.");
            }
            int[] pos = coordinates.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] FINDER_PATTERN = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };

    static void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < FINDER_PATTERN.length; i++) {
            for (int j = 0; j < FINDER_PATTERN[0].length; j++) {
                m[row + i][col + j] = FINDER_PATTERN[i][j];
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < FINDER_PATTERN.length; i++) {
            for (int j = 0; j < FINDER_PATTERN[0].length; j++) {
                if (m[row + i][col + j] != FINDER_PATTERN[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (!((i >= 0 && i < 7) && (j >= 0 && j < 7))) {
                    coordinates.add(new int[]{row + i, col + j});
                }
            }
        }
        return coordinates;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().trim();
    }
}

class Validator {
    private static final int HEADER_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    private static boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE &&
               Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    private static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
               FinderPattern.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0) &&
               isQuietZoneClear(m, 0, 0) &&
               isQuietZoneClear(m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
               isQuietZoneClear(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
    }

    private static boolean isQuietZoneClear(boolean[][] m, int row, int col) {
        for (int[] pos : FinderPattern.quietZoneCells(row, col)) {
            if (pos[0] >= 0 && pos[0] < ModuleMatrix.MATRIX_SIZE && pos[1] >= 0 && pos[1] < ModuleMatrix.MATRIX_SIZE) {
                if (m[pos[0]][pos[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, HEADER_SIZE * 8 + CHECKSUM_SIZE * 8 + BitEncoder.MAX_PAYLOAD_SIZE * 8);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int payloadLength = Byte.toUnsignedInt(bytes[0]);
        byte checksum = bytes[payloadLength + HEADER_SIZE];
        byte calculatedChecksum = BitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, HEADER_SIZE, HEADER_SIZE + payloadLength));

        return payloadLength == bytes.length - HEADER_SIZE - CHECKSUM_SIZE &&
               calculatedChecksum == Byte.toUnsignedInt(checksum);
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix.");
        }

        boolean[] bits = ModuleMatrix.readBits(m, HEADER_SIZE * 8 + CHECKSUM_SIZE * 8 + BitEncoder.MAX_PAYLOAD_SIZE * 8);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int payloadLength = Byte.toUnsignedInt(bytes[0]);

        byte[] payloadBytes = Arrays.copyOfRange(bytes, HEADER_SIZE, HEADER_SIZE + payloadLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}