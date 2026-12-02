import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure all operations are deterministic and side-effect-free
        if (!isValid || !detectedPayload.equals(fixture)) {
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
            throw new IllegalArgumentException("Invalid QR Code matrix.");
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
            return (row >= 0 && row <= 6 && col >= 0 && col <= 6) ||  // Top-left finder
                   (row >= 0 && row <= 6 && col >= 14 && col <= 20) || // Top-right finder
                   (row >= 14 && row <= 20 && col >= 0 && col <= 6);   // Bottom-left finder
        }
    }

    private static class FinderPattern {
        private static final boolean[][] FINDER_PATTERN_TEMPLATE = {
            {true,  true,  true,  true,  true,  true,  true},
            {true,  false, false, false, false, false, true},
            {true,  false, true,  true,  true,  false, true},
            {true,  false, true,  false,  true,  false, true},
            {true,  false, true,  true,  true,  false, true},
            {true,  false, false, false, false, false, true},
            {true,  true,  true,  true,  true,  true,  true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_PATTERN_TEMPLATE.length; r++) {
                for (int c = 0; c < FINDER_PATTERN_TEMPLATE[r].length; c++) {
                    m[row + r][col + c] = FINDER_PATTERN_TEMPLATE[r][c];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < FINDER_PATTERN_TEMPLATE.length; r++) {
                for (int c = 0; c < FINDER_PATTERN_TEMPLATE[r].length; c++) {
                    if (m[row + r][col + c] != FINDER_PATTERN_TEMPLATE[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if (r >= 0 && r <= 6 && c >= 0 && c <= 6) {
                        continue; // Skip the finder pattern itself
                    }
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
            return sb.toString().trim();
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
            if (!finder.validate(m, 0, 0) || !finder.validate(m, 0, 14) || !finder.validate(m, 14, 0)) {
                return false;
            }
            for (int[] cell : finder.quietZoneCells(0, 0)) {
                if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21 && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : finder.quietZoneCells(0, 14)) {
                if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21 && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : finder.quietZoneCells(14, 0)) {
                if (cell[0] >= 0 && cell[0] < 21 && cell[1] >= 0 && cell[1] < 21 && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            List<int[]> order = matrixGenerator.dataCellsOrder(m.length);
            boolean[] bits = matrixGenerator.readBits(m, order.size());
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }

            int expectedLength = Byte.toUnsignedInt(bytes[0]);
            if (expectedLength != bytes.length - 2) {
                return false;
            }

            int checksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                checksum += Byte.toUnsignedInt(bytes[i]);
            }
            checksum %= 256;

            return checksum == Byte.toUnsignedInt(bytes[bytes.length - 1]);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            List<int[]> order = matrixGenerator.dataCellsOrder(m.length);
            boolean[] bits = matrixGenerator.readBits(m, order.size());
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid QR Code matrix.");
            }

            int length = Byte.toUnsignedInt(bytes[0]);
            if (length != bytes.length - 2) {
                throw new IllegalArgumentException("Invalid QR Code matrix.");
            }

            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}