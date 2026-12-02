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

        // Ensure everything works as expected
        assert ascii != null && !ascii.isEmpty();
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
        checksum %= 256;

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        int index = 0;
        for (byte b : packet) {
            for (int i = 7; i >= 0; i--) {
                bits[index++] = (b & (1 << i)) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        int index = 0;
        for (int i = 0; i < bits.length; i += 8) {
            byte b = 0;
            for (int j = 0; j < 8; j++) {
                b |= (bits[i + j] ? 1 : 0) << (7 - j);
            }
            bytes[index++] = b;
        }
        return bytes;
    }
}

class ModuleMatrix {
    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        int[][] corners = {{0, 0}, {0, m.length - 7}, {m.length - 7, 0}};
        for (int[] corner : corners) {
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if (r >= 0 && r < 7 && c >= 0 && c < 7) {
                        m[corner[0] + r][corner[1] + c] = true;
                    } else if (r >= -1 && r <= 8 && c >= -1 && c <= 8) {
                        m[corner[0] + r][corner[1] + c] = false;
                    }
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        int[][] corners = {{0, 0}, {0, m.length - 7}, {m.length - 7, 0}};
        FinderPattern fp = new FinderPattern();
        for (int[] corner : corners) {
            fp.apply(m, corner[0], corner[1]);
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReserved(r, c)) {
                    order.add(new int[]{r, c});
                }
            }
        }
        return order;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private static boolean isReserved(int r, int c) {
        return (r < 7 && c < 7) || (r < 7 && c > 13) || (r > 13 && c < 7);
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                if (r == -1 || r == 7 || c == -1 || c == 7) {
                    m[row + r][col + c] = true; // Outer black border
                } else if (r == 1 || r == 5 || c == 1 || c == 5) {
                    m[row + r][col + c] = false; // Inner white ring
                } else if (r == 2 || r == 4 || c == 2 || c == 4) {
                    m[row + r][col + c] = true; // Middle black core
                } else if (r == 3 && c == 3) {
                    m[row + r][col + c] = false; // Center white dot
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        int[][] template = {
            {1, 1, 1, 1, 1, 1, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 1, 1, 1, 0, 1},
            {1, 0, 0, 0, 0, 0, 1},
            {1, 1, 1, 1, 1, 1, 1}
        };
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                if (m[row + r][col + c] != (template[r][c] == 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                if (r == -1 && c == -1 || r == -1 && c == 7 || r == 7 && c == -1 || r == 7 && c == 7) {
                    continue;
                }
                if (r == -2 || r == 8 || c == -2 || c == 8) {
                    cells.add(new int[]{row + r, col + c});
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        int[][] corners = {{0, 0}, {0, m.length - 7}, {m.length - 7, 0}};
        for (int[] corner : corners) {
            if (!fp.validate(m, corner[0], corner[1])) {
                return false;
            }
            for (int[] quietCell : fp.quietZoneCells(corner[0], corner[1])) {
                if (quietCell[0] >= 0 && quietCell[0] < m.length && quietCell[1] >= 0 && quietCell[1] < m.length) {
                    if (m[quietCell[0]][quietCell[1]]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        int dataCellCount = ModuleMatrix.dataCellsOrder(m.length).size();
        boolean[] bits = ModuleMatrix.readBits(m, dataCellCount);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int expectedLength = bytes[0] & 0xFF;
        int expectedChecksum = bytes[expectedLength + 1] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 1; i <= expectedLength; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;

        return expectedLength <= expectedChecksum && calculatedChecksum == expectedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        int dataCellCount = ModuleMatrix.dataCellsOrder(m.length).size();
        boolean[] bits = ModuleMatrix.readBits(m, dataCellCount);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}