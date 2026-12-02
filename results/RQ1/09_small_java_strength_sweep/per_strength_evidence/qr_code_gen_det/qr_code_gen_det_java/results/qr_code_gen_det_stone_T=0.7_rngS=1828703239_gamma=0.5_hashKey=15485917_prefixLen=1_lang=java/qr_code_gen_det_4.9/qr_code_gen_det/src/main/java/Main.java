import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
        
        // No output, side-effect free
        if (!valid || !fixture.equals(detectedPayload)) {
            throw new AssertionError("Encoding/decoding failure");
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] packet = bitEncoder.buildPacket(bitEncoder.utf8Bytes(payload));
        boolean[] bits = bitEncoder.toBitsMSB(packet);
        
        ModuleMatrix matrixHelper = new ModuleMatrix(MATRIX_SIZE);
        boolean[][] matrix = matrixHelper.newMatrix(MATRIX_SIZE);

        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        
        List<int[]> dataOrder = matrixHelper.dataCellsOrder(MATRIX_SIZE);

        if (bits.length > dataOrder.size()) {
            throw new IllegalArgumentException("Payload overflowed matrix capacity");
        }

        matrixHelper.writeBits(matrix, bits);
        
        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        Validator validator = new Validator(MATRIX_SIZE);
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        Detector detector = new Detector(MATRIX_SIZE);
        return detector.decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int payloadLength = payload.length;
            byte[] packet = new byte[payloadLength + 2];
            packet[0] = (byte) payloadLength;
            System.arraycopy(payload, 0, packet, 1, payloadLength);
            
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
                checksum %= 256;
            }
            packet[packet.length - 1] = (byte) checksum;
            
            return packet;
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
                        bytes[i] |= (1 << (7 - j));
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private final int size;

        public ModuleMatrix(int size) {
            this.size = size;
        }

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 3; i++) {
                for (int x = -1; x <= 7; x++) {
                    for (int y = -1; y <= 7; y++) {
                        int row = i * 7 + x;
                        int col = i == 0 ? y : i == 1 ? size - 8 + y : i == 2 ? y : -1;
                        if (row >= 0 && row < size && col >= 0 && col < size) {
                            m[row][col] = true;
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; ++row) {
                for (int col = 0; col < size; ++col) {
                    if (!isReserved(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return Collections.unmodifiableList(coordinates);
        }

        private boolean isReserved(int row, int col) {
            return (Math.abs(col - 0) < 8 && Math.abs(row - 0) < 8)
                   || (Math.abs(col - 0) < 8 && Math.abs(row - 14) < 8)
                   || (Math.abs(col - 14) < 8 && Math.abs(row - 0) < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                int row = coord[0];
                int col = coord[1];
                m[row][col] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> coordinates = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                int row = coord[0];
                int col = coord[1];
                bits[i] = m[row][col];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int TEMPLATE_SIZE = 7;

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE_SIZE; i++) {
                for (int j = 0; j < TEMPLATE_SIZE; j++) {
                    int r = i + row;
                    int c = j + col;
                    boolean color = (i == 0 || j == 0 || i == TEMPLATE_SIZE - 1 || j == TEMPLATE_SIZE - 1) ^ ((i == 3 && j == 3));
                    m[r][c] = color;
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < TEMPLATE_SIZE; i++) {
                for (int j = 0; j < TEMPLATE_SIZE; j++) {
                    int r = i + row;
                    int c = j + col;
                    boolean color = (i == 0 || j == 0 || i == TEMPLATE_SIZE - 1 || j == TEMPLATE_SIZE - 1) ^ ((i == 3 && j == 3));
                    if (m[r][c] != color) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= TEMPLATE_SIZE; i++) {
                for (int j = -1; j <= TEMPLATE_SIZE; j++) {
                    if (!((1 <= i && i <= 5) && (1 <= j && j <= 5)) && ((-1 <= i && i <= 7) && (-1 <= j && j <= 7))) {
                        quietZone.add(new int[]{i + row, j + col});
                    }
                }
            }
            return Collections.unmodifiableList(quietZone);
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean b : row) {
                    if (b) {
                        sb.append('#');
                    } else {
                        sb.append('.');
                    }
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private final int size;

        public Validator(int size) {
            this.size = size;
        }

        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && 
                   checkFindersAndQuietZones(m) && 
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == size && 
                   m[0].length == size;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            boolean valid = fp.validate(m, 0, 0) &&
                           fp.validate(m, 0, size - 7) &&
                           fp.validate(m, size - 7, 0);

            List<int[]> quietZoneTL = fp.quietZoneCells(0, 0);
            List<int[]> quietZoneTR = fp.quietZoneCells(0, size - 7);
            List<int[]> quietZoneBL = fp.quietZoneCells(size - 7, 0);

            valid &= areCellsWhite(m, quietZoneTL);
            valid &= areCellsWhite(m, quietZoneTR);
            valid &= areCellsWhite(m, quietZoneBL);

            return valid;
        }

        private boolean areCellsWhite(boolean[][] m, List<int[]> coordinates) {
            for (int[] coord : coordinates) {
                int r = coord[0];
                int c = coord[1];
                if (r >= 0 && r < size && c >= 0 && c < size && m[r][c]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix(MATRIX_SIZE);
            List<int[]> coordinates = matrixHelper.dataCellsOrder(MATRIX_SIZE);

            int expectedHeaderAndLen = 0;
            for (int i = 0; i < 3; i++) {
                int[] coord = coordinates.get(i);
                expectedHeaderAndLen = (expectedHeaderAndLen << 1) | (m[coord[0]][coord[1]] ? 1 : 0);
            }
            int expectedPayloadLen = expectedHeaderAndLen & 0xFF;

            int bitIndex = 3;
            byte[] payloadData = new byte[expectedPayloadLen];

            for (int i = 0; i < expectedPayloadLen; i++) {
                for (int bitShift = 0; bitShift < 8; bitShift++) {
                    int[] coord = coordinates.get(bitIndex++);
                    payloadData[i] = (byte) ((payloadData[i] << 1) | (m[coord[0]][coord[1]] ? 1 : 0));
                }
            }

            int expectedCheckSum = 0;
            for (int i = 0; i < expectedPayloadLen; i++) {
                expectedCheckSum += payloadData[i] & 0xFF;
                expectedCheckSum %= 256;
            }

            int[] coord = coordinates.get(bitIndex++);
            int actualChecksum = 0;
            for (int bitShift = 0; bitShift < 8; bitShift++) {
                actualChecksum = (actualChecksum << 1) | (m[coord[0]][coord[1]] ? 1 : 0);
            }

            return expectedCheckSum == actualChecksum;
        }
    }

    private static class Detector {
        private final int size;

        public Detector(int size) {
            this.size = size;
        }

        public String decode(boolean[][] m) {
            if (!new Validator(MATRIX_SIZE).isValid(m)) {
                throw new IllegalArgumentException("Matrix is not valid.");
            }

            ModuleMatrix matrixHelper = new ModuleMatrix(MATRIX_SIZE);
            List<int[]> coordinates = matrixHelper.dataCellsOrder(MATRIX_SIZE);

            int bitIndex = 3;
            byte[] payloadData = new byte[coordinates.get(1)[0] * coordinates.get(1)[1]]; // Start from 3 bits after header and len

            for (int i = 0; i < payloadData.length; i++) {
                for (int bitShift = 0; bitShift < 8; bitShift++) {
                    int[] coord = coordinates.get(bitIndex++);
                    payloadData[i] = (byte) ((payloadData[i] << 1) | (m[coord[0]][coord[1]] ? 1 : 0));
                }
            }

            // Trim the byte array to the expected size
            byte[] expectedPayloadData = new byte[payloadData.length - 1];
            System.arraycopy(payloadData, 0, expectedPayloadData, 0, expectedPayloadData.length);

            int expectedCheckSum = 0;
            for (int i = 0; i < expectedPayloadData.length; i++) {
                expectedCheckSum += expectedPayloadData[i] & 0xFF;
                expectedCheckSum %= 256;
            }

            int actualChecksum = 0;
            for (int bitShift = 0; bitShift < 8; bitShift++) {
                int[] coord = coordinates.get(bitIndex - 1);
                actualChecksum = (actualChecksum << 1) | (m[coord[0]][coord[1]] ? 1 : 0);
            }

            if (expectedCheckSum != actualChecksum) {
                throw new IllegalArgumentException("Checksum mismatch.");
            }

            return new String(expectedPayloadData, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}