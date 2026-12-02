import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no print statements or external I/O
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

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

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload too large");
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum(payload);
            return packet;
        }

        private byte checksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += b & 0xFF;
            }
            return (byte) (sum % 256);
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= 1 << (7 - j);
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int QUIET_ZONE = 1;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            reserveZone(m, 0, 0);
            reserveZone(m, 0, SIZE - 7);
            reserveZone(m, SIZE - 7, 0);
        }

        private void reserveZone(boolean[][] m, int row, int col) {
            for (int r = row - QUIET_ZONE; r <= row + 7 + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + 7 + QUIET_ZONE; c++) {
                    if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                        m[r][c] = false; // Reserved
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, SIZE - 7);
            finderPattern.apply(m, SIZE - 7, 0);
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
            return isInZone(row, col, 0, 0) || isInZone(row, col, 0, SIZE - 7) || isInZone(row, col, SIZE - 7, 0);
        }

        private boolean isInZone(int row, int col, int zoneRow, int zoneCol) {
            return Math.abs(row - zoneRow) <= 7 + QUIET_ZONE && Math.abs(col - zoneCol) <= 7 + QUIET_ZONE;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            // Outer black square
            fillSquare(m, row, col, SIZE, true);
            // Inner white square
            fillSquare(m, row + 1, col + 1, SIZE - 2, false);
            // Inner black square
            fillSquare(m, row + 2, col + 2, SIZE - 4, true);
            // Center white dot
            m[row + 3][col + 3] = false;
        }

        private void fillSquare(boolean[][] m, int row, int col, int size, boolean value) {
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    m[row + r][col + c] = value;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate outer black square
            if (!validateSquare(m, row, col, SIZE, true)) return false;
            // Validate inner white square
            if (!validateSquare(m, row + 1, col + 1, SIZE - 2, false)) return false;
            // Validate inner black square
            if (!validateSquare(m, row + 2, col + 2, SIZE - 4, true)) return false;
            // Validate center white dot
            if (m[row + 3][col + 3] != false) return false;
            return true;
        }

        private boolean validateSquare(boolean[][] m, int row, int col, int size, boolean value) {
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (m[row + r][col + c] != value) return false;
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE; c++) {
                    if ((r < row || r > row + SIZE) || (c < col || c > col + SIZE)) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    sb.append(m[r][c] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            if (!finderPattern.validate(m, 0, 0)) return false;
            if (!finderPattern.validate(m, 0, 21 - 7)) return false;
            if (!finderPattern.validate(m, 21 - 7, 0)) return false;
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, 21 * 21);
            BitEncoder bitEncoder = new BitEncoder();
            byte[] packet = bitEncoder.fromBitsToBytes(bits);

            if (packet.length < 2) {
                return false;
            }
            int expectedLength = packet[0] & 0xFF;
            if (packet.length < expectedLength + 2) {
                return false;
            }
            byte[] payload = new byte[expectedLength];
            System.arraycopy(packet, 1, payload, 0, expectedLength);
            byte expectedChecksum = packet[packet.length - 1];
            byte actualChecksum = bitEncoder.checksum(payload);
            return expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, 21 * 21);
            BitEncoder bitEncoder = new BitEncoder();
            byte[] packet = bitEncoder.fromBitsToBytes(bits);

            if (packet.length < 2) {
                throw new IllegalArgumentException("Invalid packet");
            }
            int payloadLength = packet[0] & 0xFF;
            if (packet.length < payloadLength + 2) {
                throw new IllegalArgumentException("Invalid payload length");
            }
            byte[] payload = new byte[payloadLength];
            System.arraycopy(packet, 1, payload, 0, payloadLength);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }

        private boolean validate(boolean[][] m) {
            Validator validator = new Validator();
            return validator.isValid(m);
        }
    }
}