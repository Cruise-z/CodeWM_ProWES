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

        if (!ModuleMatrix.canFit(matrix, bitCount)) {
            throw new IllegalArgumentException("Payload overflows the matrix capacity.");
        }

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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);

        boolean isValid = validate(matrix);
        String detectedPayload = "";

        try {
            detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            detectedPayload = "<corrupted>";
        }

        assert isValid : "Validation failed for fixture.";
        assert fixture.equals(detectedPayload) : "Detected payload mismatch.";
    }

    private static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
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

        static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (0x01 << (7 - j));
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        static final int SIZE = 21;
        static final int FINDER_PATTERN_SIZE = 7;
        static final int QUIET_ZONE = 1;

        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            int offset = FINDER_PATTERN_SIZE + QUIET_ZONE;
            reserveZone(m, 0, 0, offset, offset);
            reserveZone(m, 0, m.length - offset, offset, offset);
            reserveZone(m, m.length - offset, 0, offset, offset);
        }

        private static void reserveZone(boolean[][] m, int row, int col, int width, int height) {
            for (int r = row; r < row + width; r++) {
                for (int c = col; c < col + height; c++) {
                    if (r >= 0 && c >= 0 && r < m.length && c < m[r].length) {
                        m[r][c] = true;  // Reserve cell
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
        }

        static boolean canFit(boolean[][] m, int bitsCount) {
            List<int[]> dataOrder = dataCellsOrder(m);
            return dataOrder.size() >= bitsCount;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataOrder = dataCellsOrder(m);
            for (int i = 0; i < Math.min(dataOrder.size(), bits.length); i++) {
                int[] pos = dataOrder.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataOrder = dataCellsOrder(m);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < Math.min(dataOrder.size(), bits.length); i++) {
                int[] pos = dataOrder.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        static List<int[]> dataCellsOrder(boolean[][] m) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        private static boolean isReserved(int r, int c) {
            int offset = FINDER_PATTERN_SIZE + QUIET_ZONE;
            return (r < offset && c < offset) ||
                   (r < offset && c >= m.length - offset) ||
                   (r >= m.length - offset && c < offset);
        }
    }

    private static class FinderPattern {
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
            for (int r = 0; r < FINDER_PATTERN_SIZE; r++) {
                for (int c = 0; c < FINDER_PATTERN_SIZE; c++) {
                    if (r + row < 0 || c + col < 0 || r + row >= m.length || c + col >= m[r + row].length) continue;
                    m[r + row][c + col] = TEMPLATE[r][c];
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_PATTERN_SIZE; r++) {
                for (int c = 0; c < FINDER_PATTERN_SIZE; c++) {
                    if (r + row < 0 || c + col < 0 || r + row >= m.length || c + col >= m[r + row].length) return false;
                    if (m[r + row][c + col] != TEMPLATE[r][c]) return false;
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            int offset = FINDER_PATTERN_SIZE +QUIET_ZONE;
            for (int r = row - QUIET_ZONE; r < row + offset; r++) {
                for (int c = col - QUIET_ZONE; c < col + offset; c++) {
                    if (r < row || c < col || r >= row + FINDER_PATTERN_SIZE || c >= col + FINDER_PATTERN_SIZE) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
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
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, m.length - ModuleMatrix.FINDER_PATTERN_SIZE) &&
                   fp.validate(m, m.length - ModuleMatrix.FINDER_PATTERN_SIZE, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            int expectedChecksum = bytes[length + 1] & 0xFF;
            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                actualChecksum += bytes[1 + i];
            }
            actualChecksum %= 256;

            return length <= ModuleMatrix.SIZE * ModuleMatrix.SIZE / 8 - 2 && expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Matrix validation failed during decoding.");
            }

            boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            byte[] payloadBytes = new byte[length];
            for (int i = 0; i < length; i++) {
                payloadBytes[i] = bytes[1 + i];
            }

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}