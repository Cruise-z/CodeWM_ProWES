import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the process completes without errors
        assert isValid;
        assert fixture.equals(detectedPayload);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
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
            byte length = (byte) payload.length;
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte calculateChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += b & 0xFF;
            }
            return (byte) (sum % 256);
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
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
        private static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                java.util.Arrays.fill(row, false);
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int x = 0; x < 7; x++) {
                for (int y = 0; y < 7; y++) {
                    m[x][y] = true;
                    m[x][SIZE - 7 + y] = true;
                    m[SIZE - 7 + x][y] = true;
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
            List<int[]> coordinates = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(x, y)) {
                        coordinates.add(new int[]{x, y});
                    }
                }
            }
            return coordinates;
        }

        private boolean isReserved(int x, int y) {
            // Check if the cell is within any of the finder patterns or their quiet zones
            return (x < 8 && y < 8) || (x > SIZE - 8 && y < 8) || (x < 8 && y > SIZE - 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataCoordinates = dataCellsOrder(SIZE);
            if (bits.length > dataCoordinates.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coordinate = dataCoordinates.get(i);
                m[coordinate[1]][coordinate[0]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataCoordinates = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coordinate = dataCoordinates.get(i);
                bits[i] = m[coordinate[1]][coordinate[0]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    int effectiveX = col + x;
                    int effectiveY = row + y;
                    if (effectiveX >= 0 && effectiveX < m.length && effectiveY >= 0 && effectiveY < m.length) {
                        m[effectiveY][effectiveX] = (x == 0 || x == 6 || y == 0 || y == 6) ||
                                (x == 1 || x == 5 || y == 1 || y == 5) ||
                                (x == 2 || x == 4 || y == 2 || y == 4) ||
                                (x == 3 && y == 3);
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < SIZE; y++) {
                for (int x = 0; x < SIZE; x++) {
                    int effectiveX = col + x;
                    int effectiveY = row + y;
                    if (effectiveX >= 0 && effectiveX < m.length && effectiveY >= 0 && effectiveY < m.length) {
                        boolean expected = (x == 0 || x == 6 || y == 0 || y == 6) ||
                                (x == 1 || x == 5 || y == 1 || y == 5) ||
                                (x == 2 || x == 4 || y == 2 || y == 4) ||
                                (x == 3 && y == 3);
                        if (m[effectiveY][effectiveX] != expected) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZoneCells = new ArrayList<>();
            for (int y = -QUIET_ZONE; y <= SIZE + QUIET_ZONE; y++) {
                for (int x = -QUIET_ZONE; x <= SIZE + QUIET_ZONE; x++) {
                    if (x >= 0 && x < SIZE && y >= 0 && y < SIZE &&
                            (x < 0 || x >= SIZE || y < 0 || y >= SIZE)) {
                        quietZoneCells.add(new int[]{col + x, row + y});
                    }
                }
            }
            return quietZoneCells;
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
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) &&
                   finderPattern.validate(m, 0, ModuleMatrix.SIZE - 7) &&
                   finderPattern.validate(m, ModuleMatrix.SIZE - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] headerAndPayloadBits = moduleMatrix.readBits(m, 2 * 8 + 8); // 1 byte for length, 1 byte for checksum, rest for payload
            byte[] headerAndPayloadBytes = bitEncoder.fromBitsToBytes(headerAndPayloadBits);
            byte length = headerAndPayloadBytes[0];
            byte checksum = headerAndPayloadBytes[headerAndPayloadBytes.length - 1];
            byte[] payloadBytes = new byte[length];
            System.arraycopy(headerAndPayloadBytes, 1, payloadBytes, 0, length);
            byte calculatedChecksum = bitEncoder.calculateChecksum(payloadBytes);
            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            boolean[] bits = moduleMatrix.readBits(m, 2 * 8 + 8); // 1 byte for length, 1 byte for checksum, rest for payload
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            byte length = bytes[0];
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}