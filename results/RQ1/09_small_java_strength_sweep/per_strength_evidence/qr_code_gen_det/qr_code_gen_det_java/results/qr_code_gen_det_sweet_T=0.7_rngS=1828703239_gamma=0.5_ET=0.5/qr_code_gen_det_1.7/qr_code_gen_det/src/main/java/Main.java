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

        // This method should be side-effect-free and only serve as a test harness
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = (byte) checksum;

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
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row][col] = true;
                m[row][m.length - 7 + col] = true;
                m[m.length - 7 + row][col] = true;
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
        return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] position = order.get(i);
            m[position[0]][position[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < bitCount; i++) {
            int[] position = order.get(i);
            bits[i] = m[position[0]][position[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (((r - row) % 2 == 0 && (c - col) % 2 == 0) || ((r - row) % 2 != 0 && (c - col) % 2 != 0)) {
                    m[r][c] = true;
                } else {
                    m[r][c] = false;
                }
            }
        }
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (((r - row) % 2 == 0 && (c - col) % 2 == 0) || ((r - row) % 2 != 0 && (c - col) % 2 != 0)) {
                    if (!m[r][c]) {
                        return false;
                    }
                } else {
                    if (m[r][c]) {
                        return false;
                    }
                }
            }
        }
        return m[row + 3][col + 3] == false;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21 && (r < row || r > row + 6 || c < col || c > col + 6)) {
                    quietZone.add(new int[]{r, c});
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
        return sb.toString().trim();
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
        return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0) &&
               checkQuietZone(m, fp.quietZoneCells(0, 0)) &&
               checkQuietZone(m, fp.quietZoneCells(0, 14)) &&
               checkQuietZone(m, fp.quietZoneCells(14, 0));
    }

    private boolean checkQuietZone(boolean[][] m, List<int[]> quietZone) {
        for (int[] cell : quietZone) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21 - 63); // 21*21 total - 63 reserved
        byte[] bytes = be.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false;
        }
        int length = bytes[0] & 0xFF;
        int expectedChecksum = bytes[length + 1] & 0xFF;
        int actualChecksum = 0;
        for (int i = 1; i <= length; i++) {
            actualChecksum += bytes[i];
        }
        actualChecksum %= 256;

        return length == bytes.length - 2 && expectedChecksum == actualChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator v = new Validator();
        if (!v.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21 - 63); // 21*21 total - 63 reserved
        byte[] bytes = be.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}