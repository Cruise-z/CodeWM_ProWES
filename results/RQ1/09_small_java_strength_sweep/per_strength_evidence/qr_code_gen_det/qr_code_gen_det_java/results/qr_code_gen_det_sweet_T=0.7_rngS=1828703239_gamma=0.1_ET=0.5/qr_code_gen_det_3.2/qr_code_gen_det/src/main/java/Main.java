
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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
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

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int x = 0; x < 9; x++) {
                for (int y = 0; y < 9; y++) {
                    m[x][y] = true;    // Top-left
                    m[x][m.length - 9 + y] = true; // Top-right
                    m[m.length - 9 + x][y] = true; // Bottom-left
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            return (row < 9 && col < 9) || (row < 9 && col >= (m.length - 9)) || (row >= (m.length - 9) && col < 9);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    boolean cell = !((r == 1 || r == 5) && (c == 1 || c == 5)) &&
                                   !((r == 2 || r == 4) && (c == 2 || c == 4)) &&
                                    (r == 0 || r == 6 || c == 0 || c == 6);
                    m[row + r][col + c] = cell;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    boolean expected = !((r == 1 || r == 5) && (c == 1 || c == 5)) &&
                                       !((r == 2 || r == 4) && (c == 2 || c == 4)) &&
                                        (r == 0 || r == 6 || c == 0 || c == 6);
                    if (m[row + r][col + c] != expected) {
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
                    if ((r < 0 || r > 6 || c < 0 || c > 6) && r >= 0 && r < 8 && c >= 0 && c < 8) {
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

        private boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, m.length - 7) &&
                   fp.validate(m, m.length - 7, 0) &&
                   checkQuietZones(m, 0, 0, fp.quietZoneCells(0, 0)) &&
                   checkQuietZones(m, 0, m.length - 7, fp.quietZoneCells(0, m.length - 7)) &&
                   checkQuietZones(m, m.length - 7, 0, fp.quietZoneCells(m.length - 7, 0));
        }

        private boolean checkQuietZones(boolean[][] m, int row, int col, List<int[]> quietZones) {
            for (int[] cell : quietZones) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length) {
                    if (m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            int headerLength = 1;
            int checksumLength = 1;
            int maxPayloadLength = 2096; // 21*21 - reservedCells - header/checksum

            boolean[] bits = matrixHelper.readBits(m, headerLength * 8 + maxPayloadLength * 8 + checksumLength * 8);
            byte header = (byte) ((bits[0] << 7) | (bits[1] << 6) | (bits[2] << 5) | (bits[3] << 4) |
                                  (bits[4] << 3) | (bits[5] << 2) | (bits[6] << 1) | (bits[7] << 0));
            if (header > maxPayloadLength) {
                return false;
            }

            byte[] payloadBytes = new byte[header];
            for (int i = 0; i < header; i++) {
                payloadBytes[i] = (byte) ((bits[8 + i * 8 + 0] << 7) | (bits[8 + i * 8 + 1] << 6) | (bits[8 + i * 8 + 2] << 5) |
                                          (bits[8 + i * 8 + 3] << 4) | (bits[8 + i * 8 + 4] << 3) | (bits[8 + i * 8 + 5] << 2) |
                                          (bits[8 + i * 8 + 6] << 1) | (bits[8 + i * 8 + 7] << 0));
            }

            byte expectedChecksum = encoder.computeChecksum(payloadBytes);
            byte actualChecksum = (byte) ((bits[8 + header * 8 + 0] << 7) | (bits[8 + header * 8 + 1] << 6) | (bits[8 + header * 8 + 2] << 5) |
                                         (bits[8 + header * 8 + 3] << 4) | (bits[8 + header * 8 + 4] << 3) | (bits[8 + header * 8 + 5] << 2) |
                                         (bits[8 + header * 8 + 6] << 1) | (bits[8 + header * 8 + 7] << 0));

            return expectedChecksum == actualChecksum;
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
            int headerLength = 1;
            int checksumLength = 1;
            int maxPayloadLength = 2096; // 21*21 - reservedCells - header/checksum

            boolean[] bits = matrixHelper.readBits(m, headerLength * 8 + maxPayloadLength * 8 + checksumLength * 8);
            byte header = (byte) ((bits[0] << 7) | (bits[1] << 6) | (bits[2] << 5) | (bits[3] << 4) |
                                  (bits[4] << 3) | (bits[5] << 2) | (bits[6] << 1) | (bits[7] << 0));
            if (header > maxPayloadLength) {
                throw new IllegalArgumentException("Invalid header");
            }

            byte[] payloadBytes = new byte[header];
            for (int i = 0; i < header; i++) {
                payloadBytes[i] = (byte) ((bits[8 + i * 8 + 0] << 7) | (bits[8 + i * 8 + 1] << 6) | (bits[8 + i * 8 + 2] << 5) |
                                          (bits[8 + i * 8 + 3] << 4) | (bits[8 + i * 8 + 4] << 3) | (bits[8 + i * 8 + 5] << 2) |
                                          (bits[8 + i * 8 + 6] << 1) | (bits[8 + i * 8 + 7] << 0));
            }

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}