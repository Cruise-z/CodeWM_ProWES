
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
        // Encode payload
        byte[] payloadBytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(payloadBytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        // Prepare matrix and place finders and payload
        boolean[][] matrix = new ModuleMatrix().newMatrix(21);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);
        new ModuleMatrix().writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 248) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte[] header = new byte[] { (byte) payload.length };
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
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
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static final int MATRIX_SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] matrix) {
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    // Reserve 9x9 blocks
                    for (int dy = -1; dy <= 7; dy++) {
                        for (int dx = -1; dx <= 7; dx++) {
                            int ry = y + dy;
                            int rx = x + dx;
                            if (ry >= 0 && ry < MATRIX_SIZE && rx >= 0 && rx < MATRIX_SIZE) {
                                matrix[ry][rx] = true; // Reserve cells as they may be overwritten by patterns
                            }
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] matrix) {
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    // Place 7x7 templates and clear quiet zones
                    FinderPattern fp = new FinderPattern();
                    fp.apply(matrix, y, x);
                }
            }
            // Place the third finder pattern at bottom-left corner
            FinderPattern fp = new FinderPattern();
            fp.apply(matrix, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    // Skip reserved finder pattern and quiet zones
                    if ((y < 9 && x < 9) || (y < 9 && x > 11) || (y > 11 && x < 9)) {
                        continue;
                    }
                    order.add(new int[]{x, y});
                }
            }
            return order;
        }

        public void writeBits(boolean[][] matrix, boolean[] bits) {
            List<int[]> order = dataCellsOrder(21);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload exceeds matrix capacity");
                }
                int[] cell = order.get(i);
                matrix[cell[1]][cell[0]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] matrix, int bitCount) {
            List<int[]> order = dataCellsOrder(21);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload exceeds matrix capacity");
                }
                int[] cell = order.get(i);
                bits[i] = matrix[cell[1]][cell[0]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static final int PAT_WIDTH = 7;

        public void apply(boolean[][] matrix, int row, int col) {
            for (int y = row; y < row + PAT_WIDTH; y++) {
                for (int x = col; x < col + PAT_WIDTH; x++) {
                    // Outer black
                    if ((y - row == 0 || y - row == PAT_WIDTH - 1 ||
                            x - col == 0 || x - col == PAT_WIDTH - 1)) {
                        matrix[y][x] = true;
                    // Inner white
                    } else if ((y - row == 1 || y - row == PAT_WIDTH - 2 ||
                            x - col == 1 || x - col == PAT_WIDTH - 2)) {
                        matrix[y][x] = false;
                    // Black core
                    } else if ((y - row == 2 || y - row == PAT_WIDTH - 3 ||
                            x - col == 2 || x - col == PAT_WIDTH - 3)) {
                        matrix[y][x] = true;
                    // White center
                    } else if (y - row == 3 && x - col == 3) {
                        matrix[y][x] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] matrix, int row, int col) {
            for (int y = row; y < row + PAT_WIDTH; y++) {
                for (int x = col; x < col + PAT_WIDTH; x++) {
                    // Outer black
                    if (((y - row == 0 || y - row == PAT_WIDTH - 1 ||
                            x - col == 0 || x - col == PAT_WIDTH - 1)) ^ matrix[y][x]) {
                        return false;
                    // Inner white
                    } else if (((y - row == 1 || y - row == PAT_WIDTH - 2 ||
                            x - col == 1 || x - col == PAT_WIDTH - 2)) ^ !matrix[y][x]) {
                        return false;
                    // Black core
                    } else if (((y - row == 2 || y - row == PAT_WIDTH - 3 ||
                            x - col == 2 || x - col == PAT_WIDTH - 3)) ^ matrix[y][x]) {
                        return false;
                    // White center
                    } else if (((y - row == 3 && x - col == 3)) ^ !matrix[y][x]) {
                        return false;
                    }
                }
            }
            for (int y : quietZoneCells(row, col)) {
                if (y < 0 || y >= ModuleMatrix.MATRIX_SIZE) {
                    continue; // Out of bounds are fine (quiet zone extends beyond edges)
                }
                for (int x : quietZoneCells(col, row)) {
                    if (x < 0 || x >= ModuleMatrix.MATRIX_SIZE) {
                        continue; // Out of bounds are fine (quiet zone extends beyond edges)
                    }
                    if (matrix[y][x]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public int[] quietZoneCells(int row, int col) {
            return new int[]{row - 1, row, row + 1, row + 2, row + 3,
                    row + 4, row + 5, row + 6, row + 7};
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
            for (int y : new int[]{0, 14}) {
                for (int x : new int[]{0, 14}) {
                    FinderPattern fp = new FinderPattern();
                    if (!fp.validate(matrix, y, x)) {
                        return false;
                    }
                }
            }
            FinderPattern fp = new FinderPattern();
            return fp.validate(matrix, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] matrix) {
            ModuleMatrix modMatrix = new ModuleMatrix();
            int bitCount = (modMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE)).size();
            boolean[] bits = modMatrix.readBits(matrix, bitCount);

            BitEncoder encoder = new BitEncoder();
            byte[] payloadBytesWithHeaderChecksum = encoder.fromBitsToBytes(bits);
            byte header = payloadBytesWithHeaderChecksum[0];

            if (header >= (payloadBytesWithHeaderChecksum.length - 2)) {
                // Length mismatch or insufficient bytes to form payload
                return false;
            }

            byte[] payloadBytes = new byte[header];
            System.arraycopy(payloadBytesWithHeaderChecksum, 1,
                    payloadBytes, 0, payloadBytes.length);
            byte[] expectedChecksumArr = new byte[] {payloadBytesWithHeaderChecksum[payloadBytesWithHeaderChecksum.length - 1]};
            byte[] calculatedChecksumArr = new byte[] {0};

            for (byte b : payloadBytes) {
                calculatedChecksumArr[0] += b;
            }

            return Arrays.equals(expectedChecksumArr, calculatedChecksumArr);
        }
    }

    private static class Detector {
        public static final int PAYLOAD_HEADER_OFFSET = 1;

        public String decode(boolean[][] matrix) {
            Validator validator = new Validator();
            if (!validator.isValid(matrix)) {
                throw new IllegalArgumentException("Invalid QR code matrix");
            }

            ModuleMatrix modMatrix = new ModuleMatrix();
            int bitCount = (modMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE)).size();
            boolean[] bits = modMatrix.readBits(matrix, bitCount);

            BitEncoder encoder = new BitEncoder();
            byte[] payloadBytesWithHeaderChecksum = encoder.fromBitsToBytes(bits);
            byte header = payloadBytesWithHeaderChecksum[0];

            if (header >= (payloadBytesWithHeaderChecksum.length - 2)) {
                // Length mismatch or insufficient bytes to form payload
                throw new IllegalArgumentException("Invalid QR code matrix");
            }

            byte[] payloadBytes = new byte[header];
            System.arraycopy(payloadBytesWithHeaderChecksum, PAYLOAD_HEADER_OFFSET,
                    payloadBytes, 0, payloadBytes.length);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}