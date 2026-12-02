import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixGenerator = new ModuleMatrix();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixGenerator.newMatrix(21);
        matrixGenerator.reserveFinderZones(matrix);
        matrixGenerator.placeFinderPatterns(matrix);
        matrixGenerator.writeBits(matrix, bits);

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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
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
        int length = payload.length;
        if (length > 253) { // 255 - 1 (header) - 1 (checksum)
            throw new IllegalArgumentException("Payload too large");
        }
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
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
    private static final int[][] FINDER_POSITIONS = {{0, 0}, {0, 14}, {14, 0}};

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int[] pos : FINDER_POSITIONS) {
            for (int row = pos[0] - 1; row <= pos[0] + 7; row++) {
                for (int col = pos[1] - 1; col <= pos[1] + 7; col++) {
                    if (row >= 0 && row < SIZE && col >= 0 && col < SIZE) {
                        m[row][col] = true; // Reserve quiet zone
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        for (int[] pos : FINDER_POSITIONS) {
            pattern.apply(m, pos[0], pos[1]);
        }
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
        for (int[] pos : FINDER_POSITIONS) {
            int fRow = pos[0];
            int fCol = pos[1];
            if ((fRow - 1 <= row && row <= fRow + 7) && (fCol - 1 <= col && col <= fCol + 7)) {
                return true;
            }
        }
        return false;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                m[r][c] = true;
            }
        }
        // 5x5 inner white ring
        for (int r = row + 1; r < row + 6; r++) {
            for (int c = col + 1; c < col + 6; c++) {
                m[r][c] = false;
            }
        }
        // 3x3 black core
        for (int r = row + 2; r < row + 5; r++) {
            for (int c = col + 2; c < col + 5; c++) {
                m[r][c] = true;
            }
        }
        // 1x1 white center
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate 7x7 outer black border
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (r == row || r == row + 6 || c == col || c == col + 6) {
                    if (!m[r][c]) return false;
                } else if (r == row + 1 || r == row + 5 || c == col + 1 || c == col + 5) {
                    if (m[r][c]) return false;
                } else if (r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4) {
                    if (!m[r][c]) return false;
                } else if (r == row + 3 && c == col + 3) {
                    if (m[r][c]) return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r < row || r > row + 6 || c < col || c > col + 6) {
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
        return sb.toString();
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        for (int[] pos : ModuleMatrix.FINDER_POSITIONS) {
            if (!pattern.validate(m, pos[0], pos[1])) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 255 * 8); // Read up to 255 bytes of data
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false; // Not enough data for header and checksum
        }

        int expectedLength = bytes[0] & 0xFF;
        if (expectedLength > bytes.length - 2) {
            return false; // Payload length exceeds available data
        }

        int calculatedChecksum = 0;
        for (int i = 1; i <= expectedLength; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;

        int providedChecksum = bytes[expectedLength + 1] & 0xFF;
        return calculatedChecksum == providedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 255 * 8); // Read up to 255 bytes of data
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid matrix: Insufficient data");
        }

        int length = bytes[0] & 0xFF;
        if (length > bytes.length - 2) {
            throw new IllegalArgumentException("Invalid matrix: Payload length exceeds available data");
        }

        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}