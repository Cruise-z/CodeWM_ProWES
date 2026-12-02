import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRender = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exception if needed
        }
    }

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
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum = (byte) (checksum % 256);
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
}

class ModuleMatrix {
    static final int SIZE = 21;

    static boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        for (boolean[] row : matrix) {
            for (int j = 0; j < size; j++) {
                row[j] = false;
            }
        }
        return matrix;
    }

    static void reserveFinderZones(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, 14);
        FinderPattern.apply(m, 14, 0);
    }

    static void placeFinderPatterns(boolean[][] m) {
        reserveFinderZones(m);
    }

    static List<int[]> dataCellsOrder(int size) {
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

    private static boolean isReserved(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        if (cells.size() < bits.length) {
            throw new IllegalArgumentException("Payload too long for the matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int r = row - 3; r <= row + 3; r++) {
            for (int c = col - 3; c <= col + 3; c++) {
                if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                    m[r][c] = true;
                }
            }
        }
        // 5x5 inner white ring
        for (int r = row - 2; r <= row + 2; r++) {
            for (int c = col - 2; c <= col + 2; c++) {
                if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                    m[r][c] = false;
                }
            }
        }
        // 3x3 black core
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = col - 1; c <= col + 1; c++) {
                if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                    m[r][c] = true;
                }
            }
        }
        // 1x1 white center
        m[row][col] = false;
    }

    static boolean validate(boolean[][] m, int row, int col) {
        return checkTemplate(m, row, col, true) &&
               checkTemplate(m, row - 1, col - 1, false) &&
               checkTemplate(m, row + 1, col + 1, false) &&
               checkTemplate(m, row - 1, col + 1, false) &&
               checkTemplate(m, row + 1, col - 1, false);
    }

    private static boolean checkTemplate(boolean[][] m, int row, int col, boolean expected) {
        for (int r = row - 3; r <= row + 3; r++) {
            for (int c = col - 3; c <= col + 3; c++) {
                if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                    boolean isEdge = Math.abs(r - row) == 3 || Math.abs(c - col) == 3;
                    if (m[r][c] != (expected ^ isEdge)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 4; r <= row + 4; r++) {
            for (int c = col - 4; c <= col + 4; c++) {
                if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE &&
                    (Math.abs(r - row) > 3 || Math.abs(c - col) > 3)) {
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
        return FinderPattern.validate(m, 3, 3) &&
               FinderPattern.validate(m, 3, 17) &&
               FinderPattern.validate(m, 17, 3);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 8 * 3);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 3) {
            return false;
        }
        int expectedLength = bytes[0] & 0xFF;
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = 0;
        for (int i = 0; i < expectedLength; i++) {
            calculatedChecksum += bytes[i + 1];
        }
        calculatedChecksum %= 256;
        return expectedLength <= ModuleMatrix.dataCellsOrder(21).size() / 8 - 1 &&
               calculatedChecksum == (checksum & 0xFF);
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 8 * 3);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}