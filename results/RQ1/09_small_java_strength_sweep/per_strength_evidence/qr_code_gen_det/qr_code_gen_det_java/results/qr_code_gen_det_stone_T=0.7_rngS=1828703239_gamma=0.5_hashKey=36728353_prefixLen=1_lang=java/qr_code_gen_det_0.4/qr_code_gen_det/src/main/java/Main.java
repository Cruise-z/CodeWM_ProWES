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
        return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = order.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coord = order.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                m[r][c] = (r % 2 == 0 && c % 2 == 0) || (r % 2 != 0 && c % 2 != 0);
            }
        }
        for (int r = row + 1; r < row + 6; r++) {
            for (int c = col + 1; c < col + 6; c++) {
                m[r][c] = false;
            }
        }
        for (int r = row + 2; r < row + 5; r++) {
            for (int c = col + 2; c < col + 5; c++) {
                m[r][c] = true;
            }
        }
        m[row + 3][col + 3] = false;
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                boolean expected = (r % 2 == 0 && c % 2 == 0) || (r % 2 != 0 && c % 2 != 0);
                if (m[r][c] != expected) {
                    return false;
                }
            }
        }
        for (int r = row + 1; r < row + 6; r++) {
            for (int c = col + 1; c < col + 6; c++) {
                if (m[r][c]) {
                    return false;
                }
            }
        }
        for (int r = row + 2; r < row + 5; r++) {
            for (int c = col + 2; c < col + 5; c++) {
                if (!m[r][c]) {
                    return false;
                }
            }
        }
        return !m[row + 3][col + 3];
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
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
        List<int[]> quietZone = FinderPattern.quietZoneCells(row, col);
        for (int[] coord : quietZone) {
            if (coord[0] >= 0 && coord[0] < m.length && coord[1] >= 0 && coord[1] < m[0].length) {
                if (m[coord[0]][coord[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 200);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int length = Byte.toUnsignedInt(bytes[0]);
        int expectedChecksum = Byte.toUnsignedInt(bytes[length + 1]);
        int calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;
        return length == bytes.length - 2 && expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid header or checksum");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 200);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = Byte.toUnsignedInt(bytes[0]);
        return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}