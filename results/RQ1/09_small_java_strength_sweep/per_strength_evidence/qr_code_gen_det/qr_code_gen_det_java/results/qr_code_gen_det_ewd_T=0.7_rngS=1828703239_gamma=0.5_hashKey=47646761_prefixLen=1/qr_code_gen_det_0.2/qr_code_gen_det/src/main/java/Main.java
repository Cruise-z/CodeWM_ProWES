import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure all operations are deterministic and side-effect-free
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload == null || payload.length() > 255) {
            throw new IllegalArgumentException("Payload exceeds maximum length of 255 characters.");
        }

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
        if (matrix == null || matrix.length != 21 || matrix[0].length != 21) {
            throw new IllegalArgumentException("Invalid matrix dimensions.");
        }

        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        if (matrix == null || matrix.length != 21 || matrix[0].length != 21) {
            throw new IllegalArgumentException("Invalid matrix dimensions.");
        }

        Validator validator = new Validator();
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (matrix == null || matrix.length != 21 || matrix[0].length != 21) {
            throw new IllegalArgumentException("Invalid matrix dimensions.");
        }

        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Matrix is invalid.");
        }

        Detector detector = new Detector();
        return detector.decode(matrix);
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
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length is not a multiple of 8.");
            }

            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (1 << (7 - j));
                    }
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
            FinderPattern finderPattern = new FinderPattern();
            for (int[] position : getFinderPositions()) {
                for (int[] quietZoneCell : finderPattern.quietZoneCells(position[0], position[1])) {
                    if (quietZoneCell[0] >= 0 && quietZoneCell[0] < m.length && quietZoneCell[1] >= 0 && quietZoneCell[1] < m[0].length) {
                        m[quietZoneCell[0]][quietZoneCell[1]] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int[] position : getFinderPositions()) {
                finderPattern.apply(m, position[0], position[1]);
            }
        }

        private List<int[]> getFinderPositions() {
            List<int[]> positions = new ArrayList<>();
            positions.add(new int[]{0, 0});
            positions.add(new int[]{0, 14});
            positions.add(new int[]{14, 0});
            return positions;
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
            FinderPattern finderPattern = new FinderPattern();
            for (int[] position : getFinderPositions()) {
                if (finderPattern.validate(new boolean[21][21], row, col) || isQuietZoneCell(position, row, col)) {
                    return true;
                }
            }
            return false;
        }

        private boolean isQuietZoneCell(int[] position, int row, int col) {
            FinderPattern finderPattern = new FinderPattern();
            for (int[] quietZoneCell : finderPattern.quietZoneCells(position[0], position[1])) {
                if (quietZoneCell[0] == row && quietZoneCell[1] == col) {
                    return true;
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity.");
            }

            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final boolean[][] TEMPLATE = {
                {true, true, true, true, true, true, true},
                {true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE.length; i++) {
                for (int j = 0; j < TEMPLATE[i].length; j++) {
                    m[row + i][col + j] = TEMPLATE[i][j];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE.length; i++) {
                for (int j = 0; j < TEMPLATE[i].length; j++) {
                    if (m[row + i][col + j] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZoneCells = new ArrayList<>();
            for (int i = row - 1; i <= row + 7; i++) {
                for (int j = col - 1; j <= col + 7; j++) {
                    if ((i < row || i > row + 6 || j < col || j > col + 6) && i >= 0 && i < 21 && j >= 0 && j < 21) {
                        quietZoneCells.add(new int[]{i, j});
                    }
                }
            }
            return quietZoneCells;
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
            return sb.toString().trim();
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
            for (int[] position : new ModuleMatrix().getFinderPositions()) {
                if (!finderPattern.validate(m, position[0], position[1])) {
                    return false;
                }
                for (int[] quietZoneCell : finderPattern.quietZoneCells(position[0], position[1])) {
                    if (quietZoneCell[0] >= 0 && quietZoneCell[0] < m.length && quietZoneCell[1] >= 0 && quietZoneCell[1] < m[0].length && m[quietZoneCell[0]][quietZoneCell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();

            List<int[]> order = moduleMatrix.dataCellsOrder(m.length);
            boolean[] bits = moduleMatrix.readBits(m, order.size());
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }

            int expectedLength = bytes[0] & 0xFF;
            int calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i] & 0xFF;
            }
            calculatedChecksum %= 256;

            return bytes.length - 2 == expectedLength && calculatedChecksum == (bytes[bytes.length - 1] & 0xFF);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();

            List<int[]> order = moduleMatrix.dataCellsOrder(m.length);
            boolean[] bits = moduleMatrix.readBits(m, order.size());
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid payload.");
            }

            int length = bytes[0] & 0xFF;
            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}