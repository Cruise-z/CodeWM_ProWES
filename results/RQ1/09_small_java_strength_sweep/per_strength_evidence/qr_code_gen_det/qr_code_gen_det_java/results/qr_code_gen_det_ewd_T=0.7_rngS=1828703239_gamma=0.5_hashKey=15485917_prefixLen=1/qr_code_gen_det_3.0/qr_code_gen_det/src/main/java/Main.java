import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output, just deterministic operations
        assert valid;
        assert fixture.equals(detectedPayload);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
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
            if (payload.length > 250) {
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
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (b & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length must be multiple of 8");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                byte b = (byte) ((bits[i] ? 1 : 0) << (7 - (i % 8)));
                bytes[i / 8] |= b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int[] FINDER_POSITIONS = {0, 14, 0};

        public boolean[][] newMatrix(int size) {
            if (size != SIZE) {
                throw new IllegalArgumentException("Matrix size must be 21x21");
            }
            return new boolean[SIZE][SIZE];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int pos : FINDER_POSITIONS) {
                reserveZone(m, pos, 0, 7);
                reserveZone(m, 0, pos, 7);
            }
        }

        private void reserveZone(boolean[][] m, int startRow, int startCol, int size) {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    m[startRow + i][startCol + j] = false; // Reserve cells for finder pattern
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int pos : FINDER_POSITIONS) {
                fp.apply(m, pos, 0);
                fp.apply(m, 0, pos);
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            if (size != SIZE) {
                throw new IllegalArgumentException("Matrix size must be 21x21");
            }
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        private boolean isReserved(int row, int col) {
            for (int pos : FINDER_POSITIONS) {
                if ((row >= pos && row <= pos + 6 && col >= 0 && col <= 6) || 
                    (row >= 0 && row <= 6 && col >= pos && col <= pos + 6)) {
                    return true;
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(SIZE);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Too many bits for the matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(SIZE);
            if (bitCount > coordinates.size()) {
                throw new IllegalArgumentException("Too many bits requested from the matrix");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final boolean[][] FINDER_TEMPLATE = {
            {true,  true,  true,  true,  true,  true,  true},
            {true,  false, false, false, false, false, true},
            {true,  false,  true,  true,  true,  false, true},
            {true,  false,  true,  false,  true,  false, true},
            {true,  false,  true,  true,  true,  false, true},
            {true,  false, false, false, false, false, true},
            {true,  true,  true,  true,  true,  true,  true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = FINDER_TEMPLATE[i][j];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (m[row + i][col + j] != FINDER_TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (!(i >= 0 && i <= 6 && j >= 0 && j <= 6)) {
                        quietZone.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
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
        private ModuleMatrix moduleMatrix = new ModuleMatrix();

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && 
                   checkFindersAndQuietZones(m) && 
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int pos : ModuleMatrix.FINDER_POSITIONS) {
                if (!fp.validate(m, pos, 0) || !fp.validate(m, 0, pos)) {
                    return false;
                }
                List<int[]> quietZoneTL = fp.quietZoneCells(pos, 0);
                List<int[]> quietZoneTR = fp.quietZoneCells(0, pos);
                if (!isQuietZone(m, quietZoneTL) || !isQuietZone(m, quietZoneTR)) {
                    return false;
                }
            }
            return true;
        }

        private boolean isQuietZone(boolean[][] m, List<int[]> quietZone) {
            for (int[] cell : quietZone) {
                int r = cell[0];
                int c = cell[1];
                if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                    if (m[r][c]) {
                        return false; // Quiet zone should be white
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 252); // 31 bytes * 8 = 252 bits, including length, payload, and checksum
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);

            if (bytes[0] > 31) {
                return false; // Length exceeds maximum possible for this matrix
            }
            byte length = bytes[0];
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);
            byte checksum = bytes[length + 1];

            byte computedChecksum = 0;
            for (byte b : payload) {
                computedChecksum += b;
            }
            return checksum == computedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.checkDimensions(m) || !validator.checkFindersAndQuietZones(m)) {
                throw new IllegalArgumentException("Matrix dimension or finders are invalid");
            }
            if (!validator.checkHeaderAndChecksum(m)) {
                throw new IllegalArgumentException("Header or checksum mismatch");
            }
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 252); // 31 bytes * 8 = 252 bits, including length, payload, and checksum
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);

            int payloadLength = bytes[0];
            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}