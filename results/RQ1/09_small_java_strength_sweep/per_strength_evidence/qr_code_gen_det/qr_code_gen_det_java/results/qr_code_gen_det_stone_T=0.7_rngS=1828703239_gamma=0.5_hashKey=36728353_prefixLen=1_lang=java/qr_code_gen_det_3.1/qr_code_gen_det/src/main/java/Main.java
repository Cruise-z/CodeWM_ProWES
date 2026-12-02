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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too long");
        }
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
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

    private static byte calculateChecksum(byte[] bytes) {
        int sum = 0;
        for (byte b : bytes) {
            sum += b & 0xFF;
        }
        return (byte) (sum % 256);
    }
}

class ModuleMatrix {
    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                if (row < 8 && col < 8) {
                    m[row][col] = true; // Top Left
                }
                if (row < 8 && col >= m[0].length - 8) {
                    m[row][col] = true; // Top Right
                }
                if (row >= m.length - 8 && col < 8) {
                    m[row][col] = true; // Bottom Left
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, m[0].length - 7);
        FinderPattern.apply(m, m.length - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    coordinates.add(new int[]{row, col});
                }
            }
        }
        return coordinates;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(m.length);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Too many bits for the matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }

    private static boolean isReserved(int row, int col) {
        // Check for Finder Patterns and Quiet Zones
        return (row < 8 && col < 8) || (row < 8 && col >= 14) || (row >= 14 && col < 8);
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        // 7x7 Finder Pattern
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                boolean isBlack = (r == 0 || r == 6 || c == 0 || c == 6) || (r == 3 && c == 3) ||
                                  (r >= 2 && r <= 4 && c >= 2 && c <= 4);
                m[row + r][col + c] = isBlack;
            }
        }
        // 1-cell quiet zone
        for (int qr = -1; qr <= 7; qr++) {
            for (int qc = -1; qc <= 7; qc++) {
                if (qr < 0 || qr > 6 || qc < 0 || qc > 6) {
                    m[row + qr][col + qc] = false;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        // Check for 7x7 Finder Pattern
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                boolean isBlack = (r == 0 || r == 6 || c == 0 || c == 6) || (r == 3 && c == 3) ||
                                  (r >= 2 && r <= 4 && c >= 2 && c <= 4);
                if (m[row + r][col + c] != isBlack) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int qr = -1; qr <= 7; qr++) {
            for (int qc = -1; qc <= 7; qc++) {
                if (qr < 0 || qr > 6 || qc < 0 || qc > 6) {
                    cells.add(new int[]{row + qr, col + qc});
                }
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
               FinderPattern.validate(m, 0, m[0].length - 7) &&
               FinderPattern.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerBytes = ModuleMatrix.readBits(m, 9); // 8 bits for length, 1 for padding
        byte length = (byte) ((headerBytes[0] ? 1 : 0) * 128 +
                              (headerBytes[1] ? 1 : 0) * 64 +
                              (headerBytes[2] ? 1 : 0) * 32 +
                              (headerBytes[3] ? 1 : 0) * 16 +
                              (headerBytes[4] ? 1 : 0) * 8 +
                              (headerBytes[5] ? 1 : 0) * 4 +
                              (headerBytes[6] ? 1 : 0) * 2 +
                              (headerBytes[7] ? 1 : 0) * 1);

        boolean[] payloadBits = ModuleMatrix.readBits(m, (length + 2) * 8);
        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
        byte checksum = payloadBytes[length + 1];

        byte expectedChecksum = BitEncoder.calculateChecksum(payloadBytes, length);
        return checksum == expectedChecksum;
    }

    private static byte calculateChecksum(byte[] bytes, int length) {
        int sum = 0;
        for (int i = 0; i < length; i++) {
            sum += bytes[i] & 0xFF;
        }
        return (byte) (sum % 256);
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] headerBytes = ModuleMatrix.readBits(m, 9); // 8 bits for length, 1 for padding
        byte length = (byte) ((headerBytes[0] ? 1 : 0) * 128 +
                              (headerBytes[1] ? 1 : 0) * 64 +
                              (headerBytes[2] ? 1 : 0) * 32 +
                              (headerBytes[3] ? 1 : 0) * 16 +
                              (headerBytes[4] ? 1 : 0) * 8 +
                              (headerBytes[5] ? 1 : 0) * 4 +
                              (headerBytes[6] ? 1 : 0) * 2 +
                              (headerBytes[7] ? 1 : 0) * 1);

        boolean[] payloadBits = ModuleMatrix.readBits(m, (length + 2) * 8);
        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
        
        return new String(payloadBytes, 0, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}