import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        if (!ModuleMatrix.canFit(matrix, bitCount(bits))) {
            throw new IllegalArgumentException("Payload overflow");
        }

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        assert isValid : "Validation failed!";
        assert payload.equals(detectedPayload) : "Decoded payload mismatch!";
    }

    private static int bitCount(boolean[] bits) {
        return bits.length;
    }

    static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 0x01) == 0x01;
                }
            }
            return bits;
        }

        static byte calculateChecksum(byte[] bytes) {
            byte checksum = 0;
            for (byte b : bytes) {
                checksum += b;
            }
            return checksum;
        }
    }

    static class ModuleMatrix {
        static final int SIZE = 21;

        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row < 7; row++) {
                for (int col = 0; col < 7; col++) {
                    if (withinCorner(row, col) || withinQuietZone(row, col)) {
                        m[row][col] = false;
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
        }

        static boolean canFit(boolean[][] m, int bitCount) {
            List<int[]> dataOrder = dataCellsOrder(m);
            return bitCount <= dataOrder.size();
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataOrder = dataCellsOrder(m);
            for (int i = 0; i < bits.length; i++) {
                int[] coord = dataOrder.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataOrder = dataCellsOrder(m);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = dataOrder.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        static boolean withinFinderPattern(int r, int c) {
            return (r >= 0 && r < 7 && c >= 0 && c < 7) ||
                   (r >= 0 && r < 7 && c >= 14 && c < 21) ||
                   (r >= 14 && r < 21 && c >= 0 && c < 7);
        }

        static boolean withinQuietZone(int r, int c) {
            return (r >= -1 && r <= 7 && c >= -1 && c <= 7) ||
                   (r >= -1 && r <= 7 && c >= 13 && c <= 21) ||
                   (r >= 13 && r <= 21 && c >= -1 && c <= 7);
        }

        static boolean withinCorner(int r, int c) {
            return (r >= 0 && r < 7 && c >= 0 && c < 7) ||
                   (r >= 0 && r < 7 && c >= 14 && c < 21) ||
                   (r >= 14 && r < 21 && c >= 0 && c < 7);
        }

        static List<int[]> dataCellsOrder(boolean[][] m) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < SIZE; row++) {
                for (int col = 0; col < SIZE; col++) {
                    if (!withinFinderPattern(row, col) && !withinQuietZone(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }
    }

    static class FinderPattern {
        static final int SIZE = 7;
        static final int QUIET_ZONE = 1;

        void apply(boolean[][] m, int row, int col) {
            for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE; c++) {
                    if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                        if (withinOuterBorder(r - row, c - col) || withinCore(r - row, c - col) || withinCenter(r - row, c - col)) {
                            m[r][c] = true;
                        } else {
                            m[r][c] = false;
                        }
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE; c++) {
                    if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                        boolean cell = withinOuterBorder(r - row, c - col) || withinCore(r - row, c - col) || withinCenter(r - row, c - col);
                        if (cell != m[r][c]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE; c++) {
                    if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE && withinQuietZone(r - row, c - col)) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }

        private boolean withinOuterBorder(int r, int c) {
            return (r >= 0 && r < SIZE && c >= 0 && c < SIZE) &&
                   (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1);
        }

        private boolean withinCore(int r, int c) {
            return (r >= 0 && r < SIZE && c >= 0 && c < SIZE) &&
                   (r >= 1 && r <= 5 && c >= 1 && c <= 5) &&
                   (r != 3 || c != 3);
        }

        private boolean withinCenter(int r, int c) {
            return r == 3 && c == 3;
        }

        private boolean withinQuietZone(int r, int c) {
            return (r >= -QUIET_ZONE && r <= SIZE + QUIET_ZONE && c >= -QUIET_ZONE && c <= SIZE + QUIET_ZONE) &&
                   !(r >= 0 && r < SIZE && c >= 0 && c < SIZE);
        }
    }

    static class Renderer {
        static String toAscii(boolean[][] m) {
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

    static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, 14) &&
                   fp.validate(m, 14, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.bitCount(ModuleMatrix.dataCellsOrder(m)));
            byte length = (byte) BitEncoder.fromByteBits(bits, 0);
            if (length > bits.length / 8 - 2) {
                return false;
            }
            byte calculatedChecksum = BitEncoder.calculateChecksum(extractPayloadBytes(bits, length));
            byte providedChecksum = (byte) BitEncoder.fromByteBits(bits, (length + 1) * 8);
            return providedChecksum == calculatedChecksum;
        }

        private static byte[] extractPayloadBytes(boolean[] bits, int length) {
            byte[] payload = new byte[length];
            for (int i = 0; i < length; i++) {
                payload[i] = (byte) BitEncoder.fromByteBits(bits, (i + 1) * 8);
            }
            return payload;
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.bitCount(ModuleMatrix.dataCellsOrder(m)));
            byte length = (byte) BitEncoder.fromByteBits(bits, 0);
            byte[] payloadBytes = new byte[length];
            for (int i = 0; i < length; i++) {
                payloadBytes[i] = (byte) BitEncoder.fromByteBits(bits, (i + 1) * 8);
            }
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }

    static class BitEncoderHelper {
        static int fromByteBits(boolean[] bits, int offset) {
            int value = 0;
            for (int i = 0; i < 8; i++) {
                if (offset + i < bits.length) {
                    value = (value << 1) | (bits[offset + i] ? 1 : 0);
                }
            }
            return value;
        }
    }
}