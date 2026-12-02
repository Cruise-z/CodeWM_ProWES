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
        for (int x = 0; x < 7; x++) {
            for (int y = 0; y < 7; y++) {
                m[x][y] = true;
                m[x][m.length - 7 + y] = true;
                m[m.length - 7 + x][y] = true;
            }
        }
        for (int x = 1; x < 6; x++) {
            for (int y = 1; y < 6; y++) {
                m[x][y] = false;
                m[x][m.length - 6 + y] = false;
                m[m.length - 6 + x][y] = false;
            }
        }
        for (int x = 2; x < 5; x++) {
            for (int y = 2; y < 5; y++) {
                m[x][y] = true;
                m[x][m.length - 5 + y] = true;
                m[m.length - 5 + x][y] = true;
            }
        }
        for (int x = 3; x < 4; x++) {
            for (int y = 3; y < 4; y++) {
                m[x][y] = false;
                m[x][m.length - 4 + y] = false;
                m[m.length - 4 + x][y] = false;
            }
        }
        for (int x = -1; x <= 8; x++) {
            for (int y = -1; y <= 8; y++) {
                if ((x >= 0 && x < 7 && y >= 0 && y < 7) ||
                    (x >= 0 && x < 7 && y >= m.length - 7 && y < m.length) ||
                    (x >= m.length - 7 && x < m.length && y >= 0 && y < 7)) {
                    continue;
                }
                if (Math.abs(x) <= 1 || Math.abs(y) <= 1) {
                    m[x + 7][y + 7] = false;
                    m[x + 7][m.length - 7 + y] = false;
                    m[m.length - 7 + x][y + 7] = false;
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
                if (isReservedCell(i, j)) {
                    continue;
                }
                order.add(new int[]{i, j});
            }
        }
        return order;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Bit count exceeds capacity");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReservedCell(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= 14) || (row >= 14 && col < 7);
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                m[i][j] = true;
            }
        }
        for (int i = row + 1; i < row + 6; i++) {
            for (int j = col + 1; j < col + 6; j++) {
                m[i][j] = false;
            }
        }
        for (int i = row + 2; i < row + 5; i++) {
            for (int j = col + 2; j < col + 5; j++) {
                m[i][j] = true;
            }
        }
        for (int i = row + 3; i < row + 4; i++) {
            for (int j = col + 3; j < col + 4; j++) {
                m[i][j] = false;
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                boolean expected = (((i - row) % 2 == 0 && (j - col) % 2 == 0) ||
                                    ((i - row) % 2 == 1 && (j - col) % 2 == 1));
                if (m[i][j] != expected) {
                    return false;
                }
            }
        }
        for (int i = row + 1; i < row + 6; i++) {
            for (int j = col + 1; j < col + 6; j++) {
                if (m[i][j]) {
                    return false;
                }
            }
        }
        for (int i = row + 2; i < row + 5; i++) {
            for (int j = col + 2; j < col + 5; j++) {
                boolean expected = (((i - row - 2) % 2 == 0 && (j - col - 2) % 2 == 0) ||
                                    ((i - row - 2) % 2 == 1 && (j - col - 2) % 2 == 1));
                if (m[i][j] != expected) {
                    return false;
                }
            }
        }
        for (int i = row + 3; i < row + 4; i++) {
            for (int j = col + 3; j < col + 4; j++) {
                if (!m[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i >= 0 && i < 21 && j >= 0 && j < 21) {
                    quietZone.add(new int[]{i, j});
                }
            }
        }
        for (int i = row; i < row + 7; i++) {
            for (int j = col; j < col + 7; j++) {
                quietZone.remove(new int[]{i, j});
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
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, m.length - 7) &&
               fp.validate(m, m.length - 7, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, mm.dataCellsOrder(m.length).size());
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte length = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte calculatedChecksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            calculatedChecksum += bytes[i];
        }
        return length == bytes.length - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        boolean[] bits = mm.readBits(m, mm.dataCellsOrder(m.length).size());
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        byte length = bytes[0];
        byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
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