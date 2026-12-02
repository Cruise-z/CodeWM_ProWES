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
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[2 + payload.length];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    private static byte calculateChecksum(byte[] payload) {
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return checksum;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i += 8) {
            byte b = 0;
            for (int j = 0; j < 8; j++) {
                if (bits[i + j]) {
                    b |= 1 << (7 - j);
                }
            }
            bytes[i / 8] = b;
        }
        return bytes;
    }
}

class ModuleMatrix {
    static final int MATRIX_SIZE = 21;
    static final int FINDER_SIZE = 7;
    static final int QUIET_ZONE_SIZE = 1;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < FINDER_SIZE + 2 * QUIET_ZONE_SIZE; i++) {
            for (int j = 0; j < FINDER_SIZE + 2 * QUIET_ZONE_SIZE; j++) {
                if (i >= QUIET_ZONE_SIZE && i < FINDER_SIZE + QUIET_ZONE_SIZE &&
                    j >= QUIET_ZONE_SIZE && j < FINDER_SIZE + QUIET_ZONE_SIZE) {
                    continue; // Skip the inner part of the finder pattern
                }
                m[i][j] = true;
                m[FINDER_SIZE + 2 * QUIET_ZONE_SIZE - 1 - i][j] = true;
                m[i][MATRIX_SIZE - 1 - (FINDER_SIZE + 2 * QUIET_ZONE_SIZE - 1 - j)] = true;
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        applyTemplate(m, 0, 0);
        applyTemplate(m, 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE);
        applyTemplate(m, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
    }

    private static void applyTemplate(boolean[][] m, int row, int col) {
        for (int i = 0; i < FINDER_SIZE; i++) {
            for (int j = 0; j < FINDER_SIZE; j++) {
                m[row + i][col + j] = ((i == 0 || i == 6 || j == 0 || j == 6) ||
                                      (i >= 2 && i <= 4 && j >= 2 && j <= 4));
            }
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (isReserved(i, j)) {
                    continue;
                }
                order.add(new int[]{i, j});
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        return (row < FINDER_SIZE + QUIET_ZONE_SIZE && col < FINDER_SIZE + QUIET_ZONE_SIZE) ||
               (row < FINDER_SIZE + QUIET_ZONE_SIZE && col > MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE - 1) ||
               (row > MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE - 1 && col < FINDER_SIZE + QUIET_ZONE_SIZE);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static final int FINDER_SIZE = 7;
    static final int QUIET_ZONE_SIZE = 1;

    static void apply(boolean[][] m, int row, int col) {
        ModuleMatrix.applyTemplate(m, row, col);
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < FINDER_SIZE; i++) {
            for (int j = 0; j < FINDER_SIZE; j++) {
                boolean expected = ((i == 0 || i == 6 || j == 0 || j == 6) ||
                                    (i >= 2 && i <= 4 && j >= 2 && j <= 4));
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -QUIET_ZONE_SIZE; i < FINDER_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j < FINDER_SIZE + QUIET_ZONE_SIZE; j++) {
                if (i >= 0 && i < FINDER_SIZE && j >= 0 && j < FINDER_SIZE) {
                    continue; // Skip the inner part of the finder pattern
                }
                quietZone.add(new int[]{row + i, col + j});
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
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, ModuleMatrix.MATRIX_SIZE - FinderPattern.FINDER_SIZE - FinderPattern.QUIET_ZONE_SIZE) &&
               FinderPattern.validate(m, ModuleMatrix.MATRIX_SIZE - FinderPattern.FINDER_SIZE - FinderPattern.QUIET_ZONE_SIZE, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        List<int[]> order = ModuleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        if (order.size() < 9) {
            return false;
        }
        boolean[] bits = ModuleMatrix.readBits(m, 9);
        byte length = (byte) ((bits[0] ? 1 : 0) * 128 +
                              (bits[1] ? 1 : 0) * 64 +
                              (bits[2] ? 1 : 0) * 32 +
                              (bits[3] ? 1 : 0) * 16 +
                              (bits[4] ? 1 : 0) * 8 +
                              (bits[5] ? 1 : 0) * 4 +
                              (bits[6] ? 1 : 0) * 2 +
                              (bits[7] ? 1 : 0));
        byte expectedChecksum = (byte) ((bits[8] ? 1 : 0) * 128 +
                                       (bits[9] ? 1 : 0) * 64 +
                                       (bits[10] ? 1 : 0) * 32 +
                                       (bits[11] ? 1 : 0) * 16 +
                                       (bits[12] ? 1 : 0) * 8 +
                                       (bits[13] ? 1 : 0) * 4 +
                                       (bits[14] ? 1 : 0) * 2 +
                                       (bits[15] ? 1 : 0));
        if (length > order.size() - 9) {
            return false;
        }
        bits = ModuleMatrix.readBits(m, 9 + length);
        byte calculatedChecksum = BitEncoder.calculateChecksum(BitEncoder.fromBitsToBytes(bits));
        return expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid header or checksum");
        }
        List<int[]> order = ModuleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        boolean[] bits = ModuleMatrix.readBits(m, 9);
        byte length = (byte) ((bits[0] ? 1 : 0) * 128 +
                              (bits[1] ? 1 : 0) * 64 +
                              (bits[2] ? 1 : 0) * 32 +
                              (bits[3] ? 1 : 0) * 16 +
                              (bits[4] ? 1 : 0) * 8 +
                              (bits[5] ? 1 : 0) * 4 +
                              (bits[6] ? 1 : 0) * 2 +
                              (bits[7] ? 1 : 0));
        bits = ModuleMatrix.readBits(m, 9 + length);
        byte[] payload = BitEncoder.fromBitsToBytes(bits);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}