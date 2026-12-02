
import java.util.ArrayList;
import java.util.Arrays;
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
        moduleMatrix.placeFinderPatterns(matrix, finderPattern);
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
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes.");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = calculateChecksum(payload);
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
        }
        return (byte) (checksum % 256);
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
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[y][x] = true;
                m[y][m.length - 7 + x] = true;
                m[m.length - 7 + y][x] = true;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
        fp.apply(m, 0, 0);
        fp.apply(m, 0, m.length - 7);
        fp.apply(m, m.length - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int x, int y) {
        return (x < 8 && y < 8) || (x < 8 && y > 12) || (x > 12 && y < 8);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(m.length);
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[row + y][col + x] = (y == 0 || y == 6 || x == 0 || x == 6) || (y == 1 || y == 5 || x == 1 || x == 5)
                        || (y == 2 || y == 4 || x == 2 || x == 4) || (y == 3 && x == 3);
            }
        }
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if (x >= 0 && x < 7 && y >= 0 && y < 7) continue;
                m[row + y][col + x] = false;
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                boolean expected = (y == 0 || y == 6 || x == 0 || x == 6) || (y == 1 || y == 5 || x == 1 || x == 5)
                        || (y == 2 || y == 4 || x == 2 || x == 4) || (y == 3 && x == 3);
                if (m[row + y][col + x] != expected) {
                    return false;
                }
            }
        }
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if (x >= 0 && x < 7 && y >= 0 && y < 7) continue;
                if (m[row + y][col + x]) {
                    return false;
                }
            }
        }
        return true;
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
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 192); // 24 bytes * 8 bits per byte
        byte[] bytes = be.fromBitsToBytes(bits);
        int payloadLength = bytes[0] & 0xFF;
        if (payloadLength > 255 || payloadLength > bytes.length - 2) {
            return false;
        }
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + payloadLength);
        byte checksum = bytes[1 + payloadLength];
        return checksum == be.calculateChecksum(payload);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 192); // 24 bytes * 8 bits per byte
        byte[] bytes = be.fromBitsToBytes(bits);
        int payloadLength = bytes[0] & 0xFF;
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + payloadLength);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}