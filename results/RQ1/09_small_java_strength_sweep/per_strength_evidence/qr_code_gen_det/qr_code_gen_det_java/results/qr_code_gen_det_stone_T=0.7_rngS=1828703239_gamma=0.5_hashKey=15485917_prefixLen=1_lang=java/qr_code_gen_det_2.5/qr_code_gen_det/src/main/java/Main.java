import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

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

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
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
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    m[y][x] = true; // Reserve top-left
                    m[y][m.length - 7 + x] = true; // Reserve top-right
                    m[m.length - 7 + y][x] = true; // Reserve bottom-left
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
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(x, y)) {
                        coordinates.add(new int[]{y, x});
                    }
                }
            }
            return coordinates;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Bits overflow matrix capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReserved(int x, int y) {
            return (x < 8 && y < 8) || // Top-left finder
                   (x > 12 && y < 8) || // Top-right finder
                   (x < 8 && y > 12);  // Bottom-left finder
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    if (((x == 0 || x == 6) && (y >= 0 && y <= 6)) ||
                        ((y == 0 || y == 6) && (x >= 0 && x <= 6)) ||
                        ((x >= 2 && x <= 4) && (y >= 2 && y <= 4)) ||
                        ((x == 3) && (y == 3))) {
                        m[row + y][col + x] = true;
                    } else {
                        m[row + y][col + x] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    boolean expected = ((x == 0 || x == 6) && (y >= 0 && y <= 6)) ||
                                      ((y == 0 || y == 6) && (x >= 0 && x <= 6)) ||
                                      ((x >= 2 && x <= 4) && (y >= 2 && y <= 4)) ||
                                      ((x == 3) && (y == 3));
                    if (m[row + y][col + x] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int y = -1; y <= 7; y++) {
                for (int x = -1; x <= 7; x++) {
                    if ((x < 0 || x > 6 || y < 0 || y > 6)) {
                        quietZone.add(new int[]{row + y, col + x});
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, 14) &&
                   fp.validate(m, 14, 0) &&
                   checkQuietZone(m, fp.quietZoneCells(0, 0)) &&
                   checkQuietZone(m, fp.quietZoneCells(0, 14)) &&
                   checkQuietZone(m, fp.quietZoneCells(14, 0));
        }

        private boolean checkQuietZone(boolean[][] m, List<int[]> quietZone) {
            for (int[] cell : quietZone) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m[0].length) {
                    if (m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 21 * 21);
            byte[] bytes = be.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }

            int payloadLength = bytes[0] & 0xFF;
            if (bytes.length < payloadLength + 2) {
                return false;
            }

            byte checksum = 0;
            for (int i = 0; i < payloadLength; i++) {
                checksum += bytes[1 + i];
            }

            return checksum == (bytes[payloadLength + 1] & 0xFF);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 21 * 21);
            byte[] bytes = be.fromBitsToBytes(bits);

            int payloadLength = bytes[0] & 0xFF;
            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}