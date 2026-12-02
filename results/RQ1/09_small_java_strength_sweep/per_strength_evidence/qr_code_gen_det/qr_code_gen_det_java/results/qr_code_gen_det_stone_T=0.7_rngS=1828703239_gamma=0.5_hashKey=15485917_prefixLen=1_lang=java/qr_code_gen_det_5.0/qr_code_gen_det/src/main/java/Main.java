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
            
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            
            return Collections.unmodifiableList(coordinates);
        }

        private boolean isReserved(int row, int col) {
            return (Math.abs(col - 0) < 8 && Math.abs(row - 0) < 8) ||
                   (Math.abs(col - 14) < 8 && Math.abs(row - 0) < 8) ||
                   (Math.abs(col - 0) < 8 && Math.abs(row - 14) < 8) ||
                   (Math.abs(col - 6) < 3 && row < 8) ||
                   (Math.abs(col - 6) < 3 && row > 13) ||
                   (Math.abs(col - 0) < 3 && row < 6) ||
                   (Math.abs(col - 0) < 3 && row > 15) ||
                   (Math.abs(col - 6) < 3 && row > 6 && row < 15) ||
                   (Math.abs(col - 6) < 3 && row < 6 && col > 6) ||
                   (Math.abs(col - 6) < 3 && row > 15 && col > 6);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(size);
            
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                int row = coord[0];
                int col = coord[1];
                m[row][col] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(size);
            boolean[] bits = new boolean[bitCount];
            
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                int row = coord[0];
                int col = coord[1];
                bits[i] = m[row][col];
            }
            
            return bits;
        }
    }

    private static class FinderPattern {
        private static final boolean[][] FINDER_TEMPLATE = {
            {true,  true,  true,  true,  true,  true,  true},
            {true, false, false, false, false, false, true},
            {true, false,  true,  true,  true, false, true},
            {true, false,  true, false,  true, false, true},
            {true, false,  true,  true,  true, false, true},
            {true, false, false, false, false, false, true},
            {true,  true,  true,  true,  true,  true,  true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < FINDER_TEMPLATE.length; i++) {
                for (int j = 0; j < FINDER_TEMPLATE[i].length; j++) {
                    m[row + i][col + j] = FINDER_TEMPLATE[i][j];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < FINDER_TEMPLATE.length; i++) {
                for (int j = 0; j < FINDER_TEMPLATE[i].length; j++) {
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
                    if (!(Math.abs(j) >= 0 && Math.abs(j) <= 6 && Math.abs(i) >= 0 && Math.abs(i) <= 6)) {
                        quietZone.add(new int[]{row + i, col + j});
                    }
                }
            }
            
            return Collections.unmodifiableList(quietZone);
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    if (m[i][j]) {
                        sb.append('#');
                    } else {
                        sb.append('.');
                    }
                }
                if (i < m.length - 1) {
                    sb.append('\n');
                }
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
            return m.length == size && m[0].length == size;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                    fp.validate(m, 0, 14) &&
                    fp.validate(m, 14, 0) &&
                    isQuietZone(m, fp.quietZoneCells(0, 0)) &&
                    isQuietZone(m, fp.quietZoneCells(0, 14)) &&
                    isQuietZone(m, fp.quietZoneCells(14, 0));
        }

        private boolean isQuietZone(boolean[][] m, List<int[]> quietZone) {
            for (int[] coord : quietZone) {
                int row = coord[0];
                int col = coord[1];
                if (m[row][col]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix(MATRIX_SIZE);
            List<int[]> coordinates = matrixHelper.dataCellsOrder(MATRIX_SIZE);

            int payloadLength = 0;
            if (coordinates.isEmpty() || !m[coordinates.get(0)[0]][coordinates.get(0)[1]]) {
                return false;
            }
            for (int i = 0; i < 8; i++) {
                payloadLength <<= 1;
                payloadLength |= m[coordinates.get(i)[0]][coordinates.get(i)[1]] ? 1 : 0;
            }

            int expectedPayloadLength = coordinates.size() / 8 - 3;
            if (payloadLength != expectedPayloadLength) {
                return false;
            }

            int expectedChecksum = 0;
            for (int i = 0; i < payloadLength; i++) {
                int byteValue = 0;
                for (int bitIndex = 0; bitIndex < 8; bitIndex++) {
                    byteValue <<= 1;
                    byteValue |= m[coordinates.get((i + 1) * 8 + bitIndex)[0]][coordinates.get((i + 1) * 8 + bitIndex)[1]] ? 1 : 0;
                }
                expectedChecksum += byteValue & 0xFF;
                expectedChecksum %= 256;
            }

            int receivedChecksum = 0;
            for (int bitIndex = 0; bitIndex < 8; bitIndex++) {
                receivedChecksum <<= 1;
                receivedChecksum |= m[coordinates.get((payloadLength + 1) * 8 + bitIndex)[0]][coordinates.get((payloadLength + 1) * 8 + bitIndex)[1]] ? 1 : 0;
            }

            return expectedChecksum == receivedChecksum;
        }
    }

    private static class Detector {
        private final int size;

        public Detector(int size) {
            this.size = size;
        }

        public String decode(boolean[][] m) {
            if (!Main.validate(m)) {
                throw new IllegalArgumentException("Matrix is not valid.");
            }

            ModuleMatrix matrixHelper = new ModuleMatrix(MATRIX_SIZE);
            List<int[]> coordinates = matrixHelper.dataCellsOrder(MATRIX_SIZE);

            int payloadLength = 0;
            for (int i = 0; i < 8; i++) {
                payloadLength <<= 1;
                payloadLength |= m[coordinates.get(i)[0]][coordinates.get(i)[1]] ? 1 : 0;
            }

            BitEncoder bitEncoder = new BitEncoder();
            byte[] payloadBytes = new byte[payloadLength];
            for (int i = 0; i < payloadLength; i++) {
                int byteValue = 0;
                for (int bitIndex = 0; bitIndex < 8; bitIndex++) {
                    byteValue <<= 1;
                    byteValue |= m[coordinates.get((i + 1) * 8 + bitIndex)[0]][coordinates.get((i + 1) * 8 + bitIndex)[1]] ? 1 : 0;
                }
                payloadBytes[i] = (byte) byteValue;
            }

            return new String(bitEncoder.fromBitsToBytes(matrixHelper.readBits(m, (payloadLength + 2) * 8)), java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}