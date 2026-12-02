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
            int size = m.length;
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (i >= 2 && i <= 4 && j >= 2 && j <= 4) continue;
                    if (i == 1 || i == 5 || j == 1 || j == 5) continue;
                    m[i][j] = true; // Reserve top-left
                    m[i][size - 7 + j] = true; // Reserve top-right
                    m[size - 7 + i][j] = true; // Reserve bottom-left
                }
            }
            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 8; j++) {
                    if (i == 0 || i == 6 || j == 0 || j == 6) continue;
                    m[i][j] = false; // Quiet zone top-left
                    m[i][size - 8 + j] = false; // Quiet zone top-right
                    m[size - 8 + i][j] = false; // Quiet zone bottom-left
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            int size = m.length;
            fp.apply(m, 0, 0); // Top-left
            fp.apply(m, 0, size - 7); // Top-right
            fp.apply(m, size - 7, 0); // Bottom-left
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (isReserved(row, col)) continue;
                    order.add(new int[]{row, col});
                }
            }
            return order;
        }

        private boolean isReserved(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (order.size() < bits.length) {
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
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = (r + c) % 2 == 0;
                }
            }
            for (int r = 2; r < 5; r++) {
                for (int c = 2; c < 5; c++) {
                    m[row + r][col + c] = false;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    boolean expected = (r + c) % 2 == 0;
                    if ((r >= 2 && r <= 4 && c >= 2 && c <= 4) && m[row + r][col + c]) return false;
                    if (!expected && !m[row + r][col + c]) return false;
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = -1; r < 8; r++) {
                for (int c = -1; c < 8; c++) {
                    if (r >= 0 && r < 7 && c >= 0 && c < 7) continue;
                    quietZone.add(new int[]{row + r, col + c});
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
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) return false;
            int length = Byte.toUnsignedInt(bytes[0]);
            if (bytes.length < length + 2) return false;
            byte checksum = bytes[length + 1];
            byte calculatedChecksum = encoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, length + 1));
            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int length = Byte.toUnsignedInt(bytes[0]);
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, length + 1);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}