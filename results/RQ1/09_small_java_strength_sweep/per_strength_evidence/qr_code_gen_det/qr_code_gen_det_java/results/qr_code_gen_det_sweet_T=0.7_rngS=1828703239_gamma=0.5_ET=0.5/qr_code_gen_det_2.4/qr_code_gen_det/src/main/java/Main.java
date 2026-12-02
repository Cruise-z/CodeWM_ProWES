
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
        Validator validator = new Validator();
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedMatrix = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no output
        // System.out.println(renderedMatrix);
        // System.out.println(isValid);
        // System.out.println(detectedPayload);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = computeChecksum(payload);
        return packet;
    }

    private byte computeChecksum(byte[] payload) {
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

    public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
        fp.apply(m, 0, 0); // Top-left
        fp.apply(m, 0, m.length - 7); // Top-right
        fp.apply(m, m.length - 7, 0); // Bottom-left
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
        // Check for finder patterns and quiet zones
        return (row < 8 && col < 8) || (row < 8 && col >= (21 - 8)) || (row >= (21 - 8) && col < 8);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                m[y][x] = (y - row == 0 || y - row == 6 || x - col == 0 || x - col == 6);
            }
        }
        // 5x5 inner white ring
        for (int y = row + 1; y < row + 6; y++) {
            for (int x = col + 1; x < col + 6; x++) {
                m[y][x] = (y - row == 1 || y - row == 5 || x - col == 1 || x - col == 5);
            }
        }
        // 3x3 black core
        for (int y = row + 2; y < row + 5; y++) {
            for (int x = col + 2; x < col + 5; x++) {
                m[y][x] = (y - row == 2 || y - row == 4 || x - col == 2 || x - col == 4);
            }
        }
        // 1x1 white center
        m[row + 3][col + 3] = true;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate 7x7 outer black border
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                if (!((y - row == 0 || y - row == 6 || x - col == 0 || x - col == 6) == m[y][x])) {
                    return false;
                }
            }
        }
        // Validate 5x5 inner white ring
        for (int y = row + 1; y < row + 6; y++) {
            for (int x = col + 1; x < col + 6; x++) {
                if (!((y - row == 1 || y - row == 5 || x - col == 1 || x - col == 5) != m[y][x])) {
                    return false;
                }
            }
        }
        // Validate 3x3 black core
        for (int y = row + 2; y < row + 5; y++) {
            for (int x = col + 2; x < col + 5; x++) {
                if (!((y - row == 2 || y - row == 4 || x - col == 2 || x - col == 4) == m[y][x])) {
                    return false;
                }
            }
        }
        // Validate 1x1 white center
        return m[row + 3][col + 3];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if (y < 0 || y >= 21 || x < 0 || x >= 21 ||
                    (y >= row && y < row + 7 && x >= col && x < col + 7)) {
                    continue;
                }
                quietZone.add(new int[]{y, x});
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
               fp.validate(m, 0, 14) &&
               fp.validate(m, 14, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, 14) &&
               checkQuietZone(m, 14, 0);
    }

    private boolean checkQuietZone(boolean[][] m, int row, int col) {
        FinderPattern fp = new FinderPattern();
        List<int[]> quietZone = fp.quietZoneCells(row, col);
        for (int[] pos : quietZone) {
            if (m[pos[0]][pos[1]]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        List<int[]> order = moduleMatrix.dataCellsOrder(21);
        int headerSize = 8;
        int checksumSize = 8;

        // Read header (length)
        boolean[] headerBits = new boolean[headerSize];
        for (int i = 0; i < headerSize; i++) {
            headerBits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] headerBytes = bitEncoder.fromBitsToBytes(headerBits);
        int payloadLength = headerBytes[0];

        // Calculate expected bit count
        int expectedBitCount = (payloadLength + 2) * 8;
        if (expectedBitCount > order.size() - headerSize - checksumSize) {
            return false;
        }

        // Read payload
        boolean[] payloadBits = new boolean[expectedBitCount - headerSize];
        for (int i = headerSize; i < expectedBitCount; i++) {
            payloadBits[i - headerSize] = m[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] payloadBytes = bitEncoder.fromBitsToBytes(payloadBits);

        // Read checksum
        boolean[] checksumBits = new boolean[checksumSize];
        for (int i = expectedBitCount; i < expectedBitCount + checksumSize; i++) {
            checksumBits[i - expectedBitCount] = m[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] checksumBytes = bitEncoder.fromBitsToBytes(checksumBits);
        byte checksum = checksumBytes[0];

        // Validate checksum
        return computeChecksum(payloadBytes) == checksum;
    }

    private byte computeChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += b & 0xFF;
        }
        return (byte) (sum % 256);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        Validator validator = new Validator();

        if (!validator.checkDimensions(m) || !validator.checkFindersAndQuietZones(m)) {
            throw new IllegalArgumentException("Invalid matrix dimensions or finders");
        }

        List<int[]> order = moduleMatrix.dataCellsOrder(21);
        int headerSize = 8;
        int checksumSize = 8;

        // Read header (length)
        boolean[] headerBits = new boolean[headerSize];
        for (int i = 0; i < headerSize; i++) {
            headerBits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] headerBytes = bitEncoder.fromBitsToBytes(headerBits);
        int payloadLength = headerBytes[0];

        // Calculate expected bit count
        int expectedBitCount = (payloadLength + 2) * 8;
        if (expectedBitCount > order.size() - headerSize - checksumSize) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
        }

        // Read payload
        boolean[] payloadBits = new boolean[expectedBitCount - headerSize];
        for (int i = headerSize; i < expectedBitCount; i++) {
            payloadBits[i - headerSize] = m[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] payloadBytes = bitEncoder.fromBitsToBytes(payloadBits);

        // Read checksum
        boolean[] checksumBits = new boolean[checksumSize];
        for (int i = expectedBitCount; i < expectedBitCount + checksumSize; i++) {
            checksumBits[i - expectedBitCount] = m[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] checksumBytes = bitEncoder.fromBitsToBytes(checksumBits);
        byte checksum = checksumBytes[0];

        // Validate checksum
        if (validator.computeChecksum(payloadBytes) != checksum) {
            throw new IllegalArgumentException("Invalid checksum");
        }

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}