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
        packet[payload.length + 1] = checksum;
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
                if (!inQuietZone(row, col)) {
                    m[row][col] = true; // Reserve for TL finder
                    m[row][m.length - 7 + col] = true; // Reserve for TR finder
                    m[m.length - 7 + row][col] = true; // Reserve for BL finder
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        placeFinderPattern(m, 0, 0);
        placeFinderPattern(m, 0, m.length - 7);
        placeFinderPattern(m, m.length - 7, 0);
    }

    private static void placeFinderPattern(boolean[][] m, int row, int col) {
        FinderPattern.apply(m, row, col);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!inReservedArea(row, col)) {
                    cells.add(new int[]{row, col});
                }
            }
        }
        return cells;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(m.length);
        if (cells.size() < bits.length) {
            throw new IllegalArgumentException("Payload too long");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> cells = dataCellsOrder(m.length);
        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }

    private static boolean inReservedArea(int row, int col) {
        return (inQuietZone(row, col) || inFinderPattern(row, col));
    }

    private static boolean inQuietZone(int row, int col) {
        return (inRange(row, 0, 7) && inRange(col, 0, 7)) ||
               (inRange(row, 0, 7) && inRange(col, m.length - 7, m.length)) ||
               (inRange(row, m.length - 7, m.length) && inRange(col, 0, 7));
    }

    private static boolean inFinderPattern(int row, int col) {
        return (inRange(row, 0, 7) && inRange(col, 0, 7)) ||
               (inRange(row, 0, 7) && inRange(col, m.length - 7, m.length)) ||
               (inRange(row, m.length - 7, m.length) && inRange(col, 0, 7));
    }

    private static boolean inRange(int value, int start, int end) {
        return value >= start && value < end;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        int size = 7;
        int quietZoneSize = 1;

        // Clear quiet zone
        for (int qr = row - quietZoneSize; qr <= row + size + quietZoneSize; qr++) {
            for (int qc = col - quietZoneSize; qc <= col + size + quietZoneSize; qc++) {
                if (qr >= 0 && qr < m.length && qc >= 0 && qc < m[0].length) {
                    m[qr][qc] = false;
                }
            }
        }

        // Draw outer black border
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (r == 0 || r == size - 1 || c == 0 || c == size - 1) {
                    m[row + r][col + c] = true;
                }
            }
        }

        // Draw inner white ring
        for (int r = 1; r < size - 1; r++) {
            for (int c = 1; c < size - 1; c++) {
                if (r == 1 || r == size - 2 || c == 1 || c == size - 2) {
                    m[row + r][col + c] = false;
                }
            }
        }

        // Draw 3x3 inner black core
        for (int r = 2; r < size - 2; r++) {
            for (int c = 2; c < size - 2; c++) {
                m[row + r][col + c] = true;
            }
        }

        // Draw 1x1 white center
        m[row + 3][col + 3] = false;
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = 7;
        int quietZoneSize = 1;

        // Validate quiet zone
        for (int qr = row - quietZoneSize; qr <= row + size + quietZoneSize; qr++) {
            for (int qc = col - quietZoneSize; qc <= col + size + quietZoneSize; qc++) {
                if (qr >= 0 && qr < m.length && qc >= 0 && qc < m[0].length) {
                    if ((qr < row || qr > row + size || qc < col || qc > col + size) && m[qr][qc]) {
                        return false;
                    }
                }
            }
        }

        // Validate 7x7 pattern
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                boolean expected = (r == 0 || r == size - 1 || c == 0 || c == size - 1) ||
                                  (r >= 2 && r <= 4 && c >= 2 && c <= 4) ||
                                  (r == 3 && c == 3);
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        int size = 7;
        int quietZoneSize = 1;
        for (int qr = row - quietZoneSize; qr <= row + size + quietZoneSize; qr++) {
            for (int qc = col - quietZoneSize; qc <= col + size + quietZoneSize; qc++) {
                if (qr >= 0 && qr < 21 && qc >= 0 && qc < 21) {
                    cells.add(new int[]{qr, qc});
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
               FinderPattern.validate(m, 0, m.length - 7) &&
               FinderPattern.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int payloadLength = bytes[0] & 0xFF;
        if (bytes.length < payloadLength + 2) {
            return false;
        }
        byte checksum = bytes[payloadLength + 1];
        byte calculatedChecksum = BitEncoder.calculateChecksum(bytes, 0, payloadLength);
        return checksum == calculatedChecksum;
    }

    private static byte calculateChecksum(byte[] bytes, int offset, int length) {
        int sum = 0;
        for (int i = 0; i < length; i++) {
            sum += bytes[offset + i] & 0xFF;
        }
        return (byte) (sum % 256);
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int payloadLength = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}