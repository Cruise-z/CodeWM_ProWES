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
                    continue; // Skip finder patterns and quiet zones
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
            m[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bitCount > order.size()) {
            throw new IllegalArgumentException("Requested too many bits");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i < row || i >= row + 7 || j < col || j >= col + 7) {
                    m[i][j] = false; // Quiet zone
                } else if ((i - row) % 2 == 0 && (j - col) % 2 == 0) {
                    m[i][j] = true; // Outer and inner squares
                } else if ((i - row) % 2 == 1 && (j - col) % 2 == 1) {
                    m[i][j] = false; // Inner square
                } else {
                    m[i][j] = true; // Core
                }
            }
        }
        m[row + 3][col + 3] = false; // Center cell
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i < row || i >= row + 7 || j < col || j >= col + 7) {
                    if (m[i][j]) return false; // Quiet zone must be white
                } else if ((i - row) % 2 == 0 && (j - col) % 2 == 0) {
                    if (!m[i][j]) return false; // Outer and inner squares must be black
                } else if ((i - row) % 2 == 1 && (j - col) % 2 == 1) {
                    if (m[i][j]) return false; // Inner square must be white
                } else {
                    if (!m[i][j]) return false; // Core must be black
                }
            }
        }
        return m[row + 3][col + 3] == false; // Center cell must be white
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZones = new ArrayList<>();
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i < row || i >= row + 7 || j < col || j >= col + 7) {
                    quietZones.add(new int[]{i, j});
                }
            }
        }
        return quietZones;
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
        return fp.validate(m, 0, 0) && fp.validate(m, 0, m.length - 7) && fp.validate(m, m.length - 7, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> order = mm.dataCellsOrder(m.length);
        if (order.size() < 2) return false;
        boolean[] bits = mm.readBits(m, 2 * 8);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        if (bytes[0] > order.size() / 8 - 2) return false;
        if (bytes[0] + 2 > order.size() / 8) return false;
        bits = mm.readBits(m, (bytes[0] + 2) * 8);
        bytes = new BitEncoder().fromBitsToBytes(bits);
        byte checksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            checksum += bytes[i];
        }
        return bytes[0] == bytes.length - 2 && bytes[bytes.length - 1] == checksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> order = mm.dataCellsOrder(m.length);
        boolean[] bits = mm.readBits(m, (order.size() / 8) * 8);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        byte length = bytes[0];
        byte checksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            checksum += bytes[i];
        }
        if (checksum != bytes[bytes.length - 1]) {
            throw new IllegalArgumentException("Checksum mismatch");
        }
        return new String(Arrays.copyOfRange(bytes, 1, 1 + length), java.nio.charset.StandardCharsets.UTF_8);
    }
}

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder be = new BitEncoder();
        byte[] packet = be.buildPacket(be.utf8Bytes(payload));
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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Assertions for demonstration (not for production)
        assert isValid : "Matrix validation failed";
        assert payload.equals(detectedPayload) : "Decoded payload mismatch";
    }
}