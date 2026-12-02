import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        Validator validator = new Validator();
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = calculateChecksum(payload);
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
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
    private static final int SIZE = 21;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int FINDER_PATTERN_SIZE = 7;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < FINDER_PATTERN_SIZE + 2 * QUIET_ZONE_SIZE; i++) {
            for (int j = 0; j < FINDER_PATTERN_SIZE + 2 * QUIET_ZONE_SIZE; j++) {
                if (i < FINDER_PATTERN_SIZE && j < FINDER_PATTERN_SIZE) {
                    continue;
                }
                if (i >= SIZE - FINDER_PATTERN_SIZE - 2 * QUIET_ZONE_SIZE &&
                    j >= SIZE - FINDER_PATTERN_SIZE - 2 * QUIET_ZONE_SIZE) {
                    continue;
                }
                if (i < FINDER_PATTERN_SIZE && j >= SIZE - FINDER_PATTERN_SIZE - 2 * QUIET_ZONE_SIZE) {
                    continue;
                }
                m[i][j] = false;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - FINDER_PATTERN_SIZE - 2 * QUIET_ZONE_SIZE);
        fp.apply(m, SIZE - FINDER_PATTERN_SIZE - 2 * QUIET_ZONE_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (isReservedCell(i, j)) {
                    continue;
                }
                order.add(new int[]{i, j});
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        int quietZoneOffset = QUIET_ZONE_SIZE;
        int finderPatternSize = FINDER_PATTERN_SIZE;
        return (row < finderPatternSize + 2 * quietZoneOffset && col < finderPatternSize + 2 * quietZoneOffset) ||
               (row < finderPatternSize + 2 * quietZoneOffset && col >= SIZE - finderPatternSize - 2 * quietZoneOffset) ||
               (row >= SIZE - finderPatternSize - 2 * quietZoneOffset && col < finderPatternSize + 2 * quietZoneOffset);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space to write all bits");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] position = order.get(i);
            m[position[0]][position[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] position = order.get(i);
            bits[i] = m[position[0]][position[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                m[row + i][col + j] = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                      (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) ||
                                      (i == 3 && j == 3);
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean expected = (i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) ||
                                  (i == 1 || i == SIZE - 2 || j == 1 || j == SIZE - 2) ||
                                  (i == 3 && j == 3);
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - 1; i <= row + SIZE; i++) {
            for (int j = col - 1; j <= col + SIZE; j++) {
                if (i < 0 || i >= ModuleMatrix.SIZE || j < 0 || j >= ModuleMatrix.SIZE) {
                    continue;
                }
                if (i >= row && i < row + ModuleMatrix.FINDER_PATTERN_SIZE &&
                    j >= col && j < col + ModuleMatrix.FINDER_PATTERN_SIZE) {
                    continue;
                }
                quietZone.add(new int[]{i, j});
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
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
    private static final int SIZE = 21;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && m[0].length == SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, SIZE - fp.SIZE - 2) &&
               fp.validate(m, SIZE - fp.SIZE - 2, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        List<int[]> order = matrixModule.dataCellsOrder(SIZE);
        boolean[] bits = new boolean[order.size()];
        for (int i = 0; i < order.size(); i++) {
            int[] position = order.get(i);
            bits[i] = m[position[0]][position[1]];
        }

        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int headerLength = bytes[0] & 0xFF;
        byte[] payload = new byte[headerLength];
        System.arraycopy(bytes, 1, payload, 0, headerLength);
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = encoder.calculateChecksum(payload);

        return headerLength == payload.length && checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        Validator validator = new Validator();

        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        List<int[]> order = matrixModule.dataCellsOrder(ModuleMatrix.SIZE);
        boolean[] bits = new boolean[order.size()];
        for (int i = 0; i < order.size(); i++) {
            int[] position = order.get(i);
            bits[i] = m[position[0]][position[1]];
        }

        byte[] bytes = encoder.fromBitsToBytes(bits);
        int headerLength = bytes[0] & 0xFF;
        byte[] payload = new byte[headerLength];
        System.arraycopy(bytes, 1, payload, 0, headerLength);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}