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
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0); // top-left
            fp.apply(m, 0, m.length - 7); // top-right
            fp.apply(m, m.length - 7, 0); // bottom-left
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j)) {
                        coordinates.add(new int[]{i, j});
                    }
                }
            }
            return coordinates;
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
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col >= 13) || (row >= 13 && col < 8);
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int i = row; i < row + 7; i++) {
                for (int j = col; j < col + 7; j++) {
                    if ((i - row) % 2 == 0 && (j - col) % 2 == 0) {
                        m[i][j] = true;
                    } else if ((i - row) % 2 != 0 && (j - col) % 2 != 0) {
                        m[i][j] = false;
                    }
                }
            }
            m[row + 3][col + 3] = false;
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int i = row; i < row + 7; i++) {
                for (int j = col; j < col + 7; j++) {
                    boolean expected = ((i - row) % 2 == 0 && (j - col) % 2 == 0) ||
                                       ((i - row) % 2 != 0 && (j - col) % 2 != 0);
                    if (m[i][j] != expected) {
                        return false;
                    }
                }
            }
            return m[row + 3][col + 3] == false;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = row - 1; i <= row + 7; i++) {
                for (int j = col - 1; j <= col + 7; j++) {
                    if ((i < row || i > row + 6 || j < col || j > col + 6) &&
                        i >= 0 && i < m.length && j >= 0 && j < m.length) {
                        quietZone.add(new int[]{i, j});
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && // top-left
                   fp.validate(m, 0, m.length - 7) && // top-right
                   fp.validate(m, m.length - 7, 0) && // bottom-left
                   checkQuietZone(m, 0, 0) &&
                   checkQuietZone(m, 0, m.length - 7) &&
                   checkQuietZone(m, m.length - 7, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            List<int[]> order = mm.dataCellsOrder(m.length);
            int length = m[order.get(0)[0]][order.get(0)[1]] ? 1 : 0;
            for (int i = 1; i < 8; i++) {
                length = (length << 1) | (m[order.get(i)[0]][order.get(i)[1]] ? 1 : 0);
            }

            byte[] payloadBytes = new byte[length];
            int bitIndex = 8;
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b = (byte) ((b << 1) | (m[order.get(bitIndex++)[0]][order.get(bitIndex++)[1]] ? 1 : 0));
                }
                payloadBytes[i] = b;
            }

            byte checksum = 0;
            for (byte b : payloadBytes) {
                checksum += b;
            }
            checksum %= 256;

            boolean checksumBit = m[order.get(bitIndex)[0]][order.get(bitIndex)[1]];
            return checksum == checksumBit;
        }

        private boolean checkQuietZone(boolean[][] m, int row, int col) {
            FinderPattern fp = new FinderPattern();
            for (int[] cell : fp.quietZoneCells(row, col)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix mm = new ModuleMatrix();
            List<int[]> order = mm.dataCellsOrder(m.length);
            int length = m[order.get(0)[0]][order.get(0)[1]] ? 1 : 0;
            for (int i = 1; i < 8; i++) {
                length = (length << 1) | (m[order.get(i)[0]][order.get(i)[1]] ? 1 : 0);
            }

            byte[] payloadBytes = new byte[length];
            int bitIndex = 8;
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b = (byte) ((b << 1) | (m[order.get(bitIndex++)[0]][order.get(bitIndex++)[1]] ? 1 : 0));
                }
                payloadBytes[i] = b;
            }

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}