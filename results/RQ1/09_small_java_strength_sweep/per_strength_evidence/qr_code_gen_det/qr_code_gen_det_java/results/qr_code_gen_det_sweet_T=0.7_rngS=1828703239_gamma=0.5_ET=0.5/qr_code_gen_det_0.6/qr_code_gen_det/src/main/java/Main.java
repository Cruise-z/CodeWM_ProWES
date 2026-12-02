import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        matrixHelper.writeBits(matrix, bits);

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes.");
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = calculateChecksum(payload);
            return packet;
        }

        private byte calculateChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            return (byte) (checksum % 256);
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i + j]) {
                        b |= 1 << (7 - j);
                    }
                }
                bytes[i / 8] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true; // Top-left
                    m[i][m.length - 7 + j] = true; // Top-right
                    m[m.length - 7 + i][j] = true; // Bottom-left
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finder = new FinderPattern();
            finder.apply(m, 0, 0);
            finder.apply(m, 0, m.length - 7);
            finder.apply(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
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

        private boolean isReserved(int row, int col) {
            return (row < 7 && col < 7) || (row < 7 && col >= 14) || (row >= 14 && col < 7);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Not enough space to write all bits.");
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
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) || (i == 2 || i == 4 || j == 2 || j == 4)) {
                        m[row + i][col + j] = true;
                    } else if (i == 3 && j == 3) {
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
                    boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) || (i == 2 || i == 4 || j == 2 || j == 4) || (i == 3 && j == 3);
                    if (expected != m[row + i][col + j]) {
                        return false;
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
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finder = new FinderPattern();
            if (!finder.validate(m, 0, 0) || !finder.validate(m, 0, m.length - 7) || !finder.validate(m, m.length - 7, 0)) {
                return false;
            }
            for (int[] pos : finder.quietZoneCells(0, 0)) {
                if (pos[0] >= 0 && pos[0] < m.length && pos[1] >= 0 && pos[1] < m.length && m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            for (int[] pos : finder.quietZoneCells(0, m.length - 7)) {
                if (pos[0] >= 0 && pos[0] < m.length && pos[1] >= 0 && pos[1] < m.length && m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            for (int[] pos : finder.quietZoneCells(m.length - 7, 0)) {
                if (pos[0] >= 0 && pos[0] < m.length && pos[1] >= 0 && pos[1] < m.length && m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 256); // Read first 256 bits for simplicity
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int declaredLength = bytes[0] & 0xFF;
            if (declaredLength + 2 > bytes.length) {
                return false;
            }
            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + declaredLength);
            byte checksum = bytes[1 + declaredLength];
            return checksum == encoder.calculateChecksum(payload);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 256); // Read first 256 bits for simplicity
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Insufficient data.");
            }
            int declaredLength = bytes[0] & 0xFF;
            if (declaredLength + 2 > bytes.length) {
                throw new IllegalArgumentException("Declared length exceeds data.");
            }
            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + declaredLength);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}