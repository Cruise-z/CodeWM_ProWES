import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);
        
        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        
        ModuleMatrix.writeBits(matrix, bits);
        
        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        
        String asciiRender = renderAscii(matrix);
        
        boolean isValid = validate(matrix);
        
        String detectedPayload = null;
        try {
            detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exception if necessary
        }
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
            checksum %= 256;
        }
        
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = (byte) checksum;
        
        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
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
    private static final int SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                if (!inQuietZone(row, col)) {
                    m[row][col] = true;
                }
            }
        }
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                if (!inQuietZone(row + 14, col)) {
                    m[row + 14][col] = true;
                }
            }
        }
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                if (!inQuietZone(row, col + 14)) {
                    m[row][col + 14] = true;
                }
            }
        }
    }

    private static boolean inQuietZone(int row, int col) {
        return (row >= 0 && row < 8 && col >= 0 && col < 8) ||  // Top-left quiet zone
               (row >= 0 && row < 8 && col >= 14 && col < 21) ||  // Top-right quiet zone
               (row >= 14 && row < 21 && col >= 0 && col < 8);    // Bottom-left quiet zone
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, 14);
        FinderPattern.apply(m, 14, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!reserved(row, col)) {
                    cells.add(new int[]{row, col});
                }
            }
        }
        return cells;
    }

    private static boolean reserved(int row, int col) {
        // Check if the position is part of any reserved area
        return (row < 8 && col < 8) ||  // Top-left finder
               (row < 8 && col > 12) || // Top-right finder
               (row > 12 && col < 8);    // Bottom-left finder
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        if (cells.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            m[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bits.length; i++) {
            bits[i] = m[cells.get(i)[0]][cells.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        int size = 7;
        int centerX = row + size / 2;
        int centerY = col + size / 2;

        // Outer border
        for (int r = row; r < row + size; r++) {
            for (int c = col; c < col + size; c++) {
                if (r == row || r == row + size - 1 || c == col || c == col + size - 1) {
                    m[r][c] = true;
                }
            }
        }

        // Inner white ring
        for (int r = row + 2; r < row + size - 2; r++) {
            for (int c = col + 2; c < col + size - 2; c++) {
                if (r == row + 2 || r == row + size - 3 || c == col + 2 || c == col + size - 3) {
                    m[r][c] = false;
                }
            }
        }

        // Inner black core
        for (int r = row + 3; r < row + size - 3; r++) {
            for (int c = col + 3; c < col + size - 3; c++) {
                if (r == row + 3 || r == row + size - 4 || c == col + 3 || c == col + size - 4) {
                    m[r][c] = true;
                }
            }
        }

        // Center pixel
        m[centerX][centerY] = false;
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = 7;
        int centerX = row + size / 2;
        int centerY = col + size / 2;

        // Validate outer border
        for (int r = row; r < row + size; r++) {
            for (int c = col; c < col + size; c++) {
                if ((r == row || r == row + size - 1 || c == col || c == col + size - 1) != m[r][c]) {
                    return false;
                }
            }
        }

        // Validate inner white ring
        for (int r = row + 2; r < row + size - 2; r++) {
            for (int c = col + 2; c < col + size - 2; c++) {
                if ((r == row + 2 || r == row + size - 3 || c == col + 2 || c == col + size - 3) != !m[r][c]) {
                    return false;
                }
            }
        }

        // Validate inner black core
        for (int r = row + 3; r < row + size - 3; r++) {
            for (int c = col + 3; c < col + size - 3; c++) {
                if ((r == row + 3 || r == row + size - 4 || c == col + 3 || c == col + size - 4) != m[r][c]) {
                    return false;
                }
            }
        }

        // Validate center pixel
        return !m[centerX][centerY];
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r < 0 || r >= 21 || c < 0 || c >= 21 || (r >= row && r < row + 7 && c >= col && c < col + 7)) {
                    continue;
                }
                cells.add(new int[]{r, c});
            }
        }
        return cells;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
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
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, 14) &&
               FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[][] copy = new boolean[m.length][];
        for (int i = 0; i < m.length; i++) {
            copy[i] = m[i].clone();
        }
        
        boolean[] headerPlusPayloadBits = ModuleMatrix.readBits(copy, 8 * 8 + 8 + 8 + 8 + 8);
        
        byte[] headerPlusPayloadBytes = BitEncoder.fromBitsToBytes(headerPlusPayloadBits);
        
        byte length = headerPlusPayloadBytes[0];
        
        byte checksum = 0;
        for (int i = 0; i < length; i++) {
            checksum += (headerPlusPayloadBytes[i + 1] & 0xFF);
            checksum %= 256;
        }
        
        byte receivedChecksum = headerPlusPayloadBytes[length + 1];
        
        return receivedChecksum == checksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Matrix is invalid");
        }
        
        boolean[][] copy = new boolean[m.length][];
        for (int i = 0; i < m.length; i++) {
            copy[i] = m[i].clone();
        }
        
        boolean[] headerPlusPayloadBits = ModuleMatrix.readBits(copy, 8 * 8 + 8 + 8 + 8 + 8);
        
        byte[] headerPlusPayloadBytes = BitEncoder.fromBitsToBytes(headerPlusPayloadBits);
        
        byte length = headerPlusPayloadBytes[0];
        
        byte[] payloadBytes = new byte[length];
        System.arraycopy(headerPlusPayloadBytes, 1, payloadBytes, 0, length);
        
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}