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
            for (int row = -1; row <= 7; row++) {
                for (int col = -1; col <= 7; col++) {
                    if (pos + row >= 0 && pos + row < MATRIX_SIZE && pos + col >= 0 && pos + col < MATRIX_SIZE) {
                        m[pos + row][pos + col] = true;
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
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    coordinates.add(new int[]{row, col});
                }
            }
        }
        return coordinates;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }

    private boolean isReserved(int row, int col) {
        int[] finderPositions = {0, 6, 12};
        for (int pos : finderPositions) {
            if ((Math.abs(row - pos) <= 7) && (Math.abs(col - pos) <= 7)) {
                return true;
            }
        }
        return false;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        // 7x7 outer border
        for (int r = -3; r <= 3; r++) {
            for (int c = -3; c <= 3; c++) {
                int newRow = row + r;
                int newCol = col + c;
                if (newRow >= 0 && newRow < 21 && newCol >= 0 && newCol < 21) {
                    m[newRow][newCol] = true;
                }
            }
        }

        // 5x5 inner white ring
        for (int r = -2; r <= 2; r++) {
            for (int c = -2; c <= 2; c++) {
                int newRow = row + r;
                int newCol = col + c;
                if (newRow >= 0 && newRow < 21 && newCol >= 0 && newCol < 21) {
                    m[newRow][newCol] = false;
                }
            }
        }

        // 3x3 black core
        for (int r = -1; r <= 1; r++) {
            for (int c = -1; c <= 1; c++) {
                int newRow = row + r;
                int newCol = col + c;
                if (newRow >= 0 && newRow < 21 && newCol >= 0 && newCol < 21) {
                    m[newRow][newCol] = true;
                }
            }
        }

        // 1x1 white center
        m[row][col] = false;
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int r = -3; r <= 3; r++) {
            for (int c = -3; c <= 3; c++) {
                int newRow = row + r;
                int newCol = col + c;
                if (newRow >= 0 && newRow < 21 && newCol >= 0 && newCol < 21) {
                    boolean expected = (Math.abs(r) <= 3 && Math.abs(c) <= 3) &&
                                       !(Math.abs(r) <= 2 && Math.abs(c) <= 2) &&
                                       (Math.abs(r) <= 1 && Math.abs(c) <= 1) &&
                                       (r == 0 && c == 0) || !m[newRow][newCol];
                    if (m[newRow][newCol] != expected) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -4; r <= 4; r++) {
            for (int c = -4; c <= 4; c++) {
                int newRow = row + r;
                int newCol = col + c;
                if (newRow >= 0 && newRow < 21 && newCol >= 0 && newCol < 21 &&
                    (Math.abs(r) > 3 || Math.abs(c) > 3) &&
                    !m[newRow][newCol]) {
                    quietZone.add(new int[]{newRow, newCol});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < 21; row++) {
            for (int col = 0; col < 21; col++) {
                sb.append(m[row][col] ? '#' : '.');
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
               fp.validate(m, 14, 0) &&
               fp.quietZoneCells(0, 0).stream().allMatch(coord -> !m[coord[0]][coord[1]]) &&
               fp.quietZoneCells(0, 14).stream().allMatch(coord -> !m[coord[0]][coord[1]]) &&
               fp.quietZoneCells(14, 0).stream().allMatch(coord -> !m[coord[0]][coord[1]]);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixBuilder = new ModuleMatrix();
        boolean[] bits = matrixBuilder.readBits(m, 300); // Maximum possible bits for 21x21 - reserved cells
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        int expectedPayloadLength = (bytes[0] & 0xFF); // First byte as unsigned int
        if (bytes.length < expectedPayloadLength + 2) {
            return false;
        }

        int calculatedChecksum = 0;
        for (int i = 0; i < expectedPayloadLength; i++) {
            calculatedChecksum += bytes[1 + i];
        }
        calculatedChecksum %= 256;

        byte actualChecksum = bytes[bytes.length - 1];

        return expectedPayloadLength == bytes.length - 2 && calculatedChecksum == (actualChecksum & 0xFF); // Checksum as unsigned int
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixBuilder = new ModuleMatrix();
        boolean[] bits = matrixBuilder.readBits(m, 300); // Maximum possible bits for 21x21 - reserved cells
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        int payloadLength = bytes[0] & 0xFF; // First byte as unsigned int
        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}