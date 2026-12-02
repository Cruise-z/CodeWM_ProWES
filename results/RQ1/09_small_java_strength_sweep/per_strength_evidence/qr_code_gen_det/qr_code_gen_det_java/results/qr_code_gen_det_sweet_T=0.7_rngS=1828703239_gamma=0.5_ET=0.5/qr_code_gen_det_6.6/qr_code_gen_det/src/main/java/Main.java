
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to bits
        Byte[] packet = new BitEncoder().buildPacket(new BitEncoder().utf8Bytes(payload));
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
        // Example usage of the deterministic API
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String renderedMatrix = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no external output
        // assert statements are used here for demonstration, in practice, we rely on MainTest.java to verify these
        assert isValid && payload.equals(detectedPayload) : "Main API failed basic roundtrip test";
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
            packet.add(b); // Payload bytes
        }
        // Calculate checksum as sum of bytes % 256
        int checksum = (payload.length + Arrays.stream(payload).mapToInt(i -> i & 0xFF).sum()) % 256;
        packet.add((byte) checksum);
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
        // Reserve 9x9 regions around the finder patterns for 1-cell quiet zones
        for (int[] pos : List.of(new int[]{0, 0}, new int[]{0, 14}, new int[]{14, 0})) {
            for (int r = pos[0] - 1; r <= pos[0] + 7; r++) {
                for (int c = pos[1] - 1; c <= pos[1] + 7; c++) {
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        m[r][c] = false;
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        // Place 7x7 templates of the finder pattern at three corners
        for (int[] pos : List.of(new int[]{0, 0}, new int[]{0, 14}, new int[]{14, 0})) {
            new FinderPattern().apply(m, pos[0], pos[1]);
        }
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                // Skip reserved areas
                if (!isReserved(reserveCells(r, c))) {
                    order.add(new int[]{r, c});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(21);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            m[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(21);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }

    private boolean isReserved(List<int[]> cells) {
        for (int[] cell : cells) {
            if (cell[0] < 0 || cell[0] >= 21 || cell[1] < 0 || cell[1] >= 21 || !moduleMatrix[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    private boolean[][] moduleMatrix;

    public static List<int[]> reserveCells(int row, int col) {
        // Reserved finder pattern and quiet zone cells
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                cells.add(new int[]{r, c});
            }
        }
        return cells;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // Place 7x7 template: black border, white inner, black core, white center
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    boolean value = (r == row || r == row + 6 || c == col || c == col + 6 || 
                                      (r >= row + 2 && r <= row + 4 && c >= col + 2 && c <= col + 4)) &&
                                      (r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4 || 
                                      (r == row + 3 && c == col + 3));
                    m[r][c] = value;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Check that the finder pattern matches the expected values
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    boolean expectedValue = (r == row || r == row + 6 || c == col || c == col + 6 || 
                                              (r >= row + 2 && r <= row + 4 && c >= col + 2 && c <= col + 4)) &&
                                              (r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4 || 
                                              (r == row + 3 && c == col + 3));
                    if (m[r][c] != expectedValue) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        // Calculate quiet zone cells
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        return new FinderPattern().validate(m, 0, 0) && new FinderPattern().validate(m, 0, 14) && new FinderPattern().validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        boolean[] bits = matrixHelper.readBits(m, 209); // 209 bits = 25 bytes (20 data bits + 2 header bits + 2 checksum bits)
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);

        // Extract header length and calculate checksum
        int headerLength = bytes[0] & 0xFF;
        if (headerLength > 20) {
            return false;
        }
        int sum = bytes[0] & 0xFF;
        for (int i = 1; i <= headerLength; i++) {
            sum += bytes[i] & 0xFF;
        }
        return (sum % 256) == (bytes[headerLength + 1] & 0xFF);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix matrixHelper = new ModuleMatrix();
        boolean[] bits = matrixHelper.readBits(m, 209); // 209 bits = 25 bytes (20 data bits + 2 header bits + 2 checksum bits)
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);

        // Extract header length and payload bytes
        int headerLength = bytes[0] & 0xFF;
        return new String(Arrays.copyOfRange(bytes, 1, 1 + headerLength), java.nio.charset.StandardCharsets.UTF_8);
    }
}