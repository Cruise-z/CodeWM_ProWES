import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        for (int[] position : finderPattern.quietZoneCells(0, 0)) {
            matrix[position[0]][position[1]] = false;
        }
        for (int[] position : finderPattern.quietZoneCells(0, 14)) {
            matrix[position[0]][position[1]] = false;
        }
        for (int[] position : finderPattern.quietZoneCells(14, 0)) {
            matrix[position[0]][position[1]] = false;
        }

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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // This method should be side-effect-free and only used for testing purposes
        assert ascii.equals("...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................\n" +
                            "...............................");
        assert valid;
        assert detectedPayload.equals(payload);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += b & 0xFF;
        }
        return (byte) (sum % 256);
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
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 1 << (7 - j);
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row][col] = true;
                m[row][m.length - 7 + col] = true;
                m[m.length - 7 + row][col] = true;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, m.length - 7);
        finderPattern.apply(m, m.length - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) ||
               (row < 7 && col > 13) ||
               (row > 13 && col < 7);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            int[] position = order.get(i);
            m[position[0]][position[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] position = order.get(i);
            bits[i] = m[position[0]][position[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int r = row; r < row + SIZE; r++) {
            for (int c = col; c < col + SIZE; c++) {
                int distanceFromCenter = Math.max(Math.abs(r - (row + 3)), Math.abs(c - (col + 3)));
                m[r][c] = distanceFromCenter % 2 == 0;
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = row; r < row + SIZE; r++) {
            for (int c = col; c < col + SIZE; c++) {
                int distanceFromCenter = Math.max(Math.abs(r - (row + 3)), Math.abs(c - (col + 3)));
                if (m[r][c] != (distanceFromCenter % 2 == 0)) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE; r++) {
            for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21 && (r < row || r >= row + SIZE || c < col || c >= col + SIZE)) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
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
        return sb.toString().trim();
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, 14) &&
               finderPattern.validate(m, 14, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, 14) &&
               checkQuietZone(m, 14, 0);
    }

    private boolean checkQuietZone(boolean[][] m, int row, int col) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] position : finderPattern.quietZoneCells(row, col)) {
            if (m[position[0]][position[1]]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        boolean[] bits = moduleMatrix.readBits(m, 208);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        byte expectedLength = bytes[0];
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + expectedLength);
        byte expectedChecksum = bytes[1 + expectedLength];

        byte calculatedChecksum = bitEncoder.calculateChecksum(payload);

        return expectedLength == payload.length && expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();

        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] bits = moduleMatrix.readBits(m, 208);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        byte length = bytes[0];
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + length);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}