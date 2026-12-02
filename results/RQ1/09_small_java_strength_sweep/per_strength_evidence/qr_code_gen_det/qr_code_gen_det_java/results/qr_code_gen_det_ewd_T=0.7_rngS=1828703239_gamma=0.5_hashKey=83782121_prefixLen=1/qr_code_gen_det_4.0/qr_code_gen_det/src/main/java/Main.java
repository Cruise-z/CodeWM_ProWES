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
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String renderedMatrix = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String decodedPayload = detectPayload(matrix);
            // No side effects, just ensuring the methods work as expected
        } catch (IllegalArgumentException e) {
            // Exception handling as per the requirement
        }
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = (byte) 0;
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
        for (int i = 0; i < packet.length; ++i) {
            for (int j = 0; j < 8; ++j) {
                bits[i * 8 + 7 - j] = ((packet[i] & (1 << j)) != 0);
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; ++i) {
            if (bits[i]) {
                bytes[i / 8] |= (1 << (7 - i % 8));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    static final int MATRIX_SIZE = 21;
    static final List<int[]> FINDER_COORDINATES;

    static {
        FINDER_COORDINATES = List.of(
                new int[]{0, 0},
                new int[]{0, 14},
                new int[]{14, 0}
        );
    }

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (var coord : FINDER_COORDINATES) {
            for (int i = -2; i <= 9; ++i) {
                for (int j = -2; j <= 9; ++j) {
                    int row = coord[0] + i;
                    int col = coord[1] + j;
                    if (row >= 0 && row < m.length && col >= 0 && col < m[0].length) {
                        m[row][col] = true;
                    }
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (var coord : FINDER_COORDINATES) {
            fp.apply(m, coord[0], coord[1]);
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        return (row <= 7 && col <= 7) ||
               (row <= 7 && col >= 14) ||
               (row >= 14 && col <= 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        var order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflow or corruption detected");
        }
        for (int i = 0; i < bits.length; ++i) {
            var coord = order.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        var order = dataCellsOrder(MATRIX_SIZE);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Payload overflow or corruption detected");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; ++i) {
            var coord = order.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static final boolean[][] TEMPLATE;

    static {
        TEMPLATE = new boolean[][]{
                {true, true, true, true, true, true, true},
                {true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true}
        };
    }

    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; ++i) {
            for (int j = 0; j < 7; ++j) {
                m[row + i][col + j] ^= TEMPLATE[i][j];
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; ++i) {
            for (int j = 0; j < 7; ++j) {
                if (m[row + i][col + j] != TEMPLATE[i][j]) {
                    return false;
                }
            }
        }
        return checkQuietZones(m, row, col);
    }

    private boolean checkQuietZones(boolean[][] m, int row, int col) {
        var quietZoneCells = quietZoneCells(row, col);
        for (var coord : quietZoneCells) {
            if (coord[0] < 0 || coord[0] >= m.length || coord[1] < 0 || coord[1] >= m[0].length || m[coord[0]][coord[1]]) {
                return false;
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -2; i < 0; ++i) {
            for (int j = -2; j < 9; ++j) {
                cells.add(new int[]{row + i, col + j});
            }
        }
        for (int i = 7; i < 9; ++i) {
            for (int j = -2; j < 9; ++j) {
                cells.add(new int[]{row + i, col + j});
            }
        }
        for (int i = -2; i < 9; ++i) {
            for (int j = -2; j < 0; ++j) {
                cells.add(new int[]{row + i, col + j});
            }
            for (int j = 7; j < 9; ++j) {
                cells.add(new int[]{row + i, col + j});
            }
        }
        return cells;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; ++i) {
            for (int j = 0; j < m[0].length; ++j) {
                if (m[i][j]) {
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
        return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return ModuleMatrix.FINDER_COORDINATES.stream()
                .allMatch(coord -> fp.validate(m, coord[0], coord[1]));
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        var bits = ModuleMatrix.readBits(m, m.length * m[0].length);
        var bytes = BitEncoder.fromBitsToBytes(bits);

        byte expectedLength = bytes[0];
        byte actualCheck = bytes[expectedLength + 1];
        byte calculatedChecksum = (byte) 0;
        for (int i = 1; i < expectedLength + 1; ++i) {
            calculatedChecksum += bytes[i];
        }

        return bytes.length >= expectedLength + 2 &&
               calculatedChecksum == actualCheck;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }
        var bits = ModuleMatrix.readBits(m, m.length * m[0].length);
        var bytes = BitEncoder.fromBitsToBytes(bits);

        byte expectedLength = bytes[0];
        if (bytes.length < expectedLength + 2) {
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }

        byte calculatedChecksum = (byte) 0;
        for (int i = 1; i < expectedLength + 1; ++i) {
            calculatedChecksum += bytes[i];
        }
        if (calculatedChecksum != bytes[expectedLength + 1]) {
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }

        return new String(bytes, 1, expectedLength, java.nio.charset.StandardCharsets.UTF_8);
    }
}