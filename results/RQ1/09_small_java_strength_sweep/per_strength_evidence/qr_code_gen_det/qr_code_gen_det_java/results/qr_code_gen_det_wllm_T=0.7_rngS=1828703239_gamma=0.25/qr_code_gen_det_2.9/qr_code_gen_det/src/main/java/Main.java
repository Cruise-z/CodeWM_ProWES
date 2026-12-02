
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No IO or external effects, just ensuring all operations work as expected
        assert ascii != null && valid && detectedPayload.equals(payload);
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
        byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = (byte) Arrays.stream(payload).sum();
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                for (int j = 0; j < 8; j++) {
                    bytes[i / 8] = (byte) ((bytes[i / 8] << 1) | (bits[i + j] ? 1 : 0));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        static final int SIZE = 21;
        static final int FINDER_SIZE = 7;
        static final int QUIET_ZONE = 1;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int y = 0; y < FINDER_SIZE + QUIET_ZONE; y++) {
                for (int x = 0; x < FINDER_SIZE + QUIET_ZONE; x++) {
                    if (y < FINDER_SIZE && x < FINDER_SIZE)
                        continue; // Skip actual finder pattern area

                    // Reserve quiet zones for top-left, top-right, bottom-left finders
                    if ((y < FINDER_SIZE + QUIET_ZONE && x < FINDER_SIZE + QUIET_ZONE && (x < QUIET_ZONE || y < QUIET_ZONE)) ||
                            (y < FINDER_SIZE + QUIET_ZONE && x >= SIZE - FINDER_SIZE - QUIET_ZONE && (x >= SIZE - QUIET_ZONE || y < QUIET_ZONE)) ||
                            (y >= SIZE - FINDER_SIZE - QUIET_ZONE && x < FINDER_SIZE + QUIET_ZONE && (x < QUIET_ZONE || y >= SIZE - QUIET_ZONE)))
                        m[y][x] = false;
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0); // Top-left
            fp.apply(m, 0, SIZE - FINDER_SIZE); // Top-right
            fp.apply(m, SIZE - FINDER_SIZE, 0); // Bottom-left
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    // Avoid finder patterns and quiet zones
                    if ((x < FINDER_SIZE + QUIET_ZONE && y < FINDER_SIZE + QUIET_ZONE) ||
                            (x < FINDER_SIZE + QUIET_ZONE && y >= SIZE - FINDER_SIZE - QUIET_ZONE) ||
                            (x >= SIZE - FINDER_SIZE - QUIET_ZONE && y < FINDER_SIZE + QUIET_ZONE)) {
                        continue;
                    }
                    order.add(new int[]{x, y});
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size())
                throw new IllegalArgumentException("Payload exceeds matrix capacity");

            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[1]][pos[0]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[1]][pos[0]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        static final int OUTER_BLACK = 0b1111111;
        static final int MIDDLE_WHITE = 0b0000000;
        static final int INNER_BLACK = 0b1111111;
        static final int CENTER_WHITE = 0b0000000;

        void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    if (y == 0 || y == FINDER_SIZE - 1 || x == 0 || x == FINDER_SIZE - 1)
                        m[row + y][col + x] = (OUTER_BLACK & (1 << (FINDER_SIZE - x - 1))) != 0;
                    else if (y == 1 || y == FINDER_SIZE - 2 || x == 1 || x == FINDER_SIZE - 2)
                        m[row + y][col + x] = (MIDDLE_WHITE & (1 << (FINDER_SIZE - x - 1))) != 0;
                    else if (y == 2 || y == FINDER_SIZE - 3 || x == 2 || x == FINDER_SIZE - 3)
                        m[row + y][col + x] = (INNER_BLACK & (1 << (FINDER_SIZE - x - 1))) != 0;
                    else if (y == 3 && x == 3)
                        m[row + y][col + x] = (CENTER_WHITE & (1 << (FINDER_SIZE - x - 1))) != 0;
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    boolean expected;
                    if (y == 0 || y == FINDER_SIZE - 1 || x == 0 || x == FINDER_SIZE - 1)
                        expected = (OUTER_BLACK & (1 << (FINDER_SIZE - x - 1))) != 0;
                    else if (y == 1 || y == FINDER_SIZE - 2 || x == 1 || x == FINDER_SIZE - 2)
                        expected = (MIDDLE_WHITE & (1 << (FINDER_SIZE - x - 1))) != 0;
                    else if (y == 2 || y == FINDER_SIZE - 3 || x == 2 || x == FINDER_SIZE - 3)
                        expected = (INNER_BLACK & (1 << (FINDER_SIZE - x - 1))) != 0;
                    else if (y == 3 && x == 3)
                        expected = (CENTER_WHITE & (1 << (FINDER_SIZE - x - 1))) != 0;
                    else
                        return false;

                    if (m[row + y][col + x] != expected)
                        return false;
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int y = -QUIET_ZONE; y < FINDER_SIZE + QUIET_ZONE; y++) {
                for (int x = -QUIET_ZONE; x < FINDER_SIZE + QUIET_ZONE; x++) {
                    if (y < 0 || y >= FINDER_SIZE + QUIET_ZONE || x < 0 || x >= FINDER_SIZE + QUIET_ZONE)
                        quietZone.add(new int[]{row + y, col + x});
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean pixel : row) {
                    sb.append(pixel ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE) &&
                   fp.validate(m, ModuleMatrix.SIZE - ModuleMatrix.FINDER_SIZE, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            List<int[]> order = mm.dataCellsOrder(ModuleMatrix.SIZE);

            // Read length
            boolean[] lengthBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] pos = order.get(i);
                lengthBits[i] = m[pos[1]][pos[0]];
            }
            int length = be.fromBitsToBytes(lengthBits)[0];

            // Read payload and checksum
            boolean[] payloadBits = new boolean[length * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] pos = order.get(8 + i);
                payloadBits[i] = m[pos[1]][pos[0]];
            }
            byte[] payloadBytes = be.fromBitsToBytes(payloadBits);
            byte checksumByte = payloadBytes[length - 1];
            byte calculatedChecksum = (byte) Arrays.stream(payloadBytes, 0, length - 1).sum();

            return checksumByte == calculatedChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            Validator validator = new Validator();
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();

            if (!validator.isValid(m))
                throw new IllegalArgumentException("Invalid matrix");

            List<int[]> order = mm.dataCellsOrder(ModuleMatrix.SIZE);

            // Read length
            boolean[] lengthBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] pos = order.get(i);
                lengthBits[i] = m[pos[1]][pos[0]];
            }
            int length = be.fromBitsToBytes(lengthBits)[0];

            // Read payload and checksum
            boolean[] payloadBits = new boolean[length * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] pos = order.get(8 + i);
                payloadBits[i] = m[pos[1]][pos[0]];
            }
            byte[] payloadBytes = be.fromBitsToBytes(payloadBits);
            byte checksumByte = payloadBytes[length - 1];
            byte[] payloadOnly = Arrays.copyOf(payloadBytes, length - 1);

            // Verify checksum
            byte calculatedChecksum = (byte) Arrays.stream(payloadOnly).sum();
            if (checksumByte != calculatedChecksum)
                throw new IllegalArgumentException("Invalid checksum");

            return new String(payloadOnly, StandardCharsets.UTF_8);
        }
    }
}