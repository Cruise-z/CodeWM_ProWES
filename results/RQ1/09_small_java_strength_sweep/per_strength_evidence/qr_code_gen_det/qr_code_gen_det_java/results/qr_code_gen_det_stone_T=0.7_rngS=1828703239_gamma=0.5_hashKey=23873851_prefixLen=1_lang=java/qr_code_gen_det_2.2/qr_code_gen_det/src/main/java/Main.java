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
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = calculateChecksum(payload);
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += (int) (b & 0xFF);
        }
        return (byte) (checksum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 0x01) == 1;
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
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, 14);
        pattern.apply(m, 14, 0);
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, 14);
        pattern.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    cells.add(new int[]{row, col});
                }
            }
        }
        return cells;
    }

    private boolean isReserved(int row, int col) {
        // Check if the cell is part of any finder pattern or quiet zone
        FinderPattern pattern = new FinderPattern();
        return pattern.quietZoneCells(0, 0).contains(new int[]{row, col}) ||
               pattern.quietZoneCells(0, 14).contains(new int[]{row, col}) ||
               pattern.quietZoneCells(14, 0).contains(new int[]{row, col});
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(21);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(21);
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
        // Place the 7x7 finder pattern
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                boolean value = (r == row || r == row + 6 || c == col || c == col + 6) || // Outer border
                               (r == row + 2 && c >= col + 2 && c <= col + 4) ||          // Inner core
                               (c == col + 2 && r >= row + 2 && r <= row + 4) ||          // Inner core
                               (r == row + 3 && c == col + 3);                          // Center point
                m[r][c] = value;
            }
        }
        // Apply the 1-cell white quiet zone around the finder pattern
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r < 0 || r >= 21 || c < 0 || c >= 21) continue;
                if (Math.abs(r - (row + 3)) > 3 || Math.abs(c - (col + 3)) > 3) {
                    m[r][c] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate the 7x7 finder pattern and quiet zone
        FinderPattern pattern = new FinderPattern();
        List<int[]> quietZoneCells = pattern.quietZoneCells(row, col);
        for (int[] cell : quietZoneCells) {
            if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21) {
                if (m[cell[0]][cell[1]]) return false;
            }
        }
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                boolean value = (r == row || r == row + 6 || c == col || c == col + 6) || // Outer border
                               (r == row + 2 && c >= col + 2 && c <= col + 4) ||          // Inner core
                               (c == col + 2 && r >= row + 2 && r <= row + 4) ||          // Inner core
                               (r == row + 3 && c == col + 3);                          // Center point
                if (m[r][c] != value) return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r < row || r >= row + 7 || c < col || c >= col + 7) {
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
        for (int row = 0; row < m.length; row++) {
            for (int col = 0; col < m[row].length; col++) {
                sb.append(m[row][col] ? '#' : '.');
            }
            if (row < m.length - 1) {
                sb.append('\n');
            }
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
        return m.length == 21 && m[0].length == 21;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(m, 0, 0) &&
               pattern.validate(m, 0, 14) &&
               pattern.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 21 * 21);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) return false;
        int expectedLength = bytes[0] & 0xFF;
        int checksumIndex = bytes.length - 1;
        byte calculatedChecksum = encoder.calculateChecksum(java.util.Arrays.copyOfRange(bytes, 1, checksumIndex));
        return expectedLength == bytes.length - 2 && calculatedChecksum == bytes[checksumIndex];
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 21 * 21);
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) throw new IllegalArgumentException("Invalid matrix");
        int length = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}