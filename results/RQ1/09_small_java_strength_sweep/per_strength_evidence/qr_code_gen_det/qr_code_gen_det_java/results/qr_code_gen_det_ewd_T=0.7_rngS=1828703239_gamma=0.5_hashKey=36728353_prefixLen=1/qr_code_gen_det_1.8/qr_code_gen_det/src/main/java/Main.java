import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - finders - quiet zones - header - checksum

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }

        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(MATRIX_SIZE);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            if (payload.length > PAYLOAD_MAX_LENGTH) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte length = (byte) payload.length;
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private static byte calculateChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum & 0xFF);
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length / 8; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + j] ? 1 : 0));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row <= 7; row++) {
                for (int col = 0; col <= 7; col++) {
                    m[row][col] = true;
                }
            }
            for (int row = 0; row <= 7; row++) {
                for (int col = 14; col <= 20; col++) {
                    m[row][col] = true;
                }
            }
            for (int row = 14; row <= 20; row++) {
                for (int col = 0; col <= 7; col++) {
                    m[row][col] = true;
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, 14);
            FinderPattern.apply(m, 14, 0);
        }

        public static List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        private static boolean isReserved(int row, int col) {
            // Check for finder patterns and quiet zones
            if ((row >= 0 && row <= 7 && col >= 0 && col <= 7) ||
                (row >= 0 && row <= 7 && col >= 14 && col <= 20) ||
                (row >= 14 && row <= 20 && col >= 0 && col <= 7)) {
                return true;
            }
            // Check for quiet zones around finder patterns
            if ((row >= 0 && row <= 8 && col >= 0 && col <= 8) ||
                (row >= 0 && row <= 8 && col >= 13 && col <= 21) ||
                (row >= 13 && row <= 21 && col >= 0 && col <= 8)) {
                return true;
            }
            return false;
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Too many bits to fit in matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int INNER_SIZE = 5;
        private static final int CORE_SIZE = 3;

        public static void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    m[row + r][col + c] = true;
                }
            }
            for (int r = 1; r <= INNER_SIZE; r++) {
                for (int c = 1; c <= INNER_SIZE; c++) {
                    m[row + r][col + c] = false;
                }
            }
            for (int r = 2; r <= CORE_SIZE; r++) {
                for (int c = 2; c <= CORE_SIZE; c++) {
                    m[row + r][col + c] = true;
                }
            }
            m[row + 3][col + 3] = false;
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    if (((r == 0 || r == 6 || c == 0 || c == 6) && !m[row + r][col + c]) ||
                        ((r >= 1 && r <= 5 && c >= 1 && c <= 5) && m[row + r][col + c]) ||
                        ((r >= 2 && r <= 4 && c >= 2 && c <= 4) && !m[row + r][col + c]) ||
                        (r == 3 && c == 3 && m[row + r][col + c])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -1; r <= SIZE; r++) {
                for (int c = -1; c <= SIZE; c++) {
                    if (r < 0 || r > SIZE || c < 0 || c > SIZE) {
                        cells.add(new int[]{row + r, col + c});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            if (!FinderPattern.validate(m, 0, 0) ||
                !FinderPattern.validate(m, 0, 14) ||
                !FinderPattern.validate(m, 14, 0)) {
                return false;
            }
            for (int[] cell : FinderPattern.quietZoneCells(0, 0)) {
                if (cell[0] >= 0 && cell[0] < MATRIX_SIZE && cell[1] >= 0 && cell[1] < MATRIX_SIZE && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : FinderPattern.quietZoneCells(0, 14)) {
                if (cell[0] >= 0 && cell[0] < MATRIX_SIZE && cell[1] >= 0 && cell[1] < MATRIX_SIZE && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : FinderPattern.quietZoneCells(14, 0)) {
                if (cell[0] >= 0 && cell[0] < MATRIX_SIZE && cell[1] >= 0 && cell[1] < MATRIX_SIZE && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte length = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            byte calculatedChecksum = BitEncoder.calculateChecksum(bytes, 1, bytes.length - 2);
            return length == bytes.length - 2 && checksum == calculatedChecksum;
        }

        private static byte calculateChecksum(byte[] bytes, int offset, int length) {
            int sum = 0;
            for (int i = 0; i < length; i++) {
                sum += (bytes[offset + i] & 0xFF);
            }
            return (byte) (sum & 0xFF);
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = ModuleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            byte length = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);
            if (BitEncoder.calculateChecksum(payload) != checksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}