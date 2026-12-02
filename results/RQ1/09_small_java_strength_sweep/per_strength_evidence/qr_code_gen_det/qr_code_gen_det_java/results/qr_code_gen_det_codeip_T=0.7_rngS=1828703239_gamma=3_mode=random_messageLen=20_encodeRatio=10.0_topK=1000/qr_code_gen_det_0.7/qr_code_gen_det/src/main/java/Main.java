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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiArt = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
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
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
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
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if ((i >= 0 && i < 7 && j >= 0 && j < 7) ||
                    (i >= 14 && i < 22 && j >= 0 && j < 7) ||
                    (i >= 0 && i < 7 && j >= 14 && j < 22)) {
                    m[Math.max(0, Math.min(20, i))][Math.max(0, Math.min(20, j))] = true;
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, 14);
        FinderPattern.apply(m, 14, 0);
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            m[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                    if (((i == 0 || i == 6) && (j == 0 || j == 6)) ||
                        ((i == 1 || i == 5) && (j == 1 || j == 5)) ||
                        ((i == 2 || i == 4) && (j == 2 || j == 4)) ||
                        (i == 3 && j == 3)) {
                        m[row + i][col + j] = true;
                    } else {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                    boolean expected = (((i == 0 || i == 6) && (j == 0 || j == 6)) ||
                                        ((i == 1 || i == 5) && (j == 1 || j == 5)) ||
                                        ((i == 2 || i == 4) && (j == 2 || j == 4)) ||
                                        (i == 3 && j == 3));
                    if (m[row + i][col + j] != expected) {
                        return false;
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
                if (!((i >= 0 && i < 7 && j >= 0 && j < 7))) {
                    quietZone.add(new int[]{row + i, col + j});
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
        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        boolean[] bits = ModuleMatrix.readBits(m, order.size());
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        byte length = bytes[0];
        byte checksum = bytes[length + 1];
        byte calculatedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            calculatedChecksum += bytes[i];
        }
        return length >= 0 && length <= 255 && calculatedChecksum == checksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
        boolean[] bits = ModuleMatrix.readBits(m, order.size());
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);
        byte length = bytes[0];
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}