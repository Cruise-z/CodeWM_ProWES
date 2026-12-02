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

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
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
        public static final int MATRIX_SIZE = 21;

        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                Arrays.fill(row, false);
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row < 7; row++) {
                for (int col = 0; col < 7; col++) {
                    m[row][col] = true; // Top-left finder
                    m[row][MATRIX_SIZE - 7 + col] = true; // Top-right finder
                    m[MATRIX_SIZE - 7 + row][col] = true; // Bottom-left finder
                }
            }

            // Reserve quiet zones
            for (int qz = -1; qz <= 7; qz++) {
                for (int r = 0; r < 9; r++) {
                    if (r >= 0 && r < 7) {
                        m[r][qz] = true; // Top-left quiet zone
                        m[qz][r] = true;
                        m[r][MATRIX_SIZE - 7 + qz] = true; // Top-right quiet zone
                        m[qz][MATRIX_SIZE - 7 + r] = true;
                        m[MATRIX_SIZE - 7 + r][qz] = true; // Bottom-left quiet zone
                        m[MATRIX_SIZE - 7 + qz][r] = true;
                    } else {
                        m[r][qz] = false; // Top-left quiet zone
                        m[qz][r] = false;
                        m[r][MATRIX_SIZE - 7 + qz] = false; // Top-right quiet zone
                        m[qz][MATRIX_SIZE - 7 + r] = false;
                        m[MATRIX_SIZE - 7 + r][qz] = false; // Bottom-left quiet zone
                        m[MATRIX_SIZE - 7 + qz][r] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0); // Top-left
            fp.apply(m, 0, MATRIX_SIZE - 7); // Top-right
            fp.apply(m, MATRIX_SIZE - 7, 0); // Bottom-left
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

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            return (row < 7 && col < 7) || // Top-left
                   (row < 7 && col > MATRIX_SIZE - 8) || // Top-right
                   (row > MATRIX_SIZE - 8 && col < 7); // Bottom-left
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    boolean isBlack = (r == 0 || r == 6 || c == 0 || c == 6) ||
                                      (r == 1 || r == 5 || c == 1 || c == 5) ||
                                      (r == 2 || r == 4 || c == 2 || c == 4) ||
                                      (r == 3 && c == 3);
                    m[row + r][col + c] = isBlack;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    boolean expected = (r == 0 || r == 6 || c == 0 || c == 6) ||
                                        (r == 1 || r == 5 || c == 1 || c == 5) ||
                                        (r == 2 || r == 4 || c == 2 || c == 4) ||
                                        (r == 3 && c == 3);
                    if (m[row + r][col + c] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if ((r < 0 || r > 6 || c < 0 || c > 6) && r >= -1 && r <= 7 && c >= -1 && c <= 7) {
                        quietZone.add(new int[]{row + r, col + c});
                    }
                }
            }
            return quietZone;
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
            return m.length == ModuleMatrix.MATRIX_SIZE &&
                   Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
                   fp.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 192); // Up to 24 bytes (192 bits)
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            if (length > 22) {
                return false;
            }

            int calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += bytes[i] & 0xFF;
            }
            calculatedChecksum %= 256;

            int receivedChecksum = bytes[length + 1] & 0xFF;
            return calculatedChecksum == receivedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix matrixHelper = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixHelper.readBits(m, 192); // Up to 24 bytes (192 bits)
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}