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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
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

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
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
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                set(m, 0 + i, 0 + j, false); // TL
                set(m, 0 + i, 14 + j, false); // TR
                set(m, 14 + i, 0 + j, false); // BL
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        applyTemplate(m, 0, 0); // TL
        applyTemplate(m, 0, 14); // TR
        applyTemplate(m, 14, 0); // BL
    }

    private static void applyTemplate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                set(m, row + i, col + j, ((i + j) % 2 == 0) || (i == 1 && j >= 1 && j <= 5) || (i == 5 && j >= 1 && j <= 5) || (j == 1 && i >= 1 && i <= 5) || (j == 5 && i >= 1 && i <= 5));
            }
        }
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

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            set(m, order.get(i)[0], order.get(i)[1], bits[i]);
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = get(m, order.get(i)[0], order.get(i)[1]);
        }
        return bits;
    }

    private static void set(boolean[][] m, int row, int col, boolean value) {
        if (row >= 0 && row < m.length && col >= 0 && col < m[0].length) {
            m[row][col] = value;
        }
    }

    private static boolean get(boolean[][] m, int row, int col) {
        if (row >= 0 && row < m.length && col >= 0 && col < m[0].length) {
            return m[row][col];
        }
        return false;
    }

    private static boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        ModuleMatrix.applyTemplate(m, row, col);
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (((i + j) % 2 == 0) || (i == 1 && j >= 1 && j <= 5) || (i == 5 && j >= 1 && j <= 5) || (j == 1 && i >= 1 && i <= 5) || (j == 5 && i >= 1 && i <= 5)) {
                    if (!ModuleMatrix.get(m, row + i, col + j)) return false;
                } else {
                    if (ModuleMatrix.get(m, row + i, col + j)) return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i < 0 || i > 6 || j < 0 || j > 6) {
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
                sb.append(cell ? "#" : ".");
            }
            sb.append("\n");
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
        boolean[][] subMatrix = new boolean[21][21];
        System.arraycopy(m, 0, subMatrix, 0, 21);
        boolean[] bits = ModuleMatrix.readBits(subMatrix, 196);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        if (bytes.length < 2) return false;
        int length = bytes[0] & 0xFF;
        if (bytes.length < 2 + length) return false;

        byte calculatedChecksum = 0;
        for (int i = 1; i < 1 + length; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;

        return bytes[1 + length] == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[][] subMatrix = new boolean[21][21];
        System.arraycopy(m, 0, subMatrix, 0, 21);
        boolean[] bits = ModuleMatrix.readBits(subMatrix, 196);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid payload");
        }
        int length = bytes[0] & 0xFF;
        if (bytes.length < 2 + length) {
            throw new IllegalArgumentException("Invalid payload");
        }

        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}