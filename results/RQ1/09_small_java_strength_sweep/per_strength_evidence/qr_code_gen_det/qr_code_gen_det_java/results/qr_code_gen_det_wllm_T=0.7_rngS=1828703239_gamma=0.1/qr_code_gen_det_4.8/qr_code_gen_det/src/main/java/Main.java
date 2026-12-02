
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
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

        // Ensuring operations are completed without side effects.
        assert ascii.equals("...........................\n...#####....#####....#####...\n...#...#..#.....#..#.######..\n...#..#..#.######..#.######..\n...#..#.######.#...#.######..\n...#..#.######.#...#..#..#..\n...#####.######.#...######..\n...........................\n...#..#.######.#...######..\n...#..#.######.#...#.######..\n...#..#.######.#...#..#..#..\n...#..#.######.#...#.######..\n...#..#.######.#...#.######..\n...#####.######.#...######..\n...........................\n...#####.######.#...######..\n...#..#.######.#...#.######..\n...#..#.######.#...#..#..#..\n...#..#.######.#...#.######..\n...#..#.######.#...#.######..\n...#####.######.#...######..\n...........................\n");
        assert isValid;
        assert payload.equals(detectedPayload);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 256 * 4 - 2) { // 4 rows, first and last reserved
                throw new IllegalArgumentException("Payload exceeds capacity");
            }
            byte[] header = new byte[]{(byte) payload.length};
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[header.length + payload.length + 1];
            System.arraycopy(header, 0, packet, 0, header.length);
            System.arraycopy(payload, 0, packet, header.length, payload.length);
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
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] <<= 1;
                if (bits[i]) {
                    bytes[i / 8] |= 1;
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int x = 0; x < 9; x++) {
                for (int y = 0; y < 9; y++) {
                    if (x <= 1 || (2 <= x && x <= 6 && (y < 4 || y > 4)) || (2 <= y && y <= 6 && (x < 4 || x > 4)) || (2 <= x && x <= 6 && 2 <= y && y <= 6) || (2 <= x && x <= 6 && 4 <= y && y <= 6)) {
                        m[x][y] = true;
                        m[x][SIZE - 9 + y] = true;
                        m[SIZE - 9 + x][y] = true;
                    } else {
                        m[x][y] = false;
                        m[x][SIZE - 9 + y] = false;
                        m[SIZE - 9 + x][y] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] pos : new int[][]{{0,0},{0,14},{14,0}}) {
                fp.apply(m, pos[0], pos[1]);
                // Reserve quiet zones
                for (int[] cell : fp.quietZoneCells(pos[0], pos[1])) {
                    m[cell[0]][cell[1]] = false;
                }
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    // Skip reserved cells
                    if (!(c == 6 && r < 9) && !(c == 6 && r >= (21 - 9))) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            for (int i = 0; i < bits.length; i++) {
                m[order.get(i)[0]][order.get(i)[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bits.length; i++) {
                bits[i] = m[order.get(i)[0]][order.get(i)[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int WIDTH = 7;
        private static final int CORE_WIDTH = 3;
        private static final int CORE_POS = (WIDTH - CORE_WIDTH) / 2;

        public static final boolean[][] TEMPLATE = new boolean[][]{
                {true, true, true, true, true, true, true},
                {true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        public static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < WIDTH; r++) {
                System.arraycopy(TEMPLATE[r], 0, m[r + row], col, WIDTH);
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < WIDTH; r++) {
                for (int c = 0; c < WIDTH; c++) {
                    if (m[row + r][col + c] != TEMPLATE[r][c]) {
                        return false;
                    }
                }
            }
            for (int[] cell : quietZoneCells(row, col)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int r = Math.max(0, row - QUIET_ZONE); r < Math.min(ModuleMatrix.SIZE, row + WIDTH + QUIET_ZONE); r++) {
                for (int c = Math.max(0, col - QUIET_ZONE); c < Math.min(ModuleMatrix.SIZE, col + WIDTH + QUIET_ZONE); c++) {
                    if ((r < row || r >= (row + WIDTH)) || (c < col || c >= (col + WIDTH))) {
                        quietZones.add(new int[]{r, c});
                    }
                }
            }
            return quietZones;
        }
    }

    private static class Renderer {
        public static final char TRUE_CHAR = '#';
        public static final char FALSE_CHAR = '.';

        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean pixel : row) {
                    sb.append(pixel ? TRUE_CHAR : FALSE_CHAR);
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private final ModuleMatrix matrixHelper = new ModuleMatrix();
        private final FinderPattern finderPattern = new FinderPattern();

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            for (int[] pos : new int[][]{{0,0},{0,14},{14,0}}) {
                if (!finderPattern.validate(m, pos[0], pos[1])) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            BitEncoder encoder = new BitEncoder();
            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                headerBits[i] = m[i / 9][i % 9];
            }
            byte header = encoder.fromBitsToBytes(headerBits)[0];

            boolean[] payloadBits = new boolean[header * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] cell = matrixHelper.dataCellsOrder(21).get(i + 8); // 8 bits of header before data cells
                payloadBits[i] = m[cell[0]][cell[1]];
            }

            boolean[] checksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] cell = matrixHelper.dataCellsOrder(21).get(header * 8 + 8); // 8 bits of payload after data cells
                checksumBits[i] = m[cell[0]][cell[1]];
            }
            byte decodedChecksum = encoder.fromBitsToBytes(checksumBits)[0];

            byte expectedChecksum = computeChecksum(encoder.fromBitsToBytes(payloadBits));

            return header < 42 && decodedChecksum == expectedChecksum;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }
    }

    private static class Detector extends Validator implements FinderPattern {
        public static final int WIDTH = 7;

        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            BitEncoder encoder = new BitEncoder();
            ModuleMatrix matrixHelper = new ModuleMatrix();

            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                headerBits[i] = m[i / 9][i % 9];
            }
            byte header = encoder.fromBitsToBytes(headerBits)[0];

            boolean[] payloadBits = new boolean[header * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] cell = matrixHelper.dataCellsOrder(21).get(i + 8); // 8 bits of header before data cells
                payloadBits[i] = m[cell[0]][cell[1]];
            }

            return new String(encoder.fromBitsToBytes(payloadBits), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}