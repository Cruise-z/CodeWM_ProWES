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
            for (int i = 3; i < 4; i++) {
                for (int j = 3; j < 4; j++) {
                    m[i][j] = false;
                    m[i][m.length - 4 + j] = false;
                    m[m.length - 4 + i][j] = false;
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
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReservedCell(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        private boolean isReservedCell(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col > size - 8) || (row > size - 8 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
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
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = (i % 2 == 0) ^ (j % 2 == 0);
                }
            }
            for (int i = 1; i < 6; i++) {
                for (int j = 1; j < 6; j++) {
                    m[row + i][col + j] = false;
                }
            }
            m[row + 3][col + 3] = true;
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (m[row + i][col + j] != ((i % 2 == 0) ^ (j % 2 == 0))) {
                        return false;
                    }
                }
            }
            for (int i = 1; i < 6; i++) {
                for (int j = 1; j < 6; j++) {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
            if (!m[row + 3][col + 3]) {
                return false;
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i < 0 || i > 6 || j < 0 || j > 6) {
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
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(m, 0, 0)) return false;
            if (!fp.validate(m, 0, m.length - 7)) return false;
            if (!fp.validate(m, m.length - 7, 0)) return false;
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            List<int[]> order = mm.dataCellsOrder(m.length);
            boolean[] bits = mm.readBits(m, order.size());
            byte[] bytes = be.fromBitsToBytes(bits);

            int expectedLength = Byte.toUnsignedInt(bytes[0]);
            int expectedChecksum = Byte.toUnsignedInt(bytes[expectedLength + 1]);
            int actualChecksum = 0;
            for (int i = 1; i <= expectedLength; i++) {
                actualChecksum += Byte.toUnsignedInt(bytes[i]);
            }
            actualChecksum %= 256;

            return expectedLength + 2 <= bytes.length && expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            List<int[]> order = mm.dataCellsOrder(m.length);
            boolean[] bits = mm.readBits(m, order.size());
            byte[] bytes = be.fromBitsToBytes(bits);

            int length = Byte.toUnsignedInt(bytes[0]);
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}