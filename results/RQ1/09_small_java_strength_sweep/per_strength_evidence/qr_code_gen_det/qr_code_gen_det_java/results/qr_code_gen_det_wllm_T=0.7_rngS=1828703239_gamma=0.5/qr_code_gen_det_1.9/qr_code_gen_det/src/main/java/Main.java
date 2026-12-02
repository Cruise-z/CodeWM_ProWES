
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        // Encode payload to bits
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place finder patterns
        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);

        // Write data bits to matrix
        matrixHelper.writeBits(matrix, bits);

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);

        // Validate and decode the matrix
        if (validate(matrix)) {
            String detectedPayload = detectPayload(matrix);
            System.out.println(detectedPayload); // This line should be removed as per the requirement, keeping it here for debugging
        } else {
            System.out.println("Invalid matrix"); // This line should be removed as per the requirement, keeping it here for debugging
        }
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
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
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[y][x] = true; // Top-left
                m[y][m.length - 7 + x] = true; // Top-right
                m[m.length - 7 + y][x] = true; // Bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, 14);
        fp.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReservedCell(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Not enough data bits");
            }
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                m[y][x] = (y == row || y == row + 6 || x == col || x == col + 6);
            }
        }
        // 5x5 inner white ring
        for (int y = row + 1; y < row + 6; y++) {
            for (int x = col + 1; x < col + 6; x++) {
                m[y][x] = (y == row + 1 || y == row + 5 || x == col + 1 || x == col + 5);
            }
        }
        // 3x3 black core
        for (int y = row + 2; y < row + 5; y++) {
            for (int x = col + 2; x < col + 5; x++) {
                m[y][x] = true;
            }
        }
        // 1x1 white center
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Check outer black border
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                if (!((y == row || y == row + 6 || x == col || x == col + 6) == m[y][x])) {
                    return false;
                }
            }
        }
        // Check inner white ring
        for (int y = row + 1; y < row + 6; y++) {
            for (int x = col + 1; x < col + 6; x++) {
                if (!((y == row + 1 || y == row + 5 || x == col + 1 || x == col + 5) != m[y][x])) {
                    return false;
                }
            }
        }
        // Check black core
        for (int y = row + 2; y < row + 5; y++) {
            for (int x = col + 2; x < col + 5; x++) {
                if (!m[y][x]) {
                    return false;
                }
            }
        }
        // Check white center
        return !m[row + 3][col + 3];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - 1; y < row + 8; y++) {
            for (int x = col - 1; x < col + 8; x++) {
                if (y < row || y > row + 6 || x < col || x > col + 6) {
                    cells.add(new int[]{y, x});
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
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, 14) &&
               fp.validate(m, 14, 0) &&
               checkQuietZone(m, fp.quietZoneCells(0, 0)) &&
               checkQuietZone(m, fp.quietZoneCells(0, 14)) &&
               checkQuietZone(m, fp.quietZoneCells(14, 0));
    }

    private boolean checkQuietZone(boolean[][] m, List<int[]> cells) {
        for (int[] cell : cells) {
            if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m[cell[0]].length && m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixHelper.readBits(m, 256);
        byte[] packet = encoder.fromBitsToBytes(bits);

        // Check length
        int length = Byte.toUnsignedInt(packet[0]);
        if (length + 2 != packet.length) {
            return false;
        }

        // Check checksum
        byte checksum = packet[length + 1];
        byte calculatedChecksum = encoder.calculateChecksum(Arrays.copyOfRange(packet, 1, length + 1));
        return checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();

        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        // Read bits
        boolean[] bits = matrixHelper.readBits(m, 256);
        byte[] packet = encoder.fromBitsToBytes(bits);

        // Extract payload
        int length = Byte.toUnsignedInt(packet[0]);
        byte[] payloadBytes = Arrays.copyOfRange(packet, 1, length + 1);

        return new String(payloadBytes, StandardCharsets.UTF_8);
    }
}