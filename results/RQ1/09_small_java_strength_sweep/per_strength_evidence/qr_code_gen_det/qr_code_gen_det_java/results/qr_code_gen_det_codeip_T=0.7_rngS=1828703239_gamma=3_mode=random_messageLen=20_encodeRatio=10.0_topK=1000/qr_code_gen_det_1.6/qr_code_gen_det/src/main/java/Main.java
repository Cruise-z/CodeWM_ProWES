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
    private static final int MAX_PAYLOAD_LENGTH = 19; // 21*21 - 3 finders - 8 header/checksum

    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        if (payload.length > MAX_PAYLOAD_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }
        byte lengthByte = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = lengthByte;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    private static byte calculateChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return (byte) (checksum % 256);
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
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
                m[i][j] = true; // Top-left finder
                m[i][MATRIX_SIZE - 7 + j] = true; // Top-right finder
                m[MATRIX_SIZE - 7 + i][j] = true; // Bottom-left finder
            }
        }
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                m[i][j] = false; // Top-left finder inner white
                m[i][MATRIX_SIZE - 7 + j] = false; // Top-right finder inner white
                m[MATRIX_SIZE - 7 + i][j] = false; // Bottom-left finder inner white
            }
        }
        for (int i = 2; i <= 4; i++) {
            for (int j = 2; j <= 4; j++) {
                m[i][j] = true; // Top-left finder inner black
                m[i][MATRIX_SIZE - 7 + j] = true; // Top-right finder inner black
                m[MATRIX_SIZE - 7 + i][j] = true; // Bottom-left finder inner black
            }
        }
        m[3][3] = false; // Top-left finder inner white center
        m[3][MATRIX_SIZE - 7 + 3] = false; // Top-right finder inner white center
        m[MATRIX_SIZE - 7 + 3][3] = false; // Bottom-left finder inner white center
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0); // Top-left finder
        FinderPattern.apply(m, 0, MATRIX_SIZE - 7); // Top-right finder
        FinderPattern.apply(m, MATRIX_SIZE - 7, 0); // Bottom-left finder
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
        return (row <= 7 && col <= 7) || // Top-left finder
               (row <= 7 && col >= MATRIX_SIZE - 7) || // Top-right finder
               (row >= MATRIX_SIZE - 7 && col <= 7); // Bottom-left finder
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            int[] coordinate = coordinates.get(i);
            m[coordinate[0]][coordinate[1]] = bits[i];
        }
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("More bits than available data cells");
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coordinate = coordinates.get(i);
            bits[i] = m[coordinate[0]][coordinate[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    static void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean value = (i % 2 == 0) ^ (j % 2 == 0);
                m[row + i][col + j] = value;
            }
        }
        for (int i = -QUIET_ZONE_SIZE; i <= SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= SIZE + QUIET_ZONE_SIZE; j++) {
                if (i < 0 || i >= SIZE || j < 0 || j >= SIZE) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean value = (i % 2 == 0) ^ (j % 2 == 0);
                if (m[row + i][col + j] != value) {
                    return false;
                }
            }
        }
        for (int i = -QUIET_ZONE_SIZE; i <= SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= SIZE + QUIET_ZONE_SIZE; j++) {
                if (i < 0 || i >= SIZE || j < 0 || j >= SIZE) {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -QUIET_ZONE_SIZE; i <= SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= SIZE + QUIET_ZONE_SIZE; j++) {
                if (i < 0 || i >= SIZE || j < 0 || j >= SIZE) {
                    quietZone.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZone;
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
        return sb.toString();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    private static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    private static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, 14) &&
               FinderPattern.validate(m, 14, 0);
    }

    private static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        byte lengthByte = bytes[0];
        byte expectedChecksum = bytes[lengthByte + 1];
        byte calculatedChecksum = BitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, lengthByte + 1));
        return lengthByte <= 19 && expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        byte lengthByte = bytes[0];
        return new String(Arrays.copyOfRange(bytes, 1, lengthByte + 1), java.nio.charset.StandardCharsets.UTF_8);
    }
}