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
        String detectedPayload = detectPayload(matrix);

        // Ensure everything works as expected
        assert ascii != null && !ascii.isEmpty();
        assert isValid;
        assert payload.equals(detectedPayload);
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
        int index = 0;
        for (byte b : packet) {
            for (int i = 7; i >= 0; i--) {
                bits[index++] = (b & (1 << i)) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        int index = 0;
        for (int i = 0; i < bits.length; i += 8) {
            byte b = 0;
            for (int j = 0; j < 8; j++) {
                b |= (bits[i + j] ? 1 : 0) << (7 - j);
            }
            bytes[index++] = b;
        }
        return bytes;
    }
}

class ModuleMatrix {
    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        int[][] corners = {{0, 0}, {0, m.length - 7}, {m.length - 7, 0}};
        for (int[] corner : corners) {
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if (r >= 0 && r < 7 && c >= 0 && c < 7) {
                        m[corner[0] + r][corner[1] + c] = true; // Reserve finder pattern area
                    } else {
                        m[corner[0] + r][corner[1] + c] = false; // Reserve quiet zone
                    }
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, m.length - 7);
        fp.apply(m, m.length - 7, 0);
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

    private static boolean isReserved(int row, int col) {
        int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
        for (int[] corner : corners) {
            int dr = Math.abs(row - corner[0]);
            int dc = Math.abs(col - corner[1]);
            if ((dr <= 7 && dc <= 7) || (dr <= 1 && dc <= 7) || (dr <= 7 && dc <= 1)) {
                return true;
            }
        }
        return false;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        int index = 0;
        for (int[] cell : order) {
            if (index < bits.length) {
                m[cell[0]][cell[1]] = bits[index++];
            } else {
                break;
            }
        }
        if (index < bits.length) {
            throw new IllegalArgumentException("Payload too large to fit in matrix");
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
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
                m[row + r][col + c] = pattern[r][c] == 1;
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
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

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                if (r < 0 || r > 6 || c < 0 || c > 6) {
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
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, m.length - 7) && fp.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        int length = ModuleMatrix.readBits(m, 8)[0];
        boolean[] bits = ModuleMatrix.readBits(m, length * 8 + 16);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        byte calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;

        return length <= 18 && calculatedChecksum == bytes[length];
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        int length = ModuleMatrix.readBits(m, 8)[0];
        boolean[] bits = ModuleMatrix.readBits(m, length * 8 + 16);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        byte calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;

        if (calculatedChecksum != bytes[length]) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(bytes, 0, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}