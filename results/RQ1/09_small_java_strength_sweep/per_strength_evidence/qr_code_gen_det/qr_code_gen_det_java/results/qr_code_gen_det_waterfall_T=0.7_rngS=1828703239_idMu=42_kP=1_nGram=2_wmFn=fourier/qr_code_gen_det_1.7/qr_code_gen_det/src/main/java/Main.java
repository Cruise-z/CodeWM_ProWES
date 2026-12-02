import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the main function is side-effect-free and deterministic
        if (!isValid || !detectedPayload.equals(fixture)) {
            throw new RuntimeException("Test failed");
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
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        if (payload.length > 254) {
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
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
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
        for (int x = -1; x <= 7; x++) {
            for (int y = -1; y <= 7; y++) {
                if (isWithinBounds(m, 0 + x, 0 + y) || isWithinBounds(m, 0 + x, 14 + y) || isWithinBounds(m, 14 + x, 0 + y)) {
                    m[0 + x][0 + y] = false;
                    m[0 + x][14 + y] = false;
                    m[14 + x][0 + y] = false;
                }
            }
        }
    }

    private static boolean isWithinBounds(boolean[][] m, int x, int y) {
        return x >= 0 && x < m.length && y >= 0 && y < m[x].length;
    }

    static void placeFinderPatterns(boolean[][] m) {
        applyFinderPattern(m, 0, 0);
        applyFinderPattern(m, 0, 14);
        applyFinderPattern(m, 14, 0);
    }

    private static void applyFinderPattern(boolean[][] m, int row, int col) {
        for (int x = -1; x <= 7; x++) {
            for (int y = -1; y <= 7; y++) {
                int absX = row + x;
                int absY = col + y;
                if (isWithinBounds(m, absX, absY)) {
                    m[absX][absY] = ((x >= 0 && x <= 6) && (y >= 0 && y <= 6))
                            && !((x >= 2 && x <= 4) && (y >= 2 && y <= 4));
                }
            }
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        return (row <= 7 && col <= 7) || (row <= 7 && col >= 14) || (row >= 14 && col <= 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space in matrix");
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
        // This method is already implemented in ModuleMatrix.applyFinderPattern
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int x = -1; x <= 7; x++) {
            for (int y = -1; y <= 7; y++) {
                int absX = row + x;
                int absY = col + y;
                if (isWithinBounds(m, absX, absY)) {
                    boolean expected = ((x >= 0 && x <= 6) && (y >= 0 && y <= 6))
                            && !((x >= 2 && x <= 4) && (y >= 2 && y <= 4));
                    if (m[absX][absY] != expected) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int x = -2; x <= 8; x++) {
            for (int y = -2; y <= 8; y++) {
                if ((x < 0 || x > 6) || (y < 0 || y > 6)) {
                    quietZone.add(new int[]{row + x, col + y});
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
        return sb.toString().trim();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, 14) && FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 256);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte length = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            calculatedChecksum += bytes[i];
        }
        return length == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 256);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0];
        byte[] payload = Arrays.copyOfRange(bytes, 1, length + 1);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}