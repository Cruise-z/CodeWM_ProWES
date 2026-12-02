import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        String fixture = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(fixture);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);

            // Ensure everything works as expected
            assert asciiRendering.equals("#..............#\n" +
                                         "#.......#......#\n" +
                                         "#.......#......#\n" +
                                         "#.......#......#\n" +
                                         "#.......#......#\n" +
                                         "#.......#......#\n" +
                                         "#..............#\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............\n" +
                                         "...............");
            assert isValid;
            assert detectedPayload.equals(fixture);
        } catch (IllegalArgumentException e) {
            // Should not reach here
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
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
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = calculateChecksum(payload);
        return packet;
    }

    private static byte calculateChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        return (byte) (checksum % 256);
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
            for (int j = 7; j >= 0; j--) {
                bytes[i] |= (bits[i * 8 + (7 - j)] ? 1 : 0) << j;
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
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[y][x] = true;
                m[y][SIZE - 7 + x] = true;
                m[SIZE - 7 + y][x] = true;
            }
        }
        // Clear quiet zones
        for (int y = -1; y <= 8; y++) {
            for (int x = -1; x <= 8; x++) {
                if (y >= 0 && y < 7 && x >= 0 && x < 7) continue;
                if (y >= SIZE - 8 && y < SIZE - 1 && x >= 0 && x < 7) continue;
                if (y >= 0 && y < 7 && x >= SIZE - 8 && x < SIZE - 1) continue;
                if (y < 0 || y >= SIZE || x < 0 || x >= SIZE) continue;
                m[y][x] = false;
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, SIZE - 7);
        FinderPattern.apply(m, SIZE - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (isReservedCell(x, y)) continue;
                cells.add(new int[]{y, x});
            }
        }
        return cells;
    }

    private static boolean isReservedCell(int x, int y) {
        return (y < 8 && x < 8) || (y < 8 && x > 12) || (y > 12 && x < 8);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload overflow");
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
    private static final boolean[][] FINDER_PATTERN = {
            {true,  true,  true,  true,  true,  true,  true},
            {true,  false, false, false, false, false, true},
            {true,  false, true,  true,  true,  false, true},
            {true,  false, true,  false,  true,  false, true},
            {true,  false, true,  true,  true,  false, true},
            {true,  false, false, false, false, false, true},
            {true,  true,  true,  true,  true,  true,  true}
    };

    static void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[row + y][col + x] = FINDER_PATTERN[y][x];
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                if (m[row + y][col + x] != FINDER_PATTERN[y][x]) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if (y >= 0 && y < 7 && x >= 0 && x < 7) continue;
                if (y < 0 || y >= 8 || x < 0 || x >= 8) continue;
                cells.add(new int[]{row + y, col + x});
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
                sb.append(cell ? "#" : ".");
            }
            sb.append('\n');
        }
        return sb.toString().trim();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, 14) &&
               FinderPattern.validate(m, 14, 0) &&
               isQuietZoneClear(m, 0, 0) &&
               isQuietZoneClear(m, 0, 14) &&
               isQuietZoneClear(m, 14, 0);
    }

    private static boolean isQuietZoneClear(boolean[][] m, int row, int col) {
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if (y >= 0 && y < 7 && x >= 0 && x < 7) continue;
                if (y < 0 || y >= 8 || x < 0 || x >= 8) continue;
                if (m[row + y][col + x]) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        List<int[]> cells = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int bitCount = cells.size();
        boolean[] bits = ModuleMatrix.readBits(m, bitCount);

        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int payloadLength = bytes[0] & 0xFF;
        byte calculatedChecksum = BitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, payloadLength + 1));
        byte expectedChecksum = bytes[payloadLength + 1];
        return calculatedChecksum == expectedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        List<int[]> cells = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        int bitCount = cells.size();
        boolean[] bits = ModuleMatrix.readBits(m, bitCount);

        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int payloadLength = bytes[0] & 0xFF;
        byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, payloadLength + 1);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}