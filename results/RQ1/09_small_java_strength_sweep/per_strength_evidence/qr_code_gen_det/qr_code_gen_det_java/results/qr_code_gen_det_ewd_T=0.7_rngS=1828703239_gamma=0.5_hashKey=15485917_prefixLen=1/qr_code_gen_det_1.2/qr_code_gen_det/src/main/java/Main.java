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
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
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
        public static void apply(boolean[][] m, int row, int col) {
            // Apply 7x7 pattern with quiet zone
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (i == -1 || j == -1 || i == 8 || j == 8) {
                        m[row + i][col + j] = false; // Quiet zone
                    } else if ((i >= 0 && i <= 6) && (j >= 0 && j <= 6)) {
                        m[row + i][col + j] = (i % 2 == 0) ^ (j % 2 == 0); // Concentric squares
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 pattern and quiet zone
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (i == -1 || j == -1 || i == 8 || j == 8) {
                        if (m[row + i][col + j]) {
                            return false; // Quiet zone should be white
                        }
                    } else if ((i >= 0 && i <= 6) && (j >= 0 && j <= 6)) {
                        boolean expected = (i % 2 == 0) ^ (j % 2 == 0);
                        if (m[row + i][col + j] != expected) {
                            return false; // Finder pattern mismatch
                        }
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (i == -1 || j == -1 || i == 8 || j == 8) {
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
            boolean[] bits = ModuleMatrix.readBits(m, order.size());
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false; // Not enough bytes for header and checksum
            }

            int expectedLength = Byte.toUnsignedInt(bytes[0]);
            int expectedChecksum = Byte.toUnsignedInt(bytes[bytes.length - 1]);
            int calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += Byte.toUnsignedInt(bytes[i]);
            }
            calculatedChecksum %= 256;

            return bytes.length - 2 == expectedLength && expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            boolean[] bits = ModuleMatrix.readBits(m, order.size());
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int payloadLength = Byte.toUnsignedInt(bytes[0]);
            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}