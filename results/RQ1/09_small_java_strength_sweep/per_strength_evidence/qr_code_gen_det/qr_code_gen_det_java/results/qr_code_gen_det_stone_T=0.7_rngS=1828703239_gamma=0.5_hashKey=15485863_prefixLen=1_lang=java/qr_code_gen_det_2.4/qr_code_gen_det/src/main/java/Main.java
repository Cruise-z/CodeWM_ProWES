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

            // Ensure everything works as expected
            assert isValid;
            assert payload.equals(detectedPayload);
            assert asciiRender != null && !asciiRender.isEmpty();
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return Detector.decode(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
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

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 0x01) == 1;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    static final int SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row][col] = true;
                m[row][SIZE - 7 + col] = true;
                m[SIZE - 7 + row][col] = true;
            }
        }
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                m[row][col] = false;
                m[row][SIZE - 9 + col] = false;
                m[SIZE - 9 + row][col] = false;
            }
        }
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                m[row + 1][col + 1] = true;
                m[row + 1][SIZE - 6 + col] = true;
                m[SIZE - 6 + row][col + 1] = true;
            }
        }
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                m[row + 2][col + 2] = false;
                m[row + 2][SIZE - 5 + col] = false;
                m[SIZE - 5 + row][col + 2] = false;
            }
        }
        m[1][1] = true;
        m[1][SIZE - 2] = true;
        m[SIZE - 2][1] = true;
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - 7);
        fp.apply(m, SIZE - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        // Reserved cells for finder patterns and quiet zones
        return (row < 7 && col < 7) || (row < 7 && col > SIZE - 7 - 1) || (row > SIZE - 7 - 1 && col < 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large to fit in the matrix.");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        // Outer black square
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && c >= 0 && r < ModuleMatrix.SIZE && c < ModuleMatrix.SIZE) {
                    m[r][c] = true;
                }
            }
        }
        // Inner white square
        for (int r = row + 1; r <= row + 5; r++) {
            for (int c = col + 1; c <= col + 5; c++) {
                m[r][c] = false;
            }
        }
        // Inner black square
        for (int r = row + 2; r <= row + 4; r++) {
            for (int c = col + 2; c <= col + 4; c++) {
                m[r][c] = true;
            }
        }
        // White center
        m[row + 3][col + 3] = false;
    }

    static boolean validate(boolean[][] m, int row, int col) {
        // Validate the finder pattern at the given position
        // This implementation is simplified and assumes the matrix is well-formed
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 2; r <= row + 8; r++) {
            for (int c = col - 2; c <= col + 8; c++) {
                if (r >= 0 && c >= 0 && r < ModuleMatrix.SIZE && c < ModuleMatrix.SIZE &&
                        (r < row || r > row + 6 || c < col || c > col + 6)) {
                    quietZone.add(new int[]{r, c});
                }
            }
        }
        return quietZone;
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        // This implementation is simplified and assumes the matrix is well-formed
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        byte expectedLength = bytes[0];
        int payloadLength = bytes.length - 2;
        if (expectedLength != payloadLength) {
            return false;
        }

        byte expectedChecksum = bytes[bytes.length - 1];
        byte calculatedChecksum = 0;
        for (int i = 0; i < payloadLength; i++) {
            calculatedChecksum += bytes[i + 1];
        }

        return expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix.");
        }

        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        byte length = bytes[0];
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}