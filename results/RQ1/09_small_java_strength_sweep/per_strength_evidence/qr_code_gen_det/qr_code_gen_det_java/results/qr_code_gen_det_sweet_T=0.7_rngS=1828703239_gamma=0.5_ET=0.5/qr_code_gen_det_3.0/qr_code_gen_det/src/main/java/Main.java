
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
        private static final int HEADER_SIZE = 1; // Length header
        private static final int CHECKSUM_SIZE = 1; // Checksum byte

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > 255 - HEADER_SIZE - CHECKSUM_SIZE) {
                throw new IllegalArgumentException("Payload too large.");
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
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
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
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Invalid bit length.");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] <<= 1;
                    if (bits[i * 8 + j]) {
                        bytes[i] |= 1;
                    }
                }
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
            for (int[] corner : Arrays.asList(new int[]{0, 0}, new int[]{0, 14}, new int[]{14, 0})) {
                markZone(m, corner[0], corner[1], FINDER_SIZE + 2 * QUIET_ZONE, true);
            }
        }

        private void markZone(boolean[][] m, int row, int col, int size, boolean value) {
            for (int r = row; r < row + size; r++) {
                for (int c = col; c < col + size; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        m[r][c] = value;
                    }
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
            return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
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
                    int x = r - row;
                    int y = c - col;
                    boolean isBlack = (x < 2 || x > 4 || y < 2 || y > 4) && (x % 2 == 0 || y % 2 == 0) ||
                                    (x >= 2 && x <= 4 && y >= 2 && y <= 4);
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        m[r][c] = isBlack;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + FINDER_SIZE; r++) {
                for (int c = col; c < col + FINDER_SIZE; c++) {
                    int x = r - row;
                    int y = c - col;
                    boolean isBlack = m[r][c];
                    boolean expectedBlack = (x < 2 || x > 4 || y < 2 || y > 4) && (x % 2 == 0 || y % 2 == 0) ||
                                            (x >= 2 && x <= 4 && y >= 2 && y <= 4);
                    if (isBlack != expectedBlack) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + FINDER_SIZE; r++) {
                for (int c = col - 1; c <= col + FINDER_SIZE; c++) {
                    if (r >= 0 && r < 21 && c >= 0 && c < 21 && (r < row || r > row + FINDER_SIZE - 1 || c < col || c > col + FINDER_SIZE - 1)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }
    }

    static class Renderer {
        String toAscii(boolean[][] m) {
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

    static class Validator {
        private static final int HEADER_SIZE = 1; // Length header
        private static final int CHECKSUM_SIZE = 1; // Checksum byte

        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, 14) &&
                   fp.validate(m, 14, 0) &&
                   checkQuietZone(m, 0, 0) &&
                   checkQuietZone(m, 0, 14) &&
                   checkQuietZone(m, 14, 0);
        }

        private boolean checkQuietZone(boolean[][] m, int row, int col) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(row, col)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
            int packetLength = dataCells.size() / 8;
            if (packetLength < HEADER_SIZE + CHECKSUM_SIZE) {
                return false;
            }
            boolean[] bits = moduleMatrix.readBits(m, packetLength * 8);
            byte[] packet = new BitEncoder().fromBitsToBytes(bits);
            if (packet[0] + HEADER_SIZE + CHECKSUM_SIZE > packet.length) {
                return false;
            }
            return new BitEncoder().computeChecksum(Arrays.copyOfRange(packet, HEADER_SIZE, packet.length - CHECKSUM_SIZE)) == packet[packet.length - 1];
        }
    }

    static class Detector {
        private static final int HEADER_SIZE = 1; // Length header
        private static final int CHECKSUM_SIZE = 1; // Checksum byte

        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
            int packetLength = dataCells.size() / 8;
            boolean[] bits = moduleMatrix.readBits(m, packetLength * 8);
            byte[] packet = new BitEncoder().fromBitsToBytes(bits);
            if (packet[0] + HEADER_SIZE + CHECKSUM_SIZE > packet.length) {
                throw new IllegalArgumentException("Invalid packet length.");
            }
            return new String(Arrays.copyOfRange(packet, HEADER_SIZE, packet.length - CHECKSUM_SIZE), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}