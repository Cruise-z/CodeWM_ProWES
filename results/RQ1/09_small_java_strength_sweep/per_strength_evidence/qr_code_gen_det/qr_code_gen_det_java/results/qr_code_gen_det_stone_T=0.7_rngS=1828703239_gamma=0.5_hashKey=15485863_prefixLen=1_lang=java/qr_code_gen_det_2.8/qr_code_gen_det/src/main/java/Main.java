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
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);

        String renderedAscii = renderAscii(matrix);
        boolean isValid = validate(matrix);

        String detectedPayload = detectPayload(matrix);

        assert fixturePayload.equals(detectedPayload) : "Detected payload does not match original";
        assert isValid : "Validation failed for generated matrix";
        assert renderedAscii != null && !renderedAscii.isEmpty() : "Rendering produced invalid output";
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
        boolean[][] matrix = new boolean[size][size];
        for (boolean[] row : matrix) {
            for (int j = 0; j < size; j++) {
                row[j] = false;
            }
        }
        return matrix;
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row][col] = true;
                m[row][m.length - 7 + col] = true;
                m[m.length - 7 + row][col] = true;
            }
        }

        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                if (Math.abs(row - 4) <= 1 && Math.abs(col - 4) <= 1) {
                    continue;
                }
                m[row][col] = true;
                m[row][m.length - 9 + col] = true;
                m[m.length - 9 + row][col] = true;
            }
        }

        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                if (Math.abs(row - 3) <= 1 && Math.abs(col - 3) <= 1) {
                    continue;
                }
                m[m.length - 7 + row][m.length - 7 + col] = true;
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

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Not enough space to write bits");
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

    private static boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col > m.length - 7 - 1) || (row > m.length - 7 - 1 && col < 7);
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        for (int r = -4; r <= 4; r++) {
            for (int c = -4; c <= 4; c++) {
                if (Math.abs(r) == 4 || Math.abs(c) == 4 || (Math.abs(r) == 2 && Math.abs(c) == 2) || (Math.abs(r) == 0 && Math.abs(c) == 0)) {
                    m[row + r][col + c] = true;
                } else {
                    m[row + r][col + c] = false;
                }
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int r = -4; r <= 4; r++) {
            for (int c = -4; c <= 4; c++) {
                boolean expected = (Math.abs(r) == 4 || Math.abs(c) == 4 || (Math.abs(r) == 2 && Math.abs(c) == 2) || (Math.abs(r) == 0 && Math.abs(c) == 0));
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -5; r <= 5; r++) {
            for (int c = -5; c <= 5; c++) {
                if (Math.abs(r) == 5 || Math.abs(c) == 5) {
                    quietZone.add(new int[]{row + r, col + c});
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
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, m.length - 7) && FinderPattern.validate(m, m.length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        byte length = bytes[0];
        byte checksum = bytes[length + 1];
        byte calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            calculatedChecksum += bytes[i + 1];
        }

        return length >= 0 && length < bytes.length - 1 && checksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        byte length = bytes[0];
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        byte checksum = bytes[length + 1];
        byte calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            calculatedChecksum += bytes[i + 1];
        }

        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}