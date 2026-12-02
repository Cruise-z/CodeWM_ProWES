import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure everything works as expected
        assert ascii.equals("#######............\n#.....#............\n#.....#............\n#.....#............\n#.....#............\n#.....#............\n#######............\n...................\n...................\n...................\n...................\n...................\n...................\n...................\n...................\n...................\n...................\n...................\n...................\n...................");
        assert isValid;
        assert detectedPayload.equals(fixture);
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
    public static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public static byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    public static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    public static byte[] fromBitsToBytes(boolean[] bits) {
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
    private static final int SIZE = 21;

    public static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public static void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][SIZE - 7 + j] = true;
                m[SIZE - 7 + i][j] = true;
            }
        }
    }

    public static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, SIZE - 7);
        FinderPattern.apply(m, SIZE - 7, 0);
    }

    public static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= SIZE - 7) || (row >= SIZE - 7 && col < 7);
    }

    public static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    public static void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) {
                    m[row + i][col + j] = true;
                } else if (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) {
                    m[row + i][col + j] = false;
                } else {
                    m[row + i][col + j] = true;
                }
            }
        }
        for (int[] pos : quietZoneCells(row, col)) {
            m[pos[0]][pos[1]] = false;
        }
    }

    public static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean expected;
                if (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) {
                    expected = true;
                } else if (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) {
                    expected = false;
                } else {
                    expected = true;
                }
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        for (int[] pos : quietZoneCells(row, col)) {
            if (m[pos[0]][pos[1]]) {
                return false;
            }
        }
        return true;
    }

    public static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i < 0 || i >= 7 || j < 0 || j >= 7) && i >= 0 && i < 8 && j >= 0 && j < 8) {
                    cells.add(new int[]{row + i, col + j});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    public static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().trim();
    }
}

class Validator {
    private static final int SIZE = 21;

    public static boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public static boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
    }

    public static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, SIZE - 7) &&
               FinderPattern.validate(m, SIZE - 7, 0);
    }

    public static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, SIZE * SIZE);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte expectedLength = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            calculatedChecksum += bytes[i];
        }
        return expectedLength == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    private static final int SIZE = 21;

    public static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] bits = ModuleMatrix.readBits(m, SIZE * SIZE);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        byte length = bytes[0];
        byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, length + 1);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}