import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - finders - quiet zones - header - checksum

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }

        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(MATRIX_SIZE);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum = (byte) (checksum % 256);

            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;

            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length must be multiple of 8");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] = (byte) ((bytes[i / 8] << 1) | (bits[i] ? 1 : 0));
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int[] FINDER_POSITIONS = {0, 7, 14};

        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int position : FINDER_POSITIONS) {
                for (int dr = -2; dr <= 8; dr++) {
                    for (int dc = -2; dc <= 8; dc++) {
                        if (dr >= 0 && dr < 7 && dc >= 0 && dc < 7) continue; // Skip finder area
                        if (dr >= -1 && dr <= 7 && dc >= -1 && dc <= 7) continue; // Skip quiet zone
                        setIfInBounds(m, position + dr, position + dc, false);
                    }
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int position : FINDER_POSITIONS) {
                fp.apply(m, position, position);
            }
        }

        public static List<int[]> dataCellsOrder(int size) {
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

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Too many bits to fit in matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private static boolean isReserved(int row, int col) {
            for (int position : FINDER_POSITIONS) {
                if (Math.abs(row - position) <= 7 && Math.abs(col - position) <= 7) {
                    return true;
                }
            }
            return false;
        }

        private static void setIfInBounds(boolean[][] m, int r, int c, boolean value) {
            if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                m[r][c] = value;
            }
        }
    }

    private static class FinderPattern {
        private static final boolean[][] PATTERN = {
                {true, true, true, true, true, true, true},
                {true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int dr = 0; dr < 7; dr++) {
                for (int dc = 0; dc < 7; dc++) {
                    m[row + dr][col + dc] = PATTERN[dr][dc];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int dr = 0; dr < 7; dr++) {
                for (int dc = 0; dc < 7; dc++) {
                    if (m[row + dr][col + dc] != PATTERN[dr][dc]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int dr = -1; dr <= 7; dr++) {
                for (int dc = -1; dc <= 7; dc++) {
                    if (dr >= 0 && dr < 7 && dc >= 0 && dc < 7) continue; // Skip finder area
                    cells.add(new int[]{row + dr, col + dc});
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    sb.append(m[r][c] ? '#' : '.');
                }
                if (r < m.length - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int position : ModuleMatrix.FINDER_POSITIONS) {
                if (!fp.validate(m, position, position)) {
                    return false;
                }
                for (int[] quietZoneCell : fp.quietZoneCells(position, position)) {
                    if (!ModuleMatrix.isReserved(quietZoneCell[0], quietZoneCell[1]) && m[quietZoneCell[0]][quietZoneCell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte expectedLength = bytes[0];
            if (expectedLength != bytes.length - 2) {
                return false;
            }
            byte checksum = 0;
            for (int i = 0; i < expectedLength; i++) {
                checksum += bytes[i + 1];
            }
            checksum = (byte) (checksum % 256);
            return checksum == bytes[bytes.length - 1];
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = ModuleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            byte expectedLength = bytes[0];
            byte[] payloadBytes = new byte[expectedLength];
            System.arraycopy(bytes, 1, payloadBytes, 0, expectedLength);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}