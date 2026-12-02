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
            throw new IllegalArgumentException("Payload overflow or corruption detected");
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
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String decodedPayload = detectPayload(matrix);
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

        byte[] packet = new byte[2 + length];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[packet.length - 1] = checksum;

        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] packet = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                packet[i / 8] |= (0x80 >> (i % 8));
            }
        }
        return packet;
    }
}

class ModuleMatrix {
    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int i = -2; i <= 8; i++) {
            for (int j = -2; j <= 8; j++) {
                setIfInBounds(m, 0 + i, 0 + j, true);  // Top-left
                setIfInBounds(m, 0 + i, 14 + j, true); // Top-right
                setIfInBounds(m, 14 + i, 0 + j, true); // Bottom-left
            }
        }
    }

    private static void setIfInBounds(boolean[][] m, int row, int col, boolean value) {
        if (row >= 0 && row < m.length && col >= 0 && col < m[0].length) {
            m[row][col] = value;
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);    // Top-left
        FinderPattern.apply(m, 0, 14);   // Top-right
        FinderPattern.apply(m, 14, 0);   // Bottom-left
    }

    static List<int[]> dataCellsOrder(int size) {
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
        return isReservedZone(row, col, 0, 0) || isReservedZone(row, col, 0, 14) || isReservedZone(row, col, 14, 0);
    }

    private static boolean isReservedZone(int row, int col, int baseRow, int baseCol) {
        return (Math.abs(row - baseRow) <= 7 && Math.abs(col - baseCol) <= 7) || (Math.abs(row - baseRow) <= 1 && Math.abs(col - baseCol) <= 1);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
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
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean value = (i == 0 || j == 0 || i == 6 || j == 6) ||
                              (i == 1 || j == 1 || i == 5 || j == 5) ||
                              (i == 2 || j == 2 || i == 4 || j == 4) ||
                              (i == 3 && j == 3);
                m[row + i][col + j] = value;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean value = (i == 0 || j == 0 || i == 6 || j == 6) ||
                              (i == 1 || j == 1 || i == 5 || j == 5) ||
                              (i == 2 || j == 2 || i == 4 || j == 4) ||
                              (i == 3 && j == 3);
                if (m[row + i][col + j] != value) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -2; i <= 8; i++) {
            for (int j = -2; j <= 8; j++) {
                if ((Math.abs(i) > 1 || Math.abs(j) > 1) && (Math.abs(i) <= 7 || Math.abs(j) <= 7)) {
                    quietZone.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j] ? '#' : '.');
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
               FinderPattern.validate(m, 0, 14) &&
               FinderPattern.validate(m, 14, 0) &&
               checkQuietZone(m, 0, 0) &&
               checkQuietZone(m, 0, 14) &&
               checkQuietZone(m, 14, 0);
    }

    private static boolean checkQuietZone(boolean[][] m, int row, int col) {
        List<int[]> quietZoneCells = FinderPattern.quietZoneCells(0, 0);
        for (int[] pos : quietZoneCells) {
            if (m[row + pos[0]][col + pos[1]]) {
                return false;
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 193); // 1 length byte + 190 payload bytes + 1 checksum byte
        byte length = (byte) ((headerAndPayload[0] ? 0x80 : 0) |
                              (headerAndPayload[1] ? 0x40 : 0) |
                              (headerAndPayload[2] ? 0x20 : 0) |
                              (headerAndPayload[3] ? 0x10 : 0) |
                              (headerAndPayload[4] ? 0x08 : 0) |
                              (headerAndPayload[5] ? 0x04 : 0) |
                              (headerAndPayload[6] ? 0x02 : 0) |
                              (headerAndPayload[7] ? 0x01 : 0));

        if (length > 190) {
            return false;
        }

        byte expectedChecksum = 0;
        for (int i = 0; i < length; i++) {
            expectedChecksum += (headerAndPayload[(i + 1) * 8] ? 0x80 : 0) |
                              (headerAndPayload[(i + 1) * 8 + 1] ? 0x40 : 0) |
                              (headerAndPayload[(i + 1) * 8 + 2] ? 0x20 : 0) |
                              (headerAndPayload[(i + 1) * 8 + 3] ? 0x10 : 0) |
                              (headerAndPayload[(i + 1) * 8 + 4] ? 0x08 : 0) |
                              (headerAndPayload[(i + 1) * 8 + 5] ? 0x04 : 0) |
                              (headerAndPayload[(i + 1) * 8 + 6] ? 0x02 : 0) |
                              (headerAndPayload[(i + 1) * 8 + 7] ? 0x01 : 0);
        }
        expectedChecksum %= 256;

        byte actualChecksum = (byte) ((headerAndPayload[192] ? 0x80 : 0) |
                                     (headerAndPayload[193] ? 0x40 : 0) |
                                     (headerAndPayload[194] ? 0x20 : 0) |
                                     (headerAndPayload[195] ? 0x10 : 0) |
                                     (headerAndPayload[196] ? 0x08 : 0) |
                                     (headerAndPayload[197] ? 0x04 : 0) |
                                     (headerAndPayload[198] ? 0x02 : 0) |
                                     (headerAndPayload[199] ? 0x01 : 0));

        return expectedChecksum == actualChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 193);
        byte length = (byte) ((headerAndPayload[0] ? 0x80 : 0) |
                              (headerAndPayload[1] ? 0x40 : 0) |
                              (headerAndPayload[2] ? 0x20 : 0) |
                              (headerAndPayload[3] ? 0x10 : 0) |
                              (headerAndPayload[4] ? 0x08 : 0) |
                              (headerAndPayload[5] ? 0x04 : 0) |
                              (headerAndPayload[6] ? 0x02 : 0) |
                              (headerAndPayload[7] ? 0x01 : 0));

        byte[] payload = new byte[length];
        for (int i = 0; i < length; i++) {
            payload[i] = (byte) ((headerAndPayload[(i + 1) * 8] ? 0x80 : 0) |
                                 (headerAndPayload[(i + 1) * 8 + 1] ? 0x40 : 0) |
                                 (headerAndPayload[(i + 1) * 8 + 2] ? 0x20 : 0) |
                                 (headerAndPayload[(i + 1) * 8 + 3] ? 0x10 : 0) |
                                 (headerAndPayload[(i + 1) * 8 + 4] ? 0x08 : 0) |
                                 (headerAndPayload[(i + 1) * 8 + 5] ? 0x04 : 0) |
                                 (headerAndPayload[(i + 1) * 8 + 6] ? 0x02 : 0) |
                                 (headerAndPayload[(i + 1) * 8 + 7] ? 0x01 : 0));
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}