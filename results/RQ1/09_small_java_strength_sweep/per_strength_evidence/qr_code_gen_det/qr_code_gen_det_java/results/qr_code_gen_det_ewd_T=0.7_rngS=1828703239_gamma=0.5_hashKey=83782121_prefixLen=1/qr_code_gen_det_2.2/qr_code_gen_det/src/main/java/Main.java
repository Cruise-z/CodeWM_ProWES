import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Payload overflow or invalid matrix");
        }

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String ascii = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exception as needed
        }
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too long");
        }
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        byte[] packet = new byte[2 + payload.length];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] & (0x80 >> j)) != 0);
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] |= (bits[i * 8 + j] ? (0x80 >> j) : 0);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    static final int MATRIX_SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        reserveSquare(m, 0, 0); // Top-left
        reserveSquare(m, 0, MATRIX_SIZE - 7); // Top-right
        reserveSquare(m, MATRIX_SIZE - 7, 0); // Bottom-left
    }

    private static void reserveSquare(boolean[][] m, int row, int col) {
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                m[i][j] = true; // Reserve by marking as true
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        applyTemplate(m, 0, 0); // Top-left
        applyTemplate(m, 0, MATRIX_SIZE - 7); // Top-right
        applyTemplate(m, MATRIX_SIZE - 7, 0); // Bottom-left
    }

    private static void applyTemplate(boolean[][] m, int row, int col) {
        FinderPattern.apply(m, row, col);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col > MATRIX_SIZE - 8) || (row > MATRIX_SIZE - 8 && col < 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static final int TEMPLATE_SIZE = 7;

    static void apply(boolean[][] m, int row, int col) {
        applySquare(m, row, col, 0, TEMPLATE_SIZE - 1, true); // Outer black border
        applySquare(m, row + 1, col + 1, 0, TEMPLATE_SIZE - 3, false); // Inner white ring
        applySquare(m, row + 2, col + 2, 0, TEMPLATE_SIZE - 5, true); // Inner black core
        m[row + 3][col + 3] = false; // Center white pixel
    }

    private static void applySquare(boolean[][] m, int row, int col, int offset, int size, boolean value) {
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                m[i][j] = value;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        return validateSquare(m, row, col, 0, TEMPLATE_SIZE - 1, true) && // Outer black border
               validateSquare(m, row + 1, col + 1, 0, TEMPLATE_SIZE - 3, false) && // Inner white ring
               validateSquare(m, row + 2, col + 2, 0, TEMPLATE_SIZE - 5, true) && // Inner black core
               !m[row + 3][col + 3]; // Center white pixel
    }

    private static boolean validateSquare(boolean[][] m, int row, int col, int offset, int size, boolean value) {
        for (int i = row; i < row + size; i++) {
            for (int j = col; j < col + size; j++) {
                if (m[i][j] != value) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = row - 1; i < row + TEMPLATE_SIZE + 1; i++) {
            for (int j = col - 1; j < col + TEMPLATE_SIZE + 1; j++) {
                if (i >= 0 && i < ModuleMatrix.MATRIX_SIZE && j >= 0 && j < ModuleMatrix.MATRIX_SIZE) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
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
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && 
               checkFindersAndQuietZones(m) && 
               checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && 
               m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) && 
               FinderPattern.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) && 
               FinderPattern.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerAndData = ModuleMatrix.readBits(m, 256);
        byte length = (byte) BitEncoder.fromBitsToBytes(new boolean[]{headerAndData[0]});
        if (length < 0 || length > 255) {
            return false;
        }
        byte[] payload = BitEncoder.fromBitsToBytes(headerAndData);
        byte expectedChecksum = 0;
        for (int i = 0; i < length; i++) {
            expectedChecksum += payload[i];
        }
        byte actualChecksum = payload[length];
        return actualChecksum == expectedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] headerAndData = ModuleMatrix.readBits(m, 256);
        byte length = (byte) BitEncoder.fromBitsToBytes(new boolean[]{headerAndData[0]});
        byte[] payload = new byte[length];
        System.arraycopy(BitEncoder.fromBitsToBytes(headerAndData), 0, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}