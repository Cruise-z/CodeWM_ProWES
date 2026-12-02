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
            throw new IllegalArgumentException("Payload overflow or corruption detected");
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
            throw new IllegalArgumentException("Matrix validation failed");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // The main method is designed to be deterministic and side-effect free.
        // The assertions below are for demonstration purposes and not to be left in production.
        assert isValid;
        assert fixture.equals(detectedPayload);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        if (payload.length > 249) {
            throw new IllegalArgumentException("Payload is too long");
        }
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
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
    static boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        for (boolean[] row : matrix) {
            for (int j = 0; j < row.length; j++) {
                row[j] = false;
            }
        }
        return matrix;
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row][col] = true;
                m[row][m.length - 7 + col] = true;
                m[m.length - 7 + row][col] = true;
            }
        }
        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                m[row][col] = false;
                m[row][m.length - 9 + col] = false;
                m[m.length - 9 + row][col] = false;
            }
        }
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                m[row + 1][col + 1] = true;
                m[row + 1][m.length - 5 + col + 1] = true;
                m[m.length - 5 + row + 1][col + 1] = true;
            }
        }
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row + 2][col + 2] = false;
                m[row + 2][m.length - 7 + col + 2] = false;
                m[m.length - 7 + row + 2][col + 2] = false;
            }
        }
        m[4][4] = true;
        m[4][m.length - 5] = true;
        m[m.length - 5][4] = true;
    }

    static void placeFinderPatterns(boolean[][] m) {
        int[][] finderLocations = {{0, 0}, {0, m.length - 7}, {m.length - 7, 0}};
        FinderPattern fp = new FinderPattern();
        for (int[] loc : finderLocations) {
            fp.apply(m, loc[0], loc[1]);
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
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Too many bits for available data cells");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Requested more bits than available");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private static boolean isReserved(int row, int col, int size) {
        return (row < 7 && col < 7) || (row < 7 && col >= size - 7) || (row >= size - 7 && col < 7);
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if ((r == row || r == row + 6 || c == col || c == col + 6) || 
                    (r == row + 2 && c == col + 2) || (r == row + 2 && c == col + 4) ||
                    (r == row + 4 && c == col + 2) || (r == row + 4 && c == col + 4)) {
                    m[r][c] = true;
                } else {
                    m[r][c] = false;
                }
            }
        }
        // Quiet zone
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && c >= 0 && r < m.length && c < m.length) {
                    m[r][c] = false;
                }
            }
        }
        m[row + 3][col + 3] = false;
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if ((r == row || r == row + 6 || c == col || c == col + 6) || 
                    (r == row + 2 && c == col + 2) || (r == row + 2 && c == col + 4) ||
                    (r == row + 4 && c == col + 2) || (r == row + 4 && c == col + 4)) {
                    if (!m[r][c]) {
                        return false;
                    }
                } else if (m[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && c >= 0 && r < 21 && c < 21 && !(r >= row && c >= col && r < row + 7 && c < col + 7)) {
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
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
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
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && 
               fp.validate(m, 0, m.length - 7) && 
               fp.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 264);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes[0] != bytes.length - 2) {
            return false;
        }
        byte calculatedChecksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            calculatedChecksum += bytes[i];
        }
        return calculatedChecksum == bytes[bytes.length - 1];
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 264);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (Validator.checkHeaderAndChecksum(m)) {
            return new String(bytes, 1, bytes[0], java.nio.charset.StandardCharsets.UTF_8);
        } else {
            throw new IllegalArgumentException("Checksum or header validation failed");
        }
    }
}