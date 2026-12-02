import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum = (checksum + b) % 256;
            }
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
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
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;
                    m[i][m.length - 1 - j] = true;
                    m[m.length - 1 - i][j] = true;
                }
            }
            // Add quiet zone
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    if (i >= 0 && i < 7 && j >= m.length - 7 && j <= m.length) continue;
                    if (i >= m.length - 7 && i <= m.length && j >= 0 && j < 7) continue;
                    if (i >= 0 && i < m.length && j >= 0 && j < m.length) {
                        m[i][j] = false;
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
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int row, int col) {
            // Check finder patterns and quiet zones
            return (row < 8 && col < 8) || (row < 8 && col >= m.length - 8) || (row >= m.length - 8 && col < 8);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // Apply the 7x7 finder pattern template
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = ((i + j) % 2) == 0;
                }
            }
            // Apply the 3x3 inner white ring
            for (int i = 2; i < 5; i++) {
                for (int j = 2; j < 5; j++) {
                    m[row + i][col + j] = false;
                }
            }
            // Apply the 1x1 black center
            m[row + 3][col + 3] = true;
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 finder pattern template
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (m[row + i][col + j] != (((i + j) % 2) == 0)) {
                        return false;
                    }
                }
            }
            // Validate the 3x3 inner white ring
            for (int i = 2; i < 5; i++) {
                for (int j = 2; j < 5; j++) {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
            // Validate the 1x1 black center
            return m[row + 3][col + 3];
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    if (i >= 0 && i < 7 && j >= 14 && j <= 21) continue;
                    if (i >= 14 && i <= 21 && j >= 0 && j < 7) continue;
                    if (row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
                        cells.add(new int[]{row + i, col + j});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? '#' : '.');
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
            if (!fp.validate(m, 0, 0)) return false;
            if (!fp.validate(m, 0, 14)) return false;
            if (!fp.validate(m, 14, 0)) return false;
            for (int[] cell : fp.quietZoneCells(0, 0)) {
                if (m[cell[0]][cell[1]]) return false;
            }
            for (int[] cell : fp.quietZoneCells(0, 14)) {
                if (m[cell[0]][cell[1]]) return false;
            }
            for (int[] cell : fp.quietZoneCells(14, 0)) {
                if (m[cell[0]][cell[1]]) return false;
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int expectedLength = Byte.toUnsignedInt(bytes[0]);
            int expectedChecksum = Byte.toUnsignedInt(bytes[expectedLength + 1]);
            int actualChecksum = 0;
            for (int i = 1; i <= expectedLength; i++) {
                actualChecksum = (actualChecksum + bytes[i]) % 256;
            }
            return expectedLength <= bytes.length - 2 && expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            BitEncoder encoder = new BitEncoder();
            ModuleMatrix matrixModule = new ModuleMatrix();

            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = Byte.toUnsignedInt(bytes[0]);
            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + length);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}