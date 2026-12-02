import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        try {
            String payload = "HELLO";
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);

            // Ensure everything works as expected
            if (!isValid || !detectedPayload.equals(payload)) {
                throw new IllegalStateException("Encoding or validation failed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] packet = bitEncoder.buildPacket(bitEncoder.utf8Bytes(payload));
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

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

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload too large.");
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = calculateChecksum(payload);
            return packet;
        }

        private byte calculateChecksum(byte[] data) {
            byte checksum = 0;
            for (byte b : data) {
                checksum += b;
            }
            return checksum;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + j] ? 1 : 0));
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
            for (int x = 0; x < 7; x++) {
                for (int y = 0; y < 7; y++) {
                    m[y][x] = true;
                    m[y][m.length - 7 + x] = true;
                    m[m.length - 7 + y][x] = true;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(x, y)) {
                        cells.add(new int[]{y, x});
                    }
                }
            }
            return cells;
        }

        private boolean isReserved(int x, int y) {
            return (x < 8 && y < 8) ||
                   (x > size - 8 && y < 8) ||
                   (x < 8 && y > size - 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Too many bits for matrix.");
            }
            for (int i = 0; i < bits.length; i++) {
                m[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bitCount > cells.size()) {
                throw new IllegalArgumentException("Too many bits requested.");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[cells.get(i)[0]][cells.get(i)[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int y = row; y < row + 7; y++) {
                for (int x = col; x < col + 7; x++) {
                    int dx = Math.abs(x - col - 3);
                    int dy = Math.abs(y - row - 3);
                    m[y][x] = (dx + dy) % 2 == 0;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = row; y < row + 7; y++) {
                for (int x = col; x < col + 7; x++) {
                    int dx = Math.abs(x - col - 3);
                    int dy = Math.abs(y - row - 3);
                    if (m[y][x] != ((dx + dy) % 2 == 0)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int y = row - 1; y < row + 8; y++) {
                for (int x = col - 1; x < col + 8; x++) {
                    if ((y < row || y > row + 6 || x < col || x > col + 6) && y >= 0 && y < 21 && x >= 0 && x < 21) {
                        cells.add(new int[]{y, x});
                    }
                }
            }
            return cells;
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
                   fp.validate(m, 0, m.length - 7) &&
                   fp.validate(m, m.length - 7, 0) &&
                   checkQuietZone(m, 0, 0) &&
                   checkQuietZone(m, 0, m.length - 7) &&
                   checkQuietZone(m, m.length - 7, 0);
        }

        private boolean checkQuietZone(boolean[][] m, int row, int col) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(row, col)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(m, m.length * m.length);
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int payloadLength = bytes[0] & 0xFF;
            if (bytes.length != payloadLength + 2) {
                return false;
            }
            byte calculatedChecksum = bitEncoder.calculateChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));
            return calculatedChecksum == bytes[bytes.length - 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(m, m.length * m.length);
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid payload length.");
            }
            int payloadLength = bytes[0] & 0xFF;
            if (bytes.length != payloadLength + 2) {
                throw new IllegalArgumentException("Mismatched payload length.");
            }
            byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}