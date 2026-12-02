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
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                if (x >= 2 && x <= 4 && y >= 2 && y <= 4) {
                    continue;
                }
                m[x][y] = true; // Top-left
                m[size - 7 + x][y] = true; // Bottom-left
                m[x][size - 7 + y] = true; // Top-right
            }
        }
        // Quiet zones
        for (int x = -1; x <= 8; x++) {
            for (int y = -1; y <= 8; y++) {
                if (x >= 1 && x <= 6 && y >= 1 && y <= 6) {
                    continue;
                }
                setQuietZoneCell(m, 0, 0, x, y);
                setQuietZoneCell(m, 0, m.length - 7, x, y);
                setQuietZoneCell(m, m.length - 7, 0, x, y);
            }
        }
    }

    private static void setQuietZoneCell(boolean[][] m, int row, int col, int dx, int dy) {
        int x = row + dx;
        int y = col + dy;
        if (x >= 0 && x < m.length && y >= 0 && y < m.length) {
            m[x][y] = false;
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        int size = m.length;
        FinderPattern.apply(m, 0, 0); // Top-left
        FinderPattern.apply(m, 0, size - 7); // Top-right
        FinderPattern.apply(m, size - 7, 0); // Bottom-left
    }

    static List<int[]> dataCellsOrder(int size) {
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
        return (x < 7 && y < 7) || (x > 13 && y < 7) || (x < 7 && y > 13);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                boolean isBorder = x == 0 || x == 6 || y == 0 || y == 6;
                boolean isInnerBorder = x == 1 || x == 5 || y == 1 || y == 5;
                boolean isCore = x == 2 || x == 4 || y == 2 || y == 4;
                boolean isCenter = x == 3 && y == 3;

                m[row + x][col + y] = isBorder || (isCore && !isInnerBorder) || isCenter;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                boolean isBorder = x == 0 || x == 6 || y == 0 || y == 6;
                boolean isInnerBorder = x == 1 || x == 5 || y == 1 || y == 5;
                boolean isCore = x == 2 || x == 4 || y == 2 || y == 4;
                boolean isCenter = x == 3 && y == 3;

                boolean expected = isBorder || (isCore && !isInnerBorder) || isCenter;
                if (m[row + x][col + y] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int x = -1; x <= 8; x++) {
            for (int y = -1; y <= 8; y++) {
                if (x >= 1 && x <= 6 && y >= 1 && y <= 6) {
                    continue;
                }
                cells.add(new int[]{row + x, col + y});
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
        int size = m.length;
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, size - 7) &&
               FinderPattern.validate(m, size - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        int checksum = bytes[length + 1] & 0xFF;

        int calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += bytes[i] & 0xFF;
        }
        calculatedChecksum %= 256;

        return checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}