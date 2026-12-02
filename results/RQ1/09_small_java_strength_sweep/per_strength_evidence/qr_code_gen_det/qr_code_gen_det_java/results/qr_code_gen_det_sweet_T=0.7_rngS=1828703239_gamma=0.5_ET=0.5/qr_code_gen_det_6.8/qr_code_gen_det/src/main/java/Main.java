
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
        assert isValid && payload.equals(detectedPayload) : "Main API failed validation or detection.";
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
        // Packet structure: [1 byte length][n bytes payload][1 byte checksum]
        Byte[] packet = new Byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = computeChecksum(payload);
        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] << j) & 0x80) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i += 8) {
            for (int j = 0; j < 8; j++) {
                if (bits[i + j]) {
                    bytes[i / 8] |= 1 << (7 - j);
                }
            }
        }
        return bytes;
    }

    private byte computeChecksum(byte[] payload) {
        return computeMod256Sum(payload);
    }

    private byte computeMod256Sum(byte[] array) {
        int sum = 0;
        for (byte b : array) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }
}

class ModuleMatrix {
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        // Reserve 9x9 areas around the finder patterns for later placement
        for (int[] corner : Arrays.asList(new int[]{0, 0}, new int[]{0, 12}, new int[]{12, 0})) {
            for (int r = Math.max(corner[0] - 1, 0); r <= Math.min(corner[0] + 7, 20); r++) {
                for (int c = Math.max(corner[1] - 1, 0); c <= Math.min(corner[1] + 7, 20); c++) {
                    m[r][c] = (r == corner[0] && c == corner[1]) || (r == corner[0] + 6 && c == corner[1]+6) ||
                            (r == corner[0] && c == corner[1]+6) || (r == corner[0]+6 && c == corner[1]);
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        new FinderPattern().apply(m, 0, 0);
        new FinderPattern().apply(m, 0, 14);
        new FinderPattern().apply(m, 14, 0);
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

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(21);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity.");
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

    private boolean isReserved(int row, int col) {
        // Check for finder pattern and quiet zones
        for (int[] corner : Arrays.asList(new int[]{0, 0}, new int[]{0, 14}, new int[]{14, 0})) {
            if (Math.abs(row - corner[0]) <= 4 && Math.abs(col - corner[1]) <= 4) {
                return true;
            }
        }
        return false;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // Place a 7x7 template for a finder pattern
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                m[r][c] = (r == row || r == row + 6 || c == col || c == col + 6 || 
                         (r == row + 2 && c >= col + 2 && c <= col + 4) || 
                         (r == row + 4 && c >= col + 2 && c <= col + 4) || 
                         (r == row + 3 && (c == col + 2 || c == col + 4)));
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate a finder pattern at the specified position
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                boolean expected = (r == row || r == row + 6 || c == col || c == col + 6 || 
                                      (r == row + 2 && c >= col + 2 && c <= col + 4) || 
                                      (r == row + 4 && c >= col + 2 && c <= col + 4) || 
                                      (r == row + 3 && (c == col + 2 || c == col + 4)));
                if (m[r][c] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r < 0 || r > 20 || c < 0 || c > 20 || (r >= row && r < row + 7 && c >= col && c < col + 7)) {
                    continue;
                }
                cells.add(new int[]{r, c});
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
        for (int[] corner : Arrays.asList(new int[]{0, 0}, new int[]{0, 14}, new int[]{14, 0})) {
            if (!new FinderPattern().validate(m, corner[0], corner[1])) {
                return false;
            }
            for (int[] qz : new FinderPattern().quietZoneCells(corner[0], corner[1])) {
                if (m[qz[0]][qz[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(21);
        // Extract header byte (length) and payload bytes, then checksum byte
        Byte[] packet = new Byte[dataCells.size() / 8];
        for (int i = 0; i < dataCells.size(); i++) {
            packet[i / 8] <<= 1;
            packet[i / 8] |= m[dataCells.get(i)[0]][dataCells.get(i)[1]] ? 1 : 0;
            if (i % 8 == 7) {
                packet[i / 8] &= 0xFF; // Ensure byte value is correct
            }
        }
        // Verify header length and checksum match the rest of the packet
        return new BitEncoder().computeChecksum(toByteArray(
                Arrays.copyOfRange(packet, 1, packet.length - 1))) == packet[packet.length - 1];
    }

    private byte[] toByteArray(Byte[] array) {
        byte[] result = new byte[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        return result;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Matrix is invalid for decoding.");
        }
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(21);
        // Extract bits as per data cell order
        boolean[] bits = new boolean[dataCells.size()];
        for (int i = 0; i < dataCells.size(); i++) {
            bits[i] = m[dataCells.get(i)[0]][dataCells.get(i)[1]];
        }
        // Convert bits back to the packet form and extract the text
        Byte[] packet = new BitEncoder().fromBitsToBytes(bits);
        // Length is first byte; text starts second byte; exclude last byte as the checksum was already validated
        return new String(
                Arrays.copyOfRange(toByteArray(packet), 1, 1 + (packet[0] & 0xFF)),
                java.nio.charset.StandardCharsets.UTF_8);
    }

    private byte[] toByteArray(Byte[] array) {
        byte[] result = new byte[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        return result;
    }
}