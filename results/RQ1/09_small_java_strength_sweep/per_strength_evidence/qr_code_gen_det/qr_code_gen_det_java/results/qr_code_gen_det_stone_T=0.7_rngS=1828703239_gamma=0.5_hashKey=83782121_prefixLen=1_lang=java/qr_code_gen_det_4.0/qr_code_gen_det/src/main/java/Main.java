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
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String decodedPayload = detectPayload(matrix);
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

        byte[] packet = new byte[2 + length];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[packet.length - 1] = checksum;

        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] packet = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                packet[i / 8] |= (0x80 >> (i % 8));
            }
        }
        return packet;
    }
}

class ModuleMatrix {
    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);  // Top-left
        FinderPattern.apply(m, 0, 14); // Top-right
        FinderPattern.apply(m, 14, 0); // Bottom-left
    }

    static void placeFinderPatterns(boolean[][] m) {
        reserveFinderZones(m); // Finder patterns are exactly the same as reserve zones in this case
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!FinderPattern.validate(m, i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(21);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflow: Not enough data cells available.");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(21);
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
                    if ((i == 0 || j == 0 || (i == 1 && j == 1) || (i == 5 && j == 5) || (i == 1 && j == 5) || (i == 5 && j == 1))) {
                        if ((i >= 1 && i <= 5) && (j >= 1 && j <= 5)) {
                            if ((i >= 2 && i <= 4) && (j >= 2 && j <= 4)) {
                                m[row + i - 1][col + j - 1] = false;  // Inner white ring
                            } else {
                                m[row + i - 1][col + j - 1] = true;   // Outer black border
                            }
                        } else {
                            if ((i == 0 || j == 0 || (i == 1 && j == 1) || (i == 5 && j == 5) || (i == 1 && j == 5) || (i == 5 && j == 1))) {
                                m[row + i - 1][col + j - 1] = true;   // Finder pattern core
                            } else {
                                m[row + i - 1][col + j - 1] = false;  // Quiet zone
                            }
                        }
                    }
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
                    if ((i == 0 || j == 0 || (i == 1 && j == 1) || (i == 5 && j == 5) || (i == 1 && j == 5) || (i == 5 && j == 1))) {
                        if ((i >= 1 && i <= 5) && (j >= 1 && j <= 5)) {
                            if ((i >= 2 && i <= 4) && (j >= 2 && j <= 4)) {
                                if (m[row + i - 1][col + j - 1] != false) {  // Inner white ring
                                    return false;
                                }
                            } else {
                                if (m[row + i - 1][col + j - 1] != true) {   // Outer black border
                                    return false;
                                }
                            }
                        } else {
                            if ((i == 0 || j == 0 || (i == 1 && j == 1) || (i == 5 && j == 5) || (i == 1 && j == 5) || (i == 5 && j == 1))) {
                                if (m[row + i - 1][col + j - 1] != true) {   // Finder pattern core
                                    return false;
                                }
                            } else {
                                if (m[row + i - 1][col + j - 1] != false) {  // Quiet zone
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -2; i <= 8; i++) {
            for (int j = -2; j <= 8; j++) {
                if (i < 0 || j < 0 || i > 7 || j > 7) {
                    int cellRow = row + i - 1;
                    int cellCol = col + j - 1;
                    if (cellRow >= 0 && cellRow < 21 && cellCol >= 0 && cellCol < 21) {
                        quietZone.add(new int[]{cellRow, cellCol});
                    }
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
                if (cell) {
                    sb.append('#');  // Black cell
                } else {
                    sb.append('.');  // White cell
                }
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
        return FinderPattern.validate(m, 0, 0) &&  // Top-left
               FinderPattern.validate(m, 0, 14) && // Top-right
               FinderPattern.validate(m, 14, 0); // Bottom-left
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 196);
        byte length = (byte) ((headerAndPayload[0] << 7) | (headerAndPayload[1] ? 1 : 0));
        if (length > 194) {
            return false;
        }
        byte calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            byte b = 0;
            for (int j = 0; j < 8; j++) {
                b <<= 1;
                b |= (headerAndPayload[2 + i * 8 + j] ? 1 : 0);
            }
            calculatedChecksum += b;
        }
        calculatedChecksum %= 256;
        byte expectedChecksum = (byte) ((headerAndPayload[2 + length * 8] << 7) | (headerAndPayload[3 + length * 8] ? 1 : 0));
        return calculatedChecksum == expectedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }
        boolean[] headerAndPayload = ModuleMatrix.readBits(m, 196);
        byte length = (byte) ((headerAndPayload[0] << 7) | (headerAndPayload[1] ? 1 : 0));
        byte[] payload = new byte[length];
        for (int i = 0; i < length; i++) {
            byte b = 0;
            for (int j = 0; j < 8; j++) {
                b <<= 1;
                b |= (headerAndPayload[2 + i * 8 + j] ? 1 : 0);
            }
            payload[i] = b;
        }
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}