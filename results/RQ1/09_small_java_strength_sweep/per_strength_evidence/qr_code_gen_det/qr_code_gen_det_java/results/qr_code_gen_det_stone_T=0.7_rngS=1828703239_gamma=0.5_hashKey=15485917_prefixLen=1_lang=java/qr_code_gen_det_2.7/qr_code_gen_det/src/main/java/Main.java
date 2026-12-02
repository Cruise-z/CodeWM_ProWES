import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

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
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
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
                bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + j] ? 1 : 0));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int x = 0; x < FINDER_SIZE + 2 * QUIET_ZONE; x++) {
            for (int y = 0; y < FINDER_SIZE + 2 * QUIET_ZONE; y++) {
                if (x >= QUIET_ZONE && y >= QUIET_ZONE && x < FINDER_SIZE + QUIET_ZONE && y < FINDER_SIZE + QUIET_ZONE) {
                    continue;
                }
                int[] coord = {y, x};
                if (isInReservedZone(coord)) {
                    m[y][x] = true;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, 14);
        fp.apply(m, 14, 0);
    }

    private boolean isInReservedZone(int[] coord) {
        int[] zones[] = {
            {0, 0}, {0, 14}, {14, 0}
        };
        for (int[] z : zones) {
            if (Math.abs(coord[0] - z[0]) <= FINDER_SIZE + 2 * QUIET_ZONE &&
                Math.abs(coord[1] - z[1]) <= FINDER_SIZE + 2 * QUIET_ZONE) {
                return true;
            }
        }
        return false;
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isInReservedZone(new int[]{y, x})) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            m[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                int r = row + y;
                int c = col + x;
                boolean color = ((y == 0 || y == 6 || x == 0 || x == 6) ^ (y == 3 && x == 3));
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    m[r][c] = color;
                }
            }
        }
        for (int[] qz : quietZoneCells(row, col)) {
            m[qz[0]][qz[1]] = false;
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                int r = row + y;
                int c = col + x;
                boolean expected = ((y == 0 || y == 6 || x == 0 || x == 6) ^ (y == 3 && x == 3));
                if (r >= 0 && r < 21 && c >= 0 && c < 21 && m[r][c] != expected) {
                    return false;
                }
            }
        }
        for (int[] qz : quietZoneCells(row, col)) {
            if (m[qz[0]][qz[1]]) {
                return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if ((y < 0 || y > 6 || x < 0 || x > 6) && row + y >= 0 && row + y < 21 && col + x >= 0 && col + x < 21) {
                    quietZone.add(new int[]{row + y, col + x});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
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
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, 14) &&
               fp.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        List<int[]> order = mm.dataCellsOrder(21);
        int bitCount = 8; // Length byte
        boolean[] lengthBits = mm.readBits(m, bitCount);
        byte length = be.fromBitsToBytes(lengthBits)[0];

        bitCount = length * 8;
        boolean[] payloadBits = mm.readBits(m, bitCount + 8 + 8);
        byte[] payload = be.fromBitsToBytes(payloadBits);

        bitCount = 8;
        boolean[] checksumBits = mm.readBits(m, bitCount);
        byte checksum = be.fromBitsToBytes(checksumBits)[0];

        byte calculatedChecksum = 0;
        for (byte b : payload) {
            calculatedChecksum += b;
        }
        calculatedChecksum %= 256;

        return length == payload.length && checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid checksum");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        List<int[]> order = mm.dataCellsOrder(21);
        int bitCount = 8; // Length byte
        boolean[] lengthBits = mm.readBits(m, bitCount);
        byte length = be.fromBitsToBytes(lengthBits)[0];

        bitCount = length * 8;
        boolean[] payloadBits = mm.readBits(m, bitCount);
        byte[] payload = be.fromBitsToBytes(payloadBits);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}