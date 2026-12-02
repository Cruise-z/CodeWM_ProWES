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
                if (row >= 0 && row <= 6 && col >= 0 && col <= 6) m[row][col] = true; // Top-left
                if (row >= 0 && row <= 6 && col >= size - 7 && col <= size - 1) m[row][col] = true; // Top-right
                if (row >= size - 7 && row <= size - 1 && col >= 0 && col <= 6) m[row][col] = true; // Bottom-left
            }
        }
        // Quiet zones
        for (int i = -1; i <= 8; i++) {
            if (i >= 0 && i <= 6) {
                m[i][7] = false; // Top-left quiet zone
                m[7][i] = false; // Top-left quiet zone
                m[i][size - 8] = false; // Top-right quiet zone
                m[7][size - 1 - i] = false; // Top-right quiet zone
                m[size - 8][i] = false; // Bottom-left quiet zone
                m[size - 1 - i][7] = false; // Bottom-left quiet zone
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
                if (!isReservedCell(row, col)) {
                    coordinates.add(new int[]{row, col});
                }
            }
        }
        return coordinates;
    }

    private static boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(m.length);
        if (coordinates.size() < bits.length) {
            throw new IllegalArgumentException("Not enough space to write all bits");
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
        int size = 7;
        int centerX = row + size / 2;
        int centerY = col + size / 2;

        // Outer border
        for (int r = row; r < row + size; r++) {
            for (int c = col; c < col + size; c++) {
                m[r][c] = true;
            }
        }

        // Inner white ring
        for (int r = row + 1; r < row + size - 1; r++) {
            for (int c = col + 1; c < col + size - 1; c++) {
                m[r][c] = false;
            }
        }

        // Inner black core
        for (int r = row + 2; r < row + size - 2; r++) {
            for (int c = col + 2; c < col + size - 2; c++) {
                m[r][c] = true;
            }
        }

        // Center white pixel
        m[centerX][centerY] = false;
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = 7;
        int centerX = row + size / 2;
        int centerY = col + size / 2;

        // Validate outer border
        for (int r = row; r < row + size; r++) {
            for (int c = col; c < col + size; c++) {
                if ((r == row || r == row + size - 1 || c == col || c == col + size - 1) != m[r][c]) {
                    return false;
                }
            }
        }

        // Validate inner white ring
        for (int r = row + 1; r < row + size - 1; r++) {
            for (int c = col + 1; c < col + size - 1; c++) {
                if (m[r][c] != false) {
                    return false;
                }
            }
        }

        // Validate inner black core
        for (int r = row + 2; r < row + size - 2; r++) {
            for (int c = col + 2; c < col + size - 2; c++) {
                if (m[r][c] != true) {
                    return false;
                }
            }
        }

        // Validate center white pixel
        return !m[centerX][centerY];
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> coordinates = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (!((r >= row && r < row + 7) && (c >= col && c < col + 7))) {
                    coordinates.add(new int[]{r, c});
                }
            }
        }
        return coordinates;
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
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, m.length - 7) &&
               FinderPattern.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 192); // 24 bytes * 8 bits/byte
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) return false;

        int expectedLength = bytes[0] & 0xFF;
        int checksum = bytes[expectedLength + 1] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 1; i <= expectedLength; i++) {
            calculatedChecksum += bytes[i] & 0xFF;
        }
        calculatedChecksum %= 256;

        return expectedLength == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 192); // 24 bytes * 8 bits/byte
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) throw new IllegalArgumentException("Invalid matrix");

        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        int checksum = bytes[length + 1] & 0xFF;

        int calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            calculatedChecksum += payload[i] & 0xFF;
        }
        calculatedChecksum %= 256;

        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}