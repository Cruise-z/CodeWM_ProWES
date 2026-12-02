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
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if ((row >= 0 && row < 7 && col >= 0 && col < 7) ||
                    (row >= 0 && row < 7 && col >= size - 7) ||
                    (row >= size - 7 && col >= 0 && col < 7)) {
                    m[row][col] = true;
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
                if (!isReserved(row, col)) {
                    coordinates.add(new int[]{row, col});
                }
            }
        }
        return coordinates;
    }

    private static boolean isReserved(int row, int col) {
        return (row >= 0 && row < 7 && col >= 0 && col < 7) ||
               (row >= 0 && row < 7 && col >= 14) ||
               (row >= 14 && col >= 0 && col < 7);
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
        int size = 7;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int matrixRow = row + r;
                int matrixCol = col + c;
                if (matrixRow < m.length && matrixCol < m.length) {
                    m[matrixRow][matrixCol] = (r % 2 == 0 && c % 2 == 0) || (r % 2 != 0 && c % 2 != 0);
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = 7;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                int matrixRow = row + r;
                int matrixCol = col + c;
                if (matrixRow < m.length && matrixCol < m.length) {
                    boolean expected = (r % 2 == 0 && c % 2 == 0) || (r % 2 != 0 && c % 2 != 0);
                    if (m[matrixRow][matrixCol] != expected) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        int size = 7;
        for (int r = -1; r <= size; r++) {
            for (int c = -1; c <= size; c++) {
                if (r < 0 || r >= size || c < 0 || c >= size) {
                    quietZones.add(new int[]{row + r, col + c});
                }
            }
        }
        return quietZones;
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
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, m.length - 7) &&
               FinderPattern.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, m.length * m.length);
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
        return length == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, m.length * m.length);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid header or checksum");
        }
        int length = bytes[0] & 0xFF;
        return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
    }
}