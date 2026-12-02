import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix, finderHelper);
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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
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
            byte[] header = new byte[]{(byte) length};
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[length + 2];
            System.arraycopy(header, 0, packet, 0, 1);
            System.arraycopy(payload, 0, packet, 1, length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte calculateChecksum(byte[] payload) {
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            return checksum;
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
                    bytes[i] <<= 1;
                    bytes[i] |= bits[i * 8 + j] ? 1 : 0;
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
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j, size)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        private boolean isReserved(int row, int col, int size) {
            return (row < 7 && col < 7) || (row < 7 && col >= size - 7) || (row >= size - 7 && col < 7);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows matrix capacity.");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean isBorderOrCore = (i == 0 || i == 6 || j == 0 || j == 6) ||
                                            (i == 1 || i == 5 || j == 1 || j == 5) ||
                                            (i == 2 || i == 4 || j == 2 || j == 4) ||
                                            (i == 3 && j == 3);
                    m[row + i][col + j] = isBorderOrCore;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean isBorderOrCore = (i == 0 || i == 6 || j == 0 || j == 6) ||
                                            (i == 1 || i == 5 || j == 1 || j == 5) ||
                                            (i == 2 || i == 4 || j == 2 || j == 4) ||
                                            (i == 3 && j == 3);
                    if (m[row + i][col + j] != isBorderOrCore) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i < 0 || i > 6 || j < 0 || j > 6) && Math.abs(i) <= 1 && Math.abs(j) <= 1) {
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, m.length - 7) &&
                   fp.validate(m, m.length - 7, 0) &&
                   checkQuietZones(m, fp.quietZoneCells(0, 0)) &&
                   checkQuietZones(m, fp.quietZoneCells(0, m.length - 7)) &&
                   checkQuietZones(m, fp.quietZoneCells(m.length - 7, 0));
        }

        private boolean checkQuietZones(boolean[][] m, List<int[]> quietZone) {
            for (int[] cell : quietZone) {
                int row = cell[0];
                int col = cell[1];
                if (row >= 0 && row < m.length && col >= 0 && col < m.length && m[row][col]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 209);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte expectedLength = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            byte calculatedChecksum = encoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));
            return expectedLength == bytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 209);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            return new String(Arrays.copyOfRange(bytes, 1, bytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}