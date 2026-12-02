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
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            int size = m.length;
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;
                    m[i][size - 7 + j] = true;
                    m[size - 7 + i][j] = true;
                }
            }
            addQuietZone(m, 0, 0);
            addQuietZone(m, 0, size - 7);
            addQuietZone(m, size - 7, 0);
        }

        private void addQuietZone(boolean[][] m, int row, int col) {
            for (int i = row - 1; i <= row + 7; i++) {
                for (int j = col - 1; j <= col + 7; j++) {
                    if (i >= 0 && i < m.length && j >= 0 && j < m.length) {
                        m[i][j] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            int size = m.length;
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, size - 7);
            finderPattern.apply(m, size - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        private boolean isReservedCell(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col >= 13) || (row >= 13 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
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
        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = ((i + j) % 2 == 0) && (i != 1 || j != 1) && (i != 5 || j != 1) && (i != 1 || j != 5) && (i != 5 || j != 5);
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean expected = ((i + j) % 2 == 0) && (i != 1 || j != 1) && (i != 5 || j != 1) && (i != 1 || j != 5) && (i != 5 || j != 5);
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = row - 1; i <= row + 7; i++) {
                for (int j = col - 1; j <= col + 7; j++) {
                    if (i >= 0 && i < 21 && j >= 0 && j < 21 && ((i < row || i > row + 6) || (j < col || j > col + 6))) {
                        quietZone.add(new int[]{i, j});
                    }
                }
            }
            return quietZone;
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
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) && finderPattern.validate(m, 0, 14) && finderPattern.validate(m, 14, 0)
                   && checkQuietZone(m, 0, 0) && checkQuietZone(m, 0, 14) && checkQuietZone(m, 14, 0);
        }

        private boolean checkQuietZone(boolean[][] m, int row, int col) {
            FinderPattern finderPattern = new FinderPattern();
            for (int[] cell : finderPattern.quietZoneCells(row, col)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            int size = m.length;
            List<int[]> order = moduleMatrix.dataCellsOrder(size);
            boolean[] bits = moduleMatrix.readBits(m, order.size());
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte length = bytes[0];
            byte checksum = bytes[length + 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += bytes[i];
            }
            return length == bytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            int size = m.length;
            List<int[]> order = moduleMatrix.dataCellsOrder(size);
            boolean[] bits = moduleMatrix.readBits(m, order.size());
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            int length = bytes[0];
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}