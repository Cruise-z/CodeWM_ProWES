import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(fixture);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);

            // Ensure everything works as expected
            assert asciiRendering.equals(renderAscii(matrix));
            assert isValid;
            assert detectedPayload.equals(fixture);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] packet = encoder.buildPacket(encoder.utf8Bytes(payload));
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixGenerator = new ModuleMatrix();
        boolean[][] matrix = matrixGenerator.newMatrix(21);
        matrixGenerator.reserveFinderZones(matrix);
        matrixGenerator.placeFinderPatterns(matrix);
        matrixGenerator.writeBits(matrix, bits);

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
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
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
            checksum += b & 0xFF;
        }
        return (byte) (checksum % 256);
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
                if (bits[i * 8 + j]) {
                    bytes[i] |= (0x80 >> j);
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;  // Top-left finder
                m[i][SIZE - 7 + j] = true;  // Top-right finder
                m[SIZE - 7 + i][j] = true;  // Bottom-left finder
            }
        }
        // Add quiet zones
        addQuietZone(m, 0, 0);
        addQuietZone(m, 0, SIZE - 7);
        addQuietZone(m, SIZE - 7, 0);
    }

    private void addQuietZone(boolean[][] m, int row, int col) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (row + i >= 0 && row + i < SIZE && col + j >= 0 && col + j < SIZE) {
                    m[row + i][col + j] = false;
                }
            }
        }
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = true;  // Restore finder
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - 7);
        fp.apply(m, SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(i, j)) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }

    private boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) ||  // Top-left finder
               (row < 7 && col > SIZE - 8) ||  // Top-right finder
               (row > SIZE - 8 && col < 7);  // Bottom-left finder
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        for (int i = 0; i < bits.length; i++) {
            if (i >= cells.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= cells.size()) {
                throw new IllegalArgumentException("Bit count exceeds available cells");
            }
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] TEMPLATE = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = TEMPLATE[i][j];
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (m[row + i][col + j] != TEMPLATE[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (row + i >= 0 && row + i < ModuleMatrix.SIZE && col + j >= 0 && col + j < ModuleMatrix.SIZE) {
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7)) {
                        cells.add(new int[]{row + i, col + j});
                    }
                }
            }
        }
        return cells;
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
        return sb.toString().trim();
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
        return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, SIZE - 7) &&
               fp.validate(m, SIZE - 7, 0) &&
               isQuietZoneClear(m, 0, 0) &&
               isQuietZoneClear(m, 0, SIZE - 7) &&
               isQuietZoneClear(m, SIZE - 7, 0);
    }

    private boolean isQuietZoneClear(boolean[][] m, int row, int col) {
        FinderPattern fp = new FinderPattern();
        for (int[] cell : fp.quietZoneCells(row, col)) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 256);  // Read enough bits to cover header and payload
        byte[] bytes = encoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int payloadLength = bytes[0] & 0xFF;
        if (bytes.length < payloadLength + 2) {
            return false;
        }
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + payloadLength);
        byte expectedChecksum = encoder.calculateChecksum(payload);
        byte actualChecksum = bytes[1 + payloadLength];
        return expectedChecksum == actualChecksum;
    }
}

class Detector {
    private static final int SIZE = 21;

    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 256);  // Read enough bits to cover header and payload
        byte[] bytes = encoder.fromBitsToBytes(bits);
        int payloadLength = bytes[0] & 0xFF;
        byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + payloadLength);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}