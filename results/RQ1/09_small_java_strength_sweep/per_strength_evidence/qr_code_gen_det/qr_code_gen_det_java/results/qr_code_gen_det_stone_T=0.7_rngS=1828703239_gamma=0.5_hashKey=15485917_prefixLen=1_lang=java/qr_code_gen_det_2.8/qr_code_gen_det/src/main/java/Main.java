import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No external IO, just ensure the process runs without errors
        if (!valid || !fixture.equals(detectedPayload)) {
            throw new IllegalStateException("Test fixture failed");
        }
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
            int payloadLength = payload.length;
            byte[] packet = new byte[payloadLength + 2];
            packet[0] = (byte) payloadLength;
            System.arraycopy(payload, 0, packet, 1, payloadLength);
            packet[payloadLength + 1] = calculateChecksum(payload);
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
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;
        private static final int[] FINDER_POSITIONS = {0, 14, 0};

        public boolean[][] newMatrix(int size) {
            return new boolean[MATRIX_SIZE][MATRIX_SIZE];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int pos : FINDER_POSITIONS) {
                for (int i = -1; i <= 7; i++) {
                    for (int j = -1; j <= 7; j++) {
                        if (pos + i >= 0 && pos + i < MATRIX_SIZE && pos + j >= 0 && pos + j < MATRIX_SIZE) {
                            m[pos + i][pos + j] = true; // Reserve all cells including quiet zones
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int pos : FINDER_POSITIONS) {
                finderPattern.apply(m, pos, pos);
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        coordinates.add(new int[]{i, j});
                    }
                }
            }
            return coordinates;
        }

        private boolean isReservedCell(int row, int col) {
            for (int pos : FINDER_POSITIONS) {
                if ((Math.abs(row - pos) <= 7 && Math.abs(col - pos) <= 7) ||
                    (Math.abs(row - (pos + 14)) <= 7 && col == pos) ||
                    (Math.abs(col - (pos + 14)) <= 7 && row == pos)) {
                    return true;
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    boolean color = (i == 0 || j == 0 || i == SIZE - 1 || j == SIZE - 1) ||
                                   (i == 1 || j == 1 || i == SIZE - 2 || j == SIZE - 2) ||
                                   (i == 3 && j == 3);
                    m[row + i][col + j] = color;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    boolean color = (i == 0 || j == 0 || i == SIZE - 1 || j == SIZE - 1) ||
                                   (i == 1 || j == 1 || i == SIZE - 2 || j == SIZE - 2) ||
                                   (i == 3 && j == 3);
                    if (m[row + i][col + j] != color) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZoneCells = new ArrayList<>();
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    if ((i < 0 || j < 0 || i >= SIZE + 2 * QUIET_ZONE || j >= SIZE + 2 * QUIET_ZONE) &&
                        row + i >= 0 && row + i < ModuleMatrix.MATRIX_SIZE &&
                        col + j >= 0 && col + j < ModuleMatrix.MATRIX_SIZE) {
                        quietZoneCells.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZoneCells;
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
            return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int pos : ModuleMatrix.FINDER_POSITIONS) {
                if (!finderPattern.validate(m, pos, pos)) {
                    return false;
                }
                for (int[] cell : finderPattern.quietZoneCells(pos, pos)) {
                    if (m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> coordinates = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            if (coordinates.size() < 2) {
                return false;
            }
            boolean[] bits = moduleMatrix.readBits(m, 2);
            int payloadLength = bits[0] ? 1 : 0;
            if (bits[1]) {
                payloadLength |= 2;
            }
            if (payloadLength + 2 > coordinates.size()) {
                return false;
            }
            bits = moduleMatrix.readBits(m, payloadLength + 2);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            int expectedChecksum = bytes[bytes.length - 1] & 0xFF;
            int calculatedChecksum = 0;
            for (int i = 0; i < bytes.length - 2; i++) {
                calculatedChecksum += bytes[i] & 0xFF;
            }
            calculatedChecksum %= 256;
            return expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> coordinates = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            boolean[] bits = moduleMatrix.readBits(m, 2);
            int payloadLength = bits[0] ? 1 : 0;
            if (bits[1]) {
                payloadLength |= 2;
            }
            if (payloadLength + 2 > coordinates.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            bits = moduleMatrix.readBits(m, payloadLength + 2);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(bytes, 0, payloadBytes, 0, payloadLength);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}