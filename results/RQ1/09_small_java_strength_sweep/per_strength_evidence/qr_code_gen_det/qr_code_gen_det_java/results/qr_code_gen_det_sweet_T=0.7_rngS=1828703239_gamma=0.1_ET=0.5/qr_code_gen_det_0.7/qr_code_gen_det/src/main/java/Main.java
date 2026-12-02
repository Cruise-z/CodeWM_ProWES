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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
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
            checksum %= 256;

            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = checksum;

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
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    if (!(row >= 4 && row <= 6 && col >= 4 && col <= 6)) {
                        m[row][col] = true;
                    }
                }
            }
            for (int row = 0; row < 8; row++) {
                for (int col = m.length - 8; col < m.length; col++) {
                    if (!(row >= 4 && row <= 6 && col >= m.length - 6 && col <= m.length - 4)) {
                        m[row][col] = true;
                    }
                }
            }
            for (int row = m.length - 8; row < m.length; row++) {
                for (int col = 0; col < 8; col++) {
                    if (!(row >= m.length - 6 && row <= m.length - 4 && col >= 4 && col <= 6)) {
                        m[row][col] = true;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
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

        private boolean isReserved(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col >= 13) || (row >= 13 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if ((r == row || r == row + 6 || c == col || c == col + 6) ||
                        (r == row + 1 || r == row + 5 || c == col + 1 || c == col + 5) ||
                        (r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4)) {
                        m[r][c] = true;
                    } else {
                        m[r][c] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    boolean expected = (r == row || r == row + 6 || c == col || c == col + 6) ||
                                      (r == row + 1 || r == row + 5 || c == col + 1 || c == col + 5) ||
                                      (r == row + 2 || r == row + 4 || c == col + 2 || c == col + 4);
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            quietZone.removeIf(coord -> (coord[0] >= row && coord[0] <= row + 6 && coord[1] >= col && coord[1] <= col + 6));
            return quietZone;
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
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(m, 0, 0) || !fp.validate(m, 0, 14) || !fp.validate(m, 14, 0)) {
                return false;
            }
            for (int[] coord : fp.quietZoneCells(0, 0)) {
                if (m[coord[0]][coord[1]]) {
                    return false;
                }
            }
            for (int[] coord : fp.quietZoneCells(0, 14)) {
                if (m[coord[0]][coord[1]]) {
                    return false;
                }
            }
            for (int[] coord : fp.quietZoneCells(14, 0)) {
                if (m[coord[0]][coord[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            List<int[]> order = matrixHelper.dataCellsOrder(21);
            int headerLength = 8;
            int checksumLength = 8;
            int maxPayloadLength = 16 * 8 - headerLength - checksumLength;

            boolean[] bits = matrixHelper.readBits(m, maxPayloadLength + headerLength + checksumLength);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            if (length > maxPayloadLength / 8) {
                return false;
            }

            byte checksum = 0;
            for (int i = 1; i <= length; i++) {
                checksum += bytes[i];
            }
            checksum %= 256;

            return checksum == (bytes[length + 1] & 0xFF);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            BitEncoder encoder = new BitEncoder();
            ModuleMatrix matrixHelper = new ModuleMatrix();

            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> order = matrixHelper.dataCellsOrder(21);
            int headerLength = 8;
            int checksumLength = 8;
            int maxPayloadLength = 16 * 8 - headerLength - checksumLength;

            boolean[] bits = matrixHelper.readBits(m, maxPayloadLength + headerLength + checksumLength);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            if (length > maxPayloadLength / 8) {
                throw new IllegalArgumentException("Invalid length");
            }

            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}