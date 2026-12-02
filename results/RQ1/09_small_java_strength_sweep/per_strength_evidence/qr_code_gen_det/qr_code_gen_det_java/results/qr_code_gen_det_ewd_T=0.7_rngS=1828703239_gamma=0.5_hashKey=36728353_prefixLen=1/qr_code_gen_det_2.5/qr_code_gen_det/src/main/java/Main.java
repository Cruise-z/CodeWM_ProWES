import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - finders and quiet zones - header and checksum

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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return new Detector().decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRepresentation = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            checksum %= 256;
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = (byte) checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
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
            for (int q = -1; q <= 8; q++) {
                for (int p = 0; p <= 7; p++) {
                    if (q >= 0 && q <= 6) {  // Top-left
                        m[i - 8 + q][p] = false;
                        m[p][j - 8 + q] = false;
                        m[i - 8 + q][j - 8 + q] = false;
                    }
                    if (q >= 0 && q <= 6) {  // Top-right
                        m[i - 8 + q][j - 8 + q] = false;
                        m[p][j - 8 + q] = false;
                        m[i - 8 + q][j - 8 + q + 7] = false;
                    }
                    if (q >= 0 && q <= 6) {  // Bottom-left
                        m[i - 8 + q][p] = false;
                        m[i - 8 + q][j - 8 + q] = false;
                        m[i - 8 + q + 7][p] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern.applyTemplate(m, 0, 0);
            FinderPattern.applyTemplate(m, 0, m.length - 7);
            FinderPattern.applyTemplate(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!FinderPattern.quietZoneCells(row, col).contains(new int[]{row, col})) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length && i < cells.size(); i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount && i < cells.size(); i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static void applyTemplate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) ||
                            (i == 1 || i == 5 || j == 1 || j == 5) ||
                            (i == 3 && j == 3)) {
                        m[row + i][col + j] = true;
                    } else {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        public static boolean validateTemplate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean expected;
                    if ((i == 0 || i == 6 || j == 0 || j == 6) ||
                            (i == 1 || i == 5 || j == 1 || j == 5) ||
                            (i == 3 && j == 3)) {
                        expected = true;
                    } else {
                        expected = false;
                    }
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = row - 1; i <= row + 7; i++) {
                for (int j = col - 1; j <= col + 7; j++) {
                    if ((i < row || i > row + 6 || j < col || j > col + 6)) {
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
                    if (m[row][col]) {
                        sb.append('#');
                    } else {
                        sb.append('.');
                    }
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
            return FinderPattern.validateTemplate(m, 0, 0) &&
                   FinderPattern.validateTemplate(m, 0, m.length - 7) &&
                   FinderPattern.validateTemplate(m, m.length - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < 9) { // Header + at least 1 payload byte + checksum
                return false;
            }
            boolean[] bits = new ModuleMatrix().readBits(m, cells.size());
            int payloadLength = 0;
            for (int i = 0; i < 8; i++) {
                if (bits[i]) {
                    payloadLength |= (1 << (7 - i));
                }
            }
            if (payloadLength > cells.size() - 9) { // Check if payload length exceeds available space
                return false;
            }
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            int checksum = 0;
            for (int i = 0; i < payloadLength + 1; i++) {
                checksum += (bytes[i] & 0xFF);
            }
            checksum %= 256;
            return checksum == (bytes[payloadLength + 1] & 0xFF);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new ModuleMatrix().readBits(m, cells.size());
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            int payloadLength = bytes[0] & 0xFF;
            byte[] payload = new byte[payloadLength];
            System.arraycopy(bytes, 1, payload, 0, payloadLength);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}