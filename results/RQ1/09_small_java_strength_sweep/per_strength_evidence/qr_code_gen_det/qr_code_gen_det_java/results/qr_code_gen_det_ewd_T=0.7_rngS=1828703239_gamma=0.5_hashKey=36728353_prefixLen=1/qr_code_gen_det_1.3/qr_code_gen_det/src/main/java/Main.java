import java.util.ArrayList;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_PATTERN_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;
    private static final int HEADER_LENGTH_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    public static boolean[][] encodeToMatrix(String payload) {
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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > (MATRIX_SIZE * MATRIX_SIZE) / 8 - HEADER_LENGTH_SIZE - CHECKSUM_SIZE) {
                throw new IllegalArgumentException("Payload overflow");
            }
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum = (byte) (checksum % 256);

            byte[] packet = new byte[payload.length + HEADER_LENGTH_SIZE + CHECKSUM_SIZE];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, HEADER_LENGTH_SIZE, payload.length);
            packet[packet.length - 1] = checksum;

            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i + j]) {
                        b |= 1 << (7 - j);
                    }
                }
                bytes[i / 8] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
                for (int j = 0; j < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                    if (i < FINDER_PATTERN_SIZE && j < FINDER_PATTERN_SIZE) continue;
                    m[i][j] = false;
                }
            }
            for (int i = 0; i < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
                for (int j = MATRIX_SIZE - (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE); j < MATRIX_SIZE; j++) {
                    if (i < FINDER_PATTERN_SIZE && j >= MATRIX_SIZE - FINDER_PATTERN_SIZE) continue;
                    m[i][j] = false;
                }
            }
            for (int i = MATRIX_SIZE - (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE); i < MATRIX_SIZE; i++) {
                for (int j = 0; j < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                    if (i >= MATRIX_SIZE - FINDER_PATTERN_SIZE && j < FINDER_PATTERN_SIZE) continue;
                    m[i][j] = false;
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            new FinderPattern().apply(m, 0, 0);
            new FinderPattern().apply(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE);
            new FinderPattern().apply(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j)) {
                        cells.add(new int[]{i, j});
                    }
                }
            }
            return cells;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bitCount; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            // Check for finder patterns and quiet zones
            return (row < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE && col < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE) ||
                   (row < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE && col >= MATRIX_SIZE - (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) ||
                   (row >= MATRIX_SIZE - (FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE) && col < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE);
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            // Outer black border
            for (int i = row; i < row + FINDER_PATTERN_SIZE; i++) {
                for (int j = col; j < col + FINDER_PATTERN_SIZE; j++) {
                    m[i][j] = (i - row) % 2 == 0 || (j - col) % 2 == 0;
                }
            }
            // Inner white ring
            for (int i = row + 1; i < row + FINDER_PATTERN_SIZE - 1; i++) {
                for (int j = col + 1; j < col + FINDER_PATTERN_SIZE - 1; j++) {
                    m[i][j] = false;
                }
            }
            // Black core
            for (int i = row + 2; i < row + FINDER_PATTERN_SIZE - 2; i++) {
                for (int j = col + 2; j < col + FINDER_PATTERN_SIZE - 2; j++) {
                    m[i][j] = true;
                }
            }
            // White center
            m[row + 3][col + 3] = false;
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 finder pattern starting at (row, col)
            for (int i = row; i < row + FINDER_PATTERN_SIZE; i++) {
                for (int j = col; j < col + FINDER_PATTERN_SIZE; j++) {
                    boolean expected = (i - row) % 2 == 0 || (j - col) % 2 == 0;
                    if (m[i][j] != expected) return false;
                }
            }
            // Validate the inner white ring
            for (int i = row + 1; i < row + FINDER_PATTERN_SIZE - 1; i++) {
                for (int j = col + 1; j < col + FINDER_PATTERN_SIZE - 1; j++) {
                    if (m[i][j]) return false;
                }
            }
            // Validate the black core
            for (int i = row + 2; i < row + FINDER_PATTERN_SIZE - 2; i++) {
                for (int j = col + 2; j < col + FINDER_PATTERN_SIZE - 2; j++) {
                    if (!m[i][j]) return false;
                }
            }
            // Validate the white center
            if (m[row + 3][col + 3]) return false;
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = row - QUIET_ZONE_SIZE; i < row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
                for (int j = col - QUIET_ZONE_SIZE; j < col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                    if (i < row || i >= row + FINDER_PATTERN_SIZE || j < col || j >= col + FINDER_PATTERN_SIZE) {
                        cells.add(new int[]{i, j});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            return new FinderPattern().validate(m, 0, 0) &&
                   new FinderPattern().validate(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE) &&
                   new FinderPattern().validate(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new ModuleMatrix().readBits(m, HEADER_LENGTH_SIZE * 8 + CHECKSUM_SIZE * 8 + cells.size() * 8);

            byte length = 0;
            for (int i = 0; i < HEADER_LENGTH_SIZE * 8; i++) {
                if (bits[i]) {
                    length |= 1 << (HEADER_LENGTH_SIZE * 8 - i - 1);
                }
            }

            byte checksum = 0;
            for (int i = HEADER_LENGTH_SIZE * 8; i < (HEADER_LENGTH_SIZE + CHECKSUM_SIZE) * 8; i++) {
                if (bits[i]) {
                    checksum |= 1 << ((HEADER_LENGTH_SIZE + CHECKSUM_SIZE) * 8 - i - 1);
                }
            }

            byte[] payloadBytes = new byte[length];
            for (int i = 0; i < length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[(HEADER_LENGTH_SIZE + CHECKSUM_SIZE) * 8 + i * 8 + j]) {
                        payloadBytes[i] |= 1 << (7 - j);
                    }
                }
            }

            byte calculatedChecksum = 0;
            for (byte b : payloadBytes) {
                calculatedChecksum += b;
            }
            calculatedChecksum = (byte) (calculatedChecksum % 256);

            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> cells = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new ModuleMatrix().readBits(m, cells.size() * 8);

            byte length = 0;
            for (int i = 0; i < HEADER_LENGTH_SIZE * 8; i++) {
                if (bits[i]) {
                    length |= 1 << (HEADER_LENGTH_SIZE * 8 - i - 1);
                }
            }

            byte[] payloadBytes = new byte[length];
            for (int i = 0; i < length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[(HEADER_LENGTH_SIZE + CHECKSUM_SIZE) * 8 + i * 8 + j]) {
                        payloadBytes[i] |= 1 << (7 - j);
                    }
                }
            }

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}