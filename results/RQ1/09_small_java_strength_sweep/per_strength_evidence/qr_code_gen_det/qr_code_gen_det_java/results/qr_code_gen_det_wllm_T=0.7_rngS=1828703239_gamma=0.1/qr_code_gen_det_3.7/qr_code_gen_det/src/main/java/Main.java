
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrix = new ModuleMatrix();
        boolean[][] qrMatrix = matrix.newMatrix(21);
        matrix.reserveFinderZones(qrMatrix);
        matrix.placeFinderPatterns(qrMatrix);
        matrix.writeBits(qrMatrix, bits);

        return qrMatrix;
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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] qrMatrix = encodeToMatrix(payload);
        String ascii = renderAscii(qrMatrix);
        boolean isValid = validate(qrMatrix);
        String detectedPayload = detectPayload(qrMatrix);

        // Ensuring the main does not print or cause side effects
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte length = (byte) payload.length;
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i + j]) {
                        bytes[i / 8] |= (1 << (7 - j));
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    for (int i = r - 1; i <= r + 7; i++) {
                        for (int j = c - 1; j <= c + 7; j++) {
                            if (i >= 0 && i < SIZE && j >= 0 && j < SIZE) {
                                if (Math.abs(i - (r + 3)) <= 1 && Math.abs(j - (c + 3)) <= 1) {
                                    continue; // Inner white ring
                                }
                                if (Math.abs(i - (r + 3)) <= 2 && Math.abs(j - (c + 3)) <= 2) {
                                    m[i][j] = true; // Outer black border
                                } else if (Math.abs(i - (r + 3)) == 0 || Math.abs(j - (c + 3)) == 0) {
                                    m[i][j] = true; // Black core and white center
                                }
                            }
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    FinderPattern.apply(m, r, c);
                }
            }
            FinderPattern.apply(m, 7, 7);
        }

        public List<int[]> dataCellsOrder(int size) {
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

        private boolean isReserved(int row, int col) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    if (Math.abs(row - r) < 8 && Math.abs(col - c) < 8) {
                        return true;
                    }
                }
            }
            for (int r = 6; r < 9; r++) {
                for (int c = 6; c < 9; c++) {
                    if (Math.abs(row - r) < 3 && Math.abs(col - c) < 3) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Data overflow");
                }
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Data underflow");
                }
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int FINDER_PATTERN_SIZE = 7;

        public static void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + FINDER_PATTERN_SIZE; r++) {
                for (int c = col; c < col + FINDER_PATTERN_SIZE; c++) {
                    if ((r - row) % 2 == 0 || (c - col) % 2 == 0) {
                        m[r][c] = true; // Black borders and core
                    } else {
                        m[r][c] = false; // White center
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + FINDER_PATTERN_SIZE; r++) {
                for (int c = col; c < col + FINDER_PATTERN_SIZE; c++) {
                    boolean expected = (((r - row) % 2 == 0 || (c - col) % 2 == 0) && r != row + 3 && c != col + 3) || (r == row + 3 && c == col + 3);
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r < row + FINDER_PATTERN_SIZE + 1; r++) {
                for (int c = col - 1; c < col + FINDER_PATTERN_SIZE + 1; c++) {
                    if ((r < row || r >= row + FINDER_PATTERN_SIZE) || (c < col || c >= col + FINDER_PATTERN_SIZE)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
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
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    if (!FinderPattern.validate(m, r, c)) {
                        return false;
                    }
                    for (int[] cell : FinderPattern.quietZoneCells(r, c)) {
                        if (cell[0] >= 0 && cell[0] < ModuleMatrix.SIZE && cell[1] >= 0 && cell[1] < ModuleMatrix.SIZE && m[cell[0]][cell[1]]) {
                            return false;
                        }
                    }
                }
            }
            return FinderPattern.validate(m, 7, 7);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 9 * 8); // Read first 9 bytes (header+payload+checksum)
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(Arrays.copyOfRange(bits, 8, bits.length - 8));
            byte headerLength = (byte) payloadBytes[0];
            byte checksumExpected = payloadBytes[payloadBytes.length - 1];
            byte checksumComputed = new BitEncoder().computeChecksum(Arrays.copyOfRange(payloadBytes, 1, payloadBytes.length - 1));

            return headerLength == payloadBytes.length - 2 && checksumExpected == checksumComputed;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 9 * 8); // Read first 9 bytes (header+payload+checksum)
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(Arrays.copyOfRange(bits, 8, bits.length - 8));
            return new String(Arrays.copyOfRange(payloadBytes, 1, payloadBytes.length - 1), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}