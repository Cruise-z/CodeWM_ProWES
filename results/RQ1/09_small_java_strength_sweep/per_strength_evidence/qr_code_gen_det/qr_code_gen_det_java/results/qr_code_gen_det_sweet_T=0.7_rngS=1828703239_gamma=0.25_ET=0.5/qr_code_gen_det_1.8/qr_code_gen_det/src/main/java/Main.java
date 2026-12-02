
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
        int length = payload.length;
        byte checksum = computeChecksum(payload);
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
        return packet;
    }

    private byte computeChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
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
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                m[y][x] = true;
                m[y][m.length - 9 + x] = true;
                m[m.length - 9 + y][x] = true;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, m.length - 7);
        fp.apply(m, m.length - 7, 0);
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
        return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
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
    public void apply(boolean[][] m, int row, int col) {
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                m[y][x] = (y - row) % 2 == 0 || (x - col) % 2 == 0;
            }
        }
        for (int y = row + 2; y < row + 5; y++) {
            for (int x = col + 2; x < col + 5; x++) {
                m[y][x] = false;
            }
        }
        m[row + 3][col + 3] = true;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                boolean expected = (y - row) % 2 == 0 || (x - col) % 2 == 0;
                if (y >= row + 2 && y < row + 5 && x >= col + 2 && x < col + 5) {
                    expected = false;
                }
                if (y == row + 3 && x == col + 3) {
                    expected = true;
                }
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
                if (y < row || y > row + 6 || x < col || x > col + 6) {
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, m.length - 7) && fp.validate(m, m.length - 7, 0)
               && checkQuietZone(m, fp.quietZoneCells(0, 0))
               && checkQuietZone(m, fp.quietZoneCells(0, m.length - 7))
               && checkQuietZone(m, fp.quietZoneCells(m.length - 7, 0));
    }

    private boolean checkQuietZone(boolean[][] m, List<int[]> quietZone) {
        for (int[] cell : quietZone) {
            int y = cell[0];
            int x = cell[1];
            if (y >= 0 && y < m.length && x >= 0 && x < m.length && m[y][x]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21);
        byte[] bytes = be.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int headerLength = bytes[0] & 0xFF;
        if (headerLength > bytes.length - 2) {
            return false;
        }
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + headerLength);
        byte expectedChecksum = be.computeChecksum(payload);
        return expectedChecksum == bytes[1 + headerLength];
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21);
        byte[] bytes = be.fromBitsToBytes(bits);
        int headerLength = bytes[0] & 0xFF;
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + headerLength);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}