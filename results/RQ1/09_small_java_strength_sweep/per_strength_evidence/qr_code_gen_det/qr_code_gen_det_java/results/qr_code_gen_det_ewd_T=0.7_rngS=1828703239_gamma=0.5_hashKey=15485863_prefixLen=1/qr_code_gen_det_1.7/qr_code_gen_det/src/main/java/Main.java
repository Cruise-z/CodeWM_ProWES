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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure everything works as expected without side effects
        assert ascii != null;
        assert isValid;
        assert payload.equals(detectedPayload);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum &= 0xFF; // Ensure it's 1 byte

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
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
    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        int size = m.length;
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                if (row >= 0 && row <= 6 && col >= 0 && col <= 6) {
                    m[row][col] = true; // Top left
                }
                if (row >= 0 && row <= 6 && col >= size - 7 && col <= size - 1) {
                    m[row][col] = true; // Top right
                }
                if (row >= size - 7 && row <= size - 1 && col >= 0 && col <= 6) {
                    m[row][col] = true; // Bottom left
                }
            }
        }

        // Quiet zones
        for (int row = -1; row <= 7; row++) {
            for (int col = -1; col <= 7; col++) {
                if (row >= 0 && row <= 6 && col >= 0 && col <= 6) {
                    continue; // Skip top left finder
                }
                if (row >= 0 && row <= 6 && col >= m.length - 7 && col <= m.length - 1) {
                    continue; // Skip top right finder
                }
                if (row >= m.length - 7 && row <= m.length - 1 && col >= 0 && col <= 6) {
                    continue; // Skip bottom left finder
                }
                if (row >= 0 && row < m.length && col >= 0 && col < m.length) {
                    m[row][col] = false; // Quiet zone
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        int[][] finderPositions = {{0, 0}, {0, m.length - 7}, {m.length - 7, 0}};
        for (int[] pos : finderPositions) {
            FinderPattern.apply(m, pos[0], pos[1]);
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col, size)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        int index = 0;
        for (int[] coord : order) {
            if (index < bits.length) {
                m[coord[0]][coord[1]] = bits[index++];
            } else {
                break;
            }
        }
        if (index < bits.length) {
            throw new IllegalArgumentException("Payload overflow");
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        int index = 0;
        for (int[] coord : order) {
            if (index < bitCount) {
                bits[index++] = m[coord[0]][coord[1]];
            } else {
                break;
            }
        }
        return bits;
    }

    private static boolean isReserved(int row, int col, int size) {
        // Finder patterns
        if ((row >= 0 && row < 7 && col >= 0 && col < 7) ||
            (row >= 0 && row < 7 && col >= size - 7 && col < size) ||
            (row >= size - 7 && row < size && col >= 0 && col < 7)) {
            return true;
        }
        // Quiet zones
        if ((row >= -1 && row <= 7 && col >= -1 && col <= 7) ||
            (row >= -1 && row <= 7 && col >= size - 8 && col <= size - 1) ||
            (row >= size - 8 && row <= size - 1 && col >= -1 && col <= 7)) {
            return true;
        }
        return false;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        // Outer black border (7x7)
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                m[r][c] = true;
            }
        }

        // Inner white ring (5x5)
        for (int r = row + 1; r < row + 6; r++) {
            for (int c = col + 1; c < col + 6; c++) {
                m[r][c] = false;
            }
        }

        // Black core (3x3)
        for (int r = row + 2; r < row + 5; r++) {
            for (int c = col + 2; c < col + 5; c++) {
                m[r][c] = true;
            }
        }

        // White center (1x1)
        m[row + 3][col + 3] = false;
    }

    static boolean validate(boolean[][] m, int row, int col) {
        // Validate outer black border (7x7)
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if ((r == row || r == row + 6 || c == col || c == col + 6) && !m[r][c]) {
                    return false;
                }
                if (r > row && r < row + 6 && c > col && c < col + 6 && m[r][c]) {
                    return false;
                }
            }
        }

        // Validate inner white ring (5x5)
        for (int r = row + 1; r < row + 6; r++) {
            for (int c = col + 1; c < col + 6; c++) {
                if (r == row + 1 || r == row + 5 || c == col + 1 || c == col + 5) {
                    if (m[r][c]) {
                        return false;
                    }
                }
                if (r > row + 1 && r < row + 5 && c > col + 1 && c < col + 5) {
                    if (!m[r][c]) {
                        return false;
                    }
                }
            }
        }

        // Validate black core (3x3)
        for (int r = row + 2; r < row + 5; r++) {
            for (int c = col + 2; c < col + 5; c++) {
                if (!m[r][c]) {
                    return false;
                }
            }
        }

        // Validate white center (1x1)
        return !m[row + 3][col + 3];
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r < row + 8; r++) {
            for (int c = col - 1; c < col + 8; c++) {
                if ((r == row - 1 || r == row + 7 || c == col - 1 || c == col + 7) && !(r >= row && r < row + 7 && c >= col && c < col + 7)) {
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
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        int[][] finderPositions = {{0, 0}, {0, m.length - 7}, {m.length - 7, 0}};
        for (int[] pos : finderPositions) {
            if (!FinderPattern.validate(m, pos[0], pos[1])) {
                return false;
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, m.length * m.length);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false;
        }

        int length = bytes[0] & 0xFF;
        int expectedChecksum = bytes[length + 1] & 0xFF;
        int actualChecksum = 0;
        for (int i = 1; i <= length; i++) {
            actualChecksum += bytes[i];
        }
        actualChecksum &= 0xFF;

        return length <= bytes.length - 2 && expectedChecksum == actualChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] bits = ModuleMatrix.readBits(m, m.length * m.length);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}