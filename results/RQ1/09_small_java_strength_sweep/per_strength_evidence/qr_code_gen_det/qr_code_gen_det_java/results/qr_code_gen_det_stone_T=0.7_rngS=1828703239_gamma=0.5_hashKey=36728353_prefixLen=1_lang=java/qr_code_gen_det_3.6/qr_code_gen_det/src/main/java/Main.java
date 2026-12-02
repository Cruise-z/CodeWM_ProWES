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
                if (!reserved(row, col)) {
                    cells.add(new int[]{row, col});
                }
            }
        }
        return cells;
    }

    private static boolean reserved(int row, int col) {
        int quietZone = 1;
        if ((row >= 0 && row < 7 + 2 * quietZone && col >= 0 && col < 7 + 2 * quietZone) ||
            (row >= 0 && row < 7 + 2 * quietZone && col >= 14 - quietZone && col < 21) ||
            (row >= 14 - quietZone && row < 21 && col >= 0 && col < 7 + 2 * quietZone)) {
            return true;
        }
        return false;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(m.length);
        if (cells.size() < bits.length) {
            throw new IllegalArgumentException("Payload too long");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = cells.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = cells.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        int quietZone = 1;
        for (int r = row - quietZone; r <= row + 7 + quietZone; r++) {
            for (int c = col - quietZone; c <= col + 7 + quietZone; c++) {
                if (r >= 0 && r < m.length && c >= 0 && c < m[0].length) {
                    if (r >= row && r < row + 7 && c >= col && c < col + 7) {
                        if (((r - row) % 2 == 0 && (c - col) % 2 == 0) || (r - row == 3 && c - col == 3)) {
                            m[r][c] = false;
                        } else {
                            m[r][c] = true;
                        }
                    } else {
                        m[r][c] = false;
                    }
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        int quietZone = 1;
        for (int r = row - quietZone; r <= row + 7 + quietZone; r++) {
            for (int c = col - quietZone; c <= col + 7 + quietZone; c++) {
                if (r >= 0 && r < m.length && c >= 0 && c < m[0].length) {
                    if (r >= row && r < row + 7 && c >= col && c < col + 7) {
                        if (((r - row) % 2 == 0 && (c - col) % 2 == 0) || (r - row == 3 && c - col == 3)) {
                            if (m[r][c] != false) {
                                return false;
                            }
                        } else {
                            if (m[r][c] != true) {
                                return false;
                            }
                        }
                    } else {
                        if (m[r][c] != false) {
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
        int quietZone = 1;
        for (int r = row - quietZone; r <= row + 7 + quietZone; r++) {
            for (int c = col - quietZone; c <= col + 7 + quietZone; c++) {
                if ((r < row || r >= row + 7 || c < col || c >= col + 7) && r >= 0 && r < 21 && c >= 0 && c < 21) {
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
            for (boolean pixel : row) {
                sb.append(pixel ? '#' : '.');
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
               FinderPattern.validate(m, 0, 14) &&
               FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerAndPayloadBits = ModuleMatrix.readBits(m, 8 * 3);
        byte[] headerAndPayloadBytes = BitEncoder.fromBitsToBytes(headerAndPayloadBits);
        byte length = headerAndPayloadBytes[0];
        byte checksum = 0;
        for (int i = 0; i < length; i++) {
            checksum += headerAndPayloadBytes[i + 1];
        }
        return headerAndPayloadBytes[length + 1] == checksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        boolean[] headerAndPayloadBits = ModuleMatrix.readBits(m, 8 * 3);
        byte[] headerAndPayloadBytes = BitEncoder.fromBitsToBytes(headerAndPayloadBits);
        byte length = headerAndPayloadBytes[0];
        byte[] payloadBytes = new byte[length];
        System.arraycopy(headerAndPayloadBytes, 1, payloadBytes, 0, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}