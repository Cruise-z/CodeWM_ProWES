import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);
        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String decodedPayload = detectPayload(matrix);
        assert ascii != null && valid && decodedPayload.equals(fixture);
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        if (payload.length > 20) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum = (byte) (checksum & 0xFF);  // Ensure positive byte representation
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - i % 8);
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
                m[i][j] = true;       // Top left
                m[i][m[0].length - 7 + j] = true;  // Top right
                m[m.length - 7 + i][j] = true;   // Bottom left
            }
        }
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                m[i + 1][j + 1] = false;  // Top left
                m[i + 1][m[0].length - 5 + j + 1] = false;  // Top right
                m[m.length - 5 + i + 1][j + 1] = false;   // Bottom left
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                m[i + 2][j + 2] = true;  // Top left
                m[i + 2][m[0].length - 3 + j + 2] = true;  // Top right
                m[m.length - 3 + i + 2][j + 2] = true;   // Bottom left
            }
        }
        m[3][3] = false;  // Top left
        m[3][m[0].length - 3 + 3] = false;  // Top right
        m[m.length - 3 + 3][3] = false;   // Bottom left
    }

    void placeFinderPatterns(boolean[][] m) {
        new FinderPattern().apply(m, 0, 0);
        new FinderPattern().apply(m, 0, 14);
        new FinderPattern().apply(m, 14, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if ((i < 9 && (j < 9 || j >= 12)) || (j < 9 && i >= 12)) {
                    continue; // skip reserved areas
                }
                order.add(new int[]{i, j});
            }
        }
        return order;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Not enough space for all bits");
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
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        int template[] = {7, 5, 3, 1};
        for (int i = 0; i < template.length; i++) {
            int side = template[i];
            boolean color = (side == 5 || side == 3);
            for (int r = -side / 2; r <= side / 2; r++) {
                for (int c = -side / 2; c <= side / 2; c++) {
                    if (row + r >= 0 && row + r < m.length && col + c >= 0 && col + c < m[0].length) {
                        m[row + r][col + c] = color;
                    }
                }
            }
            color = !color;
            side -= 2;
            if (side > 0) {
                for (int r = -side / 2; r <= side / 2; r++) {
                    for (int c = -side / 2; c <= side / 2; c++) {
                        if (row + r >= 0 && row + r < m.length && col + c >= 0 && col + c < m[0].length) {
                            m[row + r][col + c] = color;
                        }
                    }
                }
            }
        }
        for (int r = -4; r <= 4; r++) {
            for (int c = -4; c <= 4; c++) {
                if (Math.abs(r) == 4 || Math.abs(c) == 4) {
                    if (row + r >= 0 && row + r < m.length && col + c >= 0 && col + c < m[0].length) {
                        m[row + r][col + c] = false;
                    }
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        int template[] = {7, 5, 3, 1};
        boolean isValid = true;
        for (int i = 0; i < template.length; i++) {
            int side = template[i];
            boolean color = (side == 5 || side == 3);
            for (int r = -side / 2; r <= side / 2; r++) {
                for (int c = -side / 2; c <= side / 2; c++) {
                    if (row + r >= 0 && row + r < m.length && col + c >= 0 && col + c < m[0].length) {
                        isValid &= m[row + r][col + c] == color;
                    } else {
                        isValid = false;
                        break;
                    }
                }
                if (!isValid) break;
            }
            color = !color;
            side -= 2;
            if (side > 0) {
                for (int r = -side / 2; r <= side / 2; r++) {
                    for (int c = -side / 2; c <= side / 2; c++) {
                        if (row + r >= 0 && row + r < m.length && col + c >= 0 && col + c < m[0].length) {
                            isValid &= m[row + r][col + c] == color;
                        } else {
                            isValid = false;
                            break;
                        }
                    }
                    if (!isValid) break;
                }
            }
            if (!isValid) break;
        }
        for (int r = -4; r <= 4; r++) {
            for (int c = -4; c <= 4; c++) {
                if (Math.abs(r) == 4 || Math.abs(c) == 4) {
                    if (row + r >= 0 && row + r < m.length && col + c >= 0 && col + c < m[0].length) {
                        isValid &= m[row + r][col + c] == false;
                    } else {
                        isValid = false;
                        break;
                    }
                }
            }
            if (!isValid) break;
        }
        return isValid;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = -4; r <= 4; r++) {
            for (int c = -4; c <= 4; c++) {
                if (Math.abs(r) == 4 || Math.abs(c) == 4) {
                    cells.add(new int[]{row + r, col + c});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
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
        return new FinderPattern().validate(m, 0, 0) &&
               new FinderPattern().validate(m, 0, 14) &&
               new FinderPattern().validate(m, 14, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 9 * 9 * 3 - 9 * 9 * 3 + 9 * 9 - 9 * 9 + 9 * 9 - 9 * 9 + 9);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false;
        }

        int expectedLength = bytes[0] & 0xFF;
        byte checksum = bytes[bytes.length - 1];

        if (expectedLength != bytes.length - 2) {
            return false;
        }

        byte actualChecksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            actualChecksum += bytes[i];
        }
        actualChecksum = (byte) (actualChecksum & 0xFF);  // Ensure positive byte representation

        return checksum == actualChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[] bits = matrixModule.readBits(m, 21 * 21 - 9 * 9 * 3 - 9 * 9 * 3 + 9 * 9 - 9 * 9 + 9 * 9 - 9 * 9 + 9);
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Invalid payload length");
        }

        int expectedLength = bytes[0] & 0xFF;
        byte checksum = bytes[bytes.length - 1];

        if (expectedLength != bytes.length - 2) {
            throw new IllegalArgumentException("Mismatched header and actual payload length");
        }

        byte actualChecksum = 0;
        for (int i = 1; i < bytes.length - 1; i++) {
            actualChecksum += bytes[i];
        }
        actualChecksum = (byte) (actualChecksum & 0xFF);  // Ensure positive byte representation

        if (checksum != actualChecksum) {
            throw new IllegalArgumentException("Invalid checksum");
        }

        return new String(bytes, 1, expectedLength, java.nio.charset.StandardCharsets.UTF_8);
    }
}