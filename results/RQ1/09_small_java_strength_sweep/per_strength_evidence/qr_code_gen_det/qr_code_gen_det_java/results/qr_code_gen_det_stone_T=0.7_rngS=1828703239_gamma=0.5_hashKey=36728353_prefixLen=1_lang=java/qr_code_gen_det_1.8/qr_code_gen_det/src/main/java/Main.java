import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRender = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exception if needed
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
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
    private static final int HEADER_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[HEADER_SIZE + payload.length + CHECKSUM_SIZE];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, HEADER_SIZE, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * Byte.SIZE];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < Byte.SIZE; j++) {
                bits[i * Byte.SIZE + j] = (packet[i] & (1 << (Byte.SIZE - 1 - j))) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / Byte.SIZE];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < Byte.SIZE; j++) {
                if (bits[i * Byte.SIZE + j]) {
                    bytes[i] |= (1 << (Byte.SIZE - 1 - j));
                }
            }
        }
        return bytes;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < FINDER_SIZE + QUIET_ZONE; row++) {
            for (int col = 0; col < FINDER_SIZE + QUIET_ZONE; col++) {
                if (row < SIZE && col < SIZE) {
                    m[row][col] = true;
                }
                if (row < SIZE && col >= SIZE - (FINDER_SIZE + QUIET_ZONE)) {
                    m[row][col - SIZE] = true;
                }
                if (row >= SIZE - (FINDER_SIZE + QUIET_ZONE) && col < SIZE) {
                    m[row - SIZE][col] = true;
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, SIZE - FINDER_SIZE);
        finderPattern.apply(m, SIZE - FINDER_SIZE, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReservedCell(row, col)) {
                    coordinates.add(new int[]{row, col});
                }
            }
        }
        return coordinates;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(SIZE);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of any finder pattern or its quiet zone
        return (row < FINDER_SIZE + QUIET_ZONE && col < FINDER_SIZE + QUIET_ZONE) ||
               (row < FINDER_SIZE + QUIET_ZONE && col >= SIZE - (FINDER_SIZE + QUIET_ZONE)) ||
               (row >= SIZE - (FINDER_SIZE + QUIET_ZONE) && col < FINDER_SIZE + QUIET_ZONE);
    }
}

class FinderPattern {
    private static final int SIZE = 7;

    void apply(boolean[][] m, int row, int col) {
        // Outer black border
        for (int r = row; r < row + SIZE; r++) {
            for (int c = col; c < col + SIZE; c++) {
                m[r][c] = true;
            }
        }
        // Inner white ring
        for (int r = row + 1; r < row + SIZE - 1; r++) {
            for (int c = col + 1; c < col + SIZE - 1; c++) {
                m[r][c] = false;
            }
        }
        // Inner black core
        for (int r = row + 2; r < row + SIZE - 2; r++) {
            for (int c = col + 2; c < col + SIZE - 2; c++) {
                m[r][c] = true;
            }
        }
        // Center white pixel
        m[row + 3][col + 3] = false;
    }

    boolean validate(boolean[][] m, int row, int col) {
        // Validate the 7x7 pattern starting at (row, col)
        if (m[row][col] != true) return false;
        if (m[row + SIZE - 1][col] != true) return false;
        if (m[row][col + SIZE - 1] != true) return false;
        if (m[row + SIZE - 1][col + SIZE - 1] != true) return false;

        // Validate the 5x5 inner white ring
        for (int r = row + 1; r < row + SIZE - 1; r++) {
            for (int c = col + 1; c < col + SIZE - 1; c++) {
                if (m[r][c] != false) return false;
            }
        }

        // Validate the 3x3 inner black core
        for (int r = row + 2; r < row + SIZE - 2; r++) {
            for (int c = col + 2; c < col + SIZE - 2; c++) {
                if (m[r][c] != true) return false;
            }
        }

        // Validate the center white pixel
        if (m[row + 3][col + 3] != false) return false;

        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + SIZE; r++) {
            for (int c = col - 1; c <= col + SIZE; c++) {
                if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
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
        return sb.toString().trim();
    }
}

class Validator {
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, ModuleMatrix.SIZE - FinderPattern.SIZE) &&
               finderPattern.validate(m, ModuleMatrix.SIZE - FinderPattern.SIZE, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        int bitCount = (ModuleMatrix.SIZE * ModuleMatrix.SIZE) - moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE).size();
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        if (bytes.length < BitEncoder.HEADER_SIZE + BitEncoder.CHECKSUM_SIZE) {
            return false;
        }

        int payloadLength = bytes[0] & 0xFF;
        if (payloadLength > bytes.length - BitEncoder.HEADER_SIZE - BitEncoder.CHECKSUM_SIZE) {
            return false;
        }

        byte expectedChecksum = bitEncoder.calculateChecksum(bytes, 1, payloadLength);
        byte actualChecksum = bytes[bytes.length - 1];

        return expectedChecksum == actualChecksum;
    }

    private byte calculateChecksum(byte[] bytes, int offset, int length) {
        int sum = 0;
        for (int i = offset; i < offset + length; i++) {
            sum += (bytes[i] & 0xFF);
        }
        return (byte) (sum % 256);
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        int bitCount = (ModuleMatrix.SIZE * ModuleMatrix.SIZE) - moduleMatrix.dataCellsOrder(ModuleMatrix.SIZE).size();
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        if (bytes.length < BitEncoder.HEADER_SIZE + BitEncoder.CHECKSUM_SIZE) {
            throw new IllegalArgumentException("Invalid payload length");
        }

        int payloadLength = bytes[0] & 0xFF;
        if (payloadLength > bytes.length - BitEncoder.HEADER_SIZE - BitEncoder.CHECKSUM_SIZE) {
            throw new IllegalArgumentException("Payload overflow");
        }

        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(bytes, BitEncoder.HEADER_SIZE, payloadBytes, 0, payloadLength);

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}