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
            for (int row = 0; row < 7; row++) {
                for (int col = 0; col < 7; col++) {
                    m[row][col] = true; // Top-left
                    m[row][m.length - 7 + col] = true; // Top-right
                    m[m.length - 7 + row][col] = true; // Bottom-left
                }
            }
            for (int row = 8; row < 13; row++) {
                for (int col = 8; col < 13; col++) {
                    m[row][col] = false;
                }
            }
            m[8][8] = true; // Center of top-left
            m[8][12] = true; // Center of top-right
            m[12][8] = true; // Center of bottom-left
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, m.length - 7);
            pattern.apply(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReservedCell(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        private boolean isReservedCell(int row, int col) {
            // Check if the cell is in one of the finder patterns or their quiet zones
            if (inFinderOrQuietZone(row, col, 0, 0) ||
                inFinderOrQuietZone(row, col, 0, MATRIX_SIZE - 7) ||
                inFinderOrQuietZone(row, col, MATRIX_SIZE - 7, 0)) {
                return true;
            }
            return false;
        }

        private boolean inFinderOrQuietZone(int row, int col, int topLeftRow, int topLeftCol) {
            for (int r = topLeftRow - 1; r <= topLeftRow + 7; r++) {
                for (int c = topLeftCol - 1; c <= topLeftCol + 7; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE &&
                        row == r && col == c) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bitCount > coordinates.size()) {
                throw new IllegalArgumentException("Bit count exceeds matrix capacity");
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
        public void apply(boolean[][] m, int row, int col) {
            // Outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m[0].length) {
                        m[r][c] = true;
                    }
                }
            }
            // Inner white ring
            for (int r = row + 1; r < row + 6; r++) {
                for (int c = col + 1; c < col + 6; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m[0].length) {
                        m[r][c] = false;
                    }
                }
            }
            // Inner black core
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m[0].length) {
                        m[r][c] = true;
                    }
                }
            }
            // White center
            m[row + 3][col + 3] = false;
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Check outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (((r - row) % 6 == 0 || (c - col) % 6 == 0) != m[r][c]) {
                        return false;
                    }
                }
            }
            // Check inner white ring
            for (int r = row + 1; r < row + 6; r++) {
                for (int c = col + 1; c < col + 6; c++) {
                    if (m[r][c] == true) {
                        return false;
                    }
                }
            }
            // Check inner black core
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    if (m[r][c] == false) {
                        return false;
                    }
                }
            }
            // Check white center
            if (m[row + 3][col + 3] == true) {
                return false;
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        cells.remove(new int[]{r, c});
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
            return pattern.validate(m, 0, 0) &&
                   pattern.validate(m, 0, MATRIX_SIZE - 7) &&
                   pattern.validate(m, MATRIX_SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] headerAndPayloadBits = moduleMatrix.readBits(m, MATRIX_SIZE * MATRIX_SIZE);
            byte[] headerAndPayloadBytes = new BitEncoder().fromBitsToBytes(headerAndPayloadBits);
            int expectedLength = Byte.toUnsignedInt(headerAndPayloadBytes[0]);
            if (expectedLength > headerAndPayloadBytes.length - 2) {
                return false;
            }
            byte checksum = 0;
            for (int i = 1; i <= expectedLength; i++) {
                checksum += (headerAndPayloadBytes[i] & 0xFF);
            }
            checksum %= 256;
            return checksum == Byte.toUnsignedInt(headerAndPayloadBytes[expectedLength + 1]);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Matrix is invalid");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] headerAndPayloadBits = moduleMatrix.readBits(m, MATRIX_SIZE * MATRIX_SIZE);
            byte[] headerAndPayloadBytes = new BitEncoder().fromBitsToBytes(headerAndPayloadBits);
            int length = Byte.toUnsignedInt(headerAndPayloadBytes[0]);
            if (length > headerAndPayloadBytes.length - 2) {
                throw new IllegalArgumentException("Payload length mismatch");
            }
            byte[] payloadBytes = new byte[length];
            System.arraycopy(headerAndPayloadBytes, 1, payloadBytes, 0, length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}