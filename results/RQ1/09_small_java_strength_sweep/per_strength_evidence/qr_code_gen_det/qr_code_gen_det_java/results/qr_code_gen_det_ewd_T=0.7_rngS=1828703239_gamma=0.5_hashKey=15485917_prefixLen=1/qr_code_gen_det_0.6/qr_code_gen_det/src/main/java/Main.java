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
                checksum += b & 0xFF;
            }
            return (byte) (checksum % 256);
        }
    }

    private static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            reserveQuietZone(m, 0, 0);
            reserveQuietZone(m, 0, 14);
            reserveQuietZone(m, 14, 0);
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, 14);
            FinderPattern.apply(m, 14, 0);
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
                throw new IllegalArgumentException("Payload overflows matrix capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private static void reserveQuietZone(boolean[][] m, int row, int col) {
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                        m[r][c] = false; // White
                    }
                }
            }
        }

        private static boolean isReserved(int row, int col) {
            // Check for finder patterns and quiet zones
            return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
        }
    }

    private static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            // 7x7 outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    m[r][c] = true; // Black
                }
            }
            // 5x5 inner white ring
            for (int r = row + 1; r < row + 6; r++) {
                for (int c = col + 1; c < col + 6; c++) {
                    m[r][c] = false; // White
                }
            }
            // 3x3 black core
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    m[r][c] = true; // Black
                }
            }
            // 1x1 white center
            m[row + 3][col + 3] = false; // White
        }

        static boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 template
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                        boolean expected = ((r - row) % 2 == 0 && (c - col) % 2 == 0) || (r - row == 3 && c - col == 3);
                        if (m[r][c] != expected) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if ((r < row || r > row + 6 || c < col || c > col + 6) && r >= 0 && r < 21 && c >= 0 && c < 21) {
                        quietZone.add(new int[]{r, c});
                    }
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
            return sb.toString();
        }
    }

    private static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) &&
                   FinderPattern.validate(m, 0, 14) &&
                   FinderPattern.validate(m, 14, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, 256);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int length = bytes[0] & 0xFF;
            if (length > bytes.length - 2) {
                return false;
            }
            byte checksum = BitEncoder.calculateChecksum(bytes, 1, length);
            return bytes[length + 1] == checksum;
        }

        private static byte calculateChecksum(byte[] bytes, int start, int length) {
            int checksum = 0;
            for (int i = start; i < start + length; i++) {
                checksum += bytes[i] & 0xFF;
            }
            return (byte) (checksum % 256);
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.checkDimensions(m) || !Validator.checkFindersAndQuietZones(m)) {
                throw new IllegalArgumentException("Invalid matrix dimensions or finders");
            }
            boolean[] bits = ModuleMatrix.readBits(m, 256);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid payload length");
            }
            int length = bytes[0] & 0xFF;
            if (length > bytes.length - 2) {
                throw new IllegalArgumentException("Payload overflows matrix capacity");
            }
            byte checksum = BitEncoder.calculateChecksum(bytes, 1, length);
            if (bytes[length + 1] != checksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}