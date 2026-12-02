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
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String ascii = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Exception handling if needed
        }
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
                bits[i * 8 + j] = ((packet[i] & (0x80 >>> j)) != 0);
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 0x80 >>> (i % 8);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    static final int SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][SIZE - 7 + j] = true;
                m[SIZE - 7 + i][j] = true;
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, SIZE - 7);
        FinderPattern.apply(m, SIZE - 7, 0);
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
        return (row >= 0 && row < 7 && col >= 0 && col < 7) ||
               (row >= 0 && row < 7 && col >= SIZE - 7 && col < SIZE) ||
               (row >= SIZE - 7 && row < SIZE && col >= 0 && col < 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            m[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(SIZE);
        if (order.size() < bitCount) {
            throw new IllegalArgumentException("Insufficient bits available");
        }
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static final boolean[][] TEMPLATE = {
        {true,  true,  true,  true,  true,  true,  true},
        {true,  false, false, false, false, false, true},
        {true,  false,  true,  true,  true,  false, true},
        {true,  false,  true,  false,  true,  false, true},
        {true,  false,  true,  true,  true,  false, true},
        {true,  false, false, false, false, false, true},
        {true,  true,  true,  true,  true,  true,  true}
    };

    static void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = TEMPLATE[i][j];
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (m[row + i][col + j] != TEMPLATE[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i == -1 || i == 7) || (j == -1 || j == 7)) {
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
        return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, ModuleMatrix.SIZE - 7) &&
               FinderPattern.validate(m, ModuleMatrix.SIZE - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 257);
        byte length = (byte) ((headerAndPayload[0] << 7) +
                             (headerAndPayload[1] << 6) +
                             (headerAndPayload[2] << 5) +
                             (headerAndPayload[3] << 4) +
                             (headerAndPayload[4] << 3) +
                             (headerAndPayload[5] << 2) +
                             (headerAndPayload[6] << 1) +
                              headerAndPayload[7]);
        if (length > 255 - 2) {
            return false;
        }
        byte calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            byte b = (byte) ((headerAndPayload[i * 8 + 8] << 7) +
                             (headerAndPayload[i * 8 + 9] << 6) +
                             (headerAndPayload[i * 8 + 10] << 5) +
                             (headerAndPayload[i * 8 + 11] << 4) +
                             (headerAndPayload[i * 8 + 12] << 3) +
                             (headerAndPayload[i * 8 + 13] << 2) +
                             (headerAndPayload[i * 8 + 14] << 1) +
                              headerAndPayload[i * 8 + 15]);
            calculatedChecksum += b;
        }
        byte receivedChecksum = (byte) ((headerAndPayload[length * 8 + 8] << 7) +
                                       (headerAndPayload[length * 8 + 9] << 6) +
                                       (headerAndPayload[length * 8 + 10] << 5) +
                                       (headerAndPayload[length * 8 + 11] << 4) +
                                       (headerAndPayload[length * 8 + 12] << 3) +
                                       (headerAndPayload[length * 8 + 13] << 2) +
                                       (headerAndPayload[length * 8 + 14] << 1) +
                                        headerAndPayload[length * 8 + 15]);
        return calculatedChecksum == receivedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Checksum mismatch");
        }
        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 257);
        byte length = (byte) ((headerAndPayload[0] << 7) +
                             (headerAndPayload[1] << 6) +
                             (headerAndPayload[2] << 5) +
                             (headerAndPayload[3] << 4) +
                             (headerAndPayload[4] << 3) +
                             (headerAndPayload[5] << 2) +
                             (headerAndPayload[6] << 1) +
                              headerAndPayload[7]);
        byte[] payloadBytes = new byte[length];
        for (int i = 0; i < length; i++) {
            payloadBytes[i] = (byte) ((headerAndPayload[i * 8 + 8] << 7) +
                                     (headerAndPayload[i * 8 + 9] << 6) +
                                     (headerAndPayload[i * 8 + 10] << 5) +
                                     (headerAndPayload[i * 8 + 11] << 4) +
                                     (headerAndPayload[i * 8 + 12] << 3) +
                                     (headerAndPayload[i * 8 + 13] << 2) +
                                     (headerAndPayload[i * 8 + 14] << 1) +
                                      headerAndPayload[i * 8 + 15]);
        }
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}