import java.util.ArrayList;
import java.util.List;

class Main {
    private static final String FIXTURE_PAYLOAD = "HELLO";

    public static void main(String[] args) {
        boolean[][] matrix = encodeToMatrix(FIXTURE_PAYLOAD);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output or IO side effects expected
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixGenerator = new ModuleMatrix();
        boolean[][] matrix = matrixGenerator.newMatrix(21);
        matrixGenerator.reserveFinderZones(matrix);
        matrixGenerator.placeFinderPatterns(matrix);
        matrixGenerator.writeBits(matrix, bits);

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
            int length = payload.length;
            if (length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum capacity.");
            }
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            int bitLength = packet.length * 8;
            boolean[] bits = new boolean[bitLength];
            for (int i = 0; i < bitLength; i++) {
                byte b = packet[i / 8];
                bits[i] = ((b >> (7 - i % 8)) & 1) == 1;
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            int byteLength = (bits.length + 7) / 8;
            byte[] bytes = new byte[byteLength];
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] |= (bits[i] ? 1 : 0) << (7 - i % 8);
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            int quietZone = 1;
            int finderSize = 7;

            for (int x : new int[]{0, 14}) {
                for (int y : new int[]{0, 14}) {
                    for (int i = -quietZone; i < finderSize + quietZone; i++) {
                        for (int j = -quietZone; j < finderSize + quietZone; j++) {
                            int xCoord = x + i;
                            int yCoord = y + j;
                            if (xCoord >= 0 && xCoord < m.length && yCoord >= 0 && yCoord < m.length) {
                                m[xCoord][yCoord] = true;
                            }
                        }
                    }
                }
            }

            FinderPattern pattern = new FinderPattern();
            for (int x : new int[]{0, 14}) {
                for (int y : new int[]{0, 14}) {
                    pattern.apply(m, x, y);
                }
            }

            FinderPattern bottomLeftPattern = new FinderPattern();
            bottomLeftPattern.apply(m, 14, 0);
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            for (int x : new int[]{0, 14}) {
                for (int y : new int[]{0, 14}) {
                    pattern.apply(m, x, y);
                }
            }

            FinderPattern bottomLeftPattern = new FinderPattern();
            bottomLeftPattern.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            int quietZone = 1;
            int finderSize = 7;

            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if ((x < finderSize + quietZone || x >= size - finderSize - quietZone)
                            && (y < finderSize + quietZone || y >= size - finderSize - quietZone)) {
                        continue;
                    }
                    cells.add(new int[]{x, y});
                }
            }

            return cells;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (cells.size() < bits.length) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity.");
            }

            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];

            for (int i = 0; i < bitCount; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }

            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            int quietZone = 1;
            int finderSize = 7;

            for (int i = -quietZone; i < finderSize + quietZone; i++) {
                for (int j = -quietZone; j < finderSize + quietZone; j++) {
                    int xCoord = col + i;
                    int yCoord = row + j;
                    if (xCoord >= 0 && xCoord < m.length && yCoord >= 0 && yCoord < m.length) {
                        m[xCoord][yCoord] = true;
                    }
                }
            }

            int[] pattern = {0b1111111, 0b1000001, 0b1011101, 0b1011101, 0b1011101, 0b1000001, 0b1111111};

            for (int i = 0; i < finderSize; i++) {
                for (int j = 0; j < finderSize; j++) {
                    int xCoord = col + j;
                    int yCoord = row + i;
                    if (xCoord < m.length && yCoord < m.length) {
                        m[xCoord][yCoord] = ((pattern[i] >> (finderSize - j - 1)) & 1) == 1;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            int quietZone = 1;
            int finderSize = 7;

            int[] pattern = {0b1111111, 0b1000001, 0b1011101, 0b1011101, 0b1011101, 0b1000001, 0b1111111};

            for (int i = -quietZone; i < finderSize + quietZone; i++) {
                for (int j = -quietZone; j < finderSize + quietZone; j++) {
                    int xCoord = col + j;
                    int yCoord = row + i;
                    if (xCoord < 0 || xCoord >= m.length || yCoord < 0 || yCoord >= m.length) {
                        if (i >= 0 && i < finderSize && j >= 0 && j < finderSize) {
                            return false;
                        }
                    } else {
                        if (i >= quietZone && i < finderSize + quietZone && j >= quietZone && j < finderSize + quietZone) {
                            boolean pixel = m[xCoord][yCoord];
                            boolean expected = ((pattern[i - quietZone] >> (finderSize - j - quietZone - 1)) & 1) == 1;
                            if (pixel != expected) {
                                return false;
                            }
                        } else if (i >= 0 && i < finderSize + 2 * quietZone && j >= 0 && j < finderSize + 2 * quietZone) {
                            if (m[xCoord][yCoord]) {
                                return false;
                            }
                        }
                    }
                }
            }

            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            int quietZone = 1;
            int finderSize = 7;

            for (int i = -quietZone; i < finderSize + quietZone; i++) {
                for (int j = -quietZone; j < finderSize + quietZone; j++) {
                    if (i < 0 || i >= finderSize || j < 0 || j >= finderSize) {
                        int xCoord = col + j;
                        int yCoord = row + i;
                        if (xCoord >= 0 && xCoord < 21 && yCoord >= 0 && yCoord < 21) {
                            cells.add(new int[]{xCoord, yCoord});
                        }
                    }
                }
            }

            return cells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int y = 0; y < m.length; y++) {
                for (int x = 0; x < m.length; x++) {
                    sb.append(m[x][y] ? '#' : '.');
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
            return m.length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 0, 0) && pattern.validate(m, 0, 14) && pattern.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            List<int[]> cells = matrixGenerator.dataCellsOrder(21);
            int bitCount = (cells.size() / 8) * 8; // Round down to nearest byte boundary
            boolean[] bits = matrixGenerator.readBits(m, bitCount);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }

            int expectedLength = bytes[0] & 0xFF;
            int checksum = bytes[bytes.length - 1] & 0xFF;
            int calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += (bytes[i] & 0xFF);
            }
            calculatedChecksum %= 256;

            return expectedLength == bytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }

            ModuleMatrix matrixGenerator = new ModuleMatrix();
            List<int[]> cells = matrixGenerator.dataCellsOrder(21);
            int bitCount = (cells.size() / 8) * 8; // Round down to nearest byte boundary
            boolean[] bits = matrixGenerator.readBits(m, bitCount);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = bytes[0] & 0xFF;
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}