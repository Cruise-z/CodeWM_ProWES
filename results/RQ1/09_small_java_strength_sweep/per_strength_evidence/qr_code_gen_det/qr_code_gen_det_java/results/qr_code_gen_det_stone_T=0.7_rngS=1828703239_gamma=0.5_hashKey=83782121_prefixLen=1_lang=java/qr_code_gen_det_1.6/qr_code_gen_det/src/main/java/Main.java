import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return Detector.decode(matrix);
    }

    private static class BitEncoder {
        public static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum &= 0xFF;

            byte[] packet = new byte[2 + payload.length];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        bytes[i] |= (0x80 >> j);
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;     // Top-left
                    m[i][m.length - 7 + j] = true;   // Top-right
                    m[m.length - 7 + i][j] = true;   // Bottom-left
                }
            }

            for (int i = 1; i < 6; i++) {
                for (int j = 1; j < 6; j++) {
                    m[i][j] = false;    // Inner top-left
                    m[i][m.length - 7 + j] = false;  // Inner top-right
                    m[m.length - 7 + i][j] = false;  // Inner bottom-left
                }
            }

            for (int i = 2; i < 5; i++) {
                for (int j = 2; j < 5; j++) {
                    m[i][j] = true;     // Core top-left
                    m[i][m.length - 7 + j] = true;   // Core top-right
                    m[m.length - 7 + i][j] = true;   // Core bottom-left
                }
            }

            m[3][3] = false;    // Center top-left
            m[3][m.length - 7 + 3] = false;  // Center top-right
            m[m.length - 7 + 3][3] = false;  // Center bottom-left
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);       // Top-left
            FinderPattern.apply(m, 0, m.length - 7); // Top-right
            FinderPattern.apply(m, m.length - 7, 0); // Bottom-left
        }

        public static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!FinderPattern.quietZoneCells(i, j).isEmpty()) {
                        continue;
                    }
                    order.add(new int[]{i, j});
                }
            }
            return order;
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                m[order.get(i)[0]][order.get(i)[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[order.get(i)[0]][order.get(i)[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = (i == 0 || i == 6 || j == 0 || j == 6) || 
                                          (i >= 2 && i <= 4 && j >= 2 && j <= 4);
                }
            }
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m.length) {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) || 
                                      (i >= 2 && i <= 4 && j >= 2 && j <= 4);
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m.length) {
                        if (m[row + i][col + j]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i < 0 || i >= 7 || j < 0 || j >= 7) && row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
                        cells.add(new int[]{row + i, col + j});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? '#' : '.');
                }
                if (i < m.length - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) &&
                   FinderPattern.validate(m, 0, m.length - 7) &&
                   FinderPattern.validate(m, m.length - 7, 0);
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, 176);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            if (length > 170) {
                return false;
            }
            byte checksum = bytes[length + 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += bytes[i];
            }
            calculatedChecksum &= 0xFF;
            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = ModuleMatrix.readBits(m, 176);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            int length = bytes[0] & 0xFF;
            byte[] payload = new byte[length];
            System.arraycopy(bytes, 1, payload, 0, length);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}