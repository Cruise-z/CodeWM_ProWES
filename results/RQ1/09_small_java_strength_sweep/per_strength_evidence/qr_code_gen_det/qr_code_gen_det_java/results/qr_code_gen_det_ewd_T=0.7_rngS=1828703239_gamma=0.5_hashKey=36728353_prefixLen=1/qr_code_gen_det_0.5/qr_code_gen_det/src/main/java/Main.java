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

        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Payload overflow or invalid matrix");
        }

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedAscii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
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
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row][col] = true;
                m[row][m.length - 7 + col] = true;
                m[m.length - 7 + row][col] = true;
            }
        }
        for (int row = 8; row < 14; row++) {
            for (int col = 8; col < 14; col++) {
                m[row][col] = false;
                m[row][m.length - 14 + col] = false;
                m[m.length - 14 + row][col] = false;
            }
        }
        for (int row = 10; row < 13; row++) {
            for (int col = 10; col < 13; col++) {
                m[row][col] = true;
                m[row][m.length - 13 + col] = true;
                m[m.length - 13 + row][col] = true;
            }
        }
        m[8][8] = false;
        m[8][m.length - 8] = false;
        m[m.length - 8][8] = false;
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, m.length - 7);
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

    private static boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) ||
               (row < 7 && col > 13) ||
               (row > 13 && col < 7) ||
               (row == 6 && col == 8) ||
               (row == 8 && col == 6) ||
               (row == 7 && col == 7) ||
               (row == 13 && col == 8) ||
               (row == 8 && col == 13) ||
               (row == 14 && col == 7) ||
               (row == 7 && col == 14) ||
               (row == 14 && col == 14);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(m.length);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload overflow");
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
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if ((r == row || r == row + 6 || c == col || c == col + 6) ||
                    (r == row + 1 && (c == col + 1 || c == col + 5)) ||
                    (r == row + 5 && (c == col + 1 || c == col + 5)) ||
                    (r == row + 2 && (c == col + 2 || c == col + 4)) ||
                    (r == row + 4 && (c == col + 2 || c == col + 4)) ||
                    (r == row + 3 && c == col + 3)) {
                    m[r][c] = true;
                } else {
                    m[r][c] = false;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (((r == row || r == row + 6 || c == col || c == col + 6) ||
                     (r == row + 1 && (c == col + 1 || c == col + 5)) ||
                     (r == row + 5 && (c == col + 1 || c == col + 5)) ||
                     (r == row + 2 && (c == col + 2 || c == col + 4)) ||
                     (r == row + 4 && (c == col + 2 || c == col + 4)) ||
                     (r == row + 3 && c == col + 3)) != m[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r < row || r > row + 6 || c < col || c > col + 6) {
                    quietZone.add(new int[]{r, c});
                }
            }
        }
        return quietZone;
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
               FinderPattern.validate(m, m.length - 7, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, m.length - 7) &&
               checkQuietZone(m, m.length - 7, 0);
    }

    private static boolean checkQuietZone(boolean[][] m, int row, int col) {
        for (int[] quietZoneCell : FinderPattern.quietZoneCells(row, col)) {
            if (quietZoneCell[0] >= 0 && quietZoneCell[0] < m.length &&
                quietZoneCell[1] >= 0 && quietZoneCell[1] < m[0].length) {
                if (m[quietZoneCell[0]][quietZoneCell[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 192);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int expectedLength = bytes[0] & 0xFF;
        byte expectedChecksum = bytes[expectedLength + 1];
        byte checksum = 0;
        for (int i = 1; i <= expectedLength; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;
        return expectedChecksum == checksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 192);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}