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
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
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
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][m.length - 7 + j] = true;
                m[m.length - 7 + i][j] = true;
            }
        }
        FinderPattern.quietZoneCells(0, 0).forEach(cell -> m[cell[0]][cell[1]] = false);
        FinderPattern.quietZoneCells(0, m.length - 7).forEach(cell -> m[cell[0]][cell[1]] = false);
        FinderPattern.quietZoneCells(m.length - 7, 0).forEach(cell -> m[cell[0]][cell[1]] = false);
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, m.length - 7);
        FinderPattern.apply(m, m.length - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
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

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }

    private static boolean isReserved(int r, int c) {
        return (r < 7 && c < 7) || (r < 7 && c >= m.length - 7) || (r >= m.length - 7 && c < 7);
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        int size = 7;
        for (int r = row; r < row + size; r++) {
            for (int c = col; c < col + size; c++) {
                boolean isBorder = (r == row || r == row + size - 1 || c == col || c == col + size - 1);
                boolean isCore = (r >= row + 2 && r <= row + 4 && c >= col + 2 && c <= col + 4);
                boolean isCenter = (r == row + 3 && c == col + 3);
                m[r][c] = isBorder || isCore || isCenter;
            }
        }
        quietZoneCells(row, col).forEach(cell -> m[cell[0]][cell[1]] = false);
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = 7;
        for (int r = row; r < row + size; r++) {
            for (int c = col; c < col + size; c++) {
                boolean isBorder = (r == row || r == row + size - 1 || c == col || c == col + size - 1);
                boolean isCore = (r >= row + 2 && r <= row + 4 && c >= col + 2 && c <= col + 4);
                boolean isCenter = (r == row + 3 && c == col + 3);
                if (m[r][c] != (isBorder || isCore || isCenter)) {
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
                if ((r < row || r > row + 6 || c < col || c > col + 6) && r >= 0 && r < 21 && c >= 0 && c < 21) {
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
               FinderPattern.quietZoneCells(0, 0).stream().allMatch(cell -> !m[cell[0]][cell[1]]) &&
               FinderPattern.quietZoneCells(0, m.length - 7).stream().allMatch(cell -> !m[cell[0]][cell[1]]) &&
               FinderPattern.quietZoneCells(m.length - 7, 0).stream().allMatch(cell -> !m[cell[0]][cell[1]]);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        int bitCount = ModuleMatrix.dataCellsOrder(m.length).size();
        boolean[] bits = ModuleMatrix.readBits(m, bitCount);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int length = bytes[0] & 0xFF;
        byte checksum = bytes[length + 1];
        byte calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            calculatedChecksum += bytes[i + 1];
        }
        calculatedChecksum %= 256;
        return length + 2 == bytes.length && checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        int bitCount = ModuleMatrix.dataCellsOrder(m.length).size();
        boolean[] bits = ModuleMatrix.readBits(m, bitCount);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}