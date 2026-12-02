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
    static final int SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;  // Top-left
                m[i][SIZE - 7 + j] = true;  // Top-right
                m[SIZE - 7 + i][j] = true;  // Bottom-left
            }
        }
        FinderPattern.quietZoneCells(0, 0).forEach(pos -> m[pos[0]][pos[1]] = false);
        FinderPattern.quietZoneCells(0, SIZE - 7).forEach(pos -> m[pos[0]][pos[1]] = false);
        FinderPattern.quietZoneCells(SIZE - 7, 0).forEach(pos -> m[pos[0]][pos[1]] = false);
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, SIZE - 7);
        FinderPattern.apply(m, SIZE - 7, 0);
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
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private static boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) ||  // Top-left
               (row < 7 && col >= SIZE - 7) ||  // Top-right
               (row >= SIZE - 7 && col < 7);  // Bottom-left
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (Math.abs(i) <= 1 && Math.abs(j) <= 1 ||
                    Math.abs(i) == 3 && Math.abs(j) == 3 ||
                    Math.abs(i) == 5 && Math.abs(j) == 5) {
                    m[row + i][col + j] = true;
                } else if (Math.abs(i) <= 5 && Math.abs(j) <= 5) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                boolean expected;
                if (Math.abs(i) <= 1 && Math.abs(j) <= 1 ||
                    Math.abs(i) == 3 && Math.abs(j) == 3 ||
                    Math.abs(i) == 5 && Math.abs(j) == 5) {
                    expected = true;
                } else if (Math.abs(i) <= 5 && Math.abs(j) <= 5) {
                    expected = false;
                } else {
                    continue;
                }
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -2; i <= 8; i++) {
            for (int j = -2; j <= 8; j++) {
                if ((i < 0 || i > 6) && (j < 0 || j > 6)) {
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
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j] ? '#' : '.');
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
               FinderPattern.validate(m, ModuleMatrix.SIZE - 7, 0) &&
               FinderPattern.quietZoneCells(0, 0).stream().allMatch(pos -> !m[pos[0]][pos[1]]) &&
               FinderPattern.quietZoneCells(0, ModuleMatrix.SIZE - 7).stream().allMatch(pos -> !m[pos[0]][pos[1]]) &&
               FinderPattern.quietZoneCells(ModuleMatrix.SIZE - 7, 0).stream().allMatch(pos -> !m[pos[0]][pos[1]]);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE).size());
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int length = bytes[0] & 0xFF;
        byte calculatedChecksum = 0;
        for (int i = 1; i < length + 1; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;
        return calculatedChecksum == (bytes[length + 1] & 0xFF);
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE).size());
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}