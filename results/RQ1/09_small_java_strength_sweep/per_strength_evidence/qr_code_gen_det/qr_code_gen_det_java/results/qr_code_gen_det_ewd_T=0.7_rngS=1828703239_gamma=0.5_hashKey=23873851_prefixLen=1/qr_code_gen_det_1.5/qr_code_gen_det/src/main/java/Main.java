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
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                matrix[i][j] = false;
            }
        }
        return matrix;
    }

    public void reserveFinderZones(boolean[][] m) {
        reserveZone(m, 0, 0);
        reserveZone(m, 0, SIZE - 7);
        reserveZone(m, SIZE - 7, 0);
    }

    private void reserveZone(boolean[][] m, int row, int col) {
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i >= 0 && i < SIZE && j >= 0 && j < SIZE) {
                    m[i][j] = true;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, SIZE - 7);
        pattern.apply(m, SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedCell(i, j)) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is within any of the finder patterns or their quiet zones
        return (row < 8 && col < 8) || (row < 8 && col >= SIZE - 8) || (row >= SIZE - 8 && col < 8);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload too large for the matrix");
        }

        for (int i = 0; i < bits.length; i++) {
            int[] cell = cells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];

        for (int i = 0; i < bitCount; i++) {
            int[] cell = cells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }

        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        // Outer black border
        for (int i = row; i < row + SIZE; i++) {
            for (int j = col; j < col + SIZE; j++) {
                m[i][j] = true;
            }
        }

        // Inner white ring
        for (int i = row + 2; i < row + SIZE - 2; i++) {
            for (int j = col + 2; j < col + SIZE - 2; j++) {
                m[i][j] = false;
            }
        }

        // Black 3x3 core
        for (int i = row + 3; i < row + SIZE - 3; i++) {
            for (int j = col + 3; j < col + SIZE - 3; j++) {
                m[i][j] = true;
            }
        }

        // White center
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate outer black border
        for (int i = row; i < row + SIZE; i++) {
            for (int j = col; j < col + SIZE; j++) {
                if ((i < row + 2 || i >= row + SIZE - 2 || j < col + 2 || j >= col + SIZE - 2) && !m[i][j]) {
                    return false;
                }
            }
        }

        // Validate inner white ring
        for (int i = row + 2; i < row + SIZE - 2; i++) {
            for (int j = col + 2; j < col + SIZE - 2; j++) {
                if (m[i][j]) {
                    return false;
                }
            }
        }

        // Validate black 3x3 core
        for (int i = row + 3; i < row + SIZE - 3; i++) {
            for (int j = col + 3; j < col + SIZE - 3; j++) {
                if (!m[i][j]) {
                    return false;
                }
            }
        }

        // Validate white center
        return !m[row + 3][col + 3];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        // Quiet zone around the finder pattern
        for (int i = row - 1; i <= row + SIZE; i++) {
            for (int j = col - 1; j <= col + SIZE; j++) {
                if (i >= 0 && i < ModuleMatrix.SIZE && j >= 0 && j < ModuleMatrix.SIZE) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        // Remove the finder pattern itself
        for (int i = row; i < row + SIZE; i++) {
            for (int j = col; j < col + SIZE; j++) {
                cells.remove(new int[]{i, j});
            }
        }
        return cells;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j] ? '#' : '.');
            }
            if (i < m.length - 1) {
                sb.append('\n');
            }
        }
        return sb.toString();
    }
}

class Validator {
    private final ModuleMatrix matrixGenerator = new ModuleMatrix();

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(m, 0, 0) &&
               pattern.validate(m, 0, ModuleMatrix.SIZE - 7) &&
               pattern.validate(m, ModuleMatrix.SIZE - 7, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixGenerator.readBits(m, 256); // Assuming max possible bits for checksum calculation
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false;
        }

        int payloadLength = bytes[0] & 0xFF;
        int expectedChecksum = bytes[payloadLength + 1] & 0xFF;

        int calculatedChecksum = 0;
        for (int i = 0; i < payloadLength; i++) {
            calculatedChecksum += (bytes[i + 1] & 0xFF);
        }
        calculatedChecksum %= 256;

        return expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    private final ModuleMatrix matrixGenerator = new ModuleMatrix();
    private final BitEncoder encoder = new BitEncoder();

    public String decode(boolean[][] m) {
        boolean[] bits = matrixGenerator.readBits(m, 256); // Assuming max possible bits for checksum calculation
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        int payloadLength = bytes[0] & 0xFF;
        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}