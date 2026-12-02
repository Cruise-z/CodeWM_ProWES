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
                    m[i][j] = true;     // Top-left finder
                    m[i][21 - 7 + j] = true;  // Top-right finder
                    m[21 - 7 + i][j] = true;  // Bottom-left finder
                }
            }
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    m[i][j] = false;     // Quiet zone around top-left finder
                    m[i][21 - 9 + j] = false;  // Quiet zone around top-right finder
                    m[21 - 9 + i][j] = false;  // Quiet zone around bottom-left finder
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);    // Top-left
            FinderPattern.apply(m, 0, 14);   // Top-right
            FinderPattern.apply(m, 14, 0);   // Bottom-left
        }

        public static List<int[]> dataCellsOrder(int size) {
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

        private static boolean isReserved(int row, int col) {
            return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (Math.abs(i) <= 1 && Math.abs(j) <= 1) {
                        m[row + i + 1][col + j + 1] = false;  // Inner white ring
                    } else if (Math.abs(i) <= 3 && Math.abs(j) <= 3) {
                        m[row + i + 1][col + j + 1] = true;   // Outer black border
                    } else if (Math.abs(i) == 5 && Math.abs(j) == 5) {
                        m[row + i + 1][col + j + 1] = false;  // Center white pixel
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    boolean expected = (Math.abs(i) <= 1 && Math.abs(j) <= 1) ||
                                      (Math.abs(i) <= 3 && Math.abs(j) <= 3) ||
                                      (Math.abs(i) == 5 && Math.abs(j) == 5);
                    if (m[row + i + 1][col + j + 1] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -2; i <= 8; i++) {
                for (int j = -2; j <= 8; j++) {
                    if (Math.abs(i) > 1 || Math.abs(j) > 1) {
                        quietZone.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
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
                   FinderPattern.validate(m, 0, 14) &&
                   FinderPattern.validate(m, 14, 0);
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[][] subMatrix = new boolean[21][21];
            for (int i = 0; i < 21; i++) {
                System.arraycopy(m[i], 0, subMatrix[i], 0, 21);
            }
            boolean[] bits = ModuleMatrix.readBits(subMatrix, 196);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            if (bytes[0] > bytes.length - 1) {
                return false;
            }
            int expectedChecksum = 0;
            for (int i = 1; i < 1 + bytes[0]; i++) {
                expectedChecksum += bytes[i];
            }
            expectedChecksum &= 0xFF;

            return bytes[bytes.length - 1] == expectedChecksum;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[][] subMatrix = new boolean[21][21];
            for (int i = 0; i < 21; i++) {
                System.arraycopy(m[i], 0, subMatrix[i], 0, 21);
            }
            boolean[] bits = ModuleMatrix.readBits(subMatrix, 196);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            int payloadLength = bytes[0];
            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}