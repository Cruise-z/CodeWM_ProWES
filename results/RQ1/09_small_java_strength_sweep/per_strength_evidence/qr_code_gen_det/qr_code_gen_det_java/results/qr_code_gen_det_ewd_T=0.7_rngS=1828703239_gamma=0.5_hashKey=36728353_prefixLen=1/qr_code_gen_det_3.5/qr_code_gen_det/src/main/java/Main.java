import java.util.ArrayList;
import java.util.List;

## src/main/java/Main.java
public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final byte MAX_PAYLOAD_SIZE = 17;
    private static final byte FINDER_PATTERN_SIZE = 7;
    private static final byte QUIET_ZONE_SIZE = 1;
    private static final String TEST_PAYLOAD = "HELLO";

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > MAX_PAYLOAD_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum capacity");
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
        return new Detector().decode(matrix);
    }

    public static void main(String[] args) {
        boolean[][] matrix = encodeToMatrix(TEST_PAYLOAD);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload;

        try {
            detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            detectedPayload = null;
        }

        // No output or external I/O
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum = (byte) (checksum % 256);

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
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length / 8; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + (7 - j)]) {
                        b |= (1 << j);
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                for (int j = 0; j < matrix.length; j++) {
                    row[j] = false;
                }
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row <= MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE; row++) {
                for (int col = 0; col <= MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE; col++) {
                    if ((row == 0 && col == 0) ||
                        (row == 0 && col == MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE) ||
                        (row == MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE && col == 0)) {
                        reserveZone(m, row, col, FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE);
                    }
                }
            }
        }

        private void reserveZone(boolean[][] m, int startRow, int startCol, int size) {
            for (int row = startRow; row < startRow + size; row++) {
                for (int col = startCol; col < startCol + size; col++) {
                    m[row][col] = true; // Reserve the zone by setting to true
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            for (int row = 0; row <= MATRIX_SIZE - FINDER_PATTERN_SIZE; row++) {
                for (int col = 0; col <= MATRIX_SIZE - FINDER_PATTERN_SIZE; col++) {
                    if ((row == 0 && col == 0) ||
                        (row == 0 && col == MATRIX_SIZE - FINDER_PATTERN_SIZE) ||
                        (row == MATRIX_SIZE - FINDER_PATTERN_SIZE && col == 0)) {
                        pattern.apply(m, row, col);
                    }
                }
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(cell(row, col))) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        private boolean isReserved(int cellIndex) {
            // Check if the index corresponds to any reserved cells for finders and quiet zones
            // For simplicity, assume the index is linearized row-major order
            // Implement based on exact positions
            // Example: Check if the index is in one of the reserved finder or quiet zone cells
            // Detailed implementation needed
            // Placeholder for illustration purposes
            return (cellIndex < 36 || (cellIndex > 36 + (MATRIX_SIZE - FINDER_PATTERN_SIZE) * MATRIX_SIZE && cellIndex < 36 + (MATRIX_SIZE - FINDER_PATTERN_SIZE) * MATRIX_SIZE + 36));
        }

        private int cell(int row, int col) {
            // Linearize the 2D index to 1D index
            // Placeholder for illustration purposes
            // Detailed implementation needed
            // Placeholder for illustration purposes
            return row * MATRIX_SIZE + col;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bits.length) {
                throw new IllegalArgumentException("Payload exceeds available cells");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = cells.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bitCount) {
                throw new IllegalArgumentException("Request exceeds available cells");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = cells.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // 7x7 outer black border
            for (int r = row; r < row + FINDER_PATTERN_SIZE; r++) {
                for (int c = col; c < col + FINDER_PATTERN_SIZE; c++) {
                    m[r][c] = true; // Outer border is black (true)
                }
            }
            // 5x5 inner white ring
            for (int r = row + 1; r < row + FINDER_PATTERN_SIZE - 1; r++) {
                for (int c = col + 1; c < col + FINDER_PATTERN_SIZE - 1; c++) {
                    m[r][c] = false; // Inner ring is white (false)
                }
            }
            // 3x3 black core
            for (int r = row + 2; r < row + FINDER_PATTERN_SIZE - 2; r++) {
                for (int c = col + 2; c < col + FINDER_PATTERN_SIZE - 2; c++) {
                    m[r][c] = true; // Core is black (true)
                }
            }
            // 1x1 white center
            m[row + 3][col + 3] = false;
            // Reserve quiet zone
            for (int r = row - QUIET_ZONE_SIZE; r <= row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = col - QUIET_ZONE_SIZE; c <= col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) continue; // Ensure within bounds
                    if (r < row || r >= row + FINDER_PATTERN_SIZE || c < col || c >= col + FINDER_PATTERN_SIZE) {
                        m[r][c] = false; // Quiet zone is white (false)
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 pattern matches the predefined template
            // Placeholder for illustration purposes
            // Detailed implementation needed
            // Placeholder for illustration purposes
            for (int r = row; r < row + FINDER_PATTERN_SIZE; r++) {
                for (int c = col; c < col + FINDER_PATTERN_SIZE; c++) {
                    boolean expected;
                    if (r < row + 1 || r >= row + FINDER_PATTERN_SIZE - 1 || c < col + 1 || c >= col + FINDER_PATTERN_SIZE - 1) {
                        expected = true; // Outer border should be black (true)
                    } else if (r < row + 3 || r >= row + FINDER_PATTERN_SIZE - 3 || c < col + 3 || c >= col + FINDER_PATTERN_SIZE - 3) {
                        expected = false; // Inner ring should be white (false)
                    } else if (r < row + 5 || r >= row + FINDER_PATTERN_SIZE - 5 || c < col + 5 || c >= col + FINDER_PATTERN_SIZE - 5) {
                        expected = true; // Core should be black (true)
                    } else {
                        expected = false; // Center should be white (false)
                    }
                    if (m[r][c] != expected) return false;
                }
            }
            // Validate quiet zone is all white (false)
            for (int r = row - QUIET_ZONE_SIZE; r <= row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = col - QUIET_ZONE_SIZE; c <= col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) continue; // Ensure within bounds
                    if (r < row || r >= row + FINDER_PATTERN_SIZE || c < col || c >= col + FINDER_PATTERN_SIZE) {
                        if (m[r][c] != false) return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - QUIET_ZONE_SIZE; r <= row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; r++) {
                for (int c = col - QUIET_ZONE_SIZE; c <= col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) continue; // Ensure within bounds
                    if (r < row || r >= row + FINDER_PATTERN_SIZE || c < col || c >= col + FINDER_PATTERN_SIZE) {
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
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    if (m[row][col]) {
                        sb.append('#');
                    } else {
                        sb.append('.');
                    }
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

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            for (int row = 0; row <= MATRIX_SIZE - FINDER_PATTERN_SIZE; row++) {
                for (int col = 0; col <= MATRIX_SIZE - FINDER_PATTERN_SIZE; col++) {
                    if ((row == 0 && col == 0) ||
                        (row == 0 && col == MATRIX_SIZE - FINDER_PATTERN_SIZE) ||
                        (row == MATRIX_SIZE - FINDER_PATTERN_SIZE && col == 0)) {
                        if (!pattern.validate(m, row, col)) return false;
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> cells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < 8 + moduleMatrix.dataCellsOrder(MATRIX_SIZE).get(7) + 8 + moduleMatrix.dataCellsOrder(MATRIX_SIZE).get(8)) {
                throw new IllegalArgumentException("Payload exceeds available cells");
            }
            boolean[] header = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] pos = cells.get(i);
                header[i] = m[pos[0]][pos[1]];
            }
            byte length = new BitEncoder().fromBitsToBytes(header)[0];

            if (length > MAX_PAYLOAD_SIZE) return false;

            boolean[] payloadBits = new boolean[length * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] pos = cells.get(8 + i);
                payloadBits[i] = m[pos[0]][pos[1]];
            }
            byte checksum = new BitEncoder().fromBitsToBytes(moduleMatrix.readBits(m, moduleMatrix.dataCellsOrder(MATRIX_SIZE).get(7) + 8 + moduleMatrix.dataCellsOrder(MATRIX_SIZE).get(8)))[0];

            byte actualChecksum = 0;
            for (int i = 0; i < payloadBits.length / 8; i++) {
                byte b = new BitEncoder().fromBitsToBytes(moduleMatrix.readBits(m, moduleMatrix.dataCellsOrder(MATRIX_SIZE).get(7) + 8 + moduleMatrix.dataCellsOrder(MATRIX_SIZE).get(8 + i * 8)))[0];
                actualChecksum += b;
            }
            actualChecksum = (byte) (actualChecksum % 256);

            return checksum == actualChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Matrix is invalid");
            }

            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> cells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            boolean[] header = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] pos = cells.get(i);
                header[i] = m[pos[0]][pos[1]];
            }
            byte length = new BitEncoder().fromBitsToBytes(header)[0];

            if (length > MAX_PAYLOAD_SIZE) throw new IllegalArgumentException("Payload exceeds maximum capacity");

            boolean[] payloadBits = new boolean[length * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] pos = cells.get(8 + i);
                payloadBits[i] = m[pos[0]][pos[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}