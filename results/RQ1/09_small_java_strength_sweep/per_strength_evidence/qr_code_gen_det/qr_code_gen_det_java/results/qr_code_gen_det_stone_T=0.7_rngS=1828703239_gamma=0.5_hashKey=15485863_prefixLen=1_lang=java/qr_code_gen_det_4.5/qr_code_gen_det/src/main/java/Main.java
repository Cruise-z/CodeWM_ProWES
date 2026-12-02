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
                    if (r >= 0 && c >= 0 && r < SIZE && c < SIZE) {
                        m[r][c] = true;  // Reserve cells
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, m.length - 7);
            pattern.apply(m, m.length - 7, 0);
        }

        static boolean canFit(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m);
            return order.size() >= bitCount;
        }

        static List<int[]> dataCellsOrder(boolean[][] m) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    if (!m[r][c]) {  // Skip reserved cells
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m);
            for (int i = 0; i < Math.min(order.size(), bits.length); i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < Math.min(order.size(), bitCount); i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            int[] sizes = {7, 5, 3, 1};
            boolean color = true;
            for (int size : sizes) {
                for (int r = row; r < row + size; r++) {
                    for (int c = col; c < col + size; c++) {
                        if (r >= 0 && c >= 0 && r < ModuleMatrix.SIZE && c < ModuleMatrix.SIZE) {
                            m[r][c] = color;
                        }
                    }
                }
                row += 1;
                col += 1;
                color = !color;
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            FinderPattern pattern = new FinderPattern();
            for (int r = row; r < row + FinderPattern.FINDER_PATTERN_SIZE; r++) {
                for (int c = col; c < col + FinderPattern.FINDER_PATTERN_SIZE; c++) {
                    if (r >= 0 && c >= 0 && r < ModuleMatrix.SIZE && c < ModuleMatrix.SIZE) {
                        if (m[r][c] != getExpectedColor(r, c)) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        static boolean getExpectedColor(int r, int c) {
            int[] sizes = {7, 5, 3, 1};
            boolean color = true;
            int offset = 0;
            for (int size : sizes) {
                if (r >= offset && c >= offset && r < offset + size && c < offset + size) {
                    return color;
                }
                r -= 1;
                c -= 1;
                offset += 1;
                color = !color;
            }
            return false;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZoneCells = new ArrayList<>();
            for (int r = row - ModuleMatrix.QUIET_ZONE; r < row + FinderPattern.FINDER_PATTERN_SIZE + ModuleMatrix.QUIET_ZONE; r++) {
                for (int c = col - ModuleMatrix.QUIET_ZONE; c < col + FinderPattern.FINDER_PATTERN_SIZE + ModuleMatrix.QUIET_ZONE; c++) {
                    if (r >= 0 && c >= 0 && r < ModuleMatrix.SIZE && c < ModuleMatrix.SIZE) {
                        quietZoneCells.add(new int[]{r, c});
                    }
                }
            }
            return quietZoneCells;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < ModuleMatrix.SIZE; r++) {
                for (int c = 0; c < ModuleMatrix.SIZE; c++) {
                    if (m[r][c]) {
                        sb.append('#');
                    } else {
                        sb.append('.');
                    }
                }
                if (r < ModuleMatrix.SIZE - 1) {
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

        private boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && 
                   m[0].length == ModuleMatrix.SIZE;
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 0, 0) &&
                   pattern.validate(m, 0, ModuleMatrix.SIZE - FinderPattern.FINDER_PATTERN_SIZE) &&
                   pattern.validate(m, ModuleMatrix.SIZE - FinderPattern.FINDER_PATTERN_SIZE, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.SIZE * ModuleMatrix.SIZE);
            byte length = (byte) ((bits[0] << 7) | (bits[1] << 6) | (bits[2] << 5) | (bits[3] << 4) | (bits[4] << 3) | (bits[5] << 2) | (bits[6] << 1) | (bits[7] << 0));
            byte expectedChecksum = (byte) BitEncoder.fromBitsToBytes(bits).[length + 1];
            byte calculatedChecksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = BitEncoder.fromBitsToBytes(bits)[i + 1];
                calculatedChecksum += b;
            }
            return length >= 0 && length <= ModuleMatrix.MAX_BITS / 8 - 2 && expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Matrix is corrupted or not a valid encoding.");
            }

            boolean[] bits = ModuleMatrix.readBits(m, ModuleMatrix.MAX_BITS);
            byte length = (byte) BitEncoder.fromBitsToBytes(bits)[0];

            byte[] payloadBits = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = BitEncoder.fromBitsToBytes(bits)[i + 1];
                payloadBits[i] = b;
            }

            byte expectedChecksum = (byte) BitEncoder.fromBitsToBytes(bits)[length + 1];
            byte calculatedChecksum = 0;
            for (byte b : payloadBits) {
                calculatedChecksum += b;
            }

            if (expectedChecksum != calculatedChecksum) {
                throw new IllegalArgumentException("Checksum does not match. Corrupted matrix.");
            }

            return new String(BitEncoder.fromBitsToBytes(bits).clone(), 0, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}