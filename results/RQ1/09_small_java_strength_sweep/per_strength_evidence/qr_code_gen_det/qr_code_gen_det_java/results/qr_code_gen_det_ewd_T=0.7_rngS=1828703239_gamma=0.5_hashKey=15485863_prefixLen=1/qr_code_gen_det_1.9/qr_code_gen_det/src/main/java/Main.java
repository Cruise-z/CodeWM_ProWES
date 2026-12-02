import java.util.ArrayList;
import java.util.List;

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        int matrixSize = 21;
        boolean[][] matrix = ModuleMatrix.newMatrix(matrixSize);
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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // This main method is deterministic and side-effect-free
        assert isValid : "Validation failed!";
        assert payload.equals(detectedPayload) : "Detected payload mismatch!";
    }

    private static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            int bitCount = packet.length * 8;
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((b >> (7 - j)) & 0x01) == 1;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            int length = bits.length / 8;
            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b <<= 1;
                    if (bits[i * 8 + j]) {
                        b |= 0x01;
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            FinderPattern.reserve(m, 0, 0);
            FinderPattern.reserve(m, 0, 14);
            FinderPattern.reserve(m, 14, 0);
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, 14);
            FinderPattern.apply(m, 14, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!FinderPattern.isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            int maxIndex = order.size();
            if (bits.length > maxIndex) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            int maxIndex = order.size();
            if (bitCount > maxIndex) {
                throw new IllegalArgumentException("Requested bits exceed available");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        static void apply(boolean[][] m, int row, int col) {
            for (int r = row - QUIET_ZONE; r < row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c < col + SIZE + QUIET_ZONE; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        int relRow = r - row;
                        int relCol = c - col;
                        boolean isBorder = (relRow == 0 || relRow == SIZE - 1) && (relCol >= 0 && relCol < SIZE);
                        boolean isRing = (relRow == 1 || relRow == SIZE - 2) && (relCol >= 1 && relCol < SIZE - 1);
                        boolean isCore = (relRow == 3 && relCol == 3);
                        boolean isCenter = (relRow == 2 || relRow == 4) && (relCol == 2 || relCol == 4);
                        boolean isQuietZone = (relRow == -QUIET_ZONE || relRow == SIZE + QUIET_ZONE) && (relCol >= -QUIET_ZONE && relCol < SIZE + QUIET_ZONE) ||
                                              (relRow >= 0 && relRow < SIZE) && (relCol == -QUIET_ZONE || relCol == SIZE + QUIET_ZONE);
                        if (isQuietZone) {
                            m[r][c] = false;
                        } else if (isBorder || isCenter) {
                            m[r][c] = true;
                        } else if (isRing || isCore) {
                            m[r][c] = false;
                        }
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            for (int r = row - QUIET_ZONE; r < row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c < col + SIZE + QUIET_ZONE; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        int relRow = r - row;
                        int relCol = c - col;
                        boolean isBorder = (relRow == 0 || relRow == SIZE - 1) && (relCol >= 0 && relCol < SIZE);
                        boolean isRing = (relRow == 1 || relRow == SIZE - 2) && (relCol >= 1 && relCol < SIZE - 1);
                        boolean isCore = (relRow == 3 && relCol == 3);
                        boolean isCenter = (relRow == 2 || relRow == 4) && (relCol == 2 || relCol == 4);
                        boolean isQuietZone = (relRow == -QUIET_ZONE || relRow == SIZE + QUIET_ZONE) && (relCol >= -QUIET_ZONE && relCol < SIZE + QUIET_ZONE) ||
                                              (relRow >= 0 && relRow < SIZE) && (relCol == -QUIET_ZONE || relCol == SIZE + QUIET_ZONE);
                        if (isQuietZone && m[r][c]) {
                            return false;
                        } else if (isBorder || isCenter) {
                            if (!m[r][c]) {
                                return false;
                            }
                        } else if (isRing || isCore) {
                            if (m[r][c]) {
                                return false;
                            }
                        }
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }

        static boolean isReserved(int row, int col) {
            int[] topLeft = {0, 0};
            int[] topRight = {0, 14};
            int[] bottomLeft = {14, 0};
            int[][] centers = {topLeft, topRight, bottomLeft};
            for (int[] center : centers) {
                if (Math.abs(row - center[0]) <= SIZE + QUIET_ZONE && Math.abs(col - center[1]) <= SIZE + QUIET_ZONE) {
                    return true;
                }
            }
            return false;
        }

        static void reserve(boolean[][] m, int row, int col) {
            for (int r = row - QUIET_ZONE; r < row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c < col + SIZE + QUIET_ZONE; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        m[r][c] = true;
                    }
                }
            }
        }
    }

    private static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean b : row) {
                    sb.append(b ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, 14) && FinderPattern.validate(m, 14, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            int matrixSize = m.length;
            List<int[]> order = ModuleMatrix.dataCellsOrder(matrixSize);
            int length = m[0][1] ? 1 : 0;
            for (int i = 2; i < 9; i++) {
                length = (length << 1) | (m[0][i] ? 1 : 0);
            }
            int expectedChecksum = m[0][9];
            for (int i = 10; i < 9 + length; i++) {
                expectedChecksum = (expectedChecksum << 1) | (m[0][i] ? 1 : 0);
            }
            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                int[] pos = order.get(i + 8);
                actualChecksum += m[pos[0]][pos[1]] ? 1 : 0;
            }
            actualChecksum %= 256;
            return expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            int matrixSize = m.length;
            List<int[]> order = ModuleMatrix.dataCellsOrder(matrixSize);
            int length = m[0][1] ? 1 : 0;
            for (int i = 2; i < 9; i++) {
                length = (length << 1) | (m[0][i] ? 1 : 0);
            }
            boolean[] bits = ModuleMatrix.readBits(m, length * 8 + 16);
            int index = 0;
            int checksum = bits[index++];
            byte[] payload = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b <<= 1;
                    if (bits[index++]) {
                        b |= 0x01;
                    }
                }
                payload[i] = b;
                checksum += b;
            }
            checksum &= 0xFF;
            int storedChecksum = 0;
            for (int i = 0; i < 8; i++) {
                storedChecksum <<= 1;
                if (bits[index++]) {
                    storedChecksum |= 0x01;
                }
            }
            if (checksum != storedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}