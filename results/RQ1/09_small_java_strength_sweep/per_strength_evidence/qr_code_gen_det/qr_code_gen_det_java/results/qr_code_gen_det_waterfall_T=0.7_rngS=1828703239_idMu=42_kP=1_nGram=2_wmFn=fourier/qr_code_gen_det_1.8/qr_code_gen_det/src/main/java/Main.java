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
                if (isWithinBounds(m, 0 + x, 0 + y) || isWithinBounds(m, 0 + x, m.length - 7 + y) || isWithinBounds(m, m.length - 7 + x, 0 + y)) {
                    m[0 + x][0 + y] = true; // Reserve quiet zone
                    m[0 + x][m.length - 7 + y] = true;
                    m[m.length - 7 + x][0 + y] = true;
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, m.length - 7);
        FinderPattern.apply(m, m.length - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReserved(r, c)) {
                    order.add(new int[]{r, c});
                }
            }
        }
        return order;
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

    private static boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= m.length - 7) || (row >= m.length - 7 && col < 7);
    }

    private static boolean isWithinBounds(boolean[][] m, int row, int col) {
        return row >= 0 && row < m.length && col >= 0 && col < m.length;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int x = -1; x <= 7; x++) {
            for (int y = -1; y <= 7; y++) {
                if (isWithinBounds(m, row + x, col + y)) {
                    boolean isBlack = (Math.abs(x) % 2 == 0 && Math.abs(y) % 2 == 0)
                            || (Math.abs(x) == 1 && Math.abs(y) == 1)
                            || (Math.abs(x) == 2 && Math.abs(y) == 2)
                            || (Math.abs(x) == 3 && Math.abs(y) == 3);
                    m[row + x][col + y] = isBlack;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int x = -1; x <= 7; x++) {
            for (int y = -1; y <= 7; y++) {
                if (isWithinBounds(m, row + x, col + y)) {
                    boolean isBlack = (Math.abs(x) % 2 == 0 && Math.abs(y) % 2 == 0)
                            || (Math.abs(x) == 1 && Math.abs(y) == 1)
                            || (Math.abs(x) == 2 && Math.abs(y) == 2)
                            || (Math.abs(x) == 3 && Math.abs(y) == 3);
                    if (m[row + x][col + y] != isBlack) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int x = -1; x <= 7; x++) {
            for (int y = -1; y <= 7; y++) {
                if ((x <= -1 || x >= 7) || (y <= -1 || y >= 7)) {
                    quietZone.add(new int[]{row + x, col + y});
                }
            }
        }
        return quietZone;
    }

    private static boolean isWithinBounds(boolean[][] m, int row, int col) {
        return row >= 0 && row < m.length && col >= 0 && col < m.length;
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
        return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, m.length - 7) && FinderPattern.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        boolean[] bits = ModuleMatrix.readBits(m, 256);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte expectedLength = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte actualChecksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            actualChecksum += bytes[i];
        }
        return expectedLength == bytes.length - 2 && checksum == actualChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        boolean[] bits = ModuleMatrix.readBits(m, 256);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        byte length = bytes[0];
        byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}