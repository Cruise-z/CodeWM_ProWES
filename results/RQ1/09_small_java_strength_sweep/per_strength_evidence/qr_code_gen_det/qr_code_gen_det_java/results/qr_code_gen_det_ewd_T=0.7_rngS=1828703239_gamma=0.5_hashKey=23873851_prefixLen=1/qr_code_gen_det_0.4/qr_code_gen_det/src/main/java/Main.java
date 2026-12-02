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
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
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
    private static final int FINDER_SIZE = 7;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int x = 0; x < FINDER_SIZE + 2 * QUIET_ZONE_SIZE; x++) {
            for (int y = 0; y < FINDER_SIZE + 2 * QUIET_ZONE_SIZE; y++) {
                if (x < FINDER_SIZE + QUIET_ZONE_SIZE && y < FINDER_SIZE + QUIET_ZONE_SIZE) {
                    m[x][y] = true; // Mark as reserved
                }
                if (x >= SIZE - (FINDER_SIZE + QUIET_ZONE_SIZE) && y < FINDER_SIZE + QUIET_ZONE_SIZE) {
                    m[x][y] = true; // Mark as reserved
                }
                if (x < FINDER_SIZE + QUIET_ZONE_SIZE && y >= SIZE - (FINDER_SIZE + QUIET_ZONE_SIZE)) {
                    m[x][y] = true; // Mark as reserved
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - FINDER_SIZE);
        fp.apply(m, SIZE - FINDER_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int x, int y) {
        return (x < FINDER_SIZE + QUIET_ZONE_SIZE && y < FINDER_SIZE + QUIET_ZONE_SIZE) ||
               (x >= SIZE - (FINDER_SIZE + QUIET_ZONE_SIZE) && y < FINDER_SIZE + QUIET_ZONE_SIZE) ||
               (x < FINDER_SIZE + QUIET_ZONE_SIZE && y >= SIZE - (FINDER_SIZE + QUIET_ZONE_SIZE));
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[1]][pos[0]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[1]][pos[0]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if ((i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) || 
                    (i >= 2 && i <= 4 && j >= 2 && j <= 4) || 
                    (i == 3 && j == 3)) {
                    m[row + i][col + j] = true;
                } else {
                    m[row + i][col + j] = false;
                }
            }
        }
        for (int i = -QUIET_ZONE_SIZE; i <= SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= SIZE + QUIET_ZONE_SIZE; j++) {
                if (i < 0 || i >= ModuleMatrix.SIZE || j < 0 || j >= ModuleMatrix.SIZE) continue;
                if (i >= row - QUIET_ZONE_SIZE && i <= row + SIZE + QUIET_ZONE_SIZE &&
                    j >= col - QUIET_ZONE_SIZE && j <= col + SIZE + QUIET_ZONE_SIZE &&
                    !(i >= row && i < row + SIZE && j >= col && j < col + SIZE)) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if ((i == 0 || i == SIZE - 1 || j == 0 || j == SIZE - 1) || 
                    (i >= 2 && i <= 4 && j >= 2 && j <= 4) || 
                    (i == 3 && j == 3)) {
                    if (!m[row + i][col + j]) return false;
                } else {
                    if (m[row + i][col + j]) return false;
                }
            }
        }
        for (int i = -QUIET_ZONE_SIZE; i <= SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= SIZE + QUIET_ZONE_SIZE; j++) {
                if (i < 0 || i >= ModuleMatrix.SIZE || j < 0 || j >= ModuleMatrix.SIZE) continue;
                if (i >= row - QUIET_ZONE_SIZE && i <= row + SIZE + QUIET_ZONE_SIZE &&
                    j >= col - QUIET_ZONE_SIZE && j <= col + SIZE + QUIET_ZONE_SIZE &&
                    !(i >= row && i < row + SIZE && j >= col && j < col + SIZE)) {
                    if (m[row + i][col + j]) return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -QUIET_ZONE_SIZE; i <= SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= SIZE + QUIET_ZONE_SIZE; j++) {
                if (i < 0 || i >= ModuleMatrix.SIZE || j < 0 || j >= ModuleMatrix.SIZE) continue;
                if (i >= row - QUIET_ZONE_SIZE && i <= row + SIZE + QUIET_ZONE_SIZE &&
                    j >= col - QUIET_ZONE_SIZE && j <= col + SIZE + QUIET_ZONE_SIZE &&
                    !(i >= row && i < row + SIZE && j >= col && j < col + SIZE)) {
                    quietZone.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int y = 0; y < m.length; y++) {
            for (int x = 0; x < m[y].length; x++) {
                sb.append(m[y][x] ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == SIZE && m[0].length == SIZE;
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, SIZE - FINDER_SIZE) &&
               fp.validate(m, SIZE - FINDER_SIZE, 0);
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixModule.dataCellsOrder(SIZE);
        boolean[] bits = matrixModule.readBits(m, order.size());

        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int payloadLength = bytes[0] & 0xFF;
        int expectedChecksum = bytes[payloadLength + 1] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 1; i <= payloadLength; i++) {
            calculatedChecksum += (bytes[i] & 0xFF);
        }
        calculatedChecksum %= 256;
        return payloadLength <= bytes.length - 2 && expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    private static final int SIZE = 21;

    public String decode(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixModule.dataCellsOrder(SIZE);
        boolean[] bits = matrixModule.readBits(m, order.size());

        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        int payloadLength = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);
        int expectedChecksum = bytes[payloadLength + 1] & 0xFF;
        int calculatedChecksum = 0;
        for (byte b : payloadBytes) {
            calculatedChecksum += (b & 0xFF);
        }
        calculatedChecksum %= 256;
        if (expectedChecksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}