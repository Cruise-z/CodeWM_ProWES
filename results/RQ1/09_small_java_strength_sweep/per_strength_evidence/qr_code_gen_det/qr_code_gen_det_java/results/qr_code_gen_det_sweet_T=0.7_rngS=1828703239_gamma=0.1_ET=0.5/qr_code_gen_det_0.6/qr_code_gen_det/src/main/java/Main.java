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
                    if (!(row >= 2 && row <= 4 && col >= 2 && col <= 4) &&
                        !(row >= 4 && row <= 6 && col >= 4 && col <= 6) &&
                        !(row >= 2 && row <= 4 && col >= 4 && col <= 6)) {
                        m[row][col] = true;
                    }
                }
            }
            for (int row = 0; row < 8; row++) {
                for (int col = 13; col < 21; col++) {
                    if (!(row >= 2 && row <= 4 && col >= 15 && col <= 17) &&
                        !(row >= 4 && row <= 6 && col >= 17 && col <= 19) &&
                        !(row >= 2 && row <= 4 && col >= 17 && col <= 19)) {
                        m[row][col] = true;
                    }
                }
            }
            for (int row = 13; row < 21; row++) {
                for (int col = 0; col < 8; col++) {
                    if (!(row >= 15 && row <= 17 && col >= 2 && col <= 4) &&
                        !(row >= 17 && row <= 19 && col >= 4 && col <= 6) &&
                        !(row >= 15 && row <= 17 && col >= 4 && col <= 6)) {
                        m[row][col] = true;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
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
            return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(21);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(21);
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
                    if ((r - row) % 2 == 0 && (c - col) % 2 == 0 || (r - row) % 2 != 0 && (c - col) % 2 != 0) {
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
                    boolean expected = ((r - row) % 2 == 0 && (c - col) % 2 == 0 || (r - row) % 2 != 0 && (c - col) % 2 != 0);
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
                    if (r < row || r > row + 6 || c < col || c > col + 6) {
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
            if (!fp.validate(m, 0, 0) || !fp.validate(m, 0, 14) || !fp.validate(m, 14, 0)) {
                return false;
            }
            List<int[]> quietZoneTL = fp.quietZoneCells(0, 0);
            List<int[]> quietZoneTR = fp.quietZoneCells(0, 14);
            List<int[]> quietZoneBL = fp.quietZoneCells(14, 0);
            for (int[] cell : quietZoneTL) {
                if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21 && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : quietZoneTR) {
                if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21 && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : quietZoneBL) {
                if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21 && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 21 * 21);
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            int expectedChecksum = bytes[length + 1] & 0xFF;
            int calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += bytes[i];
            }
            calculatedChecksum %= 256;
            return length <= bytes.length - 2 && expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 21 * 21);
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            return new String(Arrays.copyOfRange(bytes, 1, 1 + length), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}