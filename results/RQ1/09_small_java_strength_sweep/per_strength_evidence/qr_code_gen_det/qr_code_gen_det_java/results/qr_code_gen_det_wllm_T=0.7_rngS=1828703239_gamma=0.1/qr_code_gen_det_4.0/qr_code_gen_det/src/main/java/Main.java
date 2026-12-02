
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

        // Ensuring operations are completed without side effects.
        assert isValid && payload.equals(detectedPayload) : "Error in encode/decode";
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte[] header = new byte[]{(byte) payload.length};
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[header.length + payload.length + 1];
            System.arraycopy(header, 0, packet, 0, header.length);
            System.arraycopy(payload, 0, packet, header.length, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte computeChecksum(byte[] payload) {
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            return checksum;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * Byte.SIZE];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < Byte.SIZE; j++) {
                    bits[i * Byte.SIZE + j] = (packet[i] & (1 << (Byte.SIZE - 1 - j))) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / Byte.SIZE];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < Byte.SIZE; j++) {
                    if (bits[i * Byte.SIZE + j]) {
                        bytes[i] |= 1 << (Byte.SIZE - 1 - j);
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
            for (int[] cell : quietZoneCells(0, 0)) m[cell[0]][cell[1]] = true;
            for (int[] cell : quietZoneCells(0, 14)) m[cell[0]][cell[1]] = true;
            for (int[] cell : quietZoneCells(14, 0)) m[cell[0]][cell[1]] = true;
        }

        public void placeFinderPatterns(boolean[][] m) {
            applyFinder(m, 0, 0);
            applyFinder(m, 0, 14);
            applyFinder(m, 14, 0);
        }

        private void applyFinder(boolean[][] m, int row, int col) {
            for (int r = -3; r <= 3; r++) {
                for (int c = -3; c <= 3; c++) {
                    if (r == -3 || r == 3 || c == -3 || c == 3) {
                        m[row + r + 3][col + c + 3] = true;
                    } else if (r == -1 || r == 1 || c == -1 || c == 1) {
                        m[row + r + 3][col + c + 3] = false;
                    } else {
                        m[row + r + 3][col + c + 3] = true;
                    }
                }
            }
        }

        private List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -4; r <= 4; r++) {
                for (int c = -4; c <= 4; c++) {
                    if ((Math.abs(r) > 2 || Math.abs(c) > 2)) {
                        cells.add(new int[]{row + r + 3, col + c + 3});
                    }
                }
            }
            return cells;
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }

        private boolean isReserved(int row, int col) {
            for (int r = -3; r <= 3; r++) {
                for (int c = -3; c <= 3; c++) {
                    if (((row == r + 3 && col == c + 3) ||
                         (row == r + 3 && col == 14 + c + 3) ||
                         (row == 14 + r + 3 && col == c + 3)) &&
                         (r == -3 || r == 3 || c == -3 || c == 3 || r == -1 || r == 1 || c == -1 || c == 1)) {
                        return true;
                    }
                }
            }
            for (int r = -4; r <= 4; r++) {
                for (int c = -4; c <= 4; c++) {
                    if ((row == r + 3 && col == c + 3) ||
                        (row == r + 3 && col == 14 + c + 3) ||
                        (row == 14 + r + 3 && col == c + 3) &&
                        (Math.abs(r) > 2 || Math.abs(c) > 2)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(SIZE);
            for (int i = 0; i < bits.length; i++) {
                if (i >= cells.size()) {
                    throw new IllegalArgumentException("Overflow of data cells");
                }
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bits.length; i++) {
                if (i >= cells.size()) {
                    throw new IllegalArgumentException("Overflow of data cells");
                }
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean pixel : row) {
                    sb.append(pixel ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private static final int SIZE = 21;

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            return m.length == SIZE && Arrays.stream(m).allMatch(row -> row.length == SIZE);
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            for (int r = -3; r <= 3; r++) {
                for (int c = -3; c <= 3; c++) {
                    boolean center = Math.abs(r) > 1 && Math.abs(c) > 1;
                    boolean edge = Math.abs(r) > 2 || Math.abs(c) > 2;
                    if (m[r + 3][c + 3] != (center && r != 0 && c != 0)) return false;
                    if (m[r + 3][14 + c + 3] != (center && r != 0 && c != 0)) return false;
                    if (m[14 + r + 3][c + 3] != (center && r != 0 && c != 0)) return false;
                    if (m[r + 4][c + 4] != !edge) return false;
                    if (m[r + 4][15 + c + 4] != !edge) return false;
                    if (m[15 + r + 4][c + 4] != !edge) return false;
                }
            }
            return true;
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 256 * Byte.SIZE);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            byte header = bytes[0];
            byte checksumExpected = bytes[bytes.length - 1];
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            byte checksumActual = encoder.computeChecksum(payloadBytes);

            if (header > 255) return false;
            if (header != payloadBytes.length) return false;
            if (checksumExpected != checksumActual) return false;
            return true;
        }
    }

    private static class Detector {
        private static final int SIZE = 21;

        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 256 * Byte.SIZE);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            byte header = bytes[0];
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, bytes.length - 1);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}