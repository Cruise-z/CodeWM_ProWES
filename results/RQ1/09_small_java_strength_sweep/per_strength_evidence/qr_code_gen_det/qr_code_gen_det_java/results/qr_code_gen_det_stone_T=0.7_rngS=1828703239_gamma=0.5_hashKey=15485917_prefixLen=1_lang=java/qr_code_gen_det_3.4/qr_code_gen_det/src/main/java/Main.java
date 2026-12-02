import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix matrixBuilder = new ModuleMatrix();
        boolean[][] matrix = matrixBuilder.newMatrix(21);
        matrixBuilder.reserveFinderZones(matrix);
        matrixBuilder.placeFinderPatterns(matrix);
        matrixBuilder.writeBits(matrix, bits);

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);

        String asciiRepresentation = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        int payloadLength = payload.length;
        byte lengthByte = (byte) payloadLength;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        byte[] packet = new byte[payloadLength + 2];
        packet[0] = lengthByte;
        System.arraycopy(payload, 0, packet, 1, payloadLength);
        packet[packet.length - 1] = checksum;

        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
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

    boolean[][] newMatrix(int size) {
        return new boolean[MATRIX_SIZE][MATRIX_SIZE];
    }

    void reserveFinderZones(boolean[][] m) {
        int[] finderPositions = {0, 6, 12};
        for (int pos : finderPositions) {
            for (int row = pos - 1; row <= pos + 7; row++) {
                for (int col = pos - 1; col <= pos + 7; col++) {
                    if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                        m[row][col] = false;
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, 14);
        fp.apply(m, 14, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        boolean[][] reserved = new boolean[MATRIX_SIZE][MATRIX_SIZE];
        reserveFinderZones(reserved);

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!reserved[row][col]) {
                    coordinates.add(new int[]{row, col});
                }
            }
        }
        return coordinates;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload too large for the matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coordinate = coordinates.get(i);
            m[coordinate[0]][coordinate[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coordinate = coordinates.get(i);
            bits[i] = m[coordinate[0]][coordinate[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int TEMPLATE_SIZE = 7;

    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < TEMPLATE_SIZE; i++) {
            for (int j = 0; j < TEMPLATE_SIZE; j++) {
                int r = row + i;
                int c = col + j;
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    m[r][c] = (i == 0 || j == 0 || i == 6 || j == 6 ||
                                (i == 3 && j == 3) ||
                                (i >= 2 && i <= 4 && j >= 2 && j <= 4) ||
                                (i >= 1 && i <= 5 && j >= 1 && j <= 5));
                }
            }
        }
        for (int[] cell : quietZoneCells(row, col)) {
            m[cell[0]][cell[1]] = false;
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        FinderPattern fp = new FinderPattern();
        boolean[][] expected = new boolean[TEMPLATE_SIZE][TEMPLATE_SIZE];
        fp.apply(expected, 0, 0);

        for (int i = 0; i < TEMPLATE_SIZE; i++) {
            for (int j = 0; j < TEMPLATE_SIZE; j++) {
                int r = row + i;
                int c = col + j;
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    if (m[r][c] != expected[i][j]) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (!(r >= row && r <= row + 6 && c >= col && c <= col + 6)) {
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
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
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, 14) &&
               fp.validate(m, 14, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 21 * 21);
        BitEncoder be = new BitEncoder();
        byte[] bytes = be.fromBitsToBytes(bits);

        int expectedPayloadLength = Byte.toUnsignedInt(bytes[0]);
        byte[] payload = new byte[expectedPayloadLength];
        System.arraycopy(bytes, 1, payload, 0, expectedPayloadLength);
        byte expectedChecksum = bytes[bytes.length - 1];

        byte actualChecksum = 0;
        for (byte b : payload) {
            actualChecksum += b;
        }
        actualChecksum %= 256;

        return expectedPayloadLength <= payload.length && expectedChecksum == actualChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!validate(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, 21 * 21);
        BitEncoder be = new BitEncoder();
        byte[] bytes = be.fromBitsToBytes(bits);

        int payloadLength = Byte.toUnsignedInt(bytes[0]);
        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}