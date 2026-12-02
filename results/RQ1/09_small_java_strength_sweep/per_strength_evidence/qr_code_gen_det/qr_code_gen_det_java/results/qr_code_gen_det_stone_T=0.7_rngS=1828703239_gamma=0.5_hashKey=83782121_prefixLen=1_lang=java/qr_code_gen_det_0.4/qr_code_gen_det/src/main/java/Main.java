import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;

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
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
            for (int[] corner : corners) {
                int row = corner[0];
                int col = corner[1];
                for (int r = row - 1; r <= row + 7; r++) {
                    for (int c = col - 1; c <= col + 7; c++) {
                        if (r >= 0 && r < m.length && c >= 0 && c < m[0].length) {
                            m[r][c] = false;
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            boolean[][] reserved = new boolean[size][size];
            FinderPattern fp = new FinderPattern();
            fp.apply(reserved, 0, 0);
            fp.apply(reserved, 0, 14);
            fp.apply(reserved, 14, 0);

            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!reserved[r][c]) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bitCount; i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            int[][] template = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
            };

            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = template[r][c] == 1;
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            int[][] template = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
            };

            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (m[row + r][col + c] != (template[r][c] == 1)) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if ((r < row || r > row + 6 || c < col || c > col + 6) && r >= 0 && r < 21 && c >= 0 && c < 21) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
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
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            int[][] corners = {{0, 0}, {0, 14}, {14, 0}};
            for (int[] corner : corners) {
                if (!fp.validate(m, corner[0], corner[1])) {
                    return false;
                }
                for (int[] quietCell : fp.quietZoneCells(corner[0], corner[1])) {
                    if (m[quietCell[0]][quietCell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            List<int[]> order = matrixModule.dataCellsOrder(m.length);
            boolean[] bits = matrixModule.readBits(m, order.size());

            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }

            int expectedLength = bytes[0] & 0xFF;
            if (expectedLength > bytes.length - 2) {
                return false;
            }

            byte calculatedChecksum = 0;
            for (int i = 1; i < expectedLength + 1; i++) {
                calculatedChecksum += bytes[i];
            }
            calculatedChecksum %= 256;

            return calculatedChecksum == (bytes[expectedLength + 1] & 0xFF);
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            List<int[]> order = matrixModule.dataCellsOrder(m.length);
            boolean[] bits = matrixModule.readBits(m, order.size());

            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid payload");
            }

            int length = bytes[0] & 0xFF;
            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}