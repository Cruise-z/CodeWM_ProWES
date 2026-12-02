
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] packet = bitEncoder.buildPacket(bitEncoder.utf8Bytes(payload));
        boolean[] bits = bitEncoder.toBitsMSB(packet);
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);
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
        try {
            String fixturePayload = "HELLO";
            boolean[][] matrix = encodeToMatrix(fixturePayload);
            renderAscii(matrix);
            validate(matrix);
            detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exceptions if needed
        }
    }

    static class BitEncoder {
        private static final int HEADER_LENGTH_SIZE = 1;
        private static final int CHECKSUM_SIZE = 1;

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[HEADER_LENGTH_SIZE + payload.length + CHECKSUM_SIZE];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte calculateChecksum(byte[] data) {
            int sum = 0;
            for (byte b : data) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] & (1 << (7 - j))) != 0);
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] |= (bits[i] ? (1 << (7 - i % 8)) : 0);
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int FINDERS = 3;
        private static final int FINDER_PATTERN_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < FINDERS; i++) {
                int colOffset = i > 0 ? SIZE - FINDER_PATTERN_SIZE : 0;
                int row = i > 1 ? SIZE - FINDER_PATTERN_SIZE : 0;
                int col = colOffset;
                for (int r = row; r < row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                    for (int c = col; c < col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                        if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                            m[r][c] = true;
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int i = 0; i < FINDERS; i++) {
                int colOffset = i > 0 ? SIZE - FINDER_PATTERN_SIZE : 0;
                int row = i > 1 ? SIZE - FINDER_PATTERN_SIZE : 0;
                int col = colOffset;
                finderPattern.apply(m, row, col);
            }
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    int quietZoneTopLeftEndRowCol = QUIET_ZONE_SIZE + FINDER_PATTERN_SIZE;
                    int quietZoneTopRightEndRowCol = size - QUIET_ZONE_SIZE;
                    int quietZoneBottomLeftEndRowCol = quietZoneTopLeftEndRowCol;
                    int quietZoneStartRowCol = quietZoneTopLeftEndRowCol;
                    int quietZoneEndRowCol = quietZoneTopRightEndRowCol;
                    int finderPatternEndRowCol = quietZoneTopLeftEndRowCol + FINDER_PATTERN_SIZE;

                    boolean skip = r >= 0 && r < quietZoneStartRowCol
                            && c >= 0 && c < quietZoneStartRowCol
                            || r >= 0 && r < quietZoneEndRowCol
                            && c >= quietZoneEndRowCol
                            || c >= 0 && c < quietZoneStartRowCol
                            && r >= quietZoneStartRowCol
                            && r < quietZoneEndRowCol
                            || c >= quietZoneEndRowCol
                            && r >= quietZoneStartRowCol
                            && r < quietZoneEndRowCol
                            || c >= quietZoneStartRowCol
                            && c < quietZoneEndRowCol
                            && r >= quietZoneTopLeftEndRowCol
                            && r < quietZoneTopLeftEndRowCol + FINDER_PATTERN_SIZE
                            || c >= quietZoneStartRowCol
                            && c < quietZoneEndRowCol
                            && r >= quietZoneTopRightEndRowCol
                            && r < quietZoneTopRightEndRowCol + FINDER_PATTERN_SIZE
                            || c >= quietZoneStartRowCol
                            && c < quietZoneEndRowCol
                            && r >= quietZoneBottomLeftEndRowCol
                            && r < quietZoneBottomLeftEndRowCol + FINDER_PATTERN_SIZE;
                    if (!skip) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            Collections.reverse(cells);
            return cells;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            int bitIndex = 0;
            for (; bitIndex < bits.length && bitIndex < cells.size(); bitIndex++) {
                int[] cell = cells.get(cells.size() - bitIndex - 1);
                m[cell[0]][cell[1]] = bits[bitIndex];
            }
            if (bitIndex != bits.length)
                throw new IllegalArgumentException("Payload overflows capacity.");
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(m.length);
            boolean[] bits = new boolean[Math.min(bitCount, cells.size())];
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(cells.size() - i - 1);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        private static final int SIZE = 7;
        private static final boolean[][] TEMPLATE = {
                {true, true, true, true, true, true, true},
                {true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    int templateRow = r - row;
                    int templateCol = c - col;
                    m[r][c] = TEMPLATE[templateRow][templateCol];
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    int templateRow = r - row;
                    int templateCol = c - col;
                    if (m[r][c] != TEMPLATE[templateRow][templateCol])
                        return false;
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int r = row - QUIET_ZONE_SIZE; r <= row + SIZE; r++) {
                for (int c = col - QUIET_ZONE_SIZE; c <= col + SIZE; c++) {
                    if ((r < row || r >= row + SIZE) || (c < col || c >= col + SIZE)) {
                        quietZones.add(new int[]{r, c});
                    }
                }
            }
            return quietZones;
        }
    }

    static class Renderer {
        private static final char WHITE = '.';
        private static final char BLACK = '#';
        private static final char NEW_LINE = '\n';

        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    sb.append(m[r][c] ? BLACK : WHITE);
                }
                sb.append(NEW_LINE);
            }
            return sb.toString();
        }
    }

    static class Validator {
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();
        private static final FinderPattern FINDER_PATTERN = new FinderPattern();

        boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                    && checkFindersAndQuietZones(m)
                    && checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            return m.length == MODULE_MATRIX.SIZE && Arrays.stream(m).allMatch(row -> row.length == MODULE_MATRIX.SIZE);
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            int quietZoneSize = FinderPattern.QUIET_ZONE_SIZE;
            int finderPatternSize = FinderPattern.SIZE;
            for (int i = 0; i < ModuleMatrix.FINDERS; i++) {
                int colOffset = i > 0 ? m.length - FinderPattern.SIZE : 0;
                int row = i > 1 ? m.length - FinderPattern.SIZE : 0;
                int col = colOffset;
                for (int r = row; r < row + finderPatternSize; r++) {
                    for (int c = col; c < col + finderPatternSize; c++) {
                        if (r < quietZoneSize || c < quietZoneSize || r >= m.length - quietZoneSize || c >= m.length - quietZoneSize ||
                            (r >= row && r < row + quietZoneSize && c >= col && c < col + quietZoneSize) ||
                            (r >= row && r < row + quietZoneSize && c >= colOffset + finderPatternSize - quietZoneSize && c < colOffset + finderPatternSize + quietZoneSize) ||
                            (r >= row && r < row + quietZoneSize && col >= colOffset && col < colOffset + quietZoneSize) || // Bottom left
                            (c >= colOffset + finderPatternSize - quietZoneSize && c < colOffset + finderPatternSize + quietZoneSize && r >= row && r < row + quietZoneSize))
                            return false;
                        if (!(r >= row && r < row + finderPatternSize && c >= col && c < col + finderPatternSize))
                            continue;

                        if (!m[r][c]) {
                            return false;
                        }
                    }
                }
                for (int[] quietZoneCell : FINDER_PATTERN.quietZoneCells(row, col)) {
                    int r = quietZoneCell[0];
                    int c = quietZoneCell[1];
                    if (r >= 0 && r < m.length && c >= 0 && c < m.length && m[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = MODULE_MATRIX.readBits(m, Integer.MAX_VALUE);
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            int expectedLength = bytes[0];
            int expectedChecksumIndex = bytes.length - bitEncoder.CHECKSUM_SIZE;
            byte actualChecksum = bytes[expectedChecksumIndex];
            byte calculatedChecksum = bitEncoder.calculateChecksum(Arrays.copyOf(bytes, expectedLength + BitEncoder.HEADER_LENGTH_SIZE));

            if (actualChecksum != calculatedChecksum) return false;

            byte[] receivedBytes = Arrays.copyOfRange(bytes, BitEncoder.HEADER_LENGTH_SIZE, expectedLength + BitEncoder.HEADER_LENGTH_SIZE);
            return true;
        }
    }

    static class Detector {
        private static final BitEncoder BIT_ENCODER = new BitEncoder();
        private static final ModuleMatrix MODULE_MATRIX = new ModuleMatrix();
        private static final Validator VALIDATOR = new Validator();

        String decode(boolean[][] m) {
            if (!VALIDATOR.isValid(m))
                throw new IllegalArgumentException("Invalid matrix");
            
            boolean[] bits = MODULE_MATRIX.readBits(m, Integer.MAX_VALUE);
            byte[] bytes = BIT_ENCODER.fromBitsToBytes(bits);

            int expectedLength = bytes[0];
            byte actualChecksumIndex = bytes.length - BIT_ENCODER.CHECKSUM_SIZE;
            byte actualChecksum = bytes[actualChecksumIndex];
            byte calculatedChecksum = BIT_ENCODER.calculateChecksum(Arrays.copyOf(bytes, expectedLength + BIT_ENCODER.HEADER_LENGTH_SIZE));

            if (actualChecksum != calculatedChecksum) {
                throw new IllegalArgumentException("Invalid checksum");
            }
            byte[] receivedBytes = Arrays.copyOfRange(bytes, BIT_ENCODER.HEADER_LENGTH_SIZE, expectedLength + BIT_ENCODER.HEADER_LENGTH_SIZE);

            return new String(receivedBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}