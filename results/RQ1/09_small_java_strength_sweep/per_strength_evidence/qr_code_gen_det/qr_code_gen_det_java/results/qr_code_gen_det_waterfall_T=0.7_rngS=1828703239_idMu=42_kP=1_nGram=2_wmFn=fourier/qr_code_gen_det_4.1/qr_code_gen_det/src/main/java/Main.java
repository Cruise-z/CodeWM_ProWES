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
                if (i < row || i > row + 6 || j < col || j > col + 6) {
                    m[i][j] = false;
                } else if ((i >= row && i <= row + 6) && (j >= col && j <= col + 6)) {
                    m[i][j] = (((i - row) % 2 == 0 && (j - col) % 2 == 0) ||
                               ((i - row) >= 2 && (i - row) <= 4 && (j - col) >= 2 && (j - col) <= 4) ||
                               (i - row) == 3 && (j - col) == 3);
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = row - 1; i <= row + 7; i++) {
            for (int j = col - 1; j <= col + 7; j++) {
                if (i < row || i > row + 6 || j < col || j > col + 6) {
                    if (m[i][j]) return false;
                } else if ((i >= row && i <= row + 6) && (j >= col && j <= col + 6)) {
                    boolean expected = (((i - row) % 2 == 0 && (j - col) % 2 == 0) ||
                                        ((i - row) >= 2 && (i - row) <= 4 && (j - col) >= 2 && (j - col) <= 4) ||
                                        (i - row) == 3 && (j - col) == 3);
                    if (m[i][j] != expected) return false;
                }
            }
        }
        return true;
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
        List<int[]> order = mm.dataCellsOrder(m.length);
        if (order.size() < 2) return false;
        boolean[] bits = mm.readBits(m, 16);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        byte length = bytes[0];
        byte checksum = bytes[length + 1];
        byte computedChecksum = 0;
        for (int i = 1; i <= length; i++) {
            computedChecksum += bytes[i];
        }
        return length <= 13 && computedChecksum == checksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> order = mm.dataCellsOrder(m.length);
        if (order.size() < 2) throw new IllegalArgumentException("Insufficient data cells");
        boolean[] bits = mm.readBits(m, 16);
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
        byte length = bytes[0];
        return new String(Arrays.copyOfRange(bytes, 1, 1 + length), java.nio.charset.StandardCharsets.UTF_8);
    }
}

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixBuilder = new ModuleMatrix();
        boolean[][] matrix = matrixBuilder.newMatrix(21);
        matrixBuilder.reserveFinderZones(matrix);
        matrixBuilder.placeFinderPatterns(matrix);
        matrixBuilder.writeBits(matrix, bits);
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
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}