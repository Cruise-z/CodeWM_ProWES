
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
        boolean isValid = validate(matrix);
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
        return concatenate(header, payload, new byte[]{checksum});
    }

    private byte[] concatenate(byte[]... arrays) {
        int totalLength = Arrays.stream(arrays).mapToInt(arr -> arr.length).sum();
        byte[] result = new byte[totalLength];
        int offset = 0;
        for (byte[] array : arrays) {
            System.arraycopy(array, 0, result, offset, array.length);
            offset += array.length;
        }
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
        if (bits.length % 8 != 0) {
            throw new IllegalArgumentException("Bit array length must be a multiple of 8.");
        }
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
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                m[y][x] = true;
            }
        }
        for (int y = 0; y < 9; y++) {
            for (int x = m.length - 9; x < m.length; x++) {
                m[y][x] = true;
            }
        }
        for (int y = m.length - 9; y < m.length; y++) {
            for (int x = 0; x < 9; x++) {
                m[y][x] = true;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
        fp.apply(m, 0, 0);
        fp.apply(m, 0, m.length - 7);
        fp.apply(m, m.length - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReservedCell(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    private boolean isReservedCell(int x, int y) {
        return (x < 9 && y < 9) || (x < 9 && y >= (21 - 9)) || (x >= (21 - 9) && y < 9);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Too many bits to fit in the matrix.");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[1]][cell[0]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Too many bits requested to read.");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[1]][cell[0]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                m[y][x] = (y == row || y == row + 6 || x == col || x == col + 6 ||
                           (y == row + 1 && x == col + 1) || (y == row + 5 && x == col + 5) ||
                           (y == row + 2 && x == col + 2) || (y == row + 4 && x == col + 4) ||
                           (y == row + 3 && x == col + 3));
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                boolean expected = (y == row || y == row + 6 || x == col || x == col + 6 ||
                                    (y == row + 1 && x == col + 1) || (y == row + 5 && x == col + 5) ||
                                    (y == row + 2 && x == col + 2) || (y == row + 4 && x == col + 4) ||
                                    (y == row + 3 && x == col + 3));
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
                if ((y < row || y > row + 6) || (x < col || x > col + 6)) {
                    quietZone.add(new int[]{x, y});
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
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, m.length - 7) &&
               fp.validate(m, m.length - 7, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        List<int[]> order = mm.dataCellsOrder(m.length);
        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            int[] cell = order.get(i);
            headerBits[i] = m[cell[1]][cell[0]];
        }
        byte header = be.fromBitsToBytes(headerBits)[0];
        if (header < 0 || header > 255) {
            return false;
        }
        int expectedBitCount = (header + 9) * 8;
        if (expectedBitCount > order.size()) {
            return false;
        }
        boolean[] payloadBits = mm.readBits(m, expectedBitCount);
        byte[] payloadBytes = be.fromBitsToBytes(payloadBits);
        byte[] expectedChecksumBits = new boolean[8];
        for (int i = payloadBytes.length - 1; i < payloadBytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                expectedChecksumBits[j] = (payloadBytes[i] & (1 << (7 - j))) != 0;
            }
        }
        byte[] expectedChecksumBytes = be.fromBitsToBytes(expectedChecksumBits);
        byte expectedChecksum = expectedChecksumBytes[0];
        byte actualChecksum = 0;
        for (int i = 0; i < payloadBytes.length - 1; i++) {
            actualChecksum += payloadBytes[i];
        }
        return expectedChecksum == actualChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix.");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        List<int[]> order = mm.dataCellsOrder(m.length);
        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            int[] cell = order.get(i);
            headerBits[i] = m[cell[1]][cell[0]];
        }
        byte header = be.fromBitsToBytes(headerBits)[0];
        if (header < 0 || header > 255) {
            throw new IllegalArgumentException("Invalid header.");
        }
        int expectedBitCount = (header + 9) * 8;
        if (expectedBitCount > order.size()) {
            throw new IllegalArgumentException("Invalid bit count.");
        }
        boolean[] payloadBits = mm.readBits(m, expectedBitCount);
        byte[] payloadBytes = be.fromBitsToBytes(payloadBits);
        return new String(Arrays.copyOfRange(payloadBytes, 0, payloadBytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
    }
}