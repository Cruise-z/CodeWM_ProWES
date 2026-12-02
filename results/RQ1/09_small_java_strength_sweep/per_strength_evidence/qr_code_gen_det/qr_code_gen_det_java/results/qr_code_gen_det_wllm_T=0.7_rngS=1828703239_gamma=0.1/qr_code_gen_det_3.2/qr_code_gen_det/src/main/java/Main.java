
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        matrixHelper.writeBits(matrix, bits);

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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no side effects
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = computeChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        private int computeChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            return checksum % 256;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] <<= 1;
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0);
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
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, SIZE - 7);
            pattern.apply(m, SIZE - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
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
            return (row < 7 && col < 7) || (row < 7 && col > SIZE - 8) || (row > SIZE - 8 && col < 7);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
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

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    boolean cell = !(((r == 0 || r == 6) && (c == 0 || c == 6)) ||
                                   ((r == 1 || r == 5) && (c == 1 || c == 5)) ||
                                   ((r == 2 || r == 4) && (c == 2 || c == 4)) ||
                                   (r == 3 && c == 3));
                    m[row + r][col + c] = cell;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    boolean cell = !(((r == 0 || r == 6) && (c == 0 || c == 6)) ||
                                   ((r == 1 || r == 5) && (c == 1 || c == 5)) ||
                                   ((r == 2 || r == 4) && (c == 2 || c == 4)) ||
                                   (r == 3 && c == 3));
                    if (m[row + r][col + c] != cell) {
                        return false;
                    }
                }
            }
            for (int r = -1; r <= 8; r++) {
                for (int c = -1; c <= 8; c++) {
                    if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) continue;
                    if (m[row + r][col + c] != false) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int r = -1; r <= 8; r++) {
                for (int c = -1; c <= 8; c++) {
                    if (r < 0 || r >= SIZE || c < 0 || c >= SIZE) {
                        quietZones.add(new int[]{row + r, col + c});
                    }
                }
            }
            return quietZones;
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
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 0, 0) &&
                   pattern.validate(m, 0, 14) &&
                   pattern.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            boolean[] headerAndChecksumBits = matrixHelper.readBits(m, 16);
            byte[] headerAndChecksum = new BitEncoder().fromBitsToBytes(headerAndChecksumBits);
            int length = headerAndChecksum[0] & 0xFF;
            int expectedChecksum = computeChecksum(Arrays.copyOfRange(headerAndChecksum, 1, length + 1));
            int actualChecksum = headerAndChecksum[length + 1] & 0xFF;
            return expectedChecksum == actualChecksum;
        }

        private int computeChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            return checksum % 256;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixHelper = new ModuleMatrix();
            boolean[] payloadBits = matrixHelper.readBits(m, 156);
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            int length = payloadBytes[0] & 0xFF;
            byte[] payloadData = Arrays.copyOfRange(payloadBytes, 1, length + 1);
            return new String(payloadData, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}