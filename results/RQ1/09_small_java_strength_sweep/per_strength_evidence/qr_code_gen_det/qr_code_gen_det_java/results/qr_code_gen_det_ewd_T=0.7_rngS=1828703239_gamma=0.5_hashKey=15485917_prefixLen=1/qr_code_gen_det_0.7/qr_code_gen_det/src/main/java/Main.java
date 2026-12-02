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
        if (!isValid || !detectedPayload.equals(fixture)) {
            throw new IllegalStateException("QR Code operations failed");
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        int size = 21;
        boolean[][] matrix = ModuleMatrix.newMatrix(size);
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
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            if (length > 255) {
                throw new IllegalArgumentException("Payload too large");
            }
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length must be multiple of 8");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
                bytes[i] = b;
            }
            return bytes;
        }

        private static byte calculateChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum = (checksum + b) & 0xFF;
            }
            return (byte) checksum;
        }
    }

    private static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i <= 7; i++) {
                for (int j = 0; j <= 7; j++) {
                    if (i == 0 || i == 6 || j == 0 || j == 6) {
                        m[i][j] = true;
                        m[i][m.length - 1 - j] = true;
                        m[m.length - 1 - i][j] = true;
                    }
                }
            }
            // Add quiet zones
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    m[i + 0][j + 0] = false;
                    m[i + 0][m.length - 1 - j] = false;
                    m[m.length - 1 - i][j + 0] = false;
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, m.length - 7);
            FinderPattern.apply(m, m.length - 7, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Not enough space in matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private static boolean isReserved(int row, int col) {
            return (row <= 7 && col <= 7) || (row <= 7 && col >= 14) || (row >= 14 && col <= 7);
        }
    }

    private static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            // Apply 7x7 finder pattern
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) || (i >= 2 && i <= 4 && j >= 2 && j <= 4)) {
                        m[row + i][col + j] = true;
                    } else {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 finder pattern
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) || (i >= 2 && i <= 4 && j >= 2 && j <= 4);
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    quietZone.add(new int[]{row + i, col + j});
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString().trim();
        }
    }

    private static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                    && checkFindersAndQuietZones(m)
                    && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0)
                    && FinderPattern.validate(m, 0, 14)
                    && FinderPattern.validate(m, 14, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, 256);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int expectedLength = bytes[0] & 0xFF;
            byte expectedChecksum = bytes[bytes.length - 1];
            byte calculatedChecksum = BitEncoder.calculateChecksum(bytes, 1, expectedLength);
            return bytes.length - 2 == expectedLength && expectedChecksum == calculatedChecksum;
        }

        private static byte calculateChecksum(byte[] bytes, int offset, int length) {
            int checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum = (checksum + bytes[offset + i]) & 0xFF;
            }
            return (byte) checksum;
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = ModuleMatrix.readBits(m, 256);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            int payloadLength = bytes[0] & 0xFF;
            byte[] payload = new byte[payloadLength];
            System.arraycopy(bytes, 1, payload, 0, payloadLength);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}