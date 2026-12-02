import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - 7*7*3 - 2 (header + checksum) / 8

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output or IO side effects
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length.");
        }

        byte[] utf8Bytes = utf8Bytes(payload);
        byte[] packet = buildPacket(utf8Bytes);
        boolean[] bits = toBitsMSB(packet);
        boolean[][] matrix = newMatrix(MATRIX_SIZE);
        reserveFinderZones(matrix);
        placeFinderPatterns(matrix);
        writeBits(matrix, bits);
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

    private static byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    private static byte[] buildPacket(byte[] payload) {
        byte[] packet = new byte[payload.length + 2]; // header + payload + checksum
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = (byte) (sum(payload) % 256);
        return packet;
    }

    private static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    private static boolean[][] newMatrix(int size) {
        boolean[][] matrix = new boolean[size][size];
        for (boolean[] row : matrix) {
            java.util.Arrays.fill(row, false);
        }
        return matrix;
    }

    private static void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true;
            }
        }
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][MATRIX_SIZE - 7 + j] = true;
            }
        }
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[MATRIX_SIZE - 7 + i][j] = true;
            }
        }
    }

    private static void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, MATRIX_SIZE - 7);
        fp.apply(m, MATRIX_SIZE - 7, 0);
    }

    private static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            int[] cell = dataCells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    private static byte sum(byte[] bytes) {
        byte sum = 0;
        for (byte b : bytes) {
            sum += b;
        }
        return sum;
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return Main.utf8Bytes(s);
        }

        public byte[] buildPacket(byte[] payload) {
            return Main.buildPacket(payload);
        }

        public boolean[] toBitsMSB(byte[] packet) {
            return Main.toBitsMSB(packet);
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 1 << (7 - (i % 8));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return Main.newMatrix(size);
        }

        public void reserveFinderZones(boolean[][] m) {
            Main.reserveFinderZones(m);
        }

        public void placeFinderPatterns(boolean[][] m) {
            Main.placeFinderPatterns(m);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (isReservedCell(i, j)) {
                        continue;
                    }
                    cells.add(new int[]{i, j});
                }
            }
            return cells;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            Main.writeBits(m, bits);
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = dataCells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int row, int col) {
            return (row < 7 && col < 7) || (row < 7 && col >= MATRIX_SIZE - 7) || (row >= MATRIX_SIZE - 7 && col < 7);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) ||
                            (i == 1 || i == 5 || j == 1 || j == 5) ||
                            (i == 2 || i == 4 || j == 2 || j == 4) ||
                            (i == 3 && j == 3)) {
                        m[row + i][col + j] = true;
                    } else {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) ||
                            (i == 1 || i == 5 || j == 1 || j == 5) ||
                            (i == 2 || i == 4 || j == 2 || j == 4) ||
                            (i == 3 && j == 3)) {
                        if (!m[row + i][col + j]) {
                            return false;
                        }
                    } else {
                        if (m[row + i][col + j]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i < 0 || i > 6 || j < 0 || j > 6) {
                        quietZone.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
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

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, MATRIX_SIZE - 7) &&
                   fp.validate(m, MATRIX_SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] headerAndChecksumBits = mm.readBits(m, 2 * 8);
            byte[] headerAndChecksumBytes = new BitEncoder().fromBitsToBytes(headerAndChecksumBits);
            int declaredLength = headerAndChecksumBytes[0] & 0xFF;
            if (declaredLength > PAYLOAD_MAX_LENGTH) {
                return false;
            }
            boolean[] payloadBits = mm.readBits(m, declaredLength * 8 + 2 * 8);
            byte[] fullPacketBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            byte calculatedChecksum = sum(java.util.Arrays.copyOfRange(fullPacketBytes, 0, declaredLength));
            return calculatedChecksum == fullPacketBytes[declaredLength + 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] headerAndChecksumBits = mm.readBits(m, 2 * 8);
            byte[] headerAndChecksumBytes = new BitEncoder().fromBitsToBytes(headerAndChecksumBits);
            int declaredLength = headerAndChecksumBytes[0] & 0xFF;
            boolean[] payloadBits = mm.readBits(m, declaredLength * 8 + 2 * 8);
            byte[] fullPacketBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            byte[] payloadBytes = new byte[declaredLength];
            System.arraycopy(fullPacketBytes, 0, payloadBytes, 0, declaredLength);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}