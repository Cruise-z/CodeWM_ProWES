import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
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
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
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
                    bytes[i] |= (1 << (7 - j));
                }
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
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][SIZE - 7 + j] = true;
                m[SIZE - 7 + i][j] = true;
            }
        }
        for (int i = 1; i < 6; i++) {
            for (int j = 1; j < 6; j++) {
                m[i][j] = false;
                m[i][SIZE - 6 + j] = false;
                m[SIZE - 6 + i][j] = false;
            }
        }
        for (int i = 2; i < 5; i++) {
            for (int j = 2; j < 5; j++) {
                m[i][j] = true;
                m[i][SIZE - 5 + j] = true;
                m[SIZE - 5 + i][j] = true;
            }
        }
        m[3][3] = false;
        m[3][SIZE - 4] = false;
        m[SIZE - 4][3] = false;
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int x = 0; x < SIZE; x += 14) {
            for (int y = 0; y < SIZE; y += 14) {
                if (x == 14 && y == 14) continue;
                finderPattern.apply(m, y, x);
            }
        }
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

    private boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) ||
               (row < 7 && col > SIZE - 8) ||
               (row > SIZE - 8 && col < 7);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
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
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                m[row + i][col + j] = (i + j) % 2 == 0;
            }
        }
        for (int i = 1; i < SIZE - 1; i++) {
            for (int j = 1; j < SIZE - 1; j++) {
                m[row + i][col + j] = false;
            }
        }
        for (int i = 2; i < SIZE - 2; i++) {
            for (int j = 2; j < SIZE - 2; j++) {
                m[row + i][col + j] = true;
            }
        }
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if ((i + j) % 2 == 0 && m[row + i][col + j] != true) return false;
                if ((i + j) % 2 != 0 && m[row + i][col + j] != false) return false;
            }
        }
        for (int i = 1; i < SIZE - 1; i++) {
            for (int j = 1; j < SIZE - 1; j++) {
                if (m[row + i][col + j] != false) return false;
            }
        }
        for (int i = 2; i < SIZE - 2; i++) {
            for (int j = 2; j < SIZE - 2; j++) {
                if (m[row + i][col + j] != true) return false;
            }
        }
        return m[row + 3][col + 3] == false;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - QUIET_ZONE; i <= row + SIZE + QUIET_ZONE; i++) {
            for (int j = col - QUIET_ZONE; j <= col + SIZE + QUIET_ZONE; j++) {
                if (i >= 0 && i < ModuleMatrix.SIZE && j >= 0 && j < ModuleMatrix.SIZE) {
                    if (!((i >= row && i < row + SIZE) && (j >= col && j < col + SIZE))) {
                        quietZone.add(new int[]{i, j});
                    }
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
    private static final int SIZE = 21;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int x = 0; x < SIZE; x += 14) {
            for (int y = 0; y < SIZE; y += 14) {
                if (x == 14 && y == 14) continue;
                if (!finderPattern.validate(m, y, x)) return false;
            }
        }
        return true;
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        List<int[]> order = moduleMatrix.dataCellsOrder(SIZE);
        int bitCount = order.size();
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) return false;
        byte expectedLength = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = bitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));
        return expectedLength == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    private static final int SIZE = 21;

    public String decode(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        List<int[]> order = moduleMatrix.dataCellsOrder(SIZE);
        int bitCount = order.size();
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) throw new IllegalArgumentException("Invalid payload length");
        byte length = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = bitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));
        if (length != bytes.length - 2 || checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }
        return new String(Arrays.copyOfRange(bytes, 1, bytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
    }
}