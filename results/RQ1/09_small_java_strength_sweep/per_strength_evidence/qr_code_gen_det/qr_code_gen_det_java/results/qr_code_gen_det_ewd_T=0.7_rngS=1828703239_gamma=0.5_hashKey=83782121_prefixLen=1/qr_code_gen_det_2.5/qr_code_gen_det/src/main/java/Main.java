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
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String rendered = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detected = detectPayload(matrix);
            // No side effects, return without printing or external IO
        } catch (IllegalArgumentException e) {
            // Handle exception as needed
        }
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;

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
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= (0x80 >> (i % 8));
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
        reserveSquare(m, 0, 0, 7);
        reserveSquare(m, 0, 14, 7);
        reserveSquare(m, 14, 0, 7);
    }

    private static void reserveSquare(boolean[][] m, int row, int col, int size) {
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                m[i][j] = true;
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, 14);
        FinderPattern.apply(m, 14, 0);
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
        return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(m.length);
        if (order.size() < bitCount) {
            throw new IllegalArgumentException("Bit count exceeds available data cells");
        }
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        applyTemplate(m, row, col, new boolean[][]{
                {true,  true,  true,  true,  true,  true,  true},
                {true,  false, false, false, false, false, true},
                {true,  false, true,  true,  true,  false, true},
                {true,  false, true,  false,  true,  false, true},
                {true,  false, true,  true,  true,  false, true},
                {true,  false, false, false, false, false, true},
                {true,  true,  true,  true,  true,  true,  true}
        });
        applyQuietZone(m, row, col);
    }

    private static void applyTemplate(boolean[][] m, int row, int col, boolean[][] template) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = template[i][j];
            }
        }
    }

    private static void applyQuietZone(boolean[][] m, int row, int col) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                    continue;
                }
                if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        return validateTemplate(m, row, col, new boolean[][]{
                {true,  true,  true,  true,  true,  true,  true},
                {true,  false, false, false, false, false, true},
                {true,  false, true,  true,  true,  false, true},
                {true,  false, true,  false,  true,  false, true},
                {true,  false, true,  true,  true,  false, true},
                {true,  false, false, false, false, false, true},
                {true,  true,  true,  true,  true,  true,  true}
        }) && validateQuietZone(m, row, col);
    }

    private static boolean validateTemplate(boolean[][] m, int row, int col, boolean[][] template) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (m[row + i][col + j] != template[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean validateQuietZone(boolean[][] m, int row, int col) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                    continue;
                }
                if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length) {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                    continue;
                }
                if (row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, 14) && FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        if (m.length != 21) {
            return false;
        }

        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        if (order.size() < 9) {
            return false;
        }

        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 9);
        byte length = (byte) ((headerAndPayload[0] ? 0x80 : 0) +
                              (headerAndPayload[1] ? 0x40 : 0) +
                              (headerAndPayload[2] ? 0x20 : 0) +
                              (headerAndPayload[3] ? 0x10 : 0) +
                              (headerAndPayload[4] ? 0x08 : 0) +
                              (headerAndPayload[5] ? 0x04 : 0) +
                              (headerAndPayload[6] ? 0x02 : 0) +
                              (headerAndPayload[7] ? 0x01 : 0));

        byte expectedChecksum = (byte) ((headerAndPayload[8] ? 0x80 : 0) +
                                       (headerAndPayload[9] ? 0x40 : 0) +
                                       (headerAndPayload[10] ? 0x20 : 0) +
                                       (headerAndPayload[11] ? 0x10 : 0) +
                                       (headerAndPayload[12] ? 0x08 : 0) +
                                       (headerAndPayload[13] ? 0x04 : 0) +
                                       (headerAndPayload[14] ? 0x02 : 0) +
                                       (headerAndPayload[15] ? 0x01 : 0));

        if (order.size() < 9 + length * 8 + 1) {
            return false;
        }

        byte[] payloadBytes = BitEncoder.fromBitsToBytes(ModuleMatrix.readBits(m, 9 + length * 8));
        byte calculatedChecksum = 0;
        for (int i = 1; i < 1 + length; i++) {
            calculatedChecksum += payloadBytes[i];
        }
        calculatedChecksum %= 256;

        return expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkDimensions(m)) {
            throw new IllegalArgumentException("Invalid dimensions");
        }

        if (!Validator.checkFindersAndQuietZones(m)) {
            throw new IllegalArgumentException("Invalid finder patterns or quiet zones");
        }

        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid header or checksum");
        }

        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        if (order.size() < 9) {
            throw new IllegalArgumentException("Insufficient data cells");
        }

        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 9);
        byte length = (byte) ((headerAndPayload[0] ? 0x80 : 0) +
                              (headerAndPayload[1] ? 0x40 : 0) +
                              (headerAndPayload[2] ? 0x20 : 0) +
                              (headerAndPayload[3] ? 0x10 : 0) +
                              (headerAndPayload[4] ? 0x08 : 0) +
                              (headerAndPayload[5] ? 0x04 : 0) +
                              (headerAndPayload[6] ? 0x02 : 0) +
                              (headerAndPayload[7] ? 0x01 : 0));

        if (order.size() < 9 + length * 8 + 1) {
            throw new IllegalArgumentException("Insufficient data cells for payload");
        }

        byte[] payloadBytes = BitEncoder.fromBitsToBytes(ModuleMatrix.readBits(m, 9 + length * 8));
        return new String(payloadBytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}