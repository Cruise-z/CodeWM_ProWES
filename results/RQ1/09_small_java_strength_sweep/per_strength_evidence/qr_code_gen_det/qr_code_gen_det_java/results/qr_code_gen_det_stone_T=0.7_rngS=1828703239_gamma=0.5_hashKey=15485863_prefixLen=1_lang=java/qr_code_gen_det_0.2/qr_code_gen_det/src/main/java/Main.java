import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure all operations are deterministic and side-effect-free
        if (!isValid || !detectedPayload.equals(payload)) {
            throw new IllegalStateException("QR Code operations failed validation or detection.");
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload == null || payload.length() > 255) {
            throw new IllegalArgumentException("Payload must be non-null and no longer than 255 characters.");
        }

        BitEncoder encoder = new BitEncoder();
        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixGenerator = new ModuleMatrix();
        boolean[][] matrix = matrixGenerator.newMatrix(21);
        matrixGenerator.reserveFinderZones(matrix);
        matrixGenerator.placeFinderPatterns(matrix);
        matrixGenerator.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        if (matrix == null || matrix.length != 21 || matrix[0].length != 21) {
            throw new IllegalArgumentException("Matrix must be a 21x21 boolean array.");
        }

        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        if (matrix == null || matrix.length != 21 || matrix[0].length != 21) {
            throw new IllegalArgumentException("Matrix must be a 21x21 boolean array.");
        }

        Validator validator = new Validator();
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (matrix == null || matrix.length != 21 || matrix[0].length != 21) {
            throw new IllegalArgumentException("Matrix must be a 21x21 boolean array.");
        }

        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid QR code matrix.");
        }

        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += Byte.toUnsignedInt(b);
            }
            checksum %= 256;

            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = (byte) checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + j] ? 1 : 0));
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
            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    if (!((row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
                          (row >= 0 && row <= 6 && col >= 14 && col <= 20) ||
                          (row >= 14 && row <= 20 && col >= 0 && col <= 6))) {
                        continue;
                    }
                    m[row][col] = false; // Reserve for finder patterns and quiet zones
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finder = new FinderPattern();
            finder.apply(m, 0, 0);  // Top-left
            finder.apply(m, 0, 14); // Top-right
            finder.apply(m, 14, 0); // Bottom-left
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (isReservedCell(row, col)) {
                        continue;
                    }
                    order.add(new int[]{row, col});
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload exceeds available data cells.");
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

        private boolean isReservedCell(int row, int col) {
            return (row >= 0 && row <= 6 && col >= 0 && col <= 6) || // Top-left
                   (row >= 0 && row <= 6 && col >= 14 && col <= 20) || // Top-right
                   (row >= 14 && row <= 20 && col >= 0 && col <= 6); // Bottom-left
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // 7x7 outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    m[r][c] = true;
                }
            }

            // 5x5 inner white ring
            for (int r = row + 1; r < row + 6; r++) {
                for (int c = col + 1; c < col + 6; c++) {
                    m[r][c] = false;
                }
            }

            // 3x3 black core
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    m[r][c] = true;
                }
            }

            // 1x1 white center
            m[row + 3][col + 3] = false;

            // 1-cell white quiet zone around the whole pattern
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < 0 || r >= 21 || c < 0 || c >= 21) {
                        continue;
                    }
                    if ((r >= row && r <= row + 6 && c >= col && c <= col + 6)) {
                        continue;
                    }
                    m[r][c] = false;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (r < 0 || r >= 21 || c < 0 || c >= 21) {
                        return false;
                    }
                    if ((r == row || r == row + 6 || c == col || c == col + 6) && !m[r][c]) {
                        return false;
                    }
                    if ((r > row && r < row + 6 && c > col && c < col + 6) && m[r][c]) {
                        return false;
                    }
                }
            }

            // Validate 5x5 inner white ring
            for (int r = row + 1; r < row + 6; r++) {
                for (int c = col + 1; c < col + 6; c++) {
                    if (r < 0 || r >= 21 || c < 0 || c >= 21) {
                        return false;
                    }
                    if (m[r][c]) {
                        return false;
                    }
                }
            }

            // Validate 3x3 black core
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    if (r < 0 || r >= 21 || c < 0 || c >= 21) {
                        return false;
                    }
                    if (!m[r][c]) {
                        return false;
                    }
                }
            }

            // Validate 1x1 white center
            return !m[row + 3][col + 3];
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < 0 || r >= 21 || c < 0 || c >= 21) {
                        continue;
                    }
                    if (!(r >= row && r <= row + 6 && c >= col && c <= col + 6)) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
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
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finder = new FinderPattern();
            return finder.validate(m, 0, 0) && // Top-left
                   finder.validate(m, 0, 14) && // Top-right
                   finder.validate(m, 14, 0); // Bottom-left
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 21 * 21);
            BitEncoder encoder = new BitEncoder();

            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }

            int expectedLength = Byte.toUnsignedInt(bytes[0]);
            int expectedChecksum = Byte.toUnsignedInt(bytes[bytes.length - 1]);

            int actualChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                actualChecksum += Byte.toUnsignedInt(bytes[i]);
            }
            actualChecksum %= 256;

            return bytes.length - 2 == expectedLength && expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 21 * 21);
            BitEncoder encoder = new BitEncoder();

            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid QR code matrix.");
            }

            int length = Byte.toUnsignedInt(bytes[0]);
            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}