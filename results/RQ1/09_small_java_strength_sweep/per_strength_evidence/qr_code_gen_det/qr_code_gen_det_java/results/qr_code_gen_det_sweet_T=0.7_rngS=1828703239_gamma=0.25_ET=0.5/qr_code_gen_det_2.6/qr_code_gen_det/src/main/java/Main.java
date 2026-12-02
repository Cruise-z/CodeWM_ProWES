
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix, finderPattern);
        moduleMatrix.writeBits(matrix, bits);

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
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes.");
        }
        byte[] header = {(byte) payload.length};
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return concatenate(concatenate(header, payload), new byte[]{checksum});
    }

    private byte[] concatenate(byte[] array1, byte[] array2) {
        byte[] result = Arrays.copyOf(array1, array1.length + array2.length);
        System.arraycopy(array2, 0, result, array1.length, array2.length);
        return result;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - (i % 8));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                m[y][x] = true;
                m[y][MATRIX_SIZE - 1 - x] = true;
                m[MATRIX_SIZE - 1 - y][x] = true;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
        fp.apply(m, 0, 0);
        fp.apply(m, 0, MATRIX_SIZE - 7);
        fp.apply(m, MATRIX_SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > MATRIX_SIZE - 8) || (row > MATRIX_SIZE - 8 && col < 8);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            int[] position = order.get(i);
            m[position[0]][position[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bitCount; i++) {
            int[] position = order.get(i);
            bits[i] = m[position[0]][position[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public static final int PATTERN_SIZE = 7;
    public static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < PATTERN_SIZE; y++) {
            for (int x = 0; x < PATTERN_SIZE; x++) {
                m[row + y][col + x] = (((x + y) % 2 == 0) && ((x <= 1 || x >= 5 || y <= 1 || y >= 5) || (x >= 2 && x <= 4 && y >= 2 && y <= 4)));
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < PATTERN_SIZE; y++) {
            for (int x = 0; x < PATTERN_SIZE; x++) {
                boolean expected = (((x + y) % 2 == 0) && ((x <= 1 || x >= 5 || y <= 1 || y >= 5) || (x >= 2 && x <= 4 && y >= 2 && y <= 4)));
                if (m[row + y][col + x] != expected) {
                    return false;
                }
            }
        }
        for (int y = -QUIET_ZONE_SIZE; y <= PATTERN_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = -QUIET_ZONE_SIZE; x <= PATTERN_SIZE + QUIET_ZONE_SIZE; x++) {
                if ((y < 0 || y >= PATTERN_SIZE || x < 0 || x >= PATTERN_SIZE) && m[row + y][col + x]) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int y = -QUIET_ZONE_SIZE; y <= PATTERN_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = -QUIET_ZONE_SIZE; x <= PATTERN_SIZE + QUIET_ZONE_SIZE; x++) {
                if ((y < 0 || y >= PATTERN_SIZE || x < 0 || x >= PATTERN_SIZE)) {
                    quietZones.add(new int[]{row + y, col + x});
                }
            }
        }
        return quietZones;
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
    private static final int HEADER_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) && fp.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] headerAndChecksumBits = mm.readBits(m, (HEADER_SIZE + CHECKSUM_SIZE) * 8);
        byte[] headerAndChecksum = new BitEncoder().fromBitsToBytes(headerAndChecksumBits);
        int payloadLength = Byte.toUnsignedInt(headerAndChecksum[0]);
        if (payloadLength > 255) {
            return false;
        }
        byte[] payloadBits = mm.readBits(m, (HEADER_SIZE + payloadLength + CHECKSUM_SIZE) * 8);
        byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
        byte expectedChecksum = 0;
        for (int i = HEADER_SIZE; i < HEADER_SIZE + payloadLength; i++) {
            expectedChecksum += payloadBytes[i];
        }
        return headerAndChecksum[HEADER_SIZE + payloadLength] == expectedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        boolean[] allBits = mm.readBits(m, mm.dataCellsOrder(ModuleMatrix.MATRIX_SIZE).size());
        byte[] allBytes = bitEncoder.fromBitsToBytes(allBits);
        int payloadLength = Byte.toUnsignedInt(allBytes[0]);
        byte[] payloadBytes = Arrays.copyOfRange(allBytes, 1, 1 + payloadLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}