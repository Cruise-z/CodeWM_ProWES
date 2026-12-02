import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] packet = encoder.buildPacket(encoder.utf8Bytes(payload));
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixHelper = new ModuleMatrix();
        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        matrixHelper.writeBits(matrix, bits);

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 253) {
            throw new IllegalArgumentException("Payload exceeds maximum length.");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = (byte) (calculateChecksum(payload) & 0xFF);
        return packet;
    }

    private int calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return sum % 256;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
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
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[y][x] = true; // Top-left
                m[y][m.length - 7 + x] = true; // Top-right
                m[m.length - 7 + y][x] = true; // Bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, m.length - 7);
        pattern.apply(m, m.length - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity.");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReserved(int row, int col) {
        // Check for finder patterns and their quiet zones
        return (row < 8 && col < 8) || (row < 8 && col > m.length - 8) || (row > m.length - 8 && col < 8);
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                m[y][x] = true;
            }
        }
        // 5x5 inner white ring
        for (int y = row + 1; y < row + 6; y++) {
            for (int x = col + 1; x < col + 6; x++) {
                m[y][x] = false;
            }
        }
        // 3x3 black core
        for (int y = row + 2; y < row + 5; y++) {
            for (int x = col + 2; x < col + 5; x++) {
                m[y][x] = true;
            }
        }
        // 1x1 white center
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate 7x7 template and quiet zones
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if (y < 0 || y >= m.length || x < 0 || x >= m.length) {
                    return false; // Out of bounds
                }
                if (y == row - 1 || y == row + 7 || x == col - 1 || x == col + 7) {
                    if (m[y][x]) {
                        return false; // Quiet zone not white
                    }
                } else if (y >= row && y < row + 7 && x >= col && x < col + 7) {
                    if (y == row || y == row + 6 || x == col || x == col + 6) {
                        if (!m[y][x]) {
                            return false; // Outer border not black
                        }
                    } else if (y == row + 1 || y == row + 5 || x == col + 1 || x == col + 5) {
                        if (m[y][x]) {
                            return false; // Inner ring not white
                        }
                    } else if (y == row + 2 || y == row + 4 || x == col + 2 || x == col + 4) {
                        if (!m[y][x]) {
                            return false; // Core not black
                        }
                    } else if (y == row + 3 && x == col + 3) {
                        if (m[y][x]) {
                            return false; // Center not white
                        }
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> zones = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if (y < 0 || y >= 21 || x < 0 || x >= 21) {
                    continue; // Out of bounds
                }
                if (y == row - 1 || y == row + 7 || x == col - 1 || x == col + 7) {
                    zones.add(new int[]{y, x});
                }
            }
        }
        return zones;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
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
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(m, 0, 0) && pattern.validate(m, 0, 21 - 7) && pattern.validate(m, 21 - 7, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        boolean[] bits = matrixHelper.readBits(m, 256);
        byte[] packet = new BitEncoder().fromBitsToBytes(bits);

        if (packet.length < 2) {
            return false;
        }
        int expectedLength = packet[0] & 0xFF;
        if (packet.length != expectedLength + 2) {
            return false;
        }
        byte[] payload = Arrays.copyOfRange(packet, 1, expectedLength + 1);
        byte checksum = packet[expectedLength + 1];
        return checksum == new BitEncoder().calculateChecksum(payload);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix.");
        }
        ModuleMatrix matrixHelper = new ModuleMatrix();
        boolean[] bits = matrixHelper.readBits(m, 256);
        byte[] packet = new BitEncoder().fromBitsToBytes(bits);

        int length = packet[0] & 0xFF;
        byte[] payload = Arrays.copyOfRange(packet, 1, length + 1);

        return new String(payload, StandardCharsets.UTF_8);
    }
}