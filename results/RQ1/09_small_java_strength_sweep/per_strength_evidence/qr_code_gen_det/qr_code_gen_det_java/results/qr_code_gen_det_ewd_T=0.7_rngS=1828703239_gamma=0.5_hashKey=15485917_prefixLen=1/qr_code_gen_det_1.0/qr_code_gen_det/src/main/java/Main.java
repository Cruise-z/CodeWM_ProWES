import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure all operations are deterministic and side-effect-free
        if (!isValid || !fixture.equals(detectedPayload)) {
            throw new IllegalStateException("QR Code operations failed");
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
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

    private static class BitEncoder {
        public static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;

            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (1 << (7 - j));
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                java.util.Arrays.fill(row, false);
            }
            return matrix;
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true; // Top-left
                    m[i][m.length - 7 + j] = true; // Top-right
                    m[m.length - 7 + i][j] = true; // Bottom-left
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0); // Top-left
            FinderPattern.apply(m, 0, m.length - 7); // Top-right
            FinderPattern.apply(m, m.length - 7, 0); // Bottom-left
        }

        public static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            boolean[][] reserved = new boolean[size][size];
            reserveFinderZones(reserved);
            placeFinderPatterns(reserved);

            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!reserved[i][j]) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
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
        private static final boolean[][] TEMPLATE = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        public static void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = TEMPLATE[i][j];
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (m[row + i][col + j] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i < 0 || i >= 7) || (j < 0 || j >= 7)) {
                        quietZone.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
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
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                    && checkFindersAndQuietZones(m)
                    && checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            if (!FinderPattern.validate(m, 0, 0)) return false;
            if (!FinderPattern.validate(m, 0, m.length - 7)) return false;
            if (!FinderPattern.validate(m, m.length - 7, 0)) return false;

            for (int[] cell : FinderPattern.quietZoneCells(0, 0)) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length) {
                    if (m[cell[0]][cell[1]]) return false;
                }
            }
            for (int[] cell : FinderPattern.quietZoneCells(0, m.length - 7)) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length) {
                    if (m[cell[0]][cell[1]]) return false;
                }
            }
            for (int[] cell : FinderPattern.quietZoneCells(m.length - 7, 0)) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length) {
                    if (m[cell[0]][cell[1]]) return false;
                }
            }
            return true;
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int headerLength = 8; // 1 byte length header in bits
            if (order.size() < headerLength) return false;

            boolean[] headerBits = new boolean[headerLength];
            for (int i = 0; i < headerLength; i++) {
                int[] coord = order.get(i);
                headerBits[i] = m[coord[0]][coord[1]];
            }
            byte length = BitEncoder.fromBitsToBytes(headerBits)[0];

            int payloadBitLength = length * 8;
            if (order.size() < headerLength + payloadBitLength + 8) return false; // payload + checksum

            boolean[] payloadBits = new boolean[payloadBitLength];
            for (int i = 0; i < payloadBitLength; i++) {
                int[] coord = order.get(headerLength + i);
                payloadBits[i] = m[coord[0]][coord[1]];
            }
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);

            boolean[] checksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = order.get(headerLength + payloadBitLength + i);
                checksumBits[i] = m[coord[0]][coord[1]];
            }
            byte checksum = BitEncoder.fromBitsToBytes(checksumBits)[0];

            byte calculatedChecksum = 0;
            for (byte b : payloadBytes) {
                calculatedChecksum += b;
            }
            calculatedChecksum %= 256;

            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid QR Code matrix");
            }

            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int headerLength = 8; // 1 byte length header in bits
            if (order.size() < headerLength) {
                throw new IllegalArgumentException("Invalid QR Code matrix");
            }

            boolean[] headerBits = new boolean[headerLength];
            for (int i = 0; i < headerLength; i++) {
                int[] coord = order.get(i);
                headerBits[i] = m[coord[0]][coord[1]];
            }
            byte length = BitEncoder.fromBitsToBytes(headerBits)[0];

            int payloadBitLength = length * 8;
            if (order.size() < headerLength + payloadBitLength + 8) {
                throw new IllegalArgumentException("Invalid QR Code matrix");
            }

            boolean[] payloadBits = new boolean[payloadBitLength];
            for (int i = 0; i < payloadBitLength; i++) {
                int[] coord = order.get(headerLength + i);
                payloadBits[i] = m[coord[0]][coord[1]];
            }
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}