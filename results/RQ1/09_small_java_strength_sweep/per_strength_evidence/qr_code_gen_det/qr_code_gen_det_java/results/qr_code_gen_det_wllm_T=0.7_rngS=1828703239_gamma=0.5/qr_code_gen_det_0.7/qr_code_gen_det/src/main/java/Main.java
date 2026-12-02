import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes.");
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = calculateChecksum(payload);
            return packet;
        }

        private byte calculateChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            return (byte) (checksum % 256);
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((b >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            int byteCount = (bits.length + 7) / 8;
            byte[] bytes = new byte[byteCount];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 1 << (7 - (i % 8));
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
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    m[y][x] = true;
                    m[y][m.length - 7 + x] = true;
                    m[m.length - 7 + y][x] = true;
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
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(y, x)) {
                        order.add(new int[]{y, x});
                    }
                }
            }
            return order;
        }

        private boolean isReserved(int y, int x) {
            return (y < 7 && x < 7) || (y < 7 && x >= 14) || (y >= 14 && x < 7);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Not enough space to store all bits.");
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
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    boolean isBorder = (y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1);
                    boolean isInner = (y >= 2 && y <= 4 && x >= 2 && x <= 4);
                    boolean isCore = (y == 3 && x == 3);
                    m[row + y][col + x] = isBorder || isCore || !isInner;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    boolean expected = (y == 0 || y == SIZE - 1 || x == 0 || x == SIZE - 1) ||
                                       (y == 3 && x == 3) ||
                                      !(y >= 2 && y <= 4 && x >= 2 && x <= 4);
                    if (m[row + y][col + x] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int y = -QUIET_ZONE; y < SIZE + QUIET_ZONE; y++) {
                for (int x = -QUIET_ZONE; x < SIZE + QUIET_ZONE; x++) {
                    if ((y < 0 || y >= SIZE) || (x < 0 || x >= SIZE)) {
                        quietZone.add(new int[]{row + y, col + x});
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

        private boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, m.length - 7) &&
                   fp.validate(m, m.length - 7, 0) &&
                   checkQuietZone(m, fp.quietZoneCells(0, 0)) &&
                   checkQuietZone(m, fp.quietZoneCells(0, m.length - 7)) &&
                   checkQuietZone(m, fp.quietZoneCells(m.length - 7, 0));
        }

        private boolean checkQuietZone(boolean[][] m, List<int[]> quietZone) {
            for (int[] pos : quietZone) {
                if (pos[0] >= 0 && pos[0] < m.length && pos[1] >= 0 && pos[1] < m.length) {
                    if (m[pos[0]][pos[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixHelper.dataCellsOrder(m.length);
            int headerSize = 1;
            int checksumSize = 1;

            int packetSize = order.size() - headerSize - checksumSize;
            if (packetSize <= 0) {
                return false;
            }

            boolean[] bits = matrixHelper.readBits(m, packetSize + headerSize + checksumSize);
            byte[] packet = encoder.fromBitsToBytes(bits);

            int length = packet[0] & 0xFF;
            if (length != packetSize) {
                return false;
            }

            byte[] payload = Arrays.copyOfRange(packet, 1, 1 + length);
            byte checksum = packet[1 + length];
            return checksum == encoder.calculateChecksum(payload);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }

            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            List<int[]> order = matrixHelper.dataCellsOrder(m.length);
            int headerSize = 1;
            int checksumSize = 1;

            int packetSize = order.size() - headerSize - checksumSize;
            if (packetSize <= 0) {
                throw new IllegalArgumentException("Invalid packet size.");
            }

            boolean[] bits = matrixHelper.readBits(m, packetSize + headerSize + checksumSize);
            byte[] packet = encoder.fromBitsToBytes(bits);

            int length = packet[0] & 0xFF;
            if (length != packetSize) {
                throw new IllegalArgumentException("Invalid length.");
            }

            byte[] payload = Arrays.copyOfRange(packet, 1, 1 + length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}