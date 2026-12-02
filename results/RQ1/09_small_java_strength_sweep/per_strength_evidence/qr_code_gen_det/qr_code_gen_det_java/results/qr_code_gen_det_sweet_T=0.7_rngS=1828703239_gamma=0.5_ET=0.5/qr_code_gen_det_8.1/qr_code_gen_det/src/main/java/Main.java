
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to bits
        Byte[] packet = new BitEncoder().buildPacket(utf8Bytes(payload));
        boolean[] bits = new BitEncoder().toBitsMSB(toByteArray(packet));

        // Create matrix and place finder patterns
        boolean[][] matrix = new ModuleMatrix().newMatrix(21);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);

        // Write payload bits to matrix
        new ModuleMatrix().writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

    public static void main(String[] args) {
        // Example usage of the methods
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String renderedMatrix = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no external I/O
        // No System.out.println or similar
    }

    private static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    private static byte[] toByteArray(Byte[] array) {
        byte[] result = new byte[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        return result;
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public Byte[] buildPacket(byte[] payload) {
        List<Byte> packet = new ArrayList<>();
        packet.add((byte) payload.length); // Length
        for (byte b : payload) {
            packet.add(b); // Payload
        }
        // Checksum calculation
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        packet.add(checksum % 256); // Checksum modulo 256

        return packet.toArray(new Byte[0]);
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
                bytes[i / 8] |= 1 << (7 - i % 8);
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
        for (int[] cell : quietZoneCells(0, 0)) {
            m[cell[0]][cell[1]] = false;
        }
        for (int[] cell : quietZoneCells(0, 14)) {
            m[cell[0]][cell[1]] = false;
        }
        for (int[] cell : quietZoneCells(14, 0)) {
            m[cell[0]][cell[1]] = false;
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        new FinderPattern().apply(m, 0, 0);
        new FinderPattern().apply(m, 0, 14);
        new FinderPattern().apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReservedOrInQuietZone(r, c)) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(21);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            if (isReservedOrInQuietZone(cells.get(i)[0], cells.get(i)[1])) {
                continue;
            }
            m[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(21);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (isReservedOrInQuietZone(cells.get(i)[0], cells.get(i)[1])) {
                continue;
            }
            bits[i] = m[cells.get(i)[0]][cells.get(i)[1]];
        }
        return bits;
    }

    private boolean isReservedOrInQuietZone(int row, int col) {
        return quietZoneCells(0, 0).contains(new int[]{row, col}) ||
               quietZoneCells(0, 14).contains(new int[]{row, col}) ||
               quietZoneCells(14, 0).contains(new int[]{row, col}) ||
               Arrays.equals(new int[]{row, col}, new int[]{0, 6}) ||
               Arrays.equals(new int[]{row, col}, new int[]{6, 0}) ||
               Arrays.equals(new int[]{row, col}, new int[]{14, 6}) ||
               Arrays.equals(new int[]{row, col}, new int[]{6, 14}) ||
               Arrays.equals(new int[]{row, col}, new int[]{6, 20});
    }

    private List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // Outer black border
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    m[r][c] = (r == row || r == row + 6 || c == col || c == col + 6 || (r == row + 1 && c == col + 1) || (r == row + 2 && c == col + 2) || (r == row + 3 && c == col + 3) || (r == row + 4 && c == col + 4) || (r == row + 5 && c == col + 5));
                }
            }
        }
        // Inner white border
        for (int r = row + 2; r < row + 5; r++) {
            for (int c = col + 2; c < col + 5; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    m[r][c] = (r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4 || (r == row + 3 && c == col + 3));
                }
            }
        }
        // Black center
        m[row + 3][col + 3] = true;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate outer black border
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    boolean expected = (r == row || r == row + 6 || c == col || c == col + 6 || (r == row + 1 && c == col + 1) || (r == row + 2 && c == col + 2) || (r == row + 3 && c == col + 3) || (r == row + 4 && c == col + 4) || (r == row + 5 && c == col + 5));
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
        }
        // Validate inner white border
        for (int r = row + 2; r < row + 5; r++) {
            for (int c = col + 2; c < col + 5; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    boolean expected = (r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4 || (r == row + 3 && c == col + 3));
                    if (m[r][c] != !expected) {
                        return false;
                    }
                }
            }
        }
        // Validate black center
        return m[row + 3][col + 3];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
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
        return new FinderPattern().validate(m, 0, 0) &&
               new FinderPattern().validate(m, 0, 14) &&
               new FinderPattern().validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixUtils = new ModuleMatrix();
        boolean[] bits = matrixUtils.readBits(m, 256 * 8); // Read maximum possible bits (256 bytes * 8 bits)
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);

        // Extract header length
        Byte[] packet = new BitEncoder().buildPacket(bytes);
        Byte[] payload = Arrays.copyOfRange(packet, 1, packet.length - 1);

        // Check length fits within payload
        if (payload.length != packet[0]) {
            return false;
        }

        // Calculate checksum
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return packetsMatch(packet[payload.length + 1], checksum);
    }

    private boolean packetsMatch(Integer expected, Integer calculated) {
        return expected.byteValue() == calculated.byteValue();
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixUtils = new ModuleMatrix();
        boolean[] bits = matrixUtils.readBits(m, 256 * 8); // Read maximum possible bits (256 bytes * 8 bits)
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);

        // Extract header length
        Byte[] packet = new BitEncoder().buildPacket(bytes);
        Byte[] payload = Arrays.copyOfRange(packet, 1, packet.length - 1);

        // Check length fits within payload
        if (payload.length != packet[0]) {
            throw new IllegalArgumentException("Payload length mismatch");
        }

        // Calculate checksum
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        if (!packetsMatch(packet[payload.length + 1], checksum)) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(Main.toByteArray(payload), java.nio.charset.StandardCharsets.UTF_8);
    }

    private boolean packetsMatch(Integer expected, Integer calculated) {
        return expected.byteValue() == calculated.byteValue();
    }
}