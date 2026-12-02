import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final byte HEADER_LENGTH = 1;
    private static final byte CHECKSUM_LENGTH = 1;
    private static final int PAYLOAD_MAX_LENGTH = MATRIX_SIZE * MATRIX_SIZE / 8 - HEADER_LENGTH - CHECKSUM_LENGTH;

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[payload.length + HEADER_LENGTH + CHECKSUM_LENGTH];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, HEADER_LENGTH, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * Byte.SIZE];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < Byte.SIZE; j++) {
                    bits[i * Byte.SIZE + (Byte.SIZE - 1 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / Byte.SIZE];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < Byte.SIZE; j++) {
                    if (bits[i * Byte.SIZE + j]) {
                        bytes[i] |= 1 << (Byte.SIZE - 1 - j);
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                for (int j = 0; j < row.length; j++) {
                    row[j] = false;
                }
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;     // Top-left
                    m[i][m.length - 7 + j] = true;   // Top-right
                    m[m.length - 7 + i][j] = true;   // Bottom-left
                }
            }
            // Quiet zones
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    if (i >= 0 && i < 7 && j >= m.length - 8 && j < m.length - 1) continue;
                    if (i >= m.length - 8 && i < m.length - 1 && j >= 0 && j < 7) continue;
                    if (i >= 0 && i < m.length && j >= 0 && j < m.length) {
                        m[i][j] = false;
                    }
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
            // Check if the cell is part of a finder pattern or quiet zone
            return (row < 8 && col < 8) ||
                   (row < 8 && col > MATRIX_SIZE - 8) ||
                   (row > MATRIX_SIZE - 8 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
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
        public void apply(boolean[][] m, int row, int col) {
            // Outer ring
            for (int i = row; i < row + 7; i++) {
                for (int j = col; j < col + 7; j++) {
                    m[i][j] = (i - row) % 2 == 0 || (j - col) % 2 == 0;
                }
            }
            // Inner ring
            for (int i = row + 2; i < row + 5; i++) {
                for (int j = col + 2; j < col + 5; j++) {
                    m[i][j] = false;
                }
            }
            // Core
            m[row + 3][col + 3] = true;
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Check outer ring
            for (int i = row; i < row + 7; i++) {
                for (int j = col; j < col + 7; j++) {
                    if (((i - row) % 2 == 0 || (j - col) % 2 == 0) != m[i][j]) return false;
                }
            }
            // Check inner ring
            for (int i = row + 2; i < row + 5; i++) {
                for (int j = col + 2; j < col + 5; j++) {
                    if (m[i][j]) return false;
                }
            }
            // Check core
            if (!m[row + 3][col + 3]) return false;
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = row - 1; i <= row + 7; i++) {
                for (int j = col - 1; j <= col + 7; j++) {
                    if (i < row || i > row + 6 || j < col || j > col + 6) {
                        cells.add(new int[]{i, j});
                    }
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            if (!pattern.validate(m, 0, 0) ||
                !pattern.validate(m, 0, MATRIX_SIZE - 7) ||
                !pattern.validate(m, MATRIX_SIZE - 7, 0)) {
                return false;
            }
            // Ensure quiet zones are white
            for (int[] cell : pattern.quietZoneCells(0, 0)) {
                if (withinBounds(m, cell[0], cell[1]) && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : pattern.quietZoneCells(0, MATRIX_SIZE - 7)) {
                if (withinBounds(m, cell[0], cell[1]) && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : pattern.quietZoneCells(MATRIX_SIZE - 7, 0)) {
                if (withinBounds(m, cell[0], cell[1]) && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        private boolean withinBounds(boolean[][] m, int row, int col) {
            return row >= 0 && row < m.length && col >= 0 && col < m[row].length;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, (HEADER_LENGTH + PAYLOAD_MAX_LENGTH + CHECKSUM_LENGTH) * Byte.SIZE);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            if (bytes[0] != bytes.length - 2) {
                return false;
            }
            byte checksum = 0;
            for (int i = 0; i < bytes.length - 1; i++) {
                checksum += bytes[i];
            }
            return checksum == bytes[bytes.length - 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, (HEADER_LENGTH + PAYLOAD_MAX_LENGTH + CHECKSUM_LENGTH) * Byte.SIZE);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            int payloadLength = bytes[0];
            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(bytes, HEADER_LENGTH, payloadBytes, 0, payloadLength);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}