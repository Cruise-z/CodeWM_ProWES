
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to bits
        BitEncoder encoder = new BitEncoder();
        byte[] packet = encoder.buildPacket(encoder.utf8Bytes(payload));
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place finder patterns
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        // Write bits to matrix
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity.");
        }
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
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix.");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedMatrix = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No IO or external effects; simply ensure the operations work as expected
        assert isValid && fixturePayload.equals(detectedPayload) : "Main failed validation or detection.";
    }

    static class BitEncoder {
        private static final int HEADER_SIZE = 1; // Length
        private static final int CHECKSUM_SIZE = 1;

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length.");
            }
            byte[] packet = new byte[payload.length + HEADER_SIZE + CHECKSUM_SIZE];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, HEADER_SIZE, payload.length);
            packet[packet.length - 1] = computeChecksum(payload);
            return packet;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += b & 0xFF;
            }
            return (byte) (sum % 256);
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Invalid bit count.");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b |= (bits[i * 8 + j] ? 0x80 : 0) >> j;
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE = 1;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
                markZone(m, corner[0], corner[1], FINDER_SIZE + 2 * QUIET_ZONE, true);
            }
        }

        private void markZone(boolean[][] m, int row, int col, int size, boolean value) {
            for (int r = row; r < row + size && r < m.length; r++) {
                for (int c = col; c < col + size && c < m[r].length; c++) {
                    m[r][c] = value;
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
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

        private boolean isReserved(int row, int col) {
            return withinFinder(row, col, 0, 0) || withinFinder(row, col, 0, 14) || withinFinder(row, col, 14, 0);
        }

        private boolean withinFinder(int row, int col, int fRow, int fCol) {
            return Math.abs(row - fRow) < FINDER_SIZE + QUIET_ZONE && Math.abs(col - fCol) < FINDER_SIZE + QUIET_ZONE;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length; i++) {
                m[dataCells.get(i)[0]][dataCells.get(i)[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[dataCells.get(i)[0]][dataCells.get(i)[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        private static final int FINDER_SIZE = 7;

        void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + FINDER_SIZE; r++) {
                for (int c = col; c < col + FINDER_SIZE; c++) {
                    boolean value = ((r == row || r == row + FINDER_SIZE - 1 || c == col || c == col + FINDER_SIZE - 1)
                            xor (r == row + 1 || r == row + FINDER_SIZE - 2 || c == col + 1 || c == col + FINDER_SIZE - 2)
                            xor (r == row + 2 || c == col + 2));
                    m[r][c] = value;
                }
            }
        }

        private boolean xor(boolean... values) {
            boolean result = false;
            for (boolean b : values) {
                result ^= b;
            }
            return result;
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + FINDER_SIZE; r++) {
                for (int c = col; c < col + FINDER_SIZE; c++) {
                    boolean expected = ((r == row || r == row + FINDER_SIZE - 1 || c == col || c == col + FINDER_SIZE - 1)
                            xor (r == row + 1 || r == row + FINDER_SIZE - 2 || c == col + 1 || c == col + FINDER_SIZE - 2)
                            xor (r == row + 2 || c == col + 2));
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> zones = new ArrayList<>();
            for (int r = row - 1; r <= row + FINDER_SIZE; r++) {
                for (int c = col - 1; c <= col + FINDER_SIZE; c++) {
                    if (r < row || r >= row + FINDER_SIZE || c < col || c >= col + FINDER_SIZE) {
                        zones.add(new int[]{r, c});
                    }
                }
            }
            return zones;
        }
    }

    static class Renderer {
        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean b : row) {
                    sb.append(b ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString().trim();
        }
    }

    static class Validator {
        private static final int HEADER_SIZE = 1; // Length
        private static final int CHECKSUM_SIZE = 1;

        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] corner : new int[][]{{0, 0}, {0, 14}, {14, 0}}) {
                if (!fp.validate(m, corner[0], corner[1])) {
                    return false;
                }
                for (int[] qz : fp.quietZoneCells(corner[0], corner[1])) {
                    if (m[qz[0]][qz[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            if (dataCells.size() < HEADER_SIZE + CHECKSUM_SIZE) {
                return false;
            }
            boolean[] headerBits = new boolean[HEADER_SIZE * 8];
            for (int i = 0; i < headerBits.length; i++) {
                headerBits[i] = m[dataCells.get(i)[0]][dataCells.get(i)[1]];
            }
            byte[] headerBytes = new BitEncoder().fromBitsToBytes(headerBits);
            int dataLength = (headerBytes[0] & 0xFF);

            if (dataCells.size() < (dataLength + HEADER_SIZE + CHECKSUM_SIZE) * 8) {
                return false;
            }
            boolean[] payloadBits = new boolean[dataLength * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                payloadBits[i] = m[dataCells.get(HEADER_SIZE * 8 + i)[0]][dataCells.get(HEADER_SIZE * 8 + i)[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);

            boolean[] checksumBits = new boolean[CHECKSUM_SIZE * 8];
            for (int i = 0; i < checksumBits.length; i++) {
                checksumBits[i] = m[dataCells.get((dataLength + HEADER_SIZE) * 8 + i)[0]][dataCells.get((dataLength + HEADER_SIZE) * 8 + i)[1]];
            }
            byte[] checksumBytes = new BitEncoder().fromBitsToBytes(checksumBits);
            byte checksum = checksumBytes[0];

            return new BitEncoder().computeChecksum(payloadBytes) == checksum;
        }
    }

    static class Detector {
        private static final int HEADER_SIZE = 1; // Length
        private static final int CHECKSUM_SIZE = 1;

        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> dataCells = moduleMatrix.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);

            boolean[] headerBits = new boolean[HEADER_SIZE * 8];
            for (int i = 0; i < headerBits.length; i++) {
                headerBits[i] = m[dataCells.get(i)[0]][dataCells.get(i)[1]];
            }
            byte[] headerBytes = new BitEncoder().fromBitsToBytes(headerBits);
            int dataLength = (headerBytes[0] & 0xFF);

            boolean[] payloadBits = new boolean[dataLength * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                payloadBits[i] = m[dataCells.get(HEADER_SIZE * 8 + i)[0]][dataCells.get(HEADER_SIZE * 8 + i)[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}