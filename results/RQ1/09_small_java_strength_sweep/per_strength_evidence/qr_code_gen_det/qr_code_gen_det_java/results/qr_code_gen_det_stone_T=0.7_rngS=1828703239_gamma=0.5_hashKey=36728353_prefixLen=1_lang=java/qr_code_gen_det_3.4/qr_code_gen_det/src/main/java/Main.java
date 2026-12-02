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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        if (payload.length > 253) {
            throw new IllegalArgumentException("Payload too long");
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
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - (i % 8));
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
        int quietZone = 1;
        for (int row = 0; row < 7 + 2 * quietZone; row++) {
            for (int col = 0; col < 7 + 2 * quietZone; col++) {
                m[row][col] = true;
            }
            for (int col = 14 - quietZone; col < 21; col++) {
                m[row][col] = true;
            }
            for (int col = 0; col < 7 + 2 * quietZone; col++) {
                m[14 - quietZone + row][col] = true;
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, 14);
        FinderPattern.apply(m, 14, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!FinderPattern.quietZoneCells(row, col).isEmpty() || (row < 7 && col < 7) || (row < 7 && col >= 14) || (row >= 14 && col < 7)) {
                    continue;
                }
                cells.add(new int[]{row, col});
            }
        }
        return cells;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(21);
        if (cells.size() < bits.length) {
            throw new IllegalArgumentException("Payload too long for matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = cells.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(21);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bits.length; i++) {
            int[] pos = cells.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (((r - row) % 2 == 0 && (c - col) % 2 == 0) || (r - row == 3 && c - col == 3)) {
                    m[r][c] = false;
                } else {
                    m[r][c] = true;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                boolean expected = (((r - row) % 2 == 0 && (c - col) % 2 == 0) || (r - row == 3 && c - col == 3)) ? false : true;
                if (m[r][c] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r < 0 || r >= 21 || c < 0 || c >= 21 || (r >= row && r < row + 7 && c >= col && c < col + 7)) {
                    continue;
                }
                cells.add(new int[]{r, c});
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
        return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, 14) && FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerBits = ModuleMatrix.readBits(m, 9);
        byte length = (byte) ((headerBits[0] ? 1 : 0) * 128 +
                              (headerBits[1] ? 1 : 0) * 64 +
                              (headerBits[2] ? 1 : 0) * 32 +
                              (headerBits[3] ? 1 : 0) * 16 +
                              (headerBits[4] ? 1 : 0) * 8 +
                              (headerBits[5] ? 1 : 0) * 4 +
                              (headerBits[6] ? 1 : 0) * 2 +
                              (headerBits[7] ? 1 : 0) * 1);
        
        if (length > 253) {
            return false;
        }
        
        boolean[] payloadBits = ModuleMatrix.readBits(m, 8 * length);
        byte checksum = 0;
        for (int i = 0; i < payloadBits.length; i++) {
            if (payloadBits[i]) {
                checksum += 1 << (7 - (i % 8));
            }
            if (i % 8 == 7) {
                checksum %= 256;
            }
        }
        
        boolean checksumMatch = headerBits[8] == (checksum == 0);
        
        return checksumMatch;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] headerBits = ModuleMatrix.readBits(m, 9);
        byte length = (byte) ((headerBits[0] ? 1 : 0) * 128 +
                              (headerBits[1] ? 1 : 0) * 64 +
                              (headerBits[2] ? 1 : 0) * 32 +
                              (headerBits[3] ? 1 : 0) * 16 +
                              (headerBits[4] ? 1 : 0) * 8 +
                              (headerBits[5] ? 1 : 0) * 4 +
                              (headerBits[6] ? 1 : 0) * 2 +
                              (headerBits[7] ? 1 : 0) * 1);
        
        boolean[] payloadBits = ModuleMatrix.readBits(m, 8 * length);
        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
        
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}