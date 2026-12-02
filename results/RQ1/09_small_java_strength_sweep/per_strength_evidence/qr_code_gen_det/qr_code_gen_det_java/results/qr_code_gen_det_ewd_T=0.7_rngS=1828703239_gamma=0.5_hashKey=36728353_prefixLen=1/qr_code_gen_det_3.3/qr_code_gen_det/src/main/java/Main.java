import java.util.ArrayList;
import java.util.List;

## src/main/java/Main.java
public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final byte MAX_PAYLOAD_SIZE = 17; // 19 bytes total (1 for length, 17 for data, 1 for checksum)
    private static final String TEST_PAYLOAD = "HELLO";

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > MAX_PAYLOAD_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum size");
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
        boolean[][] matrix = encodeToMatrix(TEST_PAYLOAD);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > MAX_PAYLOAD_SIZE) {
                throw new IllegalArgumentException("Payload exceeds maximum size");
            }

            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum = (byte) ((checksum + b) % 256);
            }

            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;

            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bit array length must be a multiple of 8");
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
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            reserveZone(m, 0, 0);
            reserveZone(m, 0, m[0].length - 7);
            reserveZone(m, m.length - 7, 0);
        }

        private void reserveZone(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 9; r++) {
                for (int c = col; c < col + 9; c++) {
                    m[r][c] = true; // Reserve these cells to prevent overwriting
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, m[0].length - 7);
            pattern.apply(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(cellType(row, col))) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        private enum CellType {
            DATA,
            FINDER,
            QUIET_ZONE,
            RESERVED
        }

        private CellType cellType(int row, int col) {
            if (inFinderPatternBounds(row, col)) {
                if (inQuietZone(row, col)) {
                    return CellType.QUIET_ZONE;
                }
                if (inFinderCore(row, col)) {
                    return CellType.FINDER;
                }
                return CellType.RESERVED; // Border of finder
            }
            return CellType.DATA;
        }

        private boolean isReserved(CellType type) {
            return type != CellType.DATA;
        }

        private boolean inFinderPatternBounds(int row, int col) {
            return (row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
                   (row >= 0 && row <= 6 && col >= MATRIX_SIZE - 7 && col <= MATRIX_SIZE - 1) ||
                   (row >= MATRIX_SIZE - 7 && row <= MATRIX_SIZE - 1 && col >= 0 && col <= 6);
        }

        private boolean inQuietZone(int row, int col) {
            return (row >= -1 && row <= 7 && col >= -1 && col <= 7) ||
                   (row >= -1 && row <= 7 && col >= MATRIX_SIZE - 8 && col <= MATRIX_SIZE) ||
                   (row >= MATRIX_SIZE - 8 && row <= MATRIX_SIZE && col >= -1 && col <= 7);
        }

        private boolean inFinderCore(int row, int col) {
            return (row >= 2 && row <= 4 && col >= 2 && col <= 4) ||
                   (row >= MATRIX_SIZE - 5 && row <= MATRIX_SIZE - 3 && col >= 2 && col <= 4) ||
                   (row >= 2 && row <= 4 && col >= MATRIX_SIZE - 5 && col <= MATRIX_SIZE - 3);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Too many bits to write into the matrix");
            }

            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            if (bitCount > coordinates.size()) {
                throw new IllegalArgumentException("Too many bits requested from the matrix");
            }

            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (((r - row) % 2 == 0 && (c - col) % 2 == 0) || (r - row >= 2 && r - row <= 4 && c - col >= 2 && c - col <= 4)) {
                        m[r][c] = true; // Outer and Inner borders are black
                    } else {
                        m[r][c] = false; // Center and white spaces in borders are white
                    }
                }
            }
            m[row + 3][col + 3] = true; // Center cell of the inner core is black
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 pattern
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (((r - row) % 2 == 0 && (c - col) % 2 == 0) || (r - row >= 2 && r - row <= 4 && c - col >= 2 && c - col <= 4)) {
                        if (!m[r][c]) return false;
                    } else {
                        if (m[r][c]) return false;
                    }
                }
            }
            if (!m[row + 3][col + 3]) return false;
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> coordinates = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < row || r > row + 6 || c < col || c > col + 6) {
                        coordinates.add(new int[]{r, c});
                    }
                }
            }
            return coordinates;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[0].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                if (row < m.length - 1) {
                    sb.append('\n');
                }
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

        private boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            List<int[]> zones = pattern.quietZoneCells(0, 0);
            zones.addAll(pattern.quietZoneCells(0, MATRIX_SIZE - 7));
            zones.addAll(pattern.quietZoneCells(MATRIX_SIZE - 7, 0));

            for (int[] coord : zones) {
                if (coord[0] >= 0 && coord[0] < m.length && coord[1] >= 0 && coord[1] < m[0].length) {
                    if (m[coord[0]][coord[1]]) {
                        return false;
                    }
                }
            }

            return pattern.validate(m, 0, 0) &&
                   pattern.validate(m, 0, MATRIX_SIZE - 7) &&
                   pattern.validate(m, MATRIX_SIZE - 7, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> coordinates = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            if (coordinates.size() < 8) { // Need at least length (1), checksum (1), and 6 bytes max payload
                return false;
            }

            boolean[] headerAndPayloadBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = coordinates.get(i);
                headerAndPayloadBits[i] = m[coord[0]][coord[1]];
            }

            byte length = 0;
            for (int i = 0; i < 8; i++) {
                if (headerAndPayloadBits[i]) {
                    length += (1 << (7 - i));
                }
            }

            if (length > MAX_PAYLOAD_SIZE) {
                return false;
            }

            if (coordinates.size() < length * 8 + 8) { // Need length * 8 + header (1) + checksum (1) bits
                return false;
            }

            boolean[] payloadBits = new boolean[length * 8];
            System.arraycopy(headerAndPayloadBits, 1, payloadBits, 0, payloadBits.length);

            for (int i = 0; i < length * 8; i++) {
                int[] coord = coordinates.get(i + 8);
                payloadBits[i] = m[coord[0]][coord[1]];
            }

            byte checksum = 0;
            for (int i = 0; i < length * 8; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (payloadBits[i + j]) {
                        b |= (1 << (7 - j));
                    }
                }
                checksum = (byte) ((checksum + b) % 256);
            }

            for (int i = 0; i < 8; i++) {
                int[] coord = coordinates.get(length * 8 + 8 + i);
                if (m[coord[0]][coord[1]] != (checksum & (1 << (7 - i))) != 0) {
                    return false;
                }
            }

            return true;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Matrix is invalid");
            }

            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> coordinates = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            if (coordinates.size() < 8) { // Need at least length (1), checksum (1), and 6 bytes max payload
                throw new IllegalArgumentException("Matrix does not contain sufficient data");
            }

            boolean[] headerAndPayloadBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = coordinates.get(i);
                headerAndPayloadBits[i] = m[coord[0]][coord[1]];
            }

            byte length = 0;
            for (int i = 0; i < 8; i++) {
                if (headerAndPayloadBits[i]) {
                    length += (1 << (7 - i));
                }
            }

            if (length > MAX_PAYLOAD_SIZE) {
                throw new IllegalArgumentException("Payload exceeds maximum size");
            }

            if (coordinates.size() < length * 8 + 8) { // Need length * 8 + header (1) + checksum (1) bits
                throw new IllegalArgumentException("Matrix does not contain sufficient data");
            }

            boolean[] payloadBits = new boolean[length * 8];
            System.arraycopy(headerAndPayloadBits, 1, payloadBits, 0, payloadBits.length);

            for (int i = 0; i < length * 8; i++) {
                int[] coord = coordinates.get(i + 8);
                payloadBits[i] = m[coord[0]][coord[1]];
            }

            byte checksum = 0;
            for (int i = 0; i < length * 8; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (payloadBits[i + j]) {
                        b |= (1 << (7 - j));
                    }
                }
                checksum = (byte) ((checksum + b) % 256);
            }

            for (int i = 0; i < 8; i++) {
                int[] coord = coordinates.get(length * 8 + 8 + i);
                if (m[coord[0]][coord[1]] != (checksum & (1 << (7 - i))) != 0) {
                    throw new IllegalArgumentException("Checksum mismatch");
                }
            }

            return new BitEncoder().fromBitsToBytes(payloadBits);
        }
    }
}