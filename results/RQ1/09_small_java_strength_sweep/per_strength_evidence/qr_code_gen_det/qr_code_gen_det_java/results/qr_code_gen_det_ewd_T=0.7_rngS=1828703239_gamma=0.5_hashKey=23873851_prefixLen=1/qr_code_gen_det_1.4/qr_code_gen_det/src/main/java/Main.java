import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixGenerator = new ModuleMatrix();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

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
        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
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
        int checksum = 0;
        for (byte b : payload) {
            checksum += (int) (b & 0xFF);
        }
        return (byte) (checksum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        int index = 0;
        for (byte b : packet) {
            for (int i = 7; i >= 0; i--) {
                bits[index++] = ((b >> i) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            int byteIndex = i / 8;
            int bitIndex = i % 8;
            if (bits[i]) {
                bytes[byteIndex] |= (1 << (7 - bitIndex));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    public boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        for (boolean[] row : matrix) {
            java.util.Arrays.fill(row, false);
        }
        return matrix;
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                m[row][col] = true;
            }
        }

        for (int row = 0; row < 8; row++) {
            for (int col = SIZE - 7; col < SIZE; col++) {
                m[row][col] = true;
            }
        }

        for (int row = SIZE - 7; row < SIZE; row++) {
            for (int col = 0; col < 8; col++) {
                m[row][col] = true;
            }
        }

        // Clear quiet zone cells
        for (int row = -1; row <= 7; row++) {
            for (int col = -1; col <= 7; col++) {
                setIfInBounds(m, 4 + row, 4 + col, false);
                setIfInBounds(m, 4 + row, SIZE - 4 - col, false);
                setIfInBounds(m, SIZE - 4 - row, 4 + col, false);
            }
        }
    }

    private void setIfInBounds(boolean[][] m, int row, int col, boolean value) {
        if (row >= 0 && row < SIZE && col >= 0 && col < SIZE) {
            m[row][col] = value;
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
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (isReservedCell(row, col)) {
                    continue;
                }
                cells.add(new int[]{row, col});
            }
        }
        return cells;
    }

    private boolean isReservedCell(int row, int col) {
        // Check finder patterns
        boolean isTopLeftFinder = (row < 7 && col < 7) || (row < 7 && col > SIZE - 8) || (row > SIZE - 8 && col < 7);
        // Check quiet zones
        boolean isQuietZone = (row < 8 && col < 8) || (row < 8 && col > SIZE - 9) || (row > SIZE - 9 && col < 8);
        return isTopLeftFinder || isQuietZone;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        if (cells.size() < bits.length) {
            throw new IllegalArgumentException("Not enough space to write bits");
        }

        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> cells = dataCellsOrder(SIZE);

        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }

        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] TEMPLATE = {
        {true,  true,  true,  true,  true,  true,  true},
        {true, false, false, false, false, false, true},
        {true, false, true,  true,  true,  false, true},
        {true, false, true,  false,  true,  false, true},
        {true, false, true,  true,  true,  false, true},
        {true, false, false, false, false, false, true},
        {true,  true,  true,  true,  true,  true,  true}
    };

    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int r = 0; r < TEMPLATE.length; r++) {
            for (int c = 0; c < TEMPLATE[r].length; c++) {
                if (TEMPLATE[r][c]) {
                    m[row + r][col + c] = true;
                }
            }
        }

        // Apply quiet zone
        for (int r = -QUIET_ZONE; r <= TEMPLATE.length + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= TEMPLATE[r + QUIET_ZONE].length + QUIET_ZONE; c++) {
                setIfInBounds(m, row + r, col + c, false);
            }
        }
    }

    private void setIfInBounds(boolean[][] m, int row, int col, boolean value) {
        if (row >= 0 && row < m.length && col >= 0 && col < m[row].length) {
            m[row][col] = value;
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < TEMPLATE.length; r++) {
            for (int c = 0; c < TEMPLATE[r].length; c++) {
                if (TEMPLATE[r][c] != m[row + r][col + c]) {
                    return false;
                }
            }
        }

        // Check quiet zone
        for (int r = -QUIET_ZONE; r <= TEMPLATE.length + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= TEMPLATE[r + QUIET_ZONE].length + QUIET_ZONE; c++) {
                if (r < 0 || r >= TEMPLATE.length || c < 0 || c >= TEMPLATE[r].length) {
                    if (m[row + r][col + c]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = -QUIET_ZONE; r <= TEMPLATE.length + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= TEMPLATE[r + QUIET_ZONE].length + QUIET_ZONE; c++) {
                cells.add(new int[]{row + r, col + c});
            }
        }
        return cells;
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
    private static final int SIZE = 21;
    private static final int MIN_PAYLOAD_SIZE = 2; // Length byte + checksum byte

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
               fp.validate(m, 0, SIZE - 7) &&
               fp.validate(m, SIZE - 7, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        boolean[] bits = matrixGenerator.readBits(m, MIN_PAYLOAD_SIZE);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int payloadLength = bytes[0] & 0xFF;
        int expectedSize = MIN_PAYLOAD_SIZE + payloadLength;
        if (expectedSize > SIZE * SIZE / 8) {
            return false;
        }

        boolean[] fullBits = matrixGenerator.readBits(m, expectedSize);
        byte[] fullBytes = encoder.fromBitsToBytes(fullBits);

        byte calculatedChecksum = encoder.calculateChecksum(java.util.Arrays.copyOfRange(fullBytes, 1, 1 + payloadLength));
        return calculatedChecksum == fullBytes[fullBytes.length - 1];
    }
}

class Detector {
    private static final int SIZE = 21;
    private static final int MIN_PAYLOAD_SIZE = 2; // Length byte + checksum byte

    public String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        boolean[] bits = matrixGenerator.readBits(m, MIN_PAYLOAD_SIZE);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int payloadLength = bytes[0] & 0xFF;
        int expectedSize = MIN_PAYLOAD_SIZE + payloadLength;
        if (expectedSize > SIZE * SIZE / 8) {
            throw new IllegalArgumentException("Invalid payload length");
        }

        boolean[] fullBits = matrixGenerator.readBits(m, expectedSize);
        byte[] fullBytes = encoder.fromBitsToBytes(fullBits);

        byte calculatedChecksum = encoder.calculateChecksum(java.util.Arrays.copyOfRange(fullBytes, 1, 1 + payloadLength));
        if (calculatedChecksum != fullBytes[fullBytes.length - 1]) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(fullBytes, 1, payloadLength, java.nio.charset.StandardCharsets.UTF_8);
    }
}