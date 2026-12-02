import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensures deterministic behavior without side effects
        if (!valid || !fixture.equals(detectedPayload)) {
            throw new AssertionError("Validation or detection failed");
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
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
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 252) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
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
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;
    private static final int[] FINDERS = {0, 0, 0, 14, 14, 0};

    public boolean[][] newMatrix(int size) {
        return new boolean[MATRIX_SIZE][MATRIX_SIZE];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < FINDERS.length; i += 2) {
            int row = FINDERS[i];
            int col = FINDERS[i + 1];
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        m[r][c] = true; // Reserve all cells around finder pattern
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (int i = 0; i < FINDERS.length; i += 2) {
            int row = FINDERS[i];
            int col = FINDERS[i + 1];
            fp.apply(m, row, col);
        }
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    coordinates.add(new int[]{row, col});
                }
            }
        }
        return coordinates;
    }

    private boolean isReserved(int row, int col) {
        for (int i = 0; i < FINDERS.length; i += 2) {
            int fRow = FINDERS[i];
            int fCol = FINDERS[i + 1];
            if (Math.abs(fRow - row) <= 7 && Math.abs(fCol - col) <= 7) {
                return true;
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload too large for the matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int TEMPLATE_SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        for (int r = 0; r < TEMPLATE_SIZE; r++) {
            for (int c = 0; c < TEMPLATE_SIZE; c++) {
                m[row + r][col + c] = (r == 0 || r == 6 || c == 0 || c == 6) ||
                                      (r == 1 || r == 5 || c == 1 || c == 5) ||
                                      (r == 3 && c == 3) ||
                                      (r == 2 && c == 3) ||
                                      (r == 4 && c == 3) ||
                                      (r == 3 && c == 2) ||
                                      (r == 3 && c == 4);
            }
        }
        for (int[] cell : quietZoneCells(row, col)) {
            m[cell[0]][cell[1]] = false; // Apply quiet zone
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < TEMPLATE_SIZE; r++) {
            for (int c = 0; c < TEMPLATE_SIZE; c++) {
                boolean expected = (r == 0 || r == 6 || c == 0 || c == 6) ||
                                   (r == 1 || r == 5 || c == 1 || c == 5) ||
                                   (r == 3 && c == 3) ||
                                   (r == 2 && c == 3) ||
                                   (r == 4 && c == 3) ||
                                   (r == 3 && c == 2) ||
                                   (r == 3 && c == 4);
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        for (int[] cell : quietZoneCells(row, col)) {
            if (m[cell[0]][cell[1]]) {
                return false; // Check quiet zone
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                if (!(r >= 0 && r < 7 && c >= 0 && c < 7) &&
                    (r >= -1 && r <= 8 && c >= -1 && c <= 8) &&
                    (r != 0 || c != 0)) {
                    quietZone.add(new int[]{row + r, col + c});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < m.length; row++) {
            for (int col = 0; col < m[row].length; col++) {
                sb.append(m[row][col] ? '#' : '.');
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
        boolean[] bits = mm.readBits(m, 252 * 8 + 16); // Maximum possible bits
        BitEncoder be = new BitEncoder();
        byte[] bytes = be.fromBitsToBytes(bits);

        if (bytes[0] + 1 + 1 > bytes.length) {
            return false; // Length exceeds available bytes
        }
        int payloadLength = bytes[0];
        byte computedChecksum = 0;
        for (int i = 0; i < payloadLength; i++) {
            computedChecksum += bytes[i + 1];
        }
        return bytes[payloadLength + 1] == computedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Matrix is not valid");
        }

        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 252 * 8 + 16); // Maximum possible bits
        BitEncoder be = new BitEncoder();
        byte[] bytes = be.fromBitsToBytes(bits);

        int payloadLength = bytes[0];
        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}