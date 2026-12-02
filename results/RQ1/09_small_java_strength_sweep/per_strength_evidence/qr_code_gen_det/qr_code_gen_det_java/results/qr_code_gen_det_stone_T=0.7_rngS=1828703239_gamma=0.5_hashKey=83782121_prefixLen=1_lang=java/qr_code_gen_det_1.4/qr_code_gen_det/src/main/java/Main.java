import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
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
            checksum &= 0xFF;

            byte[] packet = new byte[2 + payload.length];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (0x80 >> j);
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;     // Top-left
                    m[i][m.length - 7 + j] = true;   // Top-right
                    m[m.length - 7 + i][j] = true;   // Bottom-left
                }
            }

            for (int i = 1; i < 6; i++) {
                for (int j = 1; j < 6; j++) {
                    m[i][j] = false;    // Inner top-left
                    m[i][m.length - 7 + j] = false; // Inner top-right
                    m[m.length - 7 + i][j] = false; // Inner bottom-left
                }
            }

            for (int i = 2; i < 5; i++) {
                for (int j = 2; j < 5; j++) {
                    m[i][j] = true;     // Innermost top-left
                    m[i][m.length - 7 + j] = true; // Innermost top-right
                    m[m.length - 7 + i][j] = true; // Innermost bottom-left
                }
            }

            for (int i = 3; i < 4; i++) {
                for (int j = 3; j < 4; j++) {
                    m[i][j] = false;    // Center top-left
                    m[i][m.length - 7 + j] = false; // Center top-right
                    m[m.length - 7 + i][j] = false; // Center bottom-left
                }
            }

            // Quiet Zones
            for (int i = 0; i < 8; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i < 7 || j >= 0 && j < 7) {
                        if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                        m[i][j] = false;  // Top-left quiet zone
                        m[i][m.length - 7 + j] = false; // Top-right quiet zone
                        m[m.length - 7 + i][j] = false; // Bottom-left quiet zone
                    }
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);       // Top-left
            FinderPattern.apply(m, 0, m.length - 7); // Top-right
            FinderPattern.apply(m, m.length - 7, 0); // Bottom-left
        }

        public static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j)) {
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
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private static boolean isReserved(int row, int col) {
            // Top-left finder and quiet zone
            if ((row < 8 && col < 8) ||
                // Top-right finder and quiet zone
                (row < 8 && col > m.length - 9) ||
                // Bottom-left finder and quiet zone
                (row > m.length - 9 && col < 8)) {
                return true;
            }
            return false;
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = (i % 2 == 0 && j % 2 == 0) || (i == 3 && j == 3);
                }
            }
            // Clear quiet zone
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m.length) {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            // Validate outer 7x7
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean expected = (i % 2 == 0 && j % 2 == 0) || (i == 3 && j == 3);
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            // Validate quiet zone
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m.length) {
                        if (m[row + i][col + j]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    cells.add(new int[]{row + i, col + j});
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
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
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) &&
                   FinderPattern.validate(m, 0, m.length - 7) &&
                   FinderPattern.validate(m, m.length - 7, 0);
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            boolean[] bits = ModuleMatrix.readBits(m, 10); // Read header (1 byte) + some data
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            if (length > order.size() / 8 - 1) { // Subtract 1 for checksum
                return false;
            }

            boolean[] payloadBits = ModuleMatrix.readBits(m, (length + 1) * 8); // Read header + payload + checksum
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);

            byte calculatedChecksum = 0;
            for (int i = 0; i < length; i++) {
                calculatedChecksum += payloadBytes[i];
            }
            calculatedChecksum &= 0xFF;

            return payloadBytes[length] == calculatedChecksum;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            boolean[] bits = ModuleMatrix.readBits(m, 10); // Read header (1 byte) + some data
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            if (length > order.size() / 8 - 1) { // Subtract 1 for checksum
                throw new IllegalArgumentException("Payload overflow");
            }

            boolean[] payloadBits = ModuleMatrix.readBits(m, (length + 1) * 8); // Read header + payload + checksum
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);

            byte calculatedChecksum = 0;
            for (int i = 0; i < length; i++) {
                calculatedChecksum += payloadBytes[i];
            }
            calculatedChecksum &= 0xFF;

            if (payloadBytes[length] != calculatedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            return new String(payloadBytes, 0, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}