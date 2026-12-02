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

        // Ensure the main function is side-effect-free and deterministic
        if (!isValid || !detectedPayload.equals(fixture)) {
            throw new RuntimeException("Test failed");
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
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
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = Arrays.stream(payload).sum() & 0xFF;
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
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i += 8) {
            for (int j = 0; j < 8; j++) {
                bytes[i / 8] |= (bits[i + j] ? 1 : 0) << (7 - j);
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
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row][col] = true; // Placeholder for reserved
                m[row][m.length - 7 + col] = true; // Top-right
                m[m.length - 7 + row][col] = true; // Bottom-left
            }
        }
        for (int row = -1; row <= 8; row++) {
            for (int col = -1; col <= 8; col++) {
                if (row >= 0 && row < 7 && col >= 0 && col < 7) continue; // Skip finder
                if (row >= m.length - 7 && row < m.length && col >= 0 && col < 7) continue; // Skip bottom-left
                if (row >= 0 && row < 7 && col >= m.length - 7 && col < m.length) continue; // Skip top-right
                if (row >= -1 && row <= 7 && col >= -1 && col <= 7) m[row + 1][col + 1] = false; // Quiet zone
                if (row >= m.length - 8 && row <= m.length && col >= -1 && col <= 7) m[row + 1][col + 1] = false; // Bottom-left quiet
                if (row >= -1 && row <= 7 && col >= m.length - 8 && col <= m.length) m[row + 1][col + 1] = false; // Top-right quiet
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, m.length - 7);
        FinderPattern.apply(m, m.length - 7, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        // Check if the cell is part of a finder pattern or quiet zone
        return (row < 7 && col < 7) || // Top-left
               (row < 7 && col > 13) || // Top-right
               (row > 13 && col < 7);  // Bottom-left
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
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        int size = 7;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                m[row + r][col + c] = ((r == 0 || r == 6 || c == 0 || c == 6) ||
                                      (r == 1 || r == 5 || c == 1 || c == 5) ||
                                      (r == 2 || r == 4 || c == 2 || c == 4) ||
                                      (r == 3 && c == 3));
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int size = 7;
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                boolean expected = ((r == 0 || r == 6 || c == 0 || c == 6) ||
                                    (r == 1 || r == 5 || c == 1 || c == 5) ||
                                    (r == 2 || r == 4 || c == 2 || c == 4) ||
                                    (r == 3 && c == 3));
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                if (r >= 0 && r < 7 && c >= 0 && c < 7) continue; // Skip finder
                quietZone.add(new int[]{row + r, col + c});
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
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, m.length - 7) &&
               FinderPattern.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        int headerSize = 8;
        int checksumSize = 8;
        boolean[] bits = ModuleMatrix.readBits(m, order.size());
        byte[] headerAndPayload = BitEncoder.fromBitsToBytes(Arrays.copyOfRange(bits, 0, bits.length - checksumSize));
        byte length = headerAndPayload[0];
        byte[] payload = Arrays.copyOfRange(headerAndPayload, 1, 1 + length);
        byte checksum = headerAndPayload[1 + length];
        byte calculatedChecksum = (byte) (Arrays.stream(payload).sum() & 0xFF);
        return length == payload.length && checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        boolean[] bits = ModuleMatrix.readBits(m, order.size());
        int headerSize = 8;
        int checksumSize = 8;
        byte[] headerAndPayload = BitEncoder.fromBitsToBytes(Arrays.copyOfRange(bits, 0, bits.length - checksumSize));
        byte length = headerAndPayload[0];
        byte[] payload = Arrays.copyOfRange(headerAndPayload, 1, 1 + length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}