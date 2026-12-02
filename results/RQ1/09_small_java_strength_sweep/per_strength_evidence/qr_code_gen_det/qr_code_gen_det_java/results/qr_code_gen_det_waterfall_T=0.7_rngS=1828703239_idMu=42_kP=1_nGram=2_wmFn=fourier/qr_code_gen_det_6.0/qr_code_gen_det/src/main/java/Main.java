import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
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

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        if (bits.length % 8 != 0) {
            throw new IllegalArgumentException("Bits array length must be a multiple of 8");
        }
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
    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;     // Top-left
                m[i][m.length - 7 + j] = true; // Top-right
                m[m.length - 7 + i][j] = true; // Bottom-left
            }
        }
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                if (i >= m.length - 7 && i < m.length && j >= 0 && j < 7) continue;
                if (i >= 0 && i < 7 && j >= m.length - 7 && j < m.length) continue;
                if (i >= 0 && i < 7) m[i][j + 1] = false; // Top-left
                if (i >= 0 && i < 7) m[i][m.length - 6 + j] = false; // Top-right
                if (i >= m.length - 7) m[i][j + 1] = false; // Bottom-left
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, m.length - 7);
        fp.apply(m, m.length - 7, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if ((i < 7 && j < 7) || (i < 7 && j >= size - 7) || (i >= size - 7 && j < 7)) {
                    continue; // Skip finder patterns
                }
                if ((j + 1 == size - 7) || (j + 1 == size)) {
                    continue; // Skip quiet zone and edge
                }
                if ((j + 1 == 0) || (j + 1 == 7)) {
                    continue; // Skip quiet zone and edge
                }
                if ((i + 1 == size - 7) || (i + 1 == size)) {
                    continue; // Skip quiet zone and edge
                }
                if ((i + 1 == 0) || (i + 1 == 7)) {
                    continue; // Skip quiet zone and edge
                }
                order.add(new int[]{i, j});
            }
        }
        return order;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space in matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Not enough bits in matrix");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[row + i][col + j] = ((i == 0 || i == 6) || (j == 0 || j == 6));
            }
        }
        for (int i = 2; i < 5; i++) {
            for (int j = 2; j < 5; j++) {
                m[row + i][col + j] = true;
            }
        }
        m[row + 3][col + 3] = false;
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean expected = ((i == 0 || i == 6) || (j == 0 || j == 6));
                if (m[row + i][col + j] != expected) return false;
            }
        }
        for (int i = 2; i < 5; i++) {
            for (int j = 2; j < 5; j++) {
                if (!m[row + i][col + j]) return false;
            }
        }
        if (m[row + 3][col + 3]) return false;
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                quietZone.add(new int[]{row + i, col + j});
            }
        }
        return quietZone;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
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
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        if (!fp.validate(m, 0, 0)) return false;
        if (!fp.validate(m, 0, m.length - 7)) return false;
        if (!fp.validate(m, m.length - 7, 0)) return false;
        for (int[] pos : fp.quietZoneCells(0, 0)) {
            if (m[pos[0]][pos[1]]) return false;
        }
        for (int[] pos : fp.quietZoneCells(0, m.length - 7)) {
            if (m[pos[0]][pos[1]]) return false;
        }
        for (int[] pos : fp.quietZoneCells(m.length - 7, 0)) {
            if (m[pos[0]][pos[1]]) return false;
        }
        return true;
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21 - mm.dataCellsOrder(m.length).size());
        byte[] packet = be.fromBitsToBytes(bits);
        if (packet.length < 2) return false;
        byte expectedChecksum = 0;
        for (int i = 1; i < packet.length - 1; i++) {
            expectedChecksum += packet[i];
        }
        return packet[0] == packet.length - 2 && packet[packet.length - 1] == expectedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 21 * 21 - mm.dataCellsOrder(m.length).size());
        byte[] packet = be.fromBitsToBytes(bits);
        byte length = packet[0];
        byte[] payload = Arrays.copyOfRange(packet, 1, 1 + length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder be = new BitEncoder();
        byte[] utf8Bytes = be.utf8Bytes(payload);
        byte[] packet = be.buildPacket(utf8Bytes);
        boolean[] bits = be.toBitsMSB(packet);

        ModuleMatrix mm = new ModuleMatrix();
        boolean[][] matrix = mm.newMatrix(21);
        mm.reserveFinderZones(matrix);
        mm.placeFinderPatterns(matrix);
        mm.writeBits(matrix, bits);
        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        Validator validator = new Validator();
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detected = detectPayload(matrix);
    }
}