import java.util.ArrayList;
import java.util.List;

## src/main/java/Main.java
public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_PATTERN_SIZE = 7;
    private static final int QUIET_ZONE = 1;
    private static final String TEST_PAYLOAD = "HELLO";

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(utf8Bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);
        
        boolean[][] matrix = new ModuleMatrix().newMatrix(MATRIX_SIZE);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);
        new ModuleMatrix().writeBits(matrix, bits);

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
        boolean[][] matrix = encodeToMatrix(TEST_PAYLOAD);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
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
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits array length must be a multiple of 8");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i + j]) {
                        b |= (1 << (7 - j));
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
            for (int i = 0; i < FINDER_PATTERN_SIZE + QUIET_ZONE; i++) {
                for (int j = 0; j < FINDER_PATTERN_SIZE + QUIET_ZONE; j++) {
                    if (i < FINDER_PATTERN_SIZE && j < FINDER_PATTERN_SIZE) continue;
                    if (i < FINDER_PATTERN_SIZE && j >= MATRIX_SIZE - (FINDER_PATTERN_SIZE + QUIET_ZONE)) continue;
                    if (i >= MATRIX_SIZE - (FINDER_PATTERN_SIZE + QUIET_ZONE) && j < FINDER_PATTERN_SIZE) continue;
                    m[i][j] = false;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE);
            pattern.apply(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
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

        private boolean isReserved(int row, int col) {
            if (row < FINDER_PATTERN_SIZE + QUIET_ZONE && col < FINDER_PATTERN_SIZE + QUIET_ZONE) return true;
            if (row < FINDER_PATTERN_SIZE + QUIET_ZONE && col >= MATRIX_SIZE - (FINDER_PATTERN_SIZE + QUIET_ZONE)) return true;
            if (row >= MATRIX_SIZE - (FINDER_PATTERN_SIZE + QUIET_ZONE) && col < FINDER_PATTERN_SIZE + QUIET_ZONE) return true;
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bits.length) {
                throw new IllegalArgumentException("Not enough cells to store all bits");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = cells.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bitCount) {
                throw new IllegalArgumentException("Not enough cells to read requested bits");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = cells.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_PATTERN_SIZE; r++) {
                for (int c = 0; c < FINDER_PATTERN_SIZE; c++) {
                    m[row + r][col + c] = !((r >= 1 && r <= 5 && c >= 1 && c <= 5) ||
                                            (r >= 2 && r <= 4 && c >= 2 && c <= 4));
                }
            }
            for (int[] quietZoneCell : quietZoneCells(row, col)) {
                m[quietZoneCell[0]][quietZoneCell[1]] = false;
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_PATTERN_SIZE; r++) {
                for (int c = 0; c < FINDER_PATTERN_SIZE; c++) {
                    boolean expected = !((r >= 1 && r <= 5 && c >= 1 && c <= 5) ||
                                          (r >= 2 && r <= 4 && c >= 2 && c <= 4));
                    if (m[row + r][col + c] != expected) {
                        return false;
                    }
                }
            }
            for (int[] quietZoneCell : quietZoneCells(row, col)) {
                if (m[quietZoneCell[0]][quietZoneCell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - QUIET_ZONE; r <= row + FINDER_PATTERN_SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + FINDER_PATTERN_SIZE + QUIET_ZONE; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) continue;
                    if (r >= row && r < row + FINDER_PATTERN_SIZE && c >= col && c < col + FINDER_PATTERN_SIZE) continue;
                    cells.add(new int[]{r, c});
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                if (row < m.length - 1) {
                    sb.append('\n');
                }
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

        private boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            if (!pattern.validate(m, 0, 0)) {
                return false;
            }
            if (!pattern.validate(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE)) {
                return false;
            }
            if (!pattern.validate(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0)) {
                return false;
            }
            return true;
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrix = new ModuleMatrix();
            List<int[]> cells = matrix.dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < 9) { // Minimum 9 bits needed for 1-byte length + 8 bits of payload + 1-byte checksum
                return false;
            }
            boolean[] headerBytes = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = cells.get(i);
                headerBytes[i] = m[coord[0]][coord[1]];
            }
            int declaredLength = new BitEncoder().fromBitsToBytes(headerBytes)[0] & 0xFF;
            if (declaredLength > 255 || declaredLength > cells.size() - 9 / 8) {
                return false;
            }
            boolean[] payloadBits = new boolean[declaredLength * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] coord = cells.get(i + 8);
                payloadBits[i] = m[coord[0]][coord[1]];
            }
            boolean[] checksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = cells.get(i + 8 + declaredLength * 8);
                checksumBits[i] = m[coord[0]][coord[1]];
            }
            byte checksum = new BitEncoder().fromBitsToBytes(checksumBits)[0];
            byte calculatedChecksum = 0;
            for (byte b : new BitEncoder().fromBitsToBytes(payloadBits)) {
                calculatedChecksum += b;
            }
            calculatedChecksum %= 256;
            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrix = new ModuleMatrix();
            List<int[]> cells = matrix.dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < 9) { // Minimum 9 bits needed for 1-byte length + 8 bits of payload + 1-byte checksum
                throw new IllegalArgumentException("Matrix does not contain sufficient data");
            }
            boolean[] headerBytes = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = cells.get(i);
                headerBytes[i] = m[coord[0]][coord[1]];
            }
            int declaredLength = new BitEncoder().fromBitsToBytes(headerBytes)[0] & 0xFF;
            if (declaredLength > 255 || declaredLength > cells.size() - 9 / 8) {
                throw new IllegalArgumentException("Declared payload length exceeds available data");
            }
            boolean[] payloadBits = new boolean[declaredLength * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] coord = cells.get(i + 8);
                payloadBits[i] = m[coord[0]][coord[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            try {
                return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
            } catch (Exception e) {
                throw new IllegalArgumentException("Payload cannot be decoded as valid UTF-8");
            }
        }
    }
}