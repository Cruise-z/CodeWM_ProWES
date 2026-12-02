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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        checksum %= 256;

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = (byte) checksum;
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
                bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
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
                if (row >= 0 && row < 8 && col >= 0 && col < 8) {
                    m[row][col] = true; // Top-left
                    m[row][size - 8 + col] = true; // Top-right
                    m[size - 8 + row][col] = true; // Bottom-left
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, m.length - 7);
        FinderPattern.apply(m, m.length - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!FinderPattern.quietZoneCells(row, col).isEmpty()) {
                    continue;
                }
                coordinates.add(new int[]{row, col});
            }
        }
        return coordinates;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(m.length);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                    if ((r >= row && r <= row + 6 && c >= col && c <= col + 6)) {
                        m[r][c] = (r - row) % 2 == 0 || (c - col) % 2 == 0;
                    } else if (r == row + 3 && c == col + 3) {
                        m[r][c] = false;
                    }
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                    if ((r >= row && r <= row + 6 && c >= col && c <= col + 6)) {
                        if (((r - row) % 2 == 0 || (c - col) % 2 == 0) != m[r][c]) {
                            return false;
                        }
                    } else if (r == row + 3 && c == col + 3) {
                        if (m[r][c]) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 2; r <= row + 8; r++) {
            for (int c = col - 2; c <= col + 8; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    cells.add(new int[]{r, c});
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
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, m.length - 7) &&
               FinderPattern.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int length = bytes[0] & 0xFF;
        int checksum = bytes[length + 1] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += bytes[i] & 0xFF;
        }
        calculatedChecksum %= 256;
        return length <= bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid header or checksum");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}