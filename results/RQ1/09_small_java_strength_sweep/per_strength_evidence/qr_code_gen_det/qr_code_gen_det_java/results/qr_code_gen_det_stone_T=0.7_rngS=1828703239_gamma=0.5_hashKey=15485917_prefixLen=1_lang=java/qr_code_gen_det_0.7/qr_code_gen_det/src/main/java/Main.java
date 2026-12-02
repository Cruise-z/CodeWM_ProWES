import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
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
            int checksum = 0;
            for (byte b : payload) {
                checksum += Byte.toUnsignedInt(b);
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= 1 << (7 - j);
                    }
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
                    m[i][m.length - 7 + j] = true;
                    m[m.length - 7 + i][j] = true;
                }
            }
            for (int i = 1; i < 6; i++) {
                for (int j = 1; j < 6; j++) {
                    m[i][j] = false;
                    m[i][m.length - 6 + j] = false;
                    m[m.length - 6 + i][j] = false;
                }
            }
            for (int i = 2; i < 5; i++) {
                for (int j = 2; j < 5; j++) {
                    m[i][j] = true;
                    m[i][m.length - 5 + j] = true;
                    m[m.length - 5 + i][j] = true;
                }
            }
            m[3][3] = false;
            m[3][m.length - 4] = false;
            m[m.length - 4][3] = false;
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, m.length - 7);
            finderPattern.apply(m, m.length - 7, 0);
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

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] position = order.get(i);
                m[position[0]][position[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] position = order.get(i);
                bits[i] = m[position[0]][position[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col > m.length - 8) || (row > m.length - 8 && col < 8);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) || (i == 2 && j == 2) || (i == 2 && j == 4) ||
                            (i == 4 && j == 2) || (i == 4 && j == 4) || (i == 3 && j == 3)) {
                        m[row + i][col + j] = true;
                    } else {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) || (i == 2 && j == 2) || (i == 2 && j == 4) ||
                            (i == 4 && j == 2) || (i == 4 && j == 4) || (i == 3 && j == 3)) {
                        if (!m[row + i][col + j]) {
                            return false;
                        }
                    } else {
                        if (m[row + i][col + j]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i < 0 || i > 6 || j < 0 || j > 6)) {
                        quietZone.add(new int[]{row + i, col + j});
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
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) && finderPattern.validate(m, 0, m.length - 7) &&
                    finderPattern.validate(m, m.length - 7, 0) && checkQuietZone(m, 0, 0) &&
                    checkQuietZone(m, 0, m.length - 7) && checkQuietZone(m, m.length - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            byte[] packet = encoder.fromBitsToBytes(bits);
            int length = Byte.toUnsignedInt(packet[0]);
            int expectedChecksum = 0;
            for (int i = 1; i < length + 1; i++) {
                expectedChecksum += Byte.toUnsignedInt(packet[i]);
            }
            expectedChecksum %= 256;
            int actualChecksum = Byte.toUnsignedInt(packet[length + 1]);
            return length <= packet.length - 2 && expectedChecksum == actualChecksum;
        }

        private boolean checkQuietZone(boolean[][] m, int row, int col) {
            FinderPattern finderPattern = new FinderPattern();
            List<int[]> quietZone = finderPattern.quietZoneCells(row, col);
            for (int[] cell : quietZone) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length) {
                    if (m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            byte[] packet = encoder.fromBitsToBytes(bits);
            int length = Byte.toUnsignedInt(packet[0]);
            byte[] payloadBytes = new byte[length];
            System.arraycopy(packet, 1, payloadBytes, 0, length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}