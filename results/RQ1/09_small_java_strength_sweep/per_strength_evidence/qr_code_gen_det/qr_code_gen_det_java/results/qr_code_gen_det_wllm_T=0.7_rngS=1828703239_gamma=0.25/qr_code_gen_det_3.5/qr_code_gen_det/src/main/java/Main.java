
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No assertions or prints here, just to ensure everything runs without exceptions
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        // Encode payload
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place finder patterns
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        // Write bits into matrix
        moduleMatrix.writeBits(matrix, bits);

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
        Validator validator = new Validator();
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        return detector.decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte[] header = new byte[]{(byte) payload.length};
            byte checksum = (byte) Arrays.stream(payload).sum();
            byte[] packet = new byte[header.length + payload.length + 1];
            System.arraycopy(header, 0, packet, 0, header.length);
            System.arraycopy(payload, 0, packet, header.length, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length / 8; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] <<= 1;
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] matrix) {
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    for (int dy = -1; dy <= 7; dy++) {
                        for (int dx = -1; dx <= 7; dx++) {
                            if (y + dy >= 0 && y + dy < MATRIX_SIZE && x + dx >= 0 && x + dx < MATRIX_SIZE) {
                                matrix[y + dy][x + dx] = true; // Reserve quiet zones by marking them initially
                            }
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] matrix) {
            FinderPattern finderPattern = new FinderPattern();
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    finderPattern.apply(matrix, y, x);
                }
            }
            // Place the third finder pattern at bottom-left corner
            finderPattern.apply(matrix, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReservedCell(y, x)) {
                        order.add(new int[]{y, x});
                    }
                }
            }
            return order;
        }

        private boolean isReservedCell(int row, int col) {
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    // Check if inside 9x9 reserved area around the center
                    if (Math.abs(y - 4 - y) < 9 && Math.abs(x - 4 - x) < 9) {
                        return true;
                    }
                }
            }
            // Check the third finder pattern at bottom-left corner
            if ((row >= 14 && row < 21) && (col >= 0 && col < 7)) {
                return true;
            }
            return false;
        }

        public void writeBits(boolean[][] matrix, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload overflows capacity");
                }
                int[] position = order.get(i);
                matrix[position[0]][position[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] matrix, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload overflows capacity");
                }
                int[] position = order.get(i);
                bits[i] = matrix[position[0]][position[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int FINDER_PATTERN_SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        public void apply(boolean[][] matrix, int row, int col) {
            for (int dy = 0; dy < FINDER_PATTERN_SIZE; dy++) {
                for (int dx = 0; dx < FINDER_PATTERN_SIZE; dx++) {
                    // Outer black frame 7x7
                    // Inner white sub-square 5x5
                    // Black core 3x3
                    // White center cell
                    boolean isBlack =
                        (dy == 0 || dy == FINDER_PATTERN_SIZE - 1 ||
                         dx == 0 || dx == FINDER_PATTERN_SIZE - 1 ||
                         (dy >= 2 && dy <= 4 && dx >= 2 && dx <= 4)) &&
                        !((dy == 3 && dx == 3));

                    // Place pattern in the matrix
                    matrix[row + dy][col + dx] = isBlack;
                }
            }

            // Reserve quiet zones by ensuring they remain unset
            for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE - 1; dy++) {
                for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE - 1; dx++) {
                    if ((row + dy < 0 || row + dy >= MATRIX_SIZE || col + dx < 0 || col + dx >= MATRIX_SIZE)
                             ||
                        (Math.abs(dy - 3) < FINDER_PATTERN_SIZE && Math.abs(dx - 3) < FINDER_PATTERN_SIZE)
                             ||
                        (Math.abs(dy - 3) > 4 || Math.abs(dx - 3) > 4)) {
                        continue; // Outside of the matrix or part of the finder pattern already set, skip
                    }

                    // Ensure quiet zones are white
                    matrix[row + dy][col + dx] = false;
                }
            }
        }

        public boolean validate(boolean[][] matrix, int row, int col) {
            for (int dy = 0; dy < FINDER_PATTERN_SIZE; dy++) {
                for (int dx = 0; dx < FINDER_PATTERN_SIZE; dx++) {
                    // Outer black frame 7x7
                    // Inner white sub-square 5x5
                    // Black core 3x3
                    // White center cell
                    boolean isBlack =
                        (dy == 0 || dy == FINDER_PATTERN_SIZE - 1 ||
                         dx == 0 || dx == FINDER_PATTERN_SIZE - 1 ||
                         (dy >= 2 && dy <= 4 && dx >= 2 && dx <= 4)) &&
                        !((dy == 3 && dx == 3));

                    // Check the matrix against expected pattern
                    if (matrix[row + dy][col + dx] != isBlack) {
                        return false;
                    }
                }
            }

            // Check quiet zones
            for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE - 1; dy++) {
                for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE - 1; dx++) {
                    // Outside of the matrix or part of the finder pattern already checked, skip
                    if (row + dy < 0 || row + dy >= MATRIX_SIZE || col + dx < 0 || col + dx >= MATRIX_SIZE ||
                            Math.abs(dy - 3) < FINDER_PATTERN_SIZE && Math.abs(dx - 3) < FINDER_PATTERN_SIZE) {
                        continue;
                    }

                    // Check that the quiet zones are white
                    if (matrix[row + dy][col + dx]) {
                        return false;
                    }
                }
            }

            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE - 1; dy++) {
                for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE - 1; dx++) {
                    // Outside of the matrix or part of the finder pattern already checked, skip
                    if (row + dy < 0 || row + dy >= MATRIX_SIZE || col + dx < 0 || col + dx >= MATRIX_SIZE ||
                            Math.abs(dy - 3) < FINDER_PATTERN_SIZE && Math.abs(dx - 3) < FINDER_PATTERN_SIZE) {
                        continue;
                    }

                    cells.add(new int[]{row + dy, col + dx});
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] matrix) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : matrix) {
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private static final int PAYLOAD_HEADER_OFFSET = 0;
        private static final int PAYLOAD_CHECKSUM_OFFSET = -1;

        public boolean isValid(boolean[][] matrix) {
            return checkDimensions(matrix) &&
                   checkFindersAndQuietZones(matrix) &&
                   checkHeaderAndChecksum(matrix);
        }

        public boolean checkDimensions(boolean[][] matrix) {
            return matrix.length == ModuleMatrix.MATRIX_SIZE &&
                   Arrays.stream(matrix).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] matrix) {
            FinderPattern finderPattern = new FinderPattern();
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    if (!finderPattern.validate(matrix, y, x)) {
                        return false;
                    }
                }
            }
            // Check the third finder pattern at bottom-left corner
            return finderPattern.validate(matrix, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] matrix) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            // Read payload and checksum bits
            int bitCount = (moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE)).size();
            boolean[] bits = moduleMatrix.readBits(matrix, bitCount);

            // Decode to bytes
            byte[] payloadBytesWithHeaderChecksum = encoder.fromBitsToBytes(bits);

            // Extract header and payload
            byte header = payloadBytesWithHeaderChecksum[PAYLOAD_HEADER_OFFSET];
            int payloadLength = Byte.toUnsignedInt(header);
            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(payloadBytesWithHeaderChecksum, 1, payloadBytes, 0, payloadLength);
            byte expectedChecksum = payloadBytesWithHeaderChecksum[payloadBytesWithHeaderChecksum.length - 1];

            // Calculate checksum
            byte calculatedChecksum = (byte) Arrays.stream(payloadBytes).sum();

            // Check consistency
            return payloadBytesWithHeaderChecksum.length >= header + 2 && // Check that payload fits within the matrix
                   calculatedChecksum == expectedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] matrix) {
            Validator validator = new Validator();
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            if (!validator.isValid(matrix)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            // Read payload and checksum bits
            int bitCount = (moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE)).size();
            boolean[] bits = moduleMatrix.readBits(matrix, bitCount);

            // Decode to bytes
            byte[] payloadBytesWithHeaderChecksum = encoder.fromBitsToBytes(bits);

            // Extract header and payload
            byte header = payloadBytesWithHeaderChecksum[PAYLOAD_HEADER_OFFSET];
            int payloadLength = Byte.toUnsignedInt(header);
            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(payloadBytesWithHeaderChecksum, 1, payloadBytes, 0, payloadLength);
            byte[] payloadBytesUtf8 = new byte[payloadLength];
            System.arraycopy(payloadBytes, 0, payloadBytesUtf8, 0, payloadBytesUtf8.length);

            return new String(payloadBytesUtf8, StandardCharsets.UTF_8);
        }
    }
}