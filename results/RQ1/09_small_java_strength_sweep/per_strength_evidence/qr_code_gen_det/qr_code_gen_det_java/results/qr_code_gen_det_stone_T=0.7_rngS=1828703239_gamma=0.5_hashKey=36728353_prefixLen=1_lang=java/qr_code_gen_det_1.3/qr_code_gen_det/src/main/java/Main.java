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
                if (!((row < 8 && col < 8) || (row < 8 && col >= size - 8) || (row >= size - 8 && col < 8))) {
                    coordinates.add(new int[]{row, col});
                }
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
        boolean[] bits = new boolean[bitCount];
        List<int[]> coordinates = dataCellsOrder(m.length);
        for (int i = 0; i < bitCount; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        int size = 7;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if ((r == 0 || r == 6 || c == 0 || c == 6) || (r == 3 && c == 3)) {
                    m[row + r][col + c] = true;
                } else {
                    m[row + r][col + c] = false;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = 7;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                boolean expected = (r == 0 || r == 6 || c == 0 || c == 6) || (r == 3 && c == 3);
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if ((r < row || r > row + 6 || c < col || c > col + 6) && r >= 0 && r < 21 && c >= 0 && c < 21) {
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
        return sb.toString().trim();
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
        return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, 14) && FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 21 * 21 - FinderPattern.quietZoneCells(0, 0).size() * 3);
        if (headerAndPayload.length < 2) {
            return false;
        }
        int length = headerAndPayload[0] ? 1 : 0;
        for (int i = 1; i < 8; i++) {
            length <<= 1;
            length |= headerAndPayload[i] ? 1 : 0;
        }
        if (length > headerAndPayload.length - 9) {
            return false;
        }
        byte[] payload = BitEncoder.fromBitsToBytes(headerAndPayload, 8, 8 + length * 8);
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        checksum %= 256;
        return checksum == ((headerAndPayload[8 + length * 8] ? 1 : 0) << 7 |
                           (headerAndPayload[8 + length * 8 + 1] ? 1 : 0) << 6 |
                           (headerAndPayload[8 + length * 8 + 2] ? 1 : 0) << 5 |
                           (headerAndPayload[8 + length * 8 + 3] ? 1 : 0) << 4 |
                           (headerAndPayload[8 + length * 8 + 4] ? 1 : 0) << 3 |
                           (headerAndPayload[8 + length * 8 + 5] ? 1 : 0) << 2 |
                           (headerAndPayload[8 + length * 8 + 6] ? 1 : 0) << 1 |
                           (headerAndPayload[8 + length * 8 + 7] ? 1 : 0));
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 21 * 21 - FinderPattern.quietZoneCells(0, 0).size() * 3);
        int length = headerAndPayload[0] ? 1 : 0;
        for (int i = 1; i < 8; i++) {
            length <<= 1;
            length |= headerAndPayload[i] ? 1 : 0;
        }
        byte[] payload = BitEncoder.fromBitsToBytes(headerAndPayload, 8, 8 + length * 8);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}