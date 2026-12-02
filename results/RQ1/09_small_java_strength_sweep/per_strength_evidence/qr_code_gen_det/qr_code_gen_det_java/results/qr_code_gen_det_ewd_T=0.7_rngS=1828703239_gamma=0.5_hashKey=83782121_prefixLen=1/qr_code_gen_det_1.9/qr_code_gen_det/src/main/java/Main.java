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
        boolean[][] matrix = encodeToMatrix(payload);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detected = detectPayload(matrix);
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
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 1 << (7 - j);
                }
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
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
                m[i][14 - j] = true;
                m[14 - i][j] = true;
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
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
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
        applyTemplate(m, row, col, true);
        applyTemplate(m, row + 1, col + 1, false);
        applyTemplate(m, row + 2, col + 2, true);
    }

    private static void applyTemplate(boolean[][] m, int row, int col, boolean value) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if ((i == 0 || i == 6 || j == 0 || j == 6) == value) {
                    m[row + i][col + j] = value;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        return validateTemplate(m, row, col, true)
                && !validateTemplate(m, row + 1, col + 1, false)
                && validateTemplate(m, row + 2, col + 2, true);
    }

    private static boolean validateTemplate(boolean[][] m, int row, int col, boolean value) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if ((i == 0 || i == 6 || j == 0 || j == 6) == value) {
                    if (m[row + i][col + j] != value) {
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
                sb.append(cell ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m)
                && checkFindersAndQuietZones(m)
                && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0)
                && FinderPattern.validate(m, 0, 14)
                && FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[][] subMatrix = new boolean[21][21];
        System.arraycopy(m, 0, subMatrix, 0, 21);
        boolean[] bits = ModuleMatrix.readBits(subMatrix, 176);
        byte[] packet = BitEncoder.fromBitsToBytes(bits);

        byte length = packet[0];
        if (length > 171) {
            return false;
        }

        byte expectedChecksum = 0;
        for (int i = 1; i < 1 + length; i++) {
            expectedChecksum += packet[i];
        }

        return expectedChecksum == packet[length + 1];
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkDimensions(m) || !Validator.checkFindersAndQuietZones(m)) {
            throw new IllegalArgumentException("Invalid finder patterns or dimensions");
        }

        boolean[][] subMatrix = new boolean[21][21];
        System.arraycopy(m, 0, subMatrix, 0, 21);
        boolean[] bits = ModuleMatrix.readBits(subMatrix, 176);
        byte[] packet = BitEncoder.fromBitsToBytes(bits);

        byte length = packet[0];
        byte expectedChecksum = 0;
        for (int i = 1; i < 1 + length; i++) {
            expectedChecksum += packet[i];
        }

        if (expectedChecksum != packet[length + 1]) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(packet, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}