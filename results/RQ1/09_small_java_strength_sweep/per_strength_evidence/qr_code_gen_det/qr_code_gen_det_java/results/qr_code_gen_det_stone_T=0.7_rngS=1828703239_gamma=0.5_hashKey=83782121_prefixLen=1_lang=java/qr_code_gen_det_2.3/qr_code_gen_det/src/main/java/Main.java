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
        private static final int MATRIX_SIZE = 21;

        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;  // Top-left
                    m[MATRIX_SIZE - 7 + i][j] = true;  // Bottom-left
                    m[i][MATRIX_SIZE - 7 + j] = true;  // Top-right
                }
            }
            addQuietZone(m, 0, 0);
            addQuietZone(m, 0, MATRIX_SIZE - 7);
            addQuietZone(m, MATRIX_SIZE - 7, 0);
        }

        private static void addQuietZone(boolean[][] m, int row, int col) {
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (row + i >= 0 && row + i < MATRIX_SIZE && col + j >= 0 && col + j < MATRIX_SIZE) {
                        if (i < 0 || j < 0 || i > 6 || j > 6) {
                            m[row + i][col + j] = false;
                        }
                    }
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            applyFinderPattern(m, 0, 0);  // Top-left
            applyFinderPattern(m, 0, MATRIX_SIZE - 7);  // Top-right
            applyFinderPattern(m, MATRIX_SIZE - 7, 0);  // Bottom-left
        }

        private static void applyFinderPattern(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (i == 0 || i == 6 || j == 0 || j == 6) {
                        m[row + i][col + j] = true;  // Outer border
                    } else if ((i >= 2 && i <= 4) && (j >= 2 && j <= 4)) {
                        m[row + i][col + j] = true;  // Inner core
                    } else {
                        m[row + i][col + j] = false;  // Inner white ring
                    }
                }
            }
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
            return (row < 7 && col < 7) || (row < 7 && col > MATRIX_SIZE - 7 - 1) || (row > MATRIX_SIZE - 7 - 1 && col < 7);
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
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
            ModuleMatrix.applyFinderPattern(m, row, col);
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            return ModuleMatrix.isFinderPattern(m, row, col);
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (row + i >= 0 && row + i < ModuleMatrix.MATRIX_SIZE && col + j >= 0 && col + j < ModuleMatrix.MATRIX_SIZE) {
                        if (i < 0 || j < 0 || i > 6 || j > 6) {
                            quietZone.add(new int[]{row + i, col + j});
                        }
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
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) &&
                   FinderPattern.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] headerAndPayloadBits = ModuleMatrix.readBits(m, 176);
            byte[] headerAndPayloadBytes = BitEncoder.fromBitsToBytes(headerAndPayloadBits);
            int length = headerAndPayloadBytes[0] & 0xFF;
            if (length > 174) {
                return false;
            }
            byte calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += headerAndPayloadBytes[i];
            }
            calculatedChecksum &= 0xFF;
            return calculatedChecksum == headerAndPayloadBytes[length + 1];
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] headerAndPayloadBits = ModuleMatrix.readBits(m, 176);
            byte[] headerAndPayloadBytes = BitEncoder.fromBitsToBytes(headerAndPayloadBits);
            int length = headerAndPayloadBytes[0] & 0xFF;
            byte[] payloadBytes = new byte[length];
            System.arraycopy(headerAndPayloadBytes, 1, payloadBytes, 0, length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}