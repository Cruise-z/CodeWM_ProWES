import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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
        String payload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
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
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        int byteLength = (bits.length + 7) / 8;
        byte[] bytes = new byte[byteLength];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - (i % 8));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (isInsideFinderPattern(i, j)) {
                    m[i][j] = true;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        applyFinderPattern(m, 0, 0);
        applyFinderPattern(m, 0, 14);
        applyFinderPattern(m, 14, 0);
    }

    private void applyFinderPattern(boolean[][] m, int row, int col) {
        FinderPattern.apply(m, row, col);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isInsideFinderPattern(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space to encode bits");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isInsideFinderPattern(int row, int col) {
        return (row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
               (row >= 0 && row <= 6 && col >= 14 && col <= 20) ||
               (row >= 14 && row <= 20 && col >= 0 && col <= 6);
    }
}

class FinderPattern {
    public static void apply(boolean[][] m, int row, int col) {
        // Apply the 7x7 outer black border
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                m[i][j] = true;
            }
        }

        // Apply the 5x5 inner white ring
        for (int i = row + 1; i < row + 6; i++) {
            for (int j = col + 1; j < col + 6; j++) {
                m[i][j] = false;
            }
        }

        // Apply the 3x3 black core
        for (int i = row + 2; i < row + 5; i++) {
            for (int j = col + 2; j < col + 5; j++) {
                m[i][j] = true;
            }
        }

        // Apply the 1x1 white center
        m[row + 3][col + 3] = false;

        // Apply the 1-cell white quiet zone
        for (int i = row - 1; i <= row + 7; i++) {
            m[i][col - 1] = false;
            m[i][col + 7] = false;
        }
        for (int j = col - 1; j <= col + 7; j++) {
            m[row - 1][j] = false;
            m[row + 7][j] = false;
        }
    }

    public static boolean validate(boolean[][] m, int row, int col) {
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                boolean bit = ((i >= row + 1 && i <= row + 5 && j >= col + 1 && j <= col + 5) ||
                               (i >= row + 2 && i <= row + 4 && j >= col + 2 && j <= col + 4) ||
                               (i == row + 3 && j == col + 3));
                if (m[i][j] != bit) {
                    return false;
                }
            }
        }
        return true;
    }

    public static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = row - 1; i <= row + 7; i++) {
            if (i >= 0 && i < ModuleMatrix.SIZE) {
                for (int j = col - 1; j <= col + 7; j++) {
                    if (j >= 0 && j < ModuleMatrix.SIZE) {
                        quietZones.add(new int[]{i, j});
                    }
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
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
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
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, 14) &&
               FinderPattern.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 21 * 21);
        byte[] dataBytes = encoder.fromBitsToBytes(bits);

        int expectedLength = Byte.toUnsignedInt(dataBytes[0]);
        if (dataBytes.length < expectedLength + 2) {
            return false;
        }

        byte checksum = 0;
        for (int i = 1; i < expectedLength + 1; i++) {
            checksum += dataBytes[i];
        }
        checksum %= 256;

        return checksum == Byte.toUnsignedInt(dataBytes[expectedLength + 1]);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 21 * 21);
        byte[] dataBytes = encoder.fromBitsToBytes(bits);

        int expectedLength = Byte.toUnsignedInt(dataBytes[0]);
        if (dataBytes.length < expectedLength + 2) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        byte checksum = 0;
        for (int i = 1; i < expectedLength + 1; i++) {
            checksum += dataBytes[i];
        }
        checksum %= 256;

        if (checksum != Byte.toUnsignedInt(dataBytes[expectedLength + 1])) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        return new String(dataBytes, 1, expectedLength, java.nio.charset.StandardCharsets.UTF_8);
    }
}