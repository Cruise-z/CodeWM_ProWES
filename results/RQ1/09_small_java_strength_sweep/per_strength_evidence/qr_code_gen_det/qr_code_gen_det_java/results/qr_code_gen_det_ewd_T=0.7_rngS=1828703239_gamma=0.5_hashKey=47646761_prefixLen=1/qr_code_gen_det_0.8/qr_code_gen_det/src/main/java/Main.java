import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        matrixHelper.writeBits(matrix, bits);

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
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 253) {
                throw new IllegalArgumentException("Payload too large");
            }
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] & (1 << (7 - j))) != 0);
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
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
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;
                    m[i][SIZE - 7 + j] = true;
                    m[SIZE - 7 + i][j] = true;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, SIZE - 7);
            fp.apply(m, SIZE - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        private boolean isReserved(int row, int col) {
            // Reserved cells include finder patterns and quiet zones
            return (row < 7 && col < 7) || // Top-left
                   (row < 7 && col > SIZE - 8) || // Top-right
                   (row > SIZE - 8 && col < 7); // Bottom-left
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Not enough space for data");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        if (i == -QUIET_ZONE || i == SIZE + QUIET_ZONE ||
                            j == -QUIET_ZONE || j == SIZE + QUIET_ZONE) {
                            m[r][c] = false;
                        } else if (i == 0 || i == SIZE - 1 ||
                                   j == 0 || j == SIZE - 1) {
                            m[r][c] = true;
                        } else if (i == 1 || i == SIZE - 2 ||
                                   j == 1 || j == SIZE - 2) {
                            m[r][c] = false;
                        } else {
                            m[r][c] = true;
                        }
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 pattern including quiet zone
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        if (i == -QUIET_ZONE || i == SIZE + QUIET_ZONE ||
                            j == -QUIET_ZONE || j == SIZE + QUIET_ZONE) {
                            if (m[r][c]) {
                                return false;
                            }
                        } else if (i == 0 || i == SIZE - 1 ||
                                   j == 0 || j == SIZE - 1) {
                            if (!m[r][c]) {
                                return false;
                            }
                        } else if (i == 1 || i == SIZE - 2 ||
                                   j == 1 || j == SIZE - 2) {
                            if (m[r][c]) {
                                return false;
                            }
                        } else {
                            if (!m[r][c]) {
                                return false;
                            }
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietCells = new ArrayList<>();
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE) {
                        if (i == -QUIET_ZONE || i == SIZE + QUIET_ZONE ||
                            j == -QUIET_ZONE || j == SIZE + QUIET_ZONE) {
                            quietCells.add(new int[]{r, c});
                        }
                    }
                }
            }
            return quietCells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
                }
                sb.append('\n');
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
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, 21 - 7) &&
                   fp.validate(m, 21 - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 21 * 21);
            byte[] bytes = be.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte length = bytes[0];
            byte checksum = bytes[length + 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += bytes[i];
            }
            return length == bytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 21 * 21);
            byte[] bytes = be.fromBitsToBytes(bits);
            int length = bytes[0];
            byte[] payload = Arrays.copyOfRange(bytes, 1, 1 + length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}