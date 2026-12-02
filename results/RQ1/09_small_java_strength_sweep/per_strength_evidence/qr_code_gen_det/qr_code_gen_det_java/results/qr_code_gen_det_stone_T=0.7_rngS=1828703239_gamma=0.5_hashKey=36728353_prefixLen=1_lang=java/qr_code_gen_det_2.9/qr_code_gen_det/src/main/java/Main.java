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
                if (!inReservedArea(row, col)) {
                    m[row][col] = false; // Reserve for TL finder
                    m[row][m.length - 7 + col] = false; // Reserve for TR finder
                    m[m.length - 7 + row][col] = false; // Reserve for BL finder
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        placeFinderAt(m, 0, 0);
        placeFinderAt(m, 0, m.length - 7);
        placeFinderAt(m, m.length - 7, 0);
    }

    private static void placeFinderAt(boolean[][] m, int row, int col) {
        int size = 7;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (((r == 0 || r == 6) && (c >= 0 && c <= 6)) ||
                    ((r == 1 || r == 5) && (c >= 1 && c <= 5)) ||
                    ((r == 2 || r == 4) && (c >= 2 && c <= 4)) ||
                    (r == 3 && c == 3)) {
                    m[row + r][col + c] = true;
                } else {
                    m[row + r][col + c] = false;
                }
            }
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!inReservedArea(row, col)) {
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
        for (int i = 0; i < bitCount; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }

    private static boolean inReservedArea(int row, int col) {
        return (row >= 0 && row < 7 && col >= 0 && col < 7) || // Top-left
               (row >= 0 && row < 7 && col >= 14 && col < 21) || // Top-right
               (row >= 14 && row < 21 && col >= 0 && col < 7); // Bottom-left
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        ModuleMatrix.placeFinderAt(m, row, col);
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = 7;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                boolean expected = (((r == 0 || r == 6) && (c >= 0 && c <= 6)) ||
                                     ((r == 1 || r == 5) && (c >= 1 && c <= 5)) ||
                                     ((r == 2 || r == 4) && (c >= 2 && c <= 4)) ||
                                     (r == 3 && c == 3));
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                if ((r == -1 || r == 7 || c == -1 || c == 7)) {
                    cells.add(new int[]{row + r, col + c});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < m.length; row++) {
            for (int col = 0; col < m[row].length; col++) {
                sb.append(m[row][col] ? '#' : '.');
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
        boolean[][] copy = new boolean[m.length][];
        for (int row = 0; row < m.length; row++) {
            copy[row] = m[row].clone();
        }
        boolean[] headerBits = ModuleMatrix.readBits(copy, 8);
        byte length = (byte) ((headerBits[0] ? 0x80 : 0) +
                              (headerBits[1] ? 0x40 : 0) +
                              (headerBits[2] ? 0x20 : 0) +
                              (headerBits[3] ? 0x10 : 0) +
                              (headerBits[4] ? 0x08 : 0) +
                              (headerBits[5] ? 0x04 : 0) +
                              (headerBits[6] ? 0x02 : 0) +
                              (headerBits[7] ? 0x01 : 0));

        boolean[] payloadBits = ModuleMatrix.readBits(copy, length * 8);
        boolean[] checksumBits = ModuleMatrix.readBits(copy, 8);

        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
        byte expectedChecksum = BitEncoder.calculateChecksum(payloadBytes);
        byte actualChecksum = (byte) ((checksumBits[0] ? 0x80 : 0) +
                                     (checksumBits[1] ? 0x40 : 0) +
                                     (checksumBits[2] ? 0x20 : 0) +
                                     (checksumBits[3] ? 0x10 : 0) +
                                     (checksumBits[4] ? 0x08 : 0) +
                                     (checksumBits[5] ? 0x04 : 0) +
                                     (checksumBits[6] ? 0x02 : 0) +
                                     (checksumBits[7] ? 0x01 : 0));

        return expectedChecksum == actualChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[][] copy = new boolean[m.length][];
        for (int row = 0; row < m.length; row++) {
            copy[row] = m[row].clone();
        }
        boolean[] headerBits = ModuleMatrix.readBits(copy, 8);
        byte length = (byte) ((headerBits[0] ? 0x80 : 0) +
                              (headerBits[1] ? 0x40 : 0) +
                              (headerBits[2] ? 0x20 : 0) +
                              (headerBits[3] ? 0x10 : 0) +
                              (headerBits[4] ? 0x08 : 0) +
                              (headerBits[5] ? 0x04 : 0) +
                              (headerBits[6] ? 0x02 : 0) +
                              (headerBits[7] ? 0x01 : 0));

        boolean[] payloadBits = ModuleMatrix.readBits(copy, length * 8);

        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}