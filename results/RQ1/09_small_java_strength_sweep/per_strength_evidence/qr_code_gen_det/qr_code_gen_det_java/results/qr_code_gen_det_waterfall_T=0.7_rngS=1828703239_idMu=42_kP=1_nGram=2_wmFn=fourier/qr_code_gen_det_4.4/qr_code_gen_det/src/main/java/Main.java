import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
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
                m[i][j] = true;
                m[i][m.length - 7 + j] = true;
                m[m.length - 7 + i][j] = true;
            }
        }
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                if (i >= 0 && i < 7 && j >= m.length - 7 && j < m.length) continue;
                if (i >= m.length - 7 && i < m.length && j >= 0 && j < 7) continue;
                if (i >= 0 && i < m.length && j >= 0 && j < m.length) {
                    m[i][j] = false;
                }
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
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload too large");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) ||
               (row < 7 && col >= m.length - 7) ||
               (row >= m.length - 7 && col < 7);
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i < row || i >= row + 7 || j < col || j >= col + 7) {
                    m[i][j] = false;
                } else if ((i - row) % 2 == 0 && (j - col) % 2 == 0) {
                    m[i][j] = true;
                } else if ((i - row) % 2 != 0 && (j - col) % 2 != 0) {
                    m[i][j] = true;
                } else {
                    m[i][j] = false;
                }
            }
        }
        for (int i = row + 2; i < row + 5; i++) {
            for (int j = col + 2; j < col + 5; j++) {
                m[i][j] = true;
            }
        }
        m[row + 3][col + 3] = false;
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i < row || i >= row + 7 || j < col || j >= col + 7) {
                    if (m[i][j]) return false;
                } else if ((i - row) % 2 == 0 && (j - col) % 2 == 0) {
                    if (!m[i][j]) return false;
                } else if ((i - row) % 2 != 0 && (j - col) % 2 != 0) {
                    if (!m[i][j]) return false;
                } else {
                    if (m[i][j]) return false;
                }
            }
        }
        for (int i = row + 2; i < row + 5; i++) {
            for (int j = col + 2; j < col + 5; j++) {
                if (!m[i][j]) return false;
            }
        }
        if (m[row + 3][col + 3]) return false;
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - 2; i <= row + 8; i++) {
            for (int j = col - 2; j <= col + 8; j++) {
                if ((i < row - 1 || i >= row + 8 || j < col - 1 || j >= col + 8) &&
                    i >= 0 && i < 21 && j >= 0 && j < 21) {
                    quietZone.add(new int[]{i, j});
                }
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
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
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
        boolean[] bits = mm.readBits(m, 160);
        byte[] packet = be.fromBitsToBytes(bits);
        byte length = packet[0];
        if (length + 2 != packet.length) return false;
        byte checksum = packet[length + 1];
        byte expectedChecksum = 0;
        for (int i = 1; i < length + 1; i++) {
            expectedChecksum += packet[i];
        }
        return checksum == expectedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        boolean[] bits = mm.readBits(m, 160);
        byte[] packet = be.fromBitsToBytes(bits);
        byte length = packet[0];
        byte[] payload = Arrays.copyOfRange(packet, 1, length + 1);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder be = new BitEncoder();
        ModuleMatrix mm = new ModuleMatrix();
        byte[] utf8Bytes = be.utf8Bytes(payload);
        byte[] packet = be.buildPacket(utf8Bytes);
        boolean[] bits = be.toBitsMSB(packet);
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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}