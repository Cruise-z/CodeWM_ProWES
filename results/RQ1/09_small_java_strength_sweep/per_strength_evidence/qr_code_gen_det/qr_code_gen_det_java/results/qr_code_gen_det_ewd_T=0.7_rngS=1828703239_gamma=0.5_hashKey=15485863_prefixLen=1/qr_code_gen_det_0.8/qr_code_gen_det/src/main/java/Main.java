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
        String ascii = renderAscii(matrix);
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
        boolean[][] matrix = new boolean[size][size];
        for (boolean[] row : matrix) {
            for (int i = 0; i < row.length; i++) {
                row[i] = false;
            }
        }
        return matrix;
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row][col] = true; // top-left
                m[row][m.length - 7 + col] = true; // top-right
                m[m.length - 7 + row][col] = true; // bottom-left
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, m.length - 7);
        FinderPattern.apply(m, m.length - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    order.add(new int[]{row, col});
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

    private static boolean isReserved(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > m.length - 8) || (row > m.length - 8 && col < 8);
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        applyTemplate(m, row, col, 7, true);
        applyTemplate(m, row + 1, col + 1, 5, false);
        applyTemplate(m, row + 2, col + 2, 3, true);
        m[row + 3][col + 3] = false;
    }

    private static void applyTemplate(boolean[][] m, int row, int col, int size, boolean value) {
        for (int r = row; r < row + size; r++) {
            for (int c = col; c < col + size; c++) {
                m[r][c] = value;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        return validateTemplate(m, row, col, 7, true) &&
               validateTemplate(m, row + 1, col + 1, 5, false) &&
               validateTemplate(m, row + 2, col + 2, 3, true) &&
               !m[row + 3][col + 3];
    }

    private static boolean validateTemplate(boolean[][] m, int row, int col, int size, boolean value) {
        for (int r = row; r < row + size; r++) {
            for (int c = col; c < col + size; c++) {
                if (m[r][c] != value) {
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
                if ((r < row || r > row + 6) || (c < col || c > col + 6)) {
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
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, m.length - 7) &&
               FinderPattern.validate(m, m.length - 7, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, m.length - 7) &&
               checkQuietZone(m, m.length - 7, 0);
    }

    private static boolean checkQuietZone(boolean[][] m, int row, int col) {
        List<int[]> quietZone = FinderPattern.quietZoneCells(row, col);
        for (int[] cell : quietZone) {
            if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m[0].length) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        int length = order.size() / 8;
        boolean[] bits = ModuleMatrix.readBits(m, length * 8);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes[0] != length - 1) {
            return false;
        }
        byte checksum = 0;
        for (int i = 1; i < length - 1; i++) {
            checksum += bytes[i];
        }
        checksum %= 256;
        return checksum == bytes[length - 1];
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        int length = order.size() / 8;
        boolean[] bits = ModuleMatrix.readBits(m, length * 8);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        byte lengthByte = bytes[0];
        byte[] payloadBytes = new byte[lengthByte];
        System.arraycopy(bytes, 1, payloadBytes, 0, lengthByte);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}