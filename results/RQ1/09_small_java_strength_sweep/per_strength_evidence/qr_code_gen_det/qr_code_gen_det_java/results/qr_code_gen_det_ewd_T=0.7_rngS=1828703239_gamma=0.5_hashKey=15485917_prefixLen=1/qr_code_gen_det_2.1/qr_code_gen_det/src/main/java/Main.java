import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output, just ensure the process runs without errors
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
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload too long");
            }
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

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((b >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        b |= 1 << (7 - j);
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int[][] FINDER_POSITIONS = {{0, 0}, {0, 14}, {14, 0}};

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int[] position : FINDER_POSITIONS) {
                int row = position[0];
                int col = position[1];
                for (int r = row - 1; r <= row + 7; r++) {
                    for (int c = col - 1; c <= col + 7; c++) {
                        if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                            m[r][c] = false; // Reserve quiet zones as white
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] position : FINDER_POSITIONS) {
                int row = position[0];
                int col = position[1];
                fp.apply(m, row, col);
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        coordinates.add(new int[]{r, c});
                    }
                }
            }
            return coordinates;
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
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            for (int[] position : FINDER_POSITIONS) {
                int r = position[0];
                int c = position[1];
                if (Math.abs(row - r) <= 7 && Math.abs(col - c) <= 7) {
                    return true;
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        private static final boolean[][] PATTERN = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = PATTERN[r][c];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (m[row + r][col + c] != PATTERN[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < 0 || r >= ModuleMatrix.SIZE || c < 0 || c >= ModuleMatrix.SIZE) {
                        continue;
                    }
                    if (!(r >= row && r <= row + 6 && c >= col && c <= col + 6)) {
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int[] position : ModuleMatrix.FINDER_POSITIONS) {
                int row = position[0];
                int col = position[1];
                if (!fp.validate(m, row, col)) {
                    return false;
                }
                List<int[]> quietZone = fp.quietZoneCells(row, col);
                for (int[] coord : quietZone) {
                    if (m[coord[0]][coord[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            List<int[]> coordinates = mm.dataCellsOrder(ModuleMatrix.SIZE);
            if (coordinates.size() < 3) {
                return false; // Not enough bits for header and checksum
            }
            boolean[] bits = mm.readBits(m, 3 + coordinates.size() - 3);
            if (!bits[0]) {
                return false; // Length bit should be set for non-empty payloads
            }
            int payloadLength = 0;
            for (int i = 1; i <= 8; i++) {
                payloadLength |= (bits[i] ? 1 : 0) << (8 - i);
            }
            if (payloadLength > coordinates.size() - 3) {
                return false; // Payload length exceeds available bits
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(bits);
            byte checksum = 0;
            for (int i = 0; i < payloadLength; i++) {
                checksum += payloadBytes[i];
            }
            checksum %= 256;
            return checksum == payloadBytes[coordinates.size() - 3];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            List<int[]> coordinates = mm.dataCellsOrder(ModuleMatrix.SIZE);
            if (coordinates.size() < 3) {
                throw new IllegalArgumentException("Matrix does not contain enough bits for a valid payload");
            }
            boolean[] bits = mm.readBits(m, 3 + coordinates.size() - 3);
            if (!bits[0]) {
                throw new IllegalArgumentException("Payload length bit is not set");
            }
            int payloadLength = 0;
            for (int i = 1; i <= 8; i++) {
                payloadLength |= (bits[i] ? 1 : 0) << (8 - i);
            }
            if (payloadLength > coordinates.size() - 3) {
                throw new IllegalArgumentException("Payload length exceeds available bits");
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(bits);
            byte checksum = 0;
            for (int i = 0; i < payloadLength; i++) {
                checksum += payloadBytes[i];
            }
            checksum %= 256;
            if (checksum != payloadBytes[coordinates.size() - 3]) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(payloadBytes, 0, payloadLength, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}