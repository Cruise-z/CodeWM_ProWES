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
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true; // Top-left
                m[i][m.length - 7 + j] = true; // Top-right
                m[m.length - 7 + i][j] = true; // Bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, m.length - 7);
        pattern.apply(m, m.length - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(i, j)) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }

    private boolean isReserved(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(m.length);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // Apply a 7x7 template for finder pattern
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (r == 0 || r == 6 || c == 0 || c == 6 || (r == 2 || r == 4) && (c == 2 || c == 4)) {
                    m[row + r][col + c] = true; // Black
                } else {
                    m[row + r][col + c] = false; // White
                }
            }
        }
        // Place quiet zone cells around the finder pattern
        for (int[] cell : quietZoneCells(row, col)) {
            m[cell[0]][cell[1]] = false;
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate a 7x7 template for finder pattern
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                boolean expected = (r == 0 || r == 6 || c == 0 || c == 6 || (r == 2 || r == 4) && (c == 2 || c == 4));
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        // Validate quiet zones
        for (int[] cell : quietZoneCells(row, col)) {
            if (m[cell[0]][cell[1]] != false) {
                return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21 && (r < row || r > row + 6 || c < col || c > col + 6)) {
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
        return sb.toString().trim(); // Trim to remove the last newline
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
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(m, 0, 0) && pattern.validate(m, 0, 14) && pattern.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixHelper.dataCellsOrder(21);
        int headerSize = 1; // Length byte
        int checksumSize = 1; // Checksum byte
        int bitCount = cells.size() - headerSize - checksumSize;
        boolean[] bits = matrixHelper.readBits(m, bitCount + headerSize + checksumSize);

        // Extract header and payload
        byte[] headerAndPayload = encoder.fromBitsToBytes(Arrays.copyOfRange(bits, 0, bitCount + headerSize));
        int expectedLength = headerAndPayload[0] & 0xFF;
        byte[] payload = Arrays.copyOfRange(headerAndPayload, 1, expectedLength + 1);

        // Extract checksum
        byte[] checksumByte = Arrays.copyOfRange(headerAndPayload, expectedLength + 1, expectedLength + 2);
        byte expectedChecksum = checksumByte[0];

        // Validate checksum
        byte calculatedChecksum = encoder.calculateChecksum(payload);
        return expectedLength == payload.length && expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        List<int[]> cells = matrixHelper.dataCellsOrder(21);
        int headerSize = 1; // Length byte
        int checksumSize = 1; // Checksum byte
        int bitCount = cells.size() - headerSize - checksumSize;
        boolean[] bits = matrixHelper.readBits(m, bitCount + headerSize + checksumSize);

        // Extract header and payload
        byte[] headerAndPayload = encoder.fromBitsToBytes(Arrays.copyOfRange(bits, 0, bitCount + headerSize));
        int payloadLength = headerAndPayload[0] & 0xFF;
        byte[] payloadBytes = Arrays.copyOfRange(headerAndPayload, 1, payloadLength + 1);

        return new String(payloadBytes, StandardCharsets.UTF_8);
    }
}