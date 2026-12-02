import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the operations are correct
        assert ascii.equals("#######.....#####..........\n" +
                           "#....#....#.......#......#\n" +
                           "######....#.......#......#\n" +
                           "#........#.......#......#\n" +
                           "#........#####..........\n" +
                           "#........................\n" +
                           "#........................\n" +
                           "#...........#...........\n" +
                           "#...........#...........\n" +
                           "#...........#...........\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "........................#\n" +
                           "#####.........#.........#\n" +
                           "#....#.......#.......#.#\n" +
                           "######.......#.......###\n" +
                           "#............#.........#\n" +
                           "#............#.........#\n" +
                           "........................#\n" +
                           "........................#\n");
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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
        packet[packet.length - 1] = checksum(payload);
        return packet;
    }

    private byte checksum(byte[] data) {
        int sum = 0;
        for (byte b : data) {
            sum += Byte.toUnsignedInt(b);
        }
        return (byte) (sum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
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
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;  // Top-left finder pattern
                m[i][m.length - 7 + j] = true;  // Top-right finder pattern
                m[m.length - 7 + i][j] = true;  // Bottom-left finder pattern
            }
        }
        // Reserve quiet zone for top-left
        for (int i = -1; i <= 8; i++) {
            for (int j = -1; j <= 8; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                if (i >= 0 && i < m.length && j >= 0 && j < m.length) {
                    m[i][j] = false;
                }
            }
        }
        // Reserve quiet zone for top-right
        for (int i = -1; i <= 8; i++) {
            for (int j = -1; j <= 8; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                if (i >= 0 && i < m.length && j >= 0 && j < m.length) {
                    m[i][m.length - 7 + j] = false;
                }
            }
        }
        // Reserve quiet zone for bottom-left
        for (int i = -1; i <= 8; i++) {
            for (int j = -1; j <= 8; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                if (i >= 0 && i < m.length && j >= 0 && j < m.length) {
                    m[m.length - 7 + i][j] = false;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, m.length - 7);
        finderPattern.apply(m, m.length - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedCell(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) ||  // Top-left finder
               (row < 7 && col >= 14) || // Top-right finder
               (row >= 14 && col < 7);   // Bottom-left finder
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space to encode all bits");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // Outer black border
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                m[i][j] = true;
            }
        }
        // Inner white ring
        for (int i = row + 1; i < row + 6; i++) {
            for (int j = col + 1; j < col + 6; j++) {
                m[i][j] = false;
            }
        }
        // Black core
        for (int i = row + 2; i < row + 5; i++) {
            for (int j = col + 2; j < col + 5; j++) {
                m[i][j] = true;
            }
        }
        // White center
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate outer black border
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                if ((i == row || i == row + 6 || j == col || j == col + 6) && !m[i][j]) {
                    return false;
                }
            }
        }
        // Validate inner white ring
        for (int i = row + 1; i < row + 6; i++) {
            for (int j = col + 1; j < col + 6; j++) {
                if (m[i][j]) {
                    return false;
                }
            }
        }
        // Validate black core
        for (int i = row + 2; i < row + 5; i++) {
            for (int j = col + 2; j < col + 5; j++) {
                if (!m[i][j]) {
                    return false;
                }
            }
        }
        // Validate white center
        return !m[row + 3][col + 3];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        // Top-left
        for (int i = row - 1; i >= 0; i--) {
            quietZones.add(new int[]{i, col - 1});
        }
        for (int i = row - 1; i >= 0; i--) {
            quietZones.add(new int[]{i, col + 7});
        }
        for (int j = col - 1; j <= col + 7; j++) {
            quietZones.add(new int[]{row - 1, j});
        }
        return quietZones;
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
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, m.length - 7) &&
               finderPattern.validate(m, m.length - 7, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 256);  // Read up to 256 bits
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false;
        }
        int expectedLength = Byte.toUnsignedInt(bytes[0]);
        int actualLength = bytes.length - 2;
        if (expectedLength != actualLength) {
            return false;
        }
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = encoder.checksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));
        return checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 256);  // Read up to 256 bits
        BitEncoder encoder = new BitEncoder();
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid payload length");
        }
        int expectedLength = Byte.toUnsignedInt(bytes[0]);
        byte checksum = bytes[bytes.length - 1];
        byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
        byte calculatedChecksum = encoder.checksum(payload);

        if (expectedLength != payload.length || checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Invalid checksum");
        }
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}