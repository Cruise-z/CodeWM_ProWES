import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRender = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);

            // Ensure everything works as expected
            assert isValid;
            assert payload.equals(detectedPayload);
        } catch (IllegalArgumentException e) {
            // Handle exception if necessary
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] packet = bitEncoder.buildPacket(bitEncoder.utf8Bytes(payload));
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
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
        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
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
        int index = 0;
        for (byte b : packet) {
            for (int i = 7; i >= 0; i--) {
                bits[index++] = ((b >> i) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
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
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < FINDER_SIZE; i++) {
            for (int j = 0; j < FINDER_SIZE; j++) {
                m[i][j] = true;
                m[i][MATRIX_SIZE - FINDER_SIZE + j] = true;
                m[MATRIX_SIZE - FINDER_SIZE + i][j] = true;
            }
        }
        for (int i = 0; i < FINDER_SIZE; i++) {
            for (int j = 0; j < QUIET_ZONE; j++) {
                m[i][FINDER_SIZE + j] = false;
                m[FINDER_SIZE + j][i] = false;
                m[i][MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE + j] = false;
                m[MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE + j][i] = false;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, MATRIX_SIZE - FINDER_SIZE);
        finderPattern.apply(m, MATRIX_SIZE - FINDER_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedCell(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        int quietZoneOffset = FINDER_SIZE + QUIET_ZONE;
        return (row < FINDER_SIZE && col < FINDER_SIZE) ||
               (row < FINDER_SIZE && col >= MATRIX_SIZE - FINDER_SIZE) ||
               (row >= MATRIX_SIZE - FINDER_SIZE && col < FINDER_SIZE) ||
               (row < FINDER_SIZE && col >= quietZoneOffset && col < quietZoneOffset + QUIET_ZONE) ||
               (row < FINDER_SIZE && col >= MATRIX_SIZE - quietZoneOffset - QUIET_ZONE && col < MATRIX_SIZE - quietZoneOffset) ||
               (row >= quietZoneOffset && row < quietZoneOffset + QUIET_ZONE && col < FINDER_SIZE) ||
               (row >= MATRIX_SIZE - quietZoneOffset - QUIET_ZONE && row < MATRIX_SIZE - quietZoneOffset && col < FINDER_SIZE);
    }
}

class FinderPattern {
    private static final int OUTER_SQUARE_SIZE = 7;
    private static final int INNER_SQUARE_SIZE = 5;
    private static final int CORE_SQUARE_SIZE = 3;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < OUTER_SQUARE_SIZE; i++) {
            for (int j = 0; j < OUTER_SQUARE_SIZE; j++) {
                m[row + i][col + j] = true;
            }
        }
        for (int i = 1; i <= INNER_SQUARE_SIZE; i++) {
            for (int j = 1; j <= INNER_SQUARE_SIZE; j++) {
                m[row + i][col + j] = false;
            }
        }
        for (int i = 2; i <= CORE_SQUARE_SIZE; i++) {
            for (int j = 2; j <= CORE_SQUARE_SIZE; j++) {
                m[row + i][col + j] = true;
            }
        }
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < OUTER_SQUARE_SIZE; i++) {
            for (int j = 0; j < OUTER_SQUARE_SIZE; j++) {
                boolean expected = (i % 2 == 0) ^ (j % 2 == 0);
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -1; i <= OUTER_SQUARE_SIZE; i++) {
            for (int j = -1; j <= OUTER_SQUARE_SIZE; j++) {
                if ((i < 0 || i >= OUTER_SQUARE_SIZE || j < 0 || j >= OUTER_SQUARE_SIZE) && (i >= -1 && i <= OUTER_SQUARE_SIZE + 1 && j >= -1 && j <= OUTER_SQUARE_SIZE + 1)) {
                    quietZone.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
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
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, MATRIX_SIZE - FINDER_SIZE) &&
               finderPattern.validate(m, MATRIX_SIZE - FINDER_SIZE, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, MATRIX_SIZE - FINDER_SIZE) &&
               checkQuietZone(m, MATRIX_SIZE - FINDER_SIZE, 0);
    }

    private boolean checkQuietZone(boolean[][] m, int row, int col) {
        List<int[]> quietZone = new FinderPattern().quietZoneCells(row, col);
        for (int[] cell : quietZone) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] bits = moduleMatrix.readBits(m, m.length * m.length);
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        int length = Byte.toUnsignedInt(bytes[0]);
        byte checksum = bytes[length + 1];
        byte calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;

        return length <= bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] bits = moduleMatrix.readBits(m, m.length * m.length);
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        int length = Byte.toUnsignedInt(bytes[0]);
        return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}