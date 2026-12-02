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
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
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

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
            for (int[] corner : corners) {
                int row = corner[0];
                int col = corner[1];
                for (int r = row - 1; r <= row + 7; r++) {
                    for (int c = col - 1; c <= col + 7; c++) {
                        if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                            m[r][c] = true;  // Mark as reserved
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
            for (int[] corner : corners) {
                fp.apply(m, corner[0], corner[1]);
            }
        }

        List<int[]> dataCellsOrder(int size) {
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

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(21);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(21);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            // Check if the cell is within any finder pattern or its quiet zone
            int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
            for (int[] corner : corners) {
                int rowOffset = corner[0];
                int colOffset = corner[1];
                if (Math.abs(row - rowOffset) <= 8 && Math.abs(col - colOffset) <= 8) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            // Draw the 7x7 finder pattern
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    m[r][c] = ((r % 2 == 0 && c % 2 == 0) || (r % 2 != 0 && c % 2 != 0));
                }
            }
            // Draw the 3x3 inner pattern
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    m[r][c] = true;
                }
            }
            // Draw the 1x1 center pattern
            m[row + 3][col + 3] = false;
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 finder pattern
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    boolean expected = ((r % 2 == 0 && c % 2 == 0) || (r % 2 != 0 && c % 2 != 0));
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            // Validate the 3x3 inner pattern
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    if (!m[r][c]) {
                        return false;
                    }
                }
            }
            // Validate the 1x1 center pattern
            return !m[row + 3][col + 3];
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < row || r > row + 6 || c < col || c > col + 6) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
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
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
            for (int[] corner : corners) {
                if (!fp.validate(m, corner[0], corner[1])) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int length = bytes[0] & 0xFF;
            int expectedChecksum = bytes[length + 1] & 0xFF;
            int actualChecksum = 0;
            for (int i = 1; i <= length; i++) {
                actualChecksum += bytes[i] & 0xFF;
            }
            actualChecksum %= 256;
            return length + 2 <= bytes.length && expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixModule = new ModuleMatrix();
            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}