import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure everything works as expected
        assert valid : "Matrix validation failed";
        assert payload.equals(detectedPayload) : "Detected payload does not match original";
    }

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

        for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            finderPattern.apply(matrix, corner[0], corner[1]);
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
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = calculateChecksum(payload);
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
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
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
        for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            for (int[] cell : new FinderPattern().quietZoneCells(corner[0], corner[1])) {
                m[cell[0]][cell[1]] = false;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            finderPattern.apply(m, corner[0], corner[1]);
        }
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReserved(r, c)) {
                    order.add(new int[]{r, c});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int row, int col) {
        for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
            for (int[] cell : new FinderPattern().quietZoneCells(corner[0], corner[1])) {
                if (row == cell[0] && col == cell[1]) {
                    return true;
                }
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(21);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large to fit in matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(21);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                m[r][c] = (r == row || r == row + 6 || c == col || c == col + 6);
            }
        }
        // 5x5 inner white ring
        for (int r = row + 1; r < row + 6; r++) {
            for (int c = col + 1; c < col + 6; c++) {
                m[r][c] = (r == row + 1 || r == row + 5 || c == col + 1 || c == col + 5);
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
        // 7x7 outer black border
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (r == row || r == row + 6 || c == col || c == col + 6) {
                    if (!m[r][c]) return false;
                } else if (m[r][c]) return false;
            }
        }
        // 5x5 inner white ring
        for (int r = row + 1; r < row + 6; r++) {
            for (int c = col + 1; c < col + 6; c++) {
                if (r == row + 1 || r == row + 5 || c == col + 1 || c == col + 5) {
                    if (m[r][c]) return false;
                } else if (!m[r][c]) return false;
            }
        }
        // 3x3 black core
        for (int r = row + 2; r < row + 5; r++) {
            for (int c = col + 2; c < col + 5; c++) {
                if (!m[r][c]) return false;
            }
        }
        // 1x1 white center
        return !m[row + 3][col + 3];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if ((r < row || r > row + 6 || c < col || c > col + 6)) {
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
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, 14) &&
               finderPattern.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        boolean[] bits = moduleMatrix.readBits(m, 256);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        if (bytes[0] > bytes.length - 2) {
            return false;
        }
        int payloadLength = bytes[0];
        int calculatedChecksum = bitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, 1 + payloadLength));
        return calculatedChecksum == (bytes[1 + payloadLength] & 0xFF);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        boolean[] bits = moduleMatrix.readBits(m, 256);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        int payloadLength = bytes[0];
        byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + payloadLength);
        return new String(payloadBytes, StandardCharsets.UTF_8);
    }
}