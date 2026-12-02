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
                m[i][7] = false; // Top-left
                m[7][i] = false; // Top-left
                m[i][size - 8] = false; // Top-right
                m[7][size - 1 - i] = false; // Top-right
                m[size - 8][i] = false; // Bottom-left
                m[size - 1 - i][7] = false; // Bottom-left
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0); // Top-left
        FinderPattern.apply(m, 0, m.length - 7); // Top-right
        FinderPattern.apply(m, m.length - 7, 0); // Bottom-left
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    coordinates.add(new int[]{row, col});
                }
            }
        }
        return coordinates;
    }

    private static boolean isReserved(int row, int col) {
        int size = 21;
        return (row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
               (row >= 0 && row <= 6 && col >= size - 7 && col <= size - 1) ||
               (row >= size - 7 && row <= size - 1 && col >= 0 && col <= 6) ||
               (row >= 0 && row <= 6 && col == 7) ||
               (row == 7 && col >= 0 && col <= 6) ||
               (row >= 0 && row <= 6 && col == size - 8) ||
               (row == 7 && col >= size - 7 && col <= size - 1) ||
               (row >= size - 7 && row <= size - 1 && col == 7) ||
               (row == size - 8 && col >= 0 && col <= 6);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(m.length);
        int bitIndex = 0;
        for (int[] coord : coordinates) {
            if (bitIndex < bits.length) {
                m[coord[0]][coord[1]] = bits[bitIndex++];
            } else {
                break;
            }
        }
        if (bitIndex < bits.length) {
            throw new IllegalArgumentException("Payload overflow");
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
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                boolean isBorder = i == 0 || i == 6 || j == 0 || j == 6;
                boolean isInnerBorder = i == 1 || i == 5 || j == 1 || j == 5;
                boolean isCore = i == 2 || i == 4 || j == 2 || j == 4;
                boolean isCenter = i == 3 && j == 3;
                if (isBorder || isCore) {
                    m[row + i][col + j] = true;
                } else if (!isInnerBorder && !isCenter) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = 7;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                boolean isBorder = i == 0 || i == 6 || j == 0 || j == 6;
                boolean isInnerBorder = i == 1 || i == 5 || j == 1 || j == 5;
                boolean isCore = i == 2 || i == 4 || j == 2 || j == 4;
                boolean isCenter = i == 3 && j == 3;
                if (isBorder || isCore) {
                    if (!m[row + i][col + j]) return false;
                } else if (!isInnerBorder && !isCenter) {
                    if (m[row + i][col + j]) return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = -1; i <= 8; i++) {
            if (i >= 0 && i <= 6) {
                cells.add(new int[]{row + i, col + 7}); // Top-left
                cells.add(new int[]{row + 7, col + i}); // Top-left
                cells.add(new int[]{row + i, col - 8}); // Top-right
                cells.add(new int[]{row + 7, col - 1 - i}); // Top-right
                cells.add(new int[]{row - 8, col + i}); // Bottom-left
                cells.add(new int[]{row - 1 - i, col + 7}); // Bottom-left
            }
        }
        return cells;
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
        return sb.toString().trim();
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
               FinderPattern.validate(m, m.length - 7, 0) &&
               checkQuietZones(m, 0, 0) &&
               checkQuietZones(m, 0, m.length - 7) &&
               checkQuietZones(m, m.length - 7, 0);
    }

    private static boolean checkQuietZones(boolean[][] m, int row, int col) {
        for (int[] cell : FinderPattern.quietZoneCells(row, col)) {
            if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 176); // Assuming 176 data bits for a 21x21 matrix
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        int expectedLength = bytes[0] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 0; i < expectedLength; i++) {
            calculatedChecksum += bytes[i + 1] & 0xFF;
        }
        calculatedChecksum %= 256;
        int receivedChecksum = bytes[expectedLength + 1] & 0xFF;
        return expectedLength == bytes.length - 2 && calculatedChecksum == receivedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 176); // Assuming 176 data bits for a 21x21 matrix
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}