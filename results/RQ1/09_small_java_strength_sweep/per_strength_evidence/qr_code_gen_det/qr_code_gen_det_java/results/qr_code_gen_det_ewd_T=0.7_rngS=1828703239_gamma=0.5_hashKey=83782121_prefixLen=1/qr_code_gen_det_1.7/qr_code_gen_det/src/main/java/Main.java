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
        applyTemplate(m, 0, 0); // Top-left
        applyTemplate(m, 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE); // Top-right
        applyTemplate(m, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0); // Bottom-left
    }

    private static void applyTemplate(boolean[][] m, int row, int col) {
        int[] template = {0x7f, 0x41, 0x5d, 0x5d, 0x5d, 0x41, 0x7f};
        for (int i = 0; i < FINDER_SIZE; i++) {
            for (int j = 0; j < FINDER_SIZE; j++) {
                m[row + i][col + j] = ((template[i] >> j) & 1) == 1;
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
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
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
        int[] template = {0x7f, 0x41, 0x5d, 0x5d, 0x5d, 0x41, 0x7f};
        for (int i = 0; i < FINDER_SIZE; i++) {
            for (int j = 0; j < FINDER_SIZE; j++) {
                if (m[row + i][col + j] != (((template[i] >> j) & 1) == 1)) {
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
        boolean[] bits = ModuleMatrix.readBits(m, 9); // Read header (1 byte) and payload length (8 bits)
        byte length = (byte) ((bits[1] ? 128 : 0) +
                              (bits[2] ? 64 : 0) +
                              (bits[3] ? 32 : 0) +
                              (bits[4] ? 16 : 0) +
                              (bits[5] ? 8 : 0) +
                              (bits[6] ? 4 : 0) +
                              (bits[7] ? 2 : 0) +
                              (bits[8] ? 1 : 0));
        if (length < 0 || length > 255) {
            return false;
        }
        bits = ModuleMatrix.readBits(m, 9 + length * 8 + 8); // Read full packet including checksum
        byte[] packet = BitEncoder.fromBitsToBytes(bits);
        byte calculatedChecksum = BitEncoder.calculateChecksum(packet, 1, length);
        return packet[length + 1] == calculatedChecksum;
    }

    private static byte calculateChecksum(byte[] packet, int start, int length) {
        byte checksum = 0;
        for (int i = start; i < start + length; i++) {
            checksum += packet[i];
        }
        return checksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 9); // Read header (1 byte) and payload length (8 bits)
        byte length = (byte) ((bits[1] ? 128 : 0) +
                              (bits[2] ? 64 : 0) +
                              (bits[3] ? 32 : 0) +
                              (bits[4] ? 16 : 0) +
                              (bits[5] ? 8 : 0) +
                              (bits[6] ? 4 : 0) +
                              (bits[7] ? 2 : 0) +
                              (bits[8] ? 1 : 0));
        bits = ModuleMatrix.readBits(m, 9 + length * 8); // Read full payload excluding checksum
        byte[] payload = BitEncoder.fromBitsToBytes(bits);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}