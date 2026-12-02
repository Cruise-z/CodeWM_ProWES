import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final byte HEADER_LENGTH = 1;
    private static final byte CHECKSUM_LENGTH = 1;
    private static final String TEST_PAYLOAD = "HELLO";

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload == null || payload.length() > MATRIX_SIZE * MATRIX_SIZE / 8 - (HEADER_LENGTH + CHECKSUM_LENGTH)) {
            throw new IllegalArgumentException("Payload overflow");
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
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum = (byte) (checksum % 256);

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
            for (int i = 0; i < bits.length / Byte.SIZE; i++) {
                for (int j = 0; j < Byte.SIZE; j++) {
                    bytes[i] <<= 1;
                    if (bits[i * Byte.SIZE + j]) {
                        bytes[i] |= 1;
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    matrix[i][j] = false;
                }
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row <= 7; row++) {
                for (int col = 0; col <= 7; col++) {
                    if (!(((row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
                            (row >= 4 && row <= 8 && col >= 4 && col <= 8) ||
                            (row >= 7 && row <= 7 && col >= 7 && col <= 7)))) {
                        m[row][col] = true; // Reserve quiet zone
                    }

                    if (!(((row >= 0 && row <= 6 && col >= 14 && col <= 20) ||
                            (row >= 4 && row <= 8 && col >= 14 && col <= 18) ||
                            (row >= 7 && row <= 7 && col >= 17 && col <= 17)))) {
                        m[row][col + 14] = true; // Reserve quiet zone
                    }

                    if (!(((row >= 14 && row <= 20 && col >= 0 && col <= 6) ||
                            (row >= 14 && row <= 18 && col >= 4 && col <= 8) ||
                            (row >= 17 && row <= 17 && col >= 7 && col <= 7)))) {
                        m[row + 14][col] = true; // Reserve quiet zone
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, MATRIX_SIZE - 7);
            FinderPattern.apply(m, MATRIX_SIZE - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!FinderPattern.quietZoneCells(row, col).contains(new int[]{row, col})) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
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
            if (bitCount > coordinates.size()) {
                throw new IllegalArgumentException("Bit count overflow");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            // Outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    m[r][c] = true;
                }
            }
            // Inner white ring
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    m[r][c] = false;
                }
            }
            // Inner black core
            for (int r = row + 3; r < row + 4; r++) {
                for (int c = col + 3; c < col + 4; c++) {
                    m[r][c] = true;
                }
            }
            // White center
            m[row + 3][col + 3] = false;
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            // Check outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (!m[r][c] && !(r >= row + 2 && r < row + 5 && c >= col + 2 && c < col + 5)) {
                        return false;
                    }
                }
            }
            // Check inner white ring
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    if (m[r][c] || (r != row + 3 || c != col + 3)) {
                        return false;
                    }
                }
            }
            // Check black core
            for (int r = row + 3; r < row + 4; r++) {
                for (int c = col + 3; c < col + 4; c++) {
                    if (!m[r][c] || (r != row + 3 || c != col + 3)) {
                        return false;
                    }
                }
            }
            // Check white center
            if (m[row + 3][col + 3]) {
                return false;
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if ((r < row || r > row + 6 || c < col || c > col + 6)) {
                        cells.add(new int[]{r, c});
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
            return FinderPattern.validate(m, 0, 0) &&
                   FinderPattern.validate(m, 0, MATRIX_SIZE - 7) &&
                   FinderPattern.validate(m, MATRIX_SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> coordinates = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            if (coordinates.size() < HEADER_LENGTH + CHECKSUM_LENGTH) {
                return false;
            }
            boolean[] headerBits = new ModuleMatrix().readBits(m, HEADER_LENGTH);
            boolean[] checksumBits = new ModuleMatrix().readBits(m, HEADER_LENGTH + CHECKSUM_LENGTH);
            byte length = 0;
            for (int i = 0; i < HEADER_LENGTH; i++) {
                length = (byte) ((length << 1) | (headerBits[i] ? 1 : 0));
            }
            if (length > coordinates.size() - (HEADER_LENGTH + CHECKSUM_LENGTH)) {
                return false;
            }
            boolean[] payloadBits = new ModuleMatrix().readBits(m, HEADER_LENGTH + (int) length);
            byte checksum = 0;
            for (int i = HEADER_LENGTH; i < payloadBits.length - CHECKSUM_LENGTH; i++) {
                checksum = (byte) ((checksum + (payloadBits[i] ? 1 : 0)) % 256);
            }
            for (int i = 0; i < CHECKSUM_LENGTH; i++) {
                checksum = (byte) ((checksum << 1) | (checksumBits[checksumBits.length - 1 - i] ? 1 : 0));
            }
            byte expectedChecksum = 0;
            for (int i = 0; i < length; i++) {
                expectedChecksum = (byte) ((expectedChecksum + (payloadBits[HEADER_LENGTH + i] ? 1 : 0)) % 256);
            }
            return checksum == expectedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            List<int[]> coordinates = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            if (coordinates.size() < HEADER_LENGTH + CHECKSUM_LENGTH) {
                throw new IllegalArgumentException("Matrix underflow");
            }
            boolean[] headerBits = new ModuleMatrix().readBits(m, HEADER_LENGTH);
            boolean[] checksumBits = new ModuleMatrix().readBits(m, HEADER_LENGTH + CHECKSUM_LENGTH);
            byte length = 0;
            for (int i = 0; i < HEADER_LENGTH; i++) {
                length = (byte) ((length << 1) | (headerBits[i] ? 1 : 0));
            }
            if (length > coordinates.size() - (HEADER_LENGTH + CHECKSUM_LENGTH)) {
                throw new IllegalArgumentException("Payload overflow");
            }
            boolean[] payloadBits = new ModuleMatrix().readBits(m, HEADER_LENGTH + (int) length);
            byte checksum = 0;
            for (int i = 0; i < payloadBits.length - CHECKSUM_LENGTH; i++) {
                checksum = (byte) ((checksum + (payloadBits[i] ? 1 : 0)) % 256);
            }
            for (int i = 0; i < CHECKSUM_LENGTH; i++) {
                checksum = (byte) ((checksum << 1) | (checksumBits[checksumBits.length - 1 - i] ? 1 : 0));
            }
            if (checksum != 0) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}