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
                    if (!isReservedCell(row, col)) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        private boolean isReservedCell(int row, int col) {
            // Check if the cell is part of any reserved area
            for (int rOffset = 0; rOffset <= MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE; rOffset++) {
                for (int cOffset = 0; cOffset <= MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE; cOffset++) {
                    if (((rOffset == 0 && cOffset == 0) ||
                         (rOffset == 0 && cOffset == MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE) ||
                         (rOffset == MATRIX_SIZE - FINDER_PATTERN_SIZE -QUIET_ZONE_SIZE && cOffset == 0))
                        && col >= cOffset && col < cOffset + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE &&
                           row >= rOffset && row < rOffset + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bits.length) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = cells.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bitCount) {
                throw new IllegalArgumentException("Request exceeds matrix capacity");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bits.length; i++) {
                int[] coord = cells.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // Outer black border of 7x7
            for (int rOffset = 0; rOffset < FINDER_PATTERN_SIZE; rOffset++) {
                for (int cOffset = 0; cOffset < FINDER_PATTERN_SIZE; cOffset++) {
                    m[row + rOffset][col + cOffset] = true;
                }
            }
            // Inner white ring of 5x5
            for (int rOffset = 1; rOffset < FINDER_PATTERN_SIZE - 1; rOffset++) {
                for (int cOffset = 1; cOffset < FINDER_PATTERN_SIZE - 1; cOffset++) {
                    m[row + rOffset][col + cOffset] = false;
                }
            }
            // Inner black core of 3x3
            for (int rOffset = 2; rOffset < FINDER_PATTERN_SIZE - 2; rOffset++) {
                for (int cOffset = 2; cOffset < FINDER_PATTERN_SIZE - 2; cOffset++) {
                    m[row + rOffset][col + cOffset] = true;
                }
            }
            // White center
            m[row + 3][col + 3] = false;
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 outer black border
            for (int rOffset = 0; rOffset < FINDER_PATTERN_SIZE; rOffset++) {
                for (int cOffset = 0; cOffset < FINDER_PATTERN_SIZE; cOffset++) {
                    if (!m[row + rOffset][col + cOffset]) return false;
                }
            }
            // Validate 5x5 inner white ring
            for (int rOffset = 1; rOffset < FINDER_PATTERN_SIZE - 1; rOffset++) {
                for (int cOffset = 1; cOffset < FINDER_PATTERN_SIZE - 1; cOffset++) {
                    if (m[row + rOffset][col + cOffset]) return false;
                }
            }
            // Validate 3x3 inner black core
            for (int rOffset = 2; rOffset < FINDER_PATTERN_SIZE - 2; rOffset++) {
                for (int cOffset = 2; cOffset < FINDER_PATTERN_SIZE - 2; cOffset++) {
                    if (!m[row + rOffset][col + cOffset]) return false;
                }
            }
            // Validate white center
            if (m[row + 3][col + 3]) return false;

            // Validate 1-cell quiet zone
            for (int qRow = row - QUIET_ZONE_SIZE; qRow <= row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qRow++) {
                for (int qCol = col - QUIET_ZONE_SIZE; qCol <= col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qCol++) {
                    if (qRow < 0 || qRow >= MATRIX_SIZE || qCol < 0 || qCol >= MATRIX_SIZE) continue;
                    if (qRow < row || qRow >= row + FINDER_PATTERN_SIZE ||
                            qCol < col || qCol >= col + FINDER_PATTERN_SIZE) {
                        if (m[qRow][qCol]) return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int qRow = row - QUIET_ZONE_SIZE; qRow <= row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qRow++) {
                for (int qCol = col - QUIET_ZONE_SIZE; qCol <= col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qCol++) {
                    if (qRow < row || qRow >= row + FINDER_PATTERN_SIZE ||
                            qCol < col || qCol >= col + FINDER_PATTERN_SIZE) {
                        cells.add(new int[]{qRow, qCol});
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
                for (int col = 0; col < m[0].length; col++) {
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
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            for (int row = 0; row <= MATRIX_SIZE - FINDER_PATTERN_SIZE; row++) {
                for (int col = 0; col <= MATRIX_SIZE - FINDER_PATTERN_SIZE; col++) {
                    if (((row == 0 && col == 0) ||
                         (row == 0 && col == MATRIX_SIZE - FINDER_PATTERN_SIZE) ||
                         (row == MATRIX_SIZE - FINDER_PATTERN_SIZE && col == 0))) {
                        if (!pattern.validate(m, row, col)) return false;
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < 9) return false;

            // Extract header and checksum
            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = cells.get(i);
                headerBits[i] = m[coord[0]][coord[1]];
            }
            byte length = new BitEncoder().fromBitsToBytes(headerBits)[0];

            // Validate payload size against header
            if (length < 0 || length > MAX_PAYLOAD_SIZE) return false;

            // Validate checksum
            List<byte[]> bytesList = new ArrayList<>();
            for (int i = 8; i < length * 8 + 8; i++) {
                int[] coord = cells.get(i);
                bytesList.add(new byte[]{(byte) (m[coord[0]][coord[1]] ? 1 : 0)});
            }
            byte[] payloadBytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bytesList.get(i * 8 + j)[0] == 1) {
                        b |= (1 << j);
                    }
                }
                payloadBytes[i] = b;
            }

            // Checksum validation
            boolean[] checksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = cells.get(length * 8 + 8 + i);
                checksumBits[i] = m[coord[0]][coord[1]];
            }
            byte checksum = new BitEncoder().fromBitsToBytes(checksumBits)[0];
            byte expectedChecksum = 0;
            for (byte b : payloadBytes) {
                expectedChecksum += b;
            }
            expectedChecksum = (byte) (expectedChecksum % 256);

            return checksum == expectedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Matrix is invalid");
            }

            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < 9) return "";

            // Extract header
            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = cells.get(i);
                headerBits[i] = m[coord[0]][coord[1]];
            }
            byte length = new BitEncoder().fromBitsToBytes(headerBits)[0];

            // Validate payload size against header
            if (length < 0 || length > MAX_PAYLOAD_SIZE) throw new IllegalArgumentException("Invalid payload size");

            // Extract payload bits
            List<byte[]> bytesList = new ArrayList<>();
            for (int i = 8; i < length * 8 + 8; i++) {
                int[] coord = cells.get(i);
                bytesList.add(new byte[]{(byte) (m[coord[0]][coord[1]] ? 1 : 0)});
            }
            byte[] payloadBytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bytesList.get(i * 8 + j)[0] == 1) {
                        b |= (1 << j);
                    }
                }
                payloadBytes[i] = b;
            }

            // Checksum validation
            boolean[] checksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = cells.get(length * 8 + 8 + i);
                checksumBits[i] = m[coord[0]][coord[1]];
            }
            byte checksum = new BitEncoder().fromBitsToBytes(checksumBits)[0];
            byte expectedChecksum = 0;
            for (byte b : payloadBytes) {
                expectedChecksum += b;
            }
            expectedChecksum = (byte) (expectedChecksum % 256);

            if (checksum != expectedChecksum) throw new IllegalArgumentException("Checksum mismatch");

            // Convert payload bytes to string
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}