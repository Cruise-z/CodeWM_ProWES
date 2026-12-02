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
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    packet[i] |= 0x80 >> j;
                }
            }
        }
        return packet;
    }
}

class ModuleMatrix {
    static boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        for (boolean[] row : matrix) {
            for (int i = 0; i < row.length; i++) {
                row[i] = false;
            }
        }
        return matrix;
    }

    static void reserveFinderZones(boolean[][] m) {
        FinderPattern.applyTemplate(m, 0, 0);  // Top-left
        FinderPattern.applyTemplate(m, 0, 14); // Top-right
        FinderPattern.applyTemplate(m, 14, 0); // Bottom-left
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);  // Top-left
        FinderPattern.apply(m, 0, 14); // Top-right
        FinderPattern.apply(m, 14, 0); // Bottom-left
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!FinderPattern.isReserved(i, j)) {
                    coordinates.add(new int[]{i, j});
                }
            }
        }
        return coordinates;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coordinate = order.get(i);
            m[coordinate[0]][coordinate[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coordinate = order.get(i);
            bits[i] = m[coordinate[0]][coordinate[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] TEMPLATE = {
        {true,  true,  true,  true,  true,  true,  true},
        {true,  false, false, false, false, false, true},
        {true,  false, true,  true,  true,  false, true},
        {true,  false, true,  false,  true,  false, true},
        {true,  false, true,  true,  true,  false, true},
        {true,  false, false, false, false, false, true},
        {true,  true,  true,  true,  true,  true,  true}
    };

    static void applyTemplate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = TEMPLATE[i][j];
            }
        }
    }

    static void apply(boolean[][] m, int row, int col) {
        applyTemplate(m, row, col);

        // Apply quiet zone
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i == -1 || i == 7 || j == -1 || j == 7) && row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    static boolean isReserved(int row, int col) {
        return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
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
        List<int[]> coordinates = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i == -1 || i == 7 || j == -1 || j == 7) && row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
                    coordinates.add(new int[]{row + i, col + j});
                }
            }
        }
        return coordinates;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                if (cell) {
                    sb.append('#');
                } else {
                    sb.append('.');
                }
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
        if (!FinderPattern.validate(m, 0, 0)) {
            return false;
        }
        if (!FinderPattern.validate(m, 0, 14)) {
            return false;
        }
        if (!FinderPattern.validate(m, 14, 0)) {
            return false;
        }

        // Validate quiet zones
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i == -1 || i == 7 || j == -1 || j == 7) && (m[0 + i][0 + j] || m[0 + i][14 + j] || m[14 + i][0 + j])) {
                    return false;
                }
            }
        }

        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerAndPayloadBits = ModuleMatrix.readBits(m, 193);
        byte[] headerAndPayloadBytes = BitEncoder.fromBitsToBytes(headerAndPayloadBits);
        byte length = headerAndPayloadBytes[0];
        byte calculatedChecksum = 0;
        for (int i = 1; i < length + 1; i++) {
            calculatedChecksum += headerAndPayloadBytes[i];
        }
        calculatedChecksum %= 256;
        return calculatedChecksum == headerAndPayloadBytes[length + 1];
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Checksum mismatch or header corruption");
        }

        boolean[] headerAndPayloadBits = ModuleMatrix.readBits(m, 193);
        byte[] headerAndPayloadBytes = BitEncoder.fromBitsToBytes(headerAndPayloadBits);
        byte length = headerAndPayloadBytes[0];
        byte[] payloadBytes = new byte[length];
        System.arraycopy(headerAndPayloadBytes, 1, payloadBytes, 0, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}