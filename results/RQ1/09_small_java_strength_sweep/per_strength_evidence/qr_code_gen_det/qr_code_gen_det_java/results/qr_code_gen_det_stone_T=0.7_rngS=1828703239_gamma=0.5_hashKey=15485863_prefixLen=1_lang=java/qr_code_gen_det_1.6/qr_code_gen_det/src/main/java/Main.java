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

            // Ensure everything works as expected
            assert isValid;
            assert payload.equals(detectedPayload);
        } catch (IllegalArgumentException e) {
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
    public static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public static byte[] buildPacket(byte[] payload) {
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

    public static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    public static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 1 << (7 - j);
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
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[y][x] = true;
                m[y][SIZE - 7 + x] = true;
                m[SIZE - 7 + y][x] = true;
            }
        }
    }

    public static void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - 7);
        fp.apply(m, SIZE - 7, 0);
    }

    public static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int y, int x) {
        return (x < 7 && y < 7) || (x > 13 && y < 7) || (x < 7 && y > 13);
    }

    public static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = order.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    public static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coord = order.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                m[row + y][col + x] = ((y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1) ||
                                      (y == 1 || y == SIZE - 2 || x == 1 || x == SIZE - 2) ||
                                      (y == 2 || y == SIZE - 3 || x == 2 || x == SIZE - 3));
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] cell : quietZoneCells) {
            m[cell[0]][cell[1]] = false;
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                boolean expected = ((y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1) ||
                                    (y == 1 || y == SIZE - 2 || x == 1 || x == SIZE - 2) ||
                                    (y == 2 || y == SIZE - 3 || x == 2 || x == SIZE - 3));
                if (m[row + y][col + x] != expected) {
                    return false;
                }
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] cell : quietZoneCells) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZoneCells = new ArrayList<>();
        for (int y = row - QUIET_ZONE; y <= row + SIZE + QUIET_ZONE; y++) {
            for (int x = col - QUIET_ZONE; x <= col + SIZE + QUIET_ZONE; x++) {
                if (y < 0 || y >= ModuleMatrix.SIZE || x < 0 || x >= ModuleMatrix.SIZE) {
                    continue;
                }
                if ((y < row || y > row + SIZE - 1) || (x < col || x > col + SIZE - 1)) {
                    quietZoneCells.add(new int[]{y, x});
                }
            }
        }
        return quietZoneCells;
    }
}

class Renderer {
    public static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < m.length; y++) {
            for (int x = 0; x < m[y].length; x++) {
                sb.append(m[y][x] ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    public static boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    public static boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, 21 - 7) &&
               fp.validate(m, 21 - 7, 0);
    }

    public static boolean checkHeaderAndChecksum(boolean[][] m) {
        List<int[]> order = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        boolean[] bits = ModuleMatrix.readBits(m, order.size());
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        int checksum = bytes[length + 1] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += bytes[i] & 0xFF;
        }
        calculatedChecksum %= 256;

        return length + 2 <= bytes.length && checksum == calculatedChecksum;
    }
}

class Detector {
    public static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        List<int[]> order = ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE);
        boolean[] bits = ModuleMatrix.readBits(m, order.size());
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}