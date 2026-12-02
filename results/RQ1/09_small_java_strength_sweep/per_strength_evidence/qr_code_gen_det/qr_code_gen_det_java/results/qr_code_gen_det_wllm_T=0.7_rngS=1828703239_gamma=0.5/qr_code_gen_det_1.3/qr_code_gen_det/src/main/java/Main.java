import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] packet = encoder.buildPacket(encoder.utf8Bytes(payload));
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixHelper = new ModuleMatrix();
        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        matrixHelper.writeBits(matrix, bits);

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

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 253) {
            throw new IllegalArgumentException("Payload exceeds maximum length.");
        }
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
        return packet;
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
                bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                m[y][x] = true;  // Top-left corner
                m[y][MATRIX_SIZE - 7 + x] = true;  // Top-right corner
                m[MATRIX_SIZE - 7 + y][x] = true;  // Bottom-left corner
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, MATRIX_SIZE - 7);
        pattern.apply(m, MATRIX_SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow.");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReserved(int x, int y) {
        return (x < 8 && y < 8) || (x < 8 && y >= MATRIX_SIZE - 8) || (x >= MATRIX_SIZE - 8 && y < 8);
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        for (int y = row; y < row + SIZE; y++) {
            for (int x = col; x < col + SIZE; x++) {
                m[y][x] = ((y - row == 0 || y - row == 6 || x - col == 0 || x - col == 6) ||
                           (y - row == 1 || y - row == 5 || x - col == 1 || x - col == 5) ||
                           (y - row == 2 || y - row == 4 || x - col == 2 || x - col == 4) ||
                           (y - row == 3 && x - col == 3));
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = row; y < row + SIZE; y++) {
            for (int x = col; x < col + SIZE; x++) {
                boolean expected = ((y - row == 0 || y - row == 6 || x - col == 0 || x - col == 6) ||
                                    (y - row == 1 || y - row == 5 || x - col == 1 || x - col == 5) ||
                                    (y - row == 2 || y - row == 4 || x - col == 2 || x - col == 4) ||
                                    (y - row == 3 && x - col == 3));
                if (m[y][x] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if ((y < row || y > row + 6 || x < col || x > col + 6)) {
                    quietZone.add(new int[]{y, x});
                }
            }
        }
        return quietZone;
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
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(m, 0, 0) &&
               pattern.validate(m, 0, 21 - 7) &&
               pattern.validate(m, 21 - 7, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, 21 - 7) &&
               checkQuietZone(m, 21 - 7, 0);
    }

    private boolean checkQuietZone(boolean[][] m, int row, int col) {
        FinderPattern pattern = new FinderPattern();
        for (int[] pos : pattern.quietZoneCells(row, col)) {
            if (pos[0] >= 0 && pos[0] < 21 && pos[1] >= 0 && pos[1] < 21) {
                if (m[pos[0]][pos[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixHelper.readBits(m, 256);
        byte[] packet = encoder.fromBitsToBytes(bits);
        if (packet.length < 2) {
            return false;
        }
        byte length = packet[0];
        byte checksum = packet[length + 1];
        byte calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += packet[i];
        }
        calculatedChecksum %= 256;
        return length == packet.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix.");
        }
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixHelper.readBits(m, 256);
        byte[] packet = encoder.fromBitsToBytes(bits);
        byte length = packet[0];
        return new String(Arrays.copyOfRange(packet, 1, 1 + length), StandardCharsets.UTF_8);
    }
}