import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output, just ensure the process runs without errors
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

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

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload too long");
            }
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;

            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((b >> (7 - j)) & 0x01) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length not multiple of 8");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        b |= 0x01 << (7 - j);
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int[][] FINDER_POSITIONS = {{0, 0}, {0, 14}, {14, 0}};

        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                java.util.Arrays.fill(row, false);
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int[] position : FINDER_POSITIONS) {
                int row = position[0];
                int col = position[1];
                for (int r = row - 1; r <= row + 7; r++) {
                    for (int c = col - 1; c <= col + 7; c++) {
                        if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                            m[r][c] = false;
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int[] position : FINDER_POSITIONS) {
                finderPattern.apply(m, position[0], position[1]);
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(SIZE);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Too many bits for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(SIZE);
            if (bitCount > coordinates.size()) {
                throw new IllegalArgumentException("Too many bits requested from matrix");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            for (int[] position : FINDER_POSITIONS) {
                int fRow = position[0];
                int fCol = position[1];
                int distance = Math.abs(fRow - row) + Math.abs(fCol - col);
                if (distance <= 7) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        private static final boolean[][] FINDER_TEMPLATE = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = FINDER_TEMPLATE[r][c];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (m[row + r][col + c] != FINDER_TEMPLATE[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if (r < 0 || r >= 7 || c < 0 || c >= 7) {
                        quietZone.add(new int[]{row + r, col + c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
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
        public boolean isValid(boolean[][] m) {
            if (!checkDimensions(m)) {
                return false;
            }
            if (!checkFindersAndQuietZones(m)) {
                return false;
            }
            if (!checkHeaderAndChecksum(m)) {
                return false;
            }
            return true;
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int[] position : ModuleMatrix.FINDER_POSITIONS) {
                int row = position[0];
                int col = position[1];
                if (!finderPattern.validate(m, row, col)) {
                    return false;
                }
                List<int[]> quietZone = finderPattern.quietZoneCells(row, col);
                for (int[] cell : quietZone) {
                    if (cell[0] >= 0 && cell[0] < ModuleMatrix.SIZE && cell[1] >= 0 && cell[1] < ModuleMatrix.SIZE) {
                        if (m[cell[0]][cell[1]]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(m, 256); // Read enough bits for header and payload + checksum
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte length = bytes[0];
            if (length > bytes.length - 2) {
                return false;
            }
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += bytes[1 + i];
            }
            checksum %= 256;
            return checksum == bytes[1 + length];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(m, 256); // Read enough bits for header and payload + checksum
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Corrupted data");
            }
            byte length = bytes[0];
            if (length > bytes.length - 2) {
                throw new IllegalArgumentException("Corrupted data");
            }
            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}