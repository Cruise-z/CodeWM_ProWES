import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_PATTERN_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedAscii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No IO operations, just ensuring the flow works
        assert isValid;
        assert fixturePayload.equals(detectedPayload);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix(MATRIX_SIZE);

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix();
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        if (bits.length > moduleMatrix.dataCellsOrder().size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
        }

        moduleMatrix.writeBits(bits);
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
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        return detector.decode(matrix);
    }

    static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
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
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length must be multiple of 8");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        private final int size;
        private boolean[][] matrix;

        ModuleMatrix(int size) {
            this.size = size;
        }

        boolean[][] newMatrix() {
            matrix = new boolean[size][size];
            return matrix;
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (i == 1 && j == 1) continue; // skip center
                    for (int k = 0; k < FINDER_PATTERN_SIZE; k++) {
                        for (int l = 0; l < FINDER_PATTERN_SIZE; l++) {
                            int row = i * (size - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE) + k;
                            int col = j * (size - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE) + l;
                            if (row >= 0 && row < size && col >= 0 && col < size) {
                                m[row][col] = true; // reserve as placeholder
                            }
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (i == 1 && j == 1) continue; // skip center
                    int row = i * (size - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE);
                    int col = j * (size - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE);
                    finderPattern.apply(m, row, col);
                }
            }
        }

        List<int[]> dataCellsOrder() {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[] bits) {
            List<int[]> order = dataCellsOrder();
            for (int i = 0; i < bits.length; i++) {
                int[] position = order.get(i);
                matrix[position[0]][position[1]] = bits[i];
            }
        }

        boolean[] readBits(int bitCount) {
            List<int[]> order = dataCellsOrder();
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] position = order.get(i);
                bits[i] = matrix[position[0]][position[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            return isWithinFinderPattern(row, col) || isWithinQuietZone(row, col);
        }

        private boolean isWithinFinderPattern(int row, int col) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (i == 1 && j == 1) continue; // skip center
                    int topLeftRow = i * (size - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE);
                    int topLeftCol = j * (size - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE);
                    if (row >= topLeftRow && row < topLeftRow + FINDER_PATTERN_SIZE &&
                        col >= topLeftCol && col < topLeftCol + FINDER_PATTERN_SIZE) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean isWithinQuietZone(int row, int col) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (i == 1 && j == 1) continue; // skip center
                    int topLeftRow = i * (size - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE) - QUIET_ZONE_SIZE;
                    int topLeftCol = j * (size - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE) - QUIET_ZONE_SIZE;
                    if (row >= topLeftRow && row < topLeftRow + FINDER_PATTERN_SIZE + 2 * QUIET_ZONE_SIZE &&
                        col >= topLeftCol && col < topLeftCol + FINDER_PATTERN_SIZE + 2 * QUIET_ZONE_SIZE) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < FINDER_PATTERN_SIZE; i++) {
                for (int j = 0; j < FINDER_PATTERN_SIZE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        boolean isOuter = (i == 0 || i == FINDER_PATTERN_SIZE - 1 || j == 0 || j == FINDER_PATTERN_SIZE - 1);
                        boolean isInner = (i >= 2 && i <= 4 && j >= 2 && j <= 4);
                        boolean isCore = (i == 3 && j == 3);
                        boolean isCenter = (i == 3 && j == 3);

                        if (isOuter || isCore) {
                            m[r][c] = true;
                        } else if (isInner) {
                            m[r][c] = false;
                        } else if (isCenter) {
                            m[r][c] = true;
                        }
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            FinderPattern expected = new FinderPattern();
            boolean[][] expectedPattern = new boolean[FINDER_PATTERN_SIZE][FINDER_PATTERN_SIZE];
            expected.apply(expectedPattern, 0, 0);

            for (int i = 0; i < FINDER_PATTERN_SIZE; i++) {
                for (int j = 0; j < FINDER_PATTERN_SIZE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        if (m[r][c] != expectedPattern[i][j]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -QUIET_ZONE_SIZE; i < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
                for (int j = -QUIET_ZONE_SIZE; j < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        if (i < 0 || i >= FINDER_PATTERN_SIZE || j < 0 || j >= FINDER_PATTERN_SIZE) {
                            quietZone.add(new int[]{r, c});
                        }
                    }
                }
            }
            return quietZone;
        }
    }

    static class Renderer {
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

    static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (i == 1 && j == 1) continue; // skip center
                    int row = i * (MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE);
                    int col = j * (MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE);
                    if (!finderPattern.validate(m, row, col)) {
                        return false;
                    }
                    for (int[] qzCell : finderPattern.quietZoneCells(row, col)) {
                        if (m[qzCell[0]][qzCell[1]]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix(MATRIX_SIZE);
            boolean[] bits = moduleMatrix.readBits(MATRIX_SIZE * MATRIX_SIZE);
            BitEncoder bitEncoder = new BitEncoder();

            byte[] packet = bitEncoder.fromBitsToBytes(bits);
            if (packet.length < 2) {
                return false;
            }
            byte length = packet[0];
            byte checksum = packet[packet.length - 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i < packet.length - 1; i++) {
                calculatedChecksum += packet[i];
            }
            calculatedChecksum %= 256;

            return length == packet.length - 2 && checksum == calculatedChecksum;
        }
    }

    static class Detector {
        String decode(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix(MATRIX_SIZE);
            boolean[] bits = moduleMatrix.readBits(MATRIX_SIZE * MATRIX_SIZE);
            BitEncoder bitEncoder = new BitEncoder();

            byte[] packet = bitEncoder.fromBitsToBytes(bits);
            byte length = packet[0];
            byte[] payload = new byte[length];
            System.arraycopy(packet, 1, payload, 0, length);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}