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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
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
            checksum += b & 0xFF;
        }
        checksum %= 256;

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
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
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
    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        int size = m.length;
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                if (row >= 0 && row < 8 && col >= 0 && col < 8 ||
                    row >= 0 && row < 8 && col >= size - 7 && col < size ||
                    row >= size - 7 && row < size && col >= 0 && col < 8) {
                    m[row][col] = true; // Reserve finder pattern zones
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, m.length - 7);
        FinderPattern.apply(m, m.length - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        boolean[][] reserved = new boolean[size][size];
        reserveFinderZones(reserved);
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!reserved[row][col]) {
                    cells.add(new int[]{row, col});
                }
            }
        }
        return cells;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(m.length);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            m[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(m.length);
        if (bitCount > cells.size()) {
            throw new IllegalArgumentException("Bit count exceeds matrix capacity");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[cells.get(i)[0]][cells.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        int[][] pattern = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                m[row + r][col + c] = pattern[r][c] == 1;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int[][] expected = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (m[row + r][col + c] != (expected[r][c] == 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r < row || r > row + 6 || c < col || c > col + 6) {
                    cells.add(new int[]{r, c});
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
        if (!FinderPattern.validate(m, 0, 0) ||
            !FinderPattern.validate(m, 0, m.length - 7) ||
            !FinderPattern.validate(m, m.length - 7, 0)) {
            return false;
        }
        List<int[]> quietZoneTopLeft = FinderPattern.quietZoneCells(0, 0);
        List<int[]> quietZoneTopRight = FinderPattern.quietZoneCells(0, m.length - 7);
        List<int[]> quietZoneBottomLeft = FinderPattern.quietZoneCells(m.length - 7, 0);

        for (int[] cell : quietZoneTopLeft) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        for (int[] cell : quietZoneTopRight) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        for (int[] cell : quietZoneBottomLeft) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += bytes[i] & 0xFF;
        }
        calculatedChecksum %= 256;
        int receivedChecksum = bytes[length + 1] & 0xFF;
        return length <= 20 && calculatedChecksum == receivedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}