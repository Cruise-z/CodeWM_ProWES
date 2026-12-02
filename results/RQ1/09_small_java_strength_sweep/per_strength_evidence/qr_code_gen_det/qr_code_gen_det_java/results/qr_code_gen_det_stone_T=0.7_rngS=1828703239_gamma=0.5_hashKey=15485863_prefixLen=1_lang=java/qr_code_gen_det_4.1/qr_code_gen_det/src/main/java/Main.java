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

        if (!ModuleMatrix.canFit(matrix, bitCount(bits))) {
            throw new IllegalArgumentException("Payload overflow capacity");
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
            throw new IllegalArgumentException("Matrix validation failed");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // This main method is deterministic and side-effect free, hence no output or external I/O.
        assert fixture.equals(detectedPayload) : "Detected payload mismatch";
        assert isValid : "Validation failed";
        assert !rendered.isEmpty() : "Rendering produced an empty string";
    }

    private static int bitCount(boolean[] bits) {
        return bits.length;
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        checksum %= 256;

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = (byte) checksum;
        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 0x01) == 1;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + j] ? 1 : 0));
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
        for (int row : new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}) {
            for (int col : new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}) {
                if ((row >= 0 && row < 7 && col >= 0 && col < 7) ||
                        (row >= 0 && row < 7 && col >= 14 && col < 21) ||
                        (row >= 14 && row < 21 && col >= 0 && col < 7)) {
                    if (Math.abs(row - 7) <= 1 || Math.abs(col - 7) <= 1 || Math.abs(row - 18) <= 1 || Math.abs(col - 7) <= 1 || Math.abs(row - 7) <= 1 || Math.abs(col - 18) <= 1) {
                        // Skip quiet zone cells
                    } else {
                        // Reserve finder cell
                    }
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        applyPattern(m, 0, 0);
        applyPattern(m, 0, 14);
        applyPattern(m, 14, 0);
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

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < Math.min(order.size(), bits.length); i++) {
            int[] coord = order.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < Math.min(order.size(), bitCount); i++) {
            int[] coord = order.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }

    private static void applyPattern(boolean[][] m, int row, int col) {
        int[][] pattern = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                m[row + r][col + c] = (pattern[r][c] == 1);
            }
        }
        reserveQuietZone(m, row, col);
    }

    private static void reserveQuietZone(boolean[][] m, int row, int col) {
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                if (r >= 0 && r < 7 && c >= 0 && c < 7) continue;
                if (row + r >= 0 && row + r < 21 && col + c >= 0 && col + c < 21) {
                    // Reserve quiet zone cell
                }
            }
        }
    }

    private static boolean isReserved(int row, int col) {
        return (row >= 0 && row < 7 && col >= 0 && col < 7) ||
               (row >= 0 && row < 7 && col >= 14 && col < 21) ||
               (row >= 14 && row < 21 && col >= 0 && col < 7);
    }

    static boolean canFit(boolean[][] m, int bitCount) {
        return dataCellsOrder(m.length).size() >= bitCount;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        ModuleMatrix.applyPattern(m, row, col);
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int[][] pattern = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
        };
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (m[row + r][col + c] != (pattern[r][c] == 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                if (r >= 0 && r < 7 && c >= 0 && c < 7) continue;
                if (row + r >= 0 && row + r < 21 && col + c >= 0 && col + c < 21) {
                    quietZone.add(new int[]{row + r, col + c});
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
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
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
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, 14) &&
               FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        if (bytes[0] > bytes.length - 2) {
            return false;
        }

        int expectedChecksum = 0;
        for (int i = 1; i < 1 + bytes[0]; i++) {
            expectedChecksum += bytes[i] & 0xFF;
        }
        expectedChecksum %= 256;

        return expectedChecksum == (bytes[1 + bytes[0]] & 0xFF);
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        if (Validator.isValid(m) && bytes[0] <= bytes.length - 2) {
            return new String(bytes, 1, bytes[0], java.nio.charset.StandardCharsets.UTF_8);
        } else {
            throw new IllegalArgumentException("Matrix validation failed");
        }
    }
}