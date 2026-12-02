
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix, finderHelper);
        matrixHelper.writeBits(matrix, bits);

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
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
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
            int byteLength = (bits.length + 7) / 8;
            byte[] bytes = new byte[byteLength];
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] |= (bits[i] ? 1 : 0) << (7 - (i % 8));
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int x = 0; x < 7; x++) {
                for (int y = 0; y < 7; y++) {
                    m[x][y] = true;
                    m[x][m.length - 7 + y] = true;
                    m[m.length - 7 + x][y] = true;
                }
            }
            for (int x = 8; x < 13; x++) {
                for (int y = 8; y < 13; y++) {
                    m[x][y] = false;
                    m[x][m.length - 13 + y] = false;
                    m[m.length - 13 + x][y] = false;
                }
            }
            for (int x = 9; x < 12; x++) {
                for (int y = 9; y < 12; y++) {
                    m[x][y] = true;
                    m[x][m.length - 12 + y] = true;
                    m[m.length - 12 + x][y] = true;
                }
            }
            for (int x = 6; x < 15; x++) {
                m[x][7] = true;
                m[x][m.length - 8] = true;
                m[7][x] = true;
                m[m.length - 8][x] = true;
            }
            m[7][7] = false;
            m[7][m.length - 8] = false;
            m[m.length - 8][7] = false;
            m[m.length - 8][m.length - 8] = false;
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(x, y)) {
                        cells.add(new int[]{x, y});
                    }
                }
            }
            return cells;
        }

        private boolean isReserved(int x, int y) {
            return (x <= 6 && y <= 6) || (x >= 14 && y <= 6) || (x <= 6 && y >= 14);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity");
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
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if ((r == row || r == row + 6 || c == col || c == col + 6) ||
                            (r == row + 1 && c >= col + 1 && c <= col + 5) ||
                            (r == row + 5 && c >= col + 1 && c <= col + 5) ||
                            (r >= row + 2 && r <= row + 4 && c == col + 1) ||
                            (r >= row + 2 && r <= row + 4 && c == col + 5)) {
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
                    if ((r == row || r == row + 6 || c == col || c == col + 6) ||
                            (r == row + 1 && c >= col + 1 && c <= col + 5) ||
                            (r == row + 5 && c >= col + 1 && c <= col + 5) ||
                            (r >= row + 2 && r <= row + 4 && c == col + 1) ||
                            (r >= row + 2 && r <= row + 4 && c == col + 5)) {
                        if (!m[r][c]) {
                            return false;
                        }
                    } else {
                        if (m[r][c]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if ((r < row || r > row + 6 || c < col || c > col + 6) &&
                            r >= 0 && r < 21 && c >= 0 && c < 21) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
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
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> cells = matrixHelper.dataCellsOrder(21);
            boolean[] bits = new boolean[cells.size()];
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte header = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            if (header != payload.length) {
                return false;
            }
            byte computedChecksum = encoder.computeChecksum(payload);
            return checksum == computedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> cells = matrixHelper.dataCellsOrder(21);
            boolean[] bits = new boolean[cells.size()];
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            byte[] bytes = encoder.fromBitsToBytes(bits);
            byte header = bytes[0];
            byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            if (header != payload.length) {
                throw new IllegalArgumentException("Payload length mismatch");
            }
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}