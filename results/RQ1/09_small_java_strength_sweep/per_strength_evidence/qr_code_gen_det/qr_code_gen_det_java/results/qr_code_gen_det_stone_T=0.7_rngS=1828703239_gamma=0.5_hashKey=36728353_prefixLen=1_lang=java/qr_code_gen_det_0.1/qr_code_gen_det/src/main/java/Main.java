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
            boolean isTopLeft = (row < 7 && col < 7) || (row < 7 && col > size - 8) || (row > size - 8 && col < 7);
            boolean isInQuietZone = Math.abs(row - 3.5) < 8 && Math.abs(col - 3.5) < 8 ||
                                   Math.abs(row - 3.5) < 8 && Math.abs(col - (size - 4.5)) < 8 ||
                                   Math.abs(row - (size - 4.5)) < 8 && Math.abs(col - 3.5) < 8;
            return isTopLeft || isInQuietZone;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) || (i >= 2 && i <= 4 && j >= 2 && j <= 4)) {
                        m[row + i][col + j] = true;
                    } else {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) || (i >= 2 && i <= 4 && j >= 2 && j <= 4);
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
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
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
            return pattern.validate(m, 0, 0) && // top-left
                   pattern.validate(m, 0, m.length - 7) && // top-right
                   pattern.validate(m, m.length - 7, 0); // bottom-left
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = Byte.toUnsignedInt(bytes[0]);
            int expectedChecksum = Byte.toUnsignedInt(bytes[length + 1]);
            int calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += bytes[i];
            }
            calculatedChecksum %= 256;

            return length <= bytes.length - 2 && expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            boolean[] bits = matrixModule.readBits(m, 21 * 21);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            int length = Byte.toUnsignedInt(bytes[0]);
            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}