import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_SIZE = 17; // 21*21 - finders - quiet zones - headers/checksums

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload == null || payload.length() > PAYLOAD_MAX_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum size or is null");
        }

        byte[] utf8Bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(utf8Bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        boolean[][] matrix = new ModuleMatrix().newMatrix(MATRIX_SIZE);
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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Matrix is invalid");
        }
        return new Detector().decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            if (s == null) {
                throw new IllegalArgumentException("Input string is null");
            }
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload == null) {
                throw new IllegalArgumentException("Payload is null");
            }
            if (payload.length > PAYLOAD_MAX_SIZE) {
                throw new IllegalArgumentException("Payload exceeds maximum size");
            }

            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;

            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            if (packet == null) {
                throw new IllegalArgumentException("Packet is null");
            }

            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            if (bits == null || bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits array is null or length is not a multiple of 8");
            }

            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= (1 << (7 - (i % 8)));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            if (size <= 0) {
                throw new IllegalArgumentException("Size must be positive");
            }
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }
            FinderPattern.applyTemplate(m, 0, 0);
            FinderPattern.applyTemplate(m, 0, MATRIX_SIZE - 7);
            FinderPattern.applyTemplate(m, MATRIX_SIZE - 7, 0);
            FinderPattern.applyQuietZone(m, 0, 0);
            FinderPattern.applyQuietZone(m, 0, MATRIX_SIZE - 7);
            FinderPattern.applyQuietZone(m, MATRIX_SIZE - 7, 0);
        }

        void placeFinderPatterns(boolean[][] m) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, MATRIX_SIZE - 7);
            FinderPattern.apply(m, MATRIX_SIZE - 7, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            if (size <= 0) {
                throw new IllegalArgumentException("Size must be positive");
            }
            List<int[]> cells = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!FinderPattern.isReserved(row, col)) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }
            if (bits == null) {
                throw new IllegalArgumentException("Bits array is null");
            }

            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Too many bits to write");
            }

            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }
            if (bitCount < 0) {
                throw new IllegalArgumentException("Bit count must be non-negative");
            }

            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (bitCount > cells.size()) {
                throw new IllegalArgumentException("Too many bits requested to read");
            }

            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int PATTERN_SIZE = 7;
        private static final int QUIET_ZONE = 1;

        static void apply(boolean[][] m, int row, int col) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }
            applyTemplate(m, row, col);
            applyQuietZone(m, row, col);
        }

        private static void applyTemplate(boolean[][] m, int row, int col) {
            for (int dr = 0; dr < PATTERN_SIZE; dr++) {
                for (int dc = 0; dc < PATTERN_SIZE; dc++) {
                    boolean value = ((dr == 0 || dr == 6 || dc == 0 || dc == 6 || (dr >= 2 && dr <= 4 && dc >= 2 && dc <= 4))
                                    && !(dr == 3 && dc == 3));
                    m[row + dr][col + dc] = value;
                }
            }
        }

        private static void applyQuietZone(boolean[][] m, int row, int col) {
            for (int dr = -QUIET_ZONE; dr <= PATTERN_SIZE + QUIET_ZONE; dr++) {
                for (int dc = -QUIET_ZONE; dc <= PATTERN_SIZE + QUIET_ZONE; dc++) {
                    if (dr < 0 || dr >= MATRIX_SIZE || dc < 0 || dc >= MATRIX_SIZE) continue;
                    if (dr < row || dr >= row + PATTERN_SIZE || dc < col || dc >= col + PATTERN_SIZE) {
                        m[row + dr][col + dc] = false;
                    }
                }
            }
        }

        private static boolean isReserved(int row, int col) {
            for (int dr = 0; dr <= PATTERN_SIZE + QUIET_ZONE; dr++) {
                for (int dc = 0; dc <= PATTERN_SIZE + QUIET_ZONE; dc++) {
                    int r = row + dr - QUIET_ZONE;
                    int c = col + dc - QUIET_ZONE;
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE &&
                            ((r < row || r >= row + PATTERN_SIZE || c < col || c >= col + PATTERN_SIZE) ||
                             (r >= row + 2 && r <= row + 4 && c >= col + 2 && c <= col + 4) ||
                             (r == row + 3 && c == col + 3))) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }

            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < MATRIX_SIZE; row++) {
                for (int col = 0; col < MATRIX_SIZE; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                if (row < MATRIX_SIZE - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }

    private static class Validator {
        boolean isValid(boolean[][] m) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }

            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            if (m == null) {
                throw new IllegalArgumentException("Matrix is null");
            }
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }

            return FinderPattern.validate(m, 0, 0) &&
                   FinderPattern.validate(m, 0, MATRIX_SIZE - 7) &&
                   FinderPattern.validate(m, MATRIX_SIZE - 7, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }

            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            if (cells.isEmpty()) {
                throw new IllegalStateException("No data cells found");
            }

            boolean[] headerBits = new ModuleMatrix().readBits(m, 8);
            int expectedLength = 0;
            for (int i = 0; i < 8; i++) {
                expectedLength = (expectedLength << 1) | (headerBits[i] ? 1 : 0);
            }

            if (expectedLength > cells.size() - 9) { // Subtract 9 for header and checksum
                throw new IllegalStateException("Invalid payload length");
            }

            boolean[] payloadBits = new ModuleMatrix().readBits(m, (expectedLength * 8) + 8 + 8);
            byte[] bytes = new BitEncoder().fromBitsToBytes(payloadBits);
            if (bytes[expectedLength + 1] != (bytes[expectedLength] & 0xFF)) {
                throw new IllegalStateException("Checksum mismatch");
            }

            for (int i = 0; i < expectedLength; i++) {
                if (!FinderPattern.isReserved(cells.get(i)[0], cells.get(i)[1])) {
                    return true;
                }
            }
            throw new IllegalStateException("Payload overlaps reserved cells");
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (m == null || m.length != MATRIX_SIZE) {
                throw new IllegalArgumentException("Matrix is null or wrong size");
            }

            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Matrix is invalid");
            }

            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            if (cells.isEmpty()) {
                throw new IllegalStateException("No data cells found");
            }

            boolean[] headerBits = new ModuleMatrix().readBits(m, 8);
            int length = 0;
            for (int i = 0; i < 8; i++) {
                length = (length << 1) | (headerBits[i] ? 1 : 0);
            }

            if (length > cells.size() - 9) { // Subtract 9 for header and checksum
                throw new IllegalStateException("Invalid payload length");
            }

            boolean[] payloadBits = new ModuleMatrix().readBits(m, (length * 8) + 8 + 8);
            byte[] bytes = new BitEncoder().fromBitsToBytes(payloadBits);
            if (bytes[length + 1] != (bytes[length] & 0xFF)) {
                throw new IllegalStateException("Checksum mismatch");
            }

            return new String(bytes, 0, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}