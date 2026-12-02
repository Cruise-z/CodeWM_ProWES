import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No side effects; simply verify operations
        assert valid : "Matrix validation failed";
        assert fixture.equals(detectedPayload) : "Payload detection mismatch";
        assert !validate(invertOneBit(matrix)) : "Corrupted matrix validation failed";
        assert !validate(alterOneFinderCell(matrix)) : "Corrupted finder pattern validation failed";
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);
        
        ModuleMatrix matrixHelper = new ModuleMatrix();
        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        
        matrixHelper.writeBits(matrix, bits);
        
        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        Validator validator = new Validator(new FinderPattern());
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        Detector detector = new Detector(new BitEncoder());
        return detector.decode(matrix);
    }

    private static boolean[][] invertOneBit(boolean[][] matrix) {
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                if (!isReservedOrFinderCell(matrix, i, j)) {
                    matrix[i][j] = !matrix[i][j];
                    return matrix;
                }
            }
        }
        throw new AssertionError("All cells are reserved");
    }

    private static boolean[][] alterOneFinderCell(boolean[][] matrix) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[i];
                int row = offsets[0] + 3;
                int col = offsets[1] + 3;
                matrix[row][col] = !matrix[row][col];
                return matrix;
            }
        }
        throw new AssertionError("All cells are reserved");
    }

    private static boolean isReservedOrFinderCell(boolean[][] matrix, int i, int j) {
        for (int r = 0; r < 3; r++) {
            int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[r];
            if (isWithinRect(i, j, offsets[0], offsets[1], 0, 0, 6, 6)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isWithinRect(int i, int j, int offsetX, int offsetY, int startX, int startY, int endX, int endY) {
        return i >= offsetX + startX && i <= offsetX + endX && j >= offsetY + startY && j <= offsetY + endY;
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int b = 0; b < 8; b++) {
                bits[i * 8 + b] = (packet[i] & (1 << (7 - b))) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= (1 << (7 - i % 8));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 3; i++) {
            int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[i];
            for (int r = offsets[0]; r < offsets[0] + 7; r++) {
                for (int c = offsets[1]; c < offsets[1] + 7; c++) {
                    m[r][c] = true; // Mark as reserved
                }
            }
        }
        for (int i = 0; i < 3; i++) {
            int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[i];
            for (int[] cell : new FinderPattern().quietZoneCells(offsets[0], offsets[1])) {
                int r = offsets[0] + cell[0];
                int c = offsets[1] + cell[1];
                m[r][c] = false; // Mark as white (quiet zone)
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        for (int i = 0; i < 3; i++) {
            int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[i];
            new FinderPattern().apply(m, offsets[0], offsets[1]);
        }
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedOrFinderCell(m, i, j)) {
                    coordinates.add(new int[]{i, j});
                }
            }
        }
        return Collections.unmodifiableList(coordinates);
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(21);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload overflowed");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(21);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }

    private static boolean isReservedOrFinderCell(boolean[][] m, int i, int j) {
        for (int r = 0; r < 3; r++) {
            int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[r];
            if (isWithinRect(i, j, offsets[0], offsets[1], 0, 0, 6, 6)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isWithinRect(int i, int j, int offsetX, int offsetY, int startX, int startY, int endX, int endY) {
        return i >= offsetX + startX && i <= offsetX + endX && j >= offsetY + startY && j <= offsetY + endY;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                boolean color = (r == 0 || r == 6 || c == 0 || c == 6) ||
                                ((r == 3 && c == 3) ||
                                (r >= 2 && r <= 4 && c >= 2 && c <= 4));
                m[row + r][col + c] = color;
            }
        }
        for (int[] cell : quietZoneCells(row, col)) {
            m[cell[0]][cell[1]] = false; // Mark as white (quiet zone)
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                boolean color = (r == 0 || r == 6 || c == 0 || c == 6) ||
                                ((r == 3 && c == 3) ||
                                (r >= 2 && r <= 4 && c >= 2 && c <= 4));
                if (m[row + r][col + c] != color) {
                    return false;
                }
            }
        }
        for (int[] cell : quietZoneCells(row, col)) {
            if (m[cell[0]][cell[1]]) {
                return false; // Must be white (quiet zone)
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                if (!(r >= 0 && r < 7 && c >= 0 && c < 7) && 
                    r >= -1 && r <= 8 && 
                    c >= -1 && c <= 8) {
                    quietZone.add(new int[]{row + r, col + c});
                }
            }
        }
        return Collections.unmodifiableList(quietZone);
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 21; i++) {
            for (int j = 0; j < 21; j++) {
                sb.append(m[i][j] ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    private final FinderPattern fp;

    Validator(FinderPattern fp) {
        this.fp = fp;
    }

    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        for (int i = 0; i < 3; i++) {
            int[] offsets = {{0, 0}, {0, 14}, {14, 0}}[i];
            if (!fp.validate(m, offsets[0], offsets[1])) {
                return false;
            }
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 6 + 6 * 3 + 6); // Header (1 byte) + Payload (up to 3 bytes) + checksum (1 byte)
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        byte length = bytes[0];
        if (length > 3) {
            return false;
        }
        byte computedChecksum = 0;
        for (int i = 0; i < length; i++) {
            computedChecksum += bytes[1 + i];
        }
        return bytes[bytes.length - 1] == computedChecksum;
    }
}

class Detector {
    private final BitEncoder bitEncoder;

    Detector(BitEncoder bitEncoder) {
        this.bitEncoder = bitEncoder;
    }

    String decode(boolean[][] m) {
        if (!new Validator(new FinderPattern()).isValid(m)) {
            throw new IllegalArgumentException("Matrix validation failed");
        }
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 6 + 6 * 3 + 6); // Header (1 byte) + Payload (up to 3 bytes) + checksum (1 byte)
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);
        byte length = bytes[0];
        if (length > 3) {
            throw new IllegalArgumentException("Payload too long for this matrix");
        }
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}