import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_SIZE_LIMIT = 52;  // Max bytes after header and checksum (21*21 - 68)/8 - 2

    public static void main(String[] args) {
        try {
            String fixture = "HELLO";
            boolean[][] matrix = encodeToMatrix(fixture);
            String rendered = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String decoded = detectPayload(matrix);

            if (!rendered.isEmpty() && isValid && decoded.equals(fixture)) {
                return; // Success, all steps passed
            }
        } catch (IllegalArgumentException e) {
            // Handle exceptions if needed
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        if (utf8Bytes.length > PAYLOAD_SIZE_LIMIT) {
            throw new IllegalArgumentException("Payload too large");
        }
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);
        boolean[][] matrix = newModuleMatrix();

        writePayloadToMatrix(bits, matrix);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator(matrix).isValid();
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector(matrix).decode();
    }

    private static boolean[][] newModuleMatrix() {
        return new boolean[MATRIX_SIZE][MATRIX_SIZE];
    }

    private static void writePayloadToMatrix(boolean[] bits, boolean[][] matrix) {
        new ModuleMatrix().writeBits(bits, matrix);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            int idx = 0;
            for (byte b : packet) {
                for (int i = 7; i >= 0; i--) {
                    bits[idx++] = ((b >> i) & 1) == 1;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] data = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    data[i / 8] |= 0x80 >> (i % 8);
                }
            }
            return data;
        }
    }

    private static class ModuleMatrix {
        private static final int DATA_CELL_CAPACITY = MATRIX_SIZE * MATRIX_SIZE - 68;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    if (isInAnyFinderPatternZone(0, 0, i, j)
                            || isInAnyFinderPatternZone(0, MATRIX_SIZE - 9, i, j)
                            || isInAnyFinderPatternZone(MATRIX_SIZE - 9, 0, i, j)) {
                        m[i][j] = true;
                        if (Math.abs(i - 4) <= 1 && Math.abs(j - 4) <= 1) {
                            m[i][j] = false;
                        }
                    }
                }
            }
            // Reserve Quiet Zones
            for (int i = 0; i <= 9; i++) {
                for (int j = 0; j <= 9; j++) {
                    if (isInAnyFinderPatternQuietZone(0, 0, i, j)
                            || isInAnyFinderPatternQuietZone(0, MATRIX_SIZE - 9, i, j)
                            || isInAnyFinderPatternQuietZone(MATRIX_SIZE - 9, 0, i, j)) {
                        if (isInMatrixBounds(i, j)) {
                            m[i][j] = false;
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            new FinderPattern().apply(m, 0, 0);
            new FinderPattern().apply(m, 0, 14);
            new FinderPattern().apply(m, 14, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<Integer> allCoordinates = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    int coord = i * size + j;
                    int x = coord / size;
                    int y = coord % size;
                    if (!(isInAnyFinderPatternZone(0, 0, x, y)
                            || isInAnyFinderPatternZone(0, 14, x, y)
                            || isInAnyFinderPatternZone(14, 0, x, y)
                            || isReservedQuietCell(x, y))) {
                        allCoordinates.add(coord);
                    }
                }
            }
            Collections.sort(allCoordinates);

            List<int[]> ordered = new ArrayList<>();
            for (Integer i : allCoordinates) {
                int x = i / size;
                int y = i % size;
                ordered.add(new int[]{x, y});
            }
            return ordered;
        }

        void writeBits(boolean[] bits, boolean[][] m) {
            if (bits.length > DATA_CELL_CAPACITY) {
                throw new IllegalArgumentException("Too much data to encode.");
            }
            int bitIndex = 0;
            for (int[] coordinate : dataCellsOrder(MATRIX_SIZE)) {
                if (bitIndex < bits.length) {
                    m[coordinate[0]][coordinate[1]] = bits[bitIndex++];
                }
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            int bitIndex = 0;
            for (int[] coordinate : dataCellsOrder(MATRIX_SIZE)) {
                if (bitIndex < bits.length) {
                    bits[bitIndex++] = m[coordinate[0]][coordinate[1]];
                }
            }
            return bits;
        }

        private boolean isInAnyFinderPatternZone(int baseX, int baseY, int x, int y) {
            return (baseX <= x && x < baseX + 9) && (baseY <= y && y < baseY + 9);
        }

        private boolean isInAnyFinderPatternQuietZone(int baseX, int baseY, int x, int y) {
            return (baseX - 1 <= x && x < baseX + 10) && (baseY - 1 <= y && y < baseY + 10);
        }

        private boolean isReservedQuietCell(int x, int y) {
            return (x >= 0 && x < 9 && y >= 0 && y < 9)
                || (x >= 0 && x < 9 && y >= MATRIX_SIZE - 9 && y < MATRIX_SIZE)
                || (x >= MATRIX_SIZE - 9 && x < MATRIX_SIZE && y >= 0 && y < 9);
        }

        private boolean isInMatrixBounds(int x, int y) {
            return x >= 0 && y >= 0 && x < MATRIX_SIZE && y < MATRIX_SIZE;
        }
    }

    private static class FinderPattern {
        private static final boolean[][] TEMPLATE = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        void apply(boolean[][] m, int x, int y) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    int mx = x + j;
                    int my = y + i;
                    if (mx >= 0 && mx < MATRIX_SIZE && my >= 0 && my < MATRIX_SIZE) {
                        m[my][mx] = TEMPLATE[i][j];
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int x, int y) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    int mx = x + j;
                    int my = y + i;
                    if (mx >= 0 && mx < MATRIX_SIZE && my >= 0 && my < MATRIX_SIZE) {
                        if (m[my][mx] != TEMPLATE[i][j]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int x, int y) {
            List<int[]> quietCells = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    int mx = x + j;
                    int my = y + i;
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && mx >= 0 && mx < MATRIX_SIZE && my >= 0 && my < MATRIX_SIZE) {
                        quietCells.add(new int[]{my, mx});
                    }
                }
            }
            return quietCells;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean b : row) {
                    sb.append(b ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private final boolean[][] matrix;

        Validator(boolean[][] matrix) {
            this.matrix = matrix;
        }

        boolean isValid() {
            return checkDimensions()
                    && checkFindersAndQuietZones()
                    && checkHeaderAndChecksum();
        }

        boolean checkDimensions() {
            return matrix != null && matrix.length == MATRIX_SIZE && Arrays.stream(matrix).allMatch(row -> row.length == MATRIX_SIZE);
        }

        boolean checkFindersAndQuietZones() {
            if (!new FinderPattern().validate(matrix, 0, 0)) {
                return false;
            }
            if (!new FinderPattern().validate(matrix, 0, 14)) {
                return false;
            }
            if (!new FinderPattern().validate(matrix, 14, 0)) {
                return false;
            }

            Set<String> checkedCells = new HashSet<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    int mx = 0 + j;
                    int my = 0 + i;
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && mx >= 0 && mx < MATRIX_SIZE && my >= 0 && my < MATRIX_SIZE) {
                        checkedCells.add(my + "," + mx);
                    }
                }
            }
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    int mx = 14 + j;
                    int my = 0 + i;
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && mx >= 0 && mx < MATRIX_SIZE && my >= 0 && my < MATRIX_SIZE) {
                        if (!checkedCells.add(my + "," + mx) || !matrix[my][mx]) {
                            return false;
                        }
                    }
                }
            }
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    int mx = 0 + j;
                    int my = 14 + i;
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && mx >= 0 && mx < MATRIX_SIZE && my >= 0 && my < MATRIX_SIZE) {
                        if (!checkedCells.add(my + "," + mx) || !matrix[my][mx]) {
                            return false;
                        }
                    }
                }
            }

            return true;
        }

        boolean checkHeaderAndChecksum() {
            boolean[] bits = new ModuleMatrix().readBits(matrix, 68 + 52 * 8 + 8 * 2);
            byte[] data = new BitEncoder().fromBitsToBytes(bits);

            int expectedLength = Byte.toUnsignedInt(data[0]);
            int expectedChecksum = Byte.toUnsignedInt(data[data.length - 1]);

            if (data.length - 2 != expectedLength) {
                return false;
            }

            int actualChecksum = 0;
            for (int i = 1; i < data.length - 1; i++) {
                actualChecksum += data[i] & 0xFF;
            }
            actualChecksum %= 256;

            return actualChecksum == expectedChecksum;
        }
    }

    private static class Detector {
        private final boolean[][] matrix;

        Detector(boolean[][] matrix) {
            this.matrix = matrix;
        }

        String decode() {
            if (!new Validator(matrix).isValid()) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = new ModuleMatrix().readBits(matrix, 68 + 52 * 8 + 8 * 2);
            byte[] data = new BitEncoder().fromBitsToBytes(bits);

            int length = Byte.toUnsignedInt(data[0]);
            byte[] payload = Arrays.copyOfRange(data, 1, 1 + length);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}