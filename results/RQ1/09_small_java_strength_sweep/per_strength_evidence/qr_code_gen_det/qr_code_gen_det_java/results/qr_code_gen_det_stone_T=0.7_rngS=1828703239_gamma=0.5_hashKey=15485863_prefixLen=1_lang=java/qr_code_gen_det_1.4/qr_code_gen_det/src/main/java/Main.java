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
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, SIZE - 7);
        FinderPattern.apply(m, SIZE - 7, 0);
    }

    public static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int x, int y) {
        return (x < 8 && y < 8) || (x > SIZE - 8 && y < 8) || (x < 8 && y > SIZE - 8);
    }

    public static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[1]][pos[0]] = bits[i];
        }
    }

    public static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[1]][pos[0]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public static void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                int ry = row + y;
                int rx = col + x;
                if (ry >= 0 && ry < m.length && rx >= 0 && rx < m[ry].length) {
                    if ((y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1) || (y == 3 && x == 3)) {
                        m[ry][rx] = true;
                    } else {
                        m[ry][rx] = false;
                    }
                }
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] pos : quietZoneCells) {
            int ry = pos[1];
            int rx = pos[0];
            if (ry >= 0 && ry < m.length && rx >= 0 && rx < m[ry].length) {
                m[ry][rx] = false;
            }
        }
    }

    public static boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < SIZE; y++) {
            for (int x = 0; x < SIZE; x++) {
                int ry = row + y;
                int rx = col + x;
                if (ry < 0 || ry >= m.length || rx < 0 || rx >= m[ry].length) {
                    return false;
                }
                if (((y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1) || (y == 3 && x == 3)) && !m[ry][rx]) {
                    return false;
                }
                if (!((y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1) || (y == 3 && x == 3)) && m[ry][rx]) {
                    return false;
                }
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] pos : quietZoneCells) {
            int ry = pos[1];
            int rx = pos[0];
            if (ry >= 0 && ry < m.length && rx >= 0 && rx < m[ry].length && m[ry][rx]) {
                return false;
            }
        }
        return true;
    }

    public static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = -QUIET_ZONE_SIZE; y <= SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = -QUIET_ZONE_SIZE; x <= SIZE + QUIET_ZONE_SIZE; x++) {
                if (y < 0 || y >= SIZE + QUIET_ZONE_SIZE * 2 || x < 0 || x >= SIZE + QUIET_ZONE_SIZE * 2) {
                    cells.add(new int[]{col + x - QUIET_ZONE_SIZE, row + y - QUIET_ZONE_SIZE});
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
        return sb.toString();
    }
}

class Validator {
    public static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    public static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, ModuleMatrix.SIZE - 7) &&
               FinderPattern.validate(m, ModuleMatrix.SIZE - 7, 0);
    }

    public static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE).size());
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int length = bytes[0] & 0xFF;
        int checksum = bytes[length + 1] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            calculatedChecksum += bytes[i + 1] & 0xFF;
        }
        calculatedChecksum %= 256;
        return length == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    public static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE).size());
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}