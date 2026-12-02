import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the main function runs without side effects and returns normally
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixBuilder = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixBuilder.newMatrix(21);
        matrixBuilder.reserveFinderZones(matrix);
        matrixBuilder.placeFinderPatterns(matrix);
        matrixBuilder.writeBits(matrix, bits);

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
                bits[i * 8 + j] = ((packet[i] & (1 << (7 - j))) != 0);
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
    private static final int SIZE = 21;

    public boolean[][] newMatrix(int size) {
        if (size != SIZE) {
            throw new IllegalArgumentException("Matrix size must be 21x21");
        }
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][SIZE - 7 + j] = true;
                m[SIZE - 7 + i][j] = true;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - 7);
        fp.apply(m, SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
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

    private boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= SIZE - 7) || (row >= SIZE - 7 && col < 7);
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean isBlack = (i == 0 || i == 6 || j == 0 || j == 6) ||
                                  (i == 1 || i == 5 || j == 1 || j == 5) ||
                                  (i == 2 || i == 4 || j == 2 || j == 4) ||
                                  (i == 3 && j == 3);
                m[row + i][col + j] = isBlack;
            }
        }
        for (int[] qz : quietZoneCells(row, col)) {
            m[qz[0]][qz[1]] = false;
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) ||
                                   (i == 1 || i == 5 || j == 1 || j == 5) ||
                                   (i == 2 || i == 4 || j == 2 || j == 4) ||
                                   (i == 3 && j == 3);
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        for (int[] qz : quietZoneCells(row, col)) {
            if (m[qz[0]][qz[1]]) {
                return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i < 0 || i > 6 || j < 0 || j > 6) && isValidCell(row + i, col + j)) {
                    quietZones.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZones;
    }

    private boolean isValidCell(int row, int col) {
        return row >= 0 && row < ModuleMatrix.SIZE && col >= 0 && col < ModuleMatrix.SIZE;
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
        return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, ModuleMatrix.SIZE - 7) &&
               fp.validate(m, ModuleMatrix.SIZE - 7, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        List<int[]> order = mm.dataCellsOrder(ModuleMatrix.SIZE);
        int headerLength = 8;
        int checksumLength = 8;
        int bitCount = order.size() - headerLength - checksumLength;
        boolean[] bits = mm.readBits(m, headerLength + bitCount + checksumLength);
        byte length = be.fromBitsToBytes(Arrays.copyOfRange(bits, 0, headerLength))[0];
        byte[] payload = be.fromBitsToBytes(Arrays.copyOfRange(bits, headerLength, headerLength + bitCount));
        byte checksum = be.fromBitsToBytes(Arrays.copyOfRange(bits, headerLength + bitCount, headerLength + bitCount + checksumLength))[0];
        byte calculatedChecksum = 0;
        for (byte b : payload) {
            calculatedChecksum += b;
        }
        return length == payload.length && checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        List<int[]> order = mm.dataCellsOrder(ModuleMatrix.SIZE);
        int headerLength = 8;
        int checksumLength = 8;
        int bitCount = order.size() - headerLength - checksumLength;
        boolean[] bits = mm.readBits(m, headerLength + bitCount + checksumLength);
        byte[] payload = be.fromBitsToBytes(Arrays.copyOfRange(bits, headerLength, headerLength + bitCount));
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}