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
        if (payload.length > 253) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
        return packet;
    }

    private static byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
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
        for (int[] zone : FinderPattern.quietZoneCells(0, 0)) {
            m[zone[0]][zone[1]] = false;
        }
        for (int[] zone : FinderPattern.quietZoneCells(0, 14)) {
            m[zone[0]][zone[1]] = false;
        }
        for (int[] zone : FinderPattern.quietZoneCells(14, 0)) {
            m[zone[0]][zone[1]] = false;
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, 14);
        FinderPattern.apply(m, 14, 0);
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
        return FinderPattern.validate(null, row, col);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int r = row - 3; r <= row + 3; r++) {
            for (int c = col - 3; c <= col + 3; c++) {
                if (Math.abs(r - row) == 3 || Math.abs(c - col) == 3 || (Math.abs(r - row) == 1 && Math.abs(c - col) == 1)) {
                    m[r][c] = true;
                } else {
                    m[r][c] = false;
                }
            }
        }
        m[row][col] = true;
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int r = row - 3; r <= row + 3; r++) {
            for (int c = col - 3; c <= col + 3; c++) {
                if (Math.abs(r - row) == 3 || Math.abs(c - col) == 3 || (Math.abs(r - row) == 1 && Math.abs(c - col) == 1)) {
                    if (m != null && !m[r][c]) {
                        return false;
                    }
                } else {
                    if (m != null && m[r][c]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 4; r <= row + 4; r++) {
            for (int c = col - 4; c <= col + 4; c++) {
                if (Math.abs(r - row) == 4 || Math.abs(c - col) == 4) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < m.length; row++) {
            for (int col = 0; col < m[row].length; col++) {
                sb.append(m[row][col] ? '#' : '.');
            }
            if (row < m.length - 1) {
                sb.append('\n');
            }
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
        boolean[] bits = ModuleMatrix.readBits(m, 17);
        byte[] packet = BitEncoder.fromBitsToBytes(bits);
        byte length = packet[0];
        byte checksum = packet[packet.length - 1];
        byte calculatedChecksum = BitEncoder.calculateChecksum(java.util.Arrays.copyOfRange(packet, 1, packet.length - 1));
        return length == packet.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid header or checksum");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 17);
        byte[] packet = BitEncoder.fromBitsToBytes(bits);
        byte length = packet[0];
        byte[] payload = new byte[length];
        System.arraycopy(packet, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}