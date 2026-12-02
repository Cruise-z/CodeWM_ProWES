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
            int size = m.length;
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true; // top-left
                    m[i][size - 7 + j] = true; // top-right
                    m[size - 7 + i][j] = true; // bottom-left
                }
            }
            for (int i = 1; i <= 5; i++) {
                for (int j = 1; j <= 5; j++) {
                    m[i][j] = false; // top-left
                    m[i][size - 6 + j] = false; // top-right
                    m[size - 6 + i][j] = false; // bottom-left
                }
            }
            for (int i = 2; i <= 4; i++) {
                for (int j = 2; j <= 4; j++) {
                    m[i][j] = true; // top-left
                    m[i][size - 5 + j] = true; // top-right
                    m[size - 5 + i][j] = true; // bottom-left
                }
            }
            m[3][3] = false; // top-left
            m[3][size - 4] = false; // top-right
            m[size - 4][3] = false; // bottom-left

            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i >= 0 && i < size && j >= 0 && j < size) continue;
                    if (i >= -1 && i <= 7 && j >= -1 && j <= 7) m[i + 1][j + 1] = false; // top-left
                    if (i >= -1 && i <= 7 && j >= size - 8 && j <= size) m[i + 1][j - size + 7] = false; // top-right
                    if (i >= size - 8 && i <= size && j >= -1 && j <= 7) m[i - size + 7][j + 1] = false; // bottom-left
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0); // top-left
            pattern.apply(m, 0, m.length - 7); // top-right
            pattern.apply(m, m.length - 7, 0); // bottom-left
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            int size = 21;
            boolean inTopLeft = row < 8 && col < 8;
            boolean inTopRight = row < 8 && col >= size - 8;
            boolean inBottomLeft = row >= size - 8 && col < 8;
            return inTopLeft || inTopRight || inBottomLeft ||
                   (row >= 1 && row <= 7 && col == 7) || // right border of top-left
                   (col >= 1 && col <= 7 && row == 7) || // bottom border of top-left
                   (row >= 1 && row <= 7 && col == size - 8) || // left border of top-right
                   (col >= size - 8 && col <= size - 2 && row == 7) || // bottom border of top-right
                   (row >= size - 8 && row <= size - 2 && col == 7) || // right border of bottom-left
                   (col >= 1 && col <= 7 && row == size - 8); // top border of bottom-left
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean isOuter = (i == 0 || i == 6 || j == 0 || j == 6);
                    boolean isInner = (i >= 2 && i <= 4 && j >= 2 && j <= 4);
                    boolean isCore = (i == 3 && j == 3);
                    m[row + i][col + j] = isOuter || (isInner && !isCore);
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) ||
                                        (i >= 2 && i <= 4 && j >= 2 && j <= 4 && !(i == 3 && j == 3));
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i >= 0 && i < 8 && j >= 0 && j < 8) continue;
                    cells.add(new int[]{row + i, col + j});
                }
            }
            return cells;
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 0, 0) &&
                   pattern.validate(m, 0, m.length - 7) &&
                   pattern.validate(m, m.length - 7, 0) &&
                   checkQuietZone(m, 0, 0) &&
                   checkQuietZone(m, 0, m.length - 7) &&
                   checkQuietZone(m, m.length - 7, 0);
        }

        private boolean checkQuietZone(boolean[][] m, int row, int col) {
            FinderPattern pattern = new FinderPattern();
            for (int[] cell : pattern.quietZoneCells(row, col)) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m[0].length) {
                    if (m[cell[0]][cell[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            boolean[] bits = matrixModule.readBits(m, m.length * m.length);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int length = bytes[0] & 0xFF;
            byte checksum = bytes[length + 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += bytes[i];
            }
            calculatedChecksum %= 256;
            return length == bytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrixModule = new ModuleMatrix();
            boolean[] bits = matrixModule.readBits(m, m.length * m.length);
            BitEncoder encoder = new BitEncoder();
            byte[] bytes = encoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}