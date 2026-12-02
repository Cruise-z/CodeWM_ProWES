import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - finders - quiet zones - header - checksum

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }

        byte[] payloadBytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(payloadBytes);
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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum = (byte) (checksum % 256);

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;

            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 1 << (7 - i % 8);
                }
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row < 7; row++) {
                for (int col = 0; col < 7; col++) {
                    m[row][col] = true;
                    m[row][m.length - 7 + col] = true;
                    m[m.length - 7 + row][col] = true;
                }
            }
            for (int row = 8; row <= 13; row++) {
                for (int col = 8; col <= 13; col++) {
                    m[row][col] = false;
                    m[row][m.length - 7 + col] = false;
                    m[m.length - 7 + row][col] = false;
                }
            }
            for (int row = 7; row <= 14; row++) {
                for (int col = 7; col <= 14; col++) {
                    m[row][col] = false;
                    m[row][m.length - 7 + col] = false;
                    m[m.length - 7 + row][col] = false;
                }
            }
            m[6][8] = true;
            m[6][13] = true;
            m[13][8] = true;
            m[13][13] = true;
            m[8][6] = true;
            m[13][6] = true;
            m[8][13] = true;
            m[13][13] = true;
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
        }

        List<int[]> dataCellsOrder(int size) {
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
            return (row < 8 && col < 8) || (row < 8 && col > MATRIX_SIZE - 8) || (row > MATRIX_SIZE - 8 && col < 8);
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for the matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    m[r][c] = (r == row || r == row + 6 || c == col || c == col + 6) ||
                            (r >= row + 2 && r <= row + 4 && c >= col + 2 && c <= col + 4);
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    boolean expected = (r == row || r == row + 6 || c == col || c == col + 6) ||
                            (r >= row + 2 && r <= row + 4 && c >= col + 2 && c <= col + 4);
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < row || r > row + 6 || c < col || c > col + 6) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    static class Renderer {
        String toAscii(boolean[][] m) {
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

    static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                    checkFindersAndQuietZones(m) &&
                    checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(m, 0, 0) || !fp.validate(m, 0, MATRIX_SIZE - 7) || !fp.validate(m, MATRIX_SIZE - 7, 0)) {
                return false;
            }
            for (int[] pos : fp.quietZoneCells(0, 0)) {
                if (pos[0] >= 0 && pos[0] < MATRIX_SIZE && pos[1] >= 0 && pos[1] < MATRIX_SIZE && m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            for (int[] pos : fp.quietZoneCells(0, MATRIX_SIZE - 7)) {
                if (pos[0] >= 0 && pos[0] < MATRIX_SIZE && pos[1] >= 0 && pos[1] < MATRIX_SIZE && m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            for (int[] pos : fp.quietZoneCells(MATRIX_SIZE - 7, 0)) {
                if (pos[0] >= 0 && pos[0] < MATRIX_SIZE && pos[1] >= 0 && pos[1] < MATRIX_SIZE && m[pos[0]][pos[1]]) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            if (bytes[0] > PAYLOAD_MAX_LENGTH) {
                return false;
            }
            int expectedChecksum = 0;
            for (int i = 1; i <= bytes[0]; i++) {
                expectedChecksum += bytes[i];
            }
            expectedChecksum %= 256;
            return expectedChecksum == Byte.toUnsignedInt(bytes[bytes[0] + 1]);
        }
    }

    static class Detector {
        String decode(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            if (bytes[0] > PAYLOAD_MAX_LENGTH) {
                throw new IllegalArgumentException("Invalid payload length");
            }
            byte checksum = 0;
            for (int i = 1; i <= bytes[0]; i++) {
                checksum += bytes[i];
            }
            checksum %= 256;
            if (checksum != Byte.toUnsignedInt(bytes[bytes[0] + 1])) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(bytes, 1, bytes[0], java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}