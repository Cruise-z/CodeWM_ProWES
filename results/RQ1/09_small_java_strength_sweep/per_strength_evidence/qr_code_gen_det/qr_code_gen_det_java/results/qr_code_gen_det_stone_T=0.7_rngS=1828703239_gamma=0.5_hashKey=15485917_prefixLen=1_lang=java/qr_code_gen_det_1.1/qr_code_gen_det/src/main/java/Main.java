import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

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

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int payloadLength = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += Byte.toUnsignedInt(b);
        }
        checksum %= 256;

        byte[] packet = new byte[payloadLength + 2];
        packet[0] = (byte) payloadLength;
        System.arraycopy(payload, 0, packet, 1, payloadLength);
        packet[payloadLength + 1] = (byte) checksum;

        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 1 << (7 - j);
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        int[] finderPositions = {0, 14};
        for (int pos : finderPositions) {
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (pos + i >= 0 && pos + i < MATRIX_SIZE && pos + j >= 0 && pos + j < MATRIX_SIZE) {
                        m[pos + i][pos + j] = true; // Reserve finder zones
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        int[] finderPositions = {0, 14};
        for (int x : finderPositions) {
            for (int y : finderPositions) {
                fp.apply(m, x, y);
            }
        }
        fp.apply(m, 14, 0); // Bottom-left finder pattern
    }

    public List<int[]> dataCellsOrder(int size) {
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

    private boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) || // Top-left finder
               (row < 7 && col > 13) || // Top-right finder
               (row > 13 && col < 7); // Bottom-left finder
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large to fit in matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = order.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coord = order.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i == 0 || i == 6 || j == 0 || j == 6) {
                    m[row + i][col + j] = true; // Outer border
                } else if (i == 1 || i == 5 || j == 1 || j == 5) {
                    m[row + i][col + j] = false; // Inner ring
                } else if (i == 2 || i == 4 || j == 2 || j == 4) {
                    m[row + i][col + j] = true; // Inner core
                } else {
                    m[row + i][col + j] = false; // Center
                }
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] cell : quietZoneCells) {
            m[cell[0]][cell[1]] = false; // Quiet zone
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                boolean expected = false;
                if (i == 0 || i == 6 || j == 0 || j == 6) {
                    expected = true; // Outer border
                } else if (i == 1 || i == 5 || j == 1 || j == 5) {
                    expected = false; // Inner ring
                } else if (i == 2 || i == 4 || j == 2 || j == 4) {
                    expected = true; // Inner core
                } else {
                    expected = false; // Center
                }
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] cell : quietZoneCells) {
            if (m[cell[0]][cell[1]]) {
                return false; // Quiet zone should be white
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
            for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                if (i < 0 || i >= SIZE + 2 * QUIET_ZONE || j < 0 || j >= SIZE + 2 * QUIET_ZONE) {
                    quietZone.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZone;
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
        return sb.toString();
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        int[] finderPositions = {0, 14};
        for (int x : finderPositions) {
            for (int y : finderPositions) {
                if (!fp.validate(m, x, y)) {
                    return false;
                }
            }
        }
        return fp.validate(m, 14, 0); // Bottom-left finder pattern
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, 21 * 21);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int payloadLength = Byte.toUnsignedInt(bytes[0]);
        int expectedChecksum = 0;
        for (int i = 1; i <= payloadLength; i++) {
            expectedChecksum += Byte.toUnsignedInt(bytes[i]);
        }
        expectedChecksum %= 256;

        return payloadLength <= bytes.length - 2 &&
               Byte.toUnsignedInt(bytes[payloadLength + 1]) == expectedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!Validator.checkDimensions(m) || !Validator.checkFindersAndQuietZones(m)) {
            throw new IllegalArgumentException("Invalid matrix dimensions or finder patterns");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        boolean[] bits = matrixModule.readBits(m, 21 * 21);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        int payloadLength = Byte.toUnsignedInt(bytes[0]);
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid checksum");
        }

        byte[] payloadBytes = new byte[payloadLength];
        System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}