import java.util.ArrayList;
import java.util.List;

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    private static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += Byte.toUnsignedInt(b);
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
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
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int row = -2; row <= 8; row++) {
                for (int col = -2; col <= 8; col++) {
                    if ((row >= 0 && row < 7 && col >= 0 && col < 7) ||
                        (row >= 0 && row < 7 && col >= 14 && col < 21) ||
                        (row >= 14 && row < 21 && col >= 0 && col < 7)) {
                        m[row][col] = true; // Reserve finder zones as black
                    } else if ((row >= -2 && row <= -1 && col >= -2 && col <= 21) ||
                               (row >= 7 && row <= 8 && col >= -2 && col <= 21) ||
                               (row >= -2 && row <= 21 && col >= -2 && col <= -1) ||
                               (row >= -2 && row <= 21 && col >= 7 && col <= 8) ||
                               (row >= -2 && row <= 21 && col >= 14 && col <= 15) ||
                               (row >= 13 && row <= 14 && col >= -2 && col <= 21) ||
                               (row >= 7 && row <= 8 && col >= 7 && col <= 14) ||
                               (row >= 7 && row <= 8 && col >= 14 && col <= 21) ||
                               (row >= 13 && row <= 14 && col >= 7 && col <= 14)) {
                        m[row][col] = false; // Reserve quiet zones as white
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, 14);
            FinderPattern.apply(m, 14, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private static boolean isReserved(int row, int col) {
            return (row >= 0 && row < 7 && col >= 0 && col < 7) ||
                   (row >= 0 && row < 7 && col >= 14 && col < 21) ||
                   (row >= 14 && row < 21 && col >= 0 && col < 7) ||
                   (row >= -2 && row <= -1 && col >= -2 && col <= 21) ||
                   (row >= 7 && row <= 8 && col >= -2 && col <= 21) ||
                   (row >= -2 && row <= 21 && col >= -2 && col <= -1) ||
                   (row >= -2 && row <= 21 && col >= 7 && col <= 8) ||
                   (row >= -2 && row <= 21 && col >= 14 && col <= 15) ||
                   (row >= 13 && row <= 14 && col >= -2 && col <= 21) ||
                   (row >= 7 && row <= 8 && col >= 7 && col <= 14) ||
                   (row >= 7 && row <= 8 && col >= 14 && col <= 21) ||
                   (row >= 13 && row <= 14 && col >= 7 && col <= 14);
        }
    }

    private static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if ((r - row == 0 || r - row == 6 || c - col == 0 || c - col == 6) ||
                        (r - row == 1 || r - row == 5 || c - col == 1 || c - col == 5) ||
                        (r - row == 2 || r - row == 4 || c - col == 2 || c - col == 4) ||
                        (r - row == 3 && c - col == 3)) {
                        m[r][c] = true; // Black
                    } else {
                        m[r][c] = false; // White center
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if ((r - row == 0 || r - row == 6 || c - col == 0 || c - col == 6) ||
                        (r - row == 1 || r - row == 5 || c - col == 1 || c - col == 5) ||
                        (r - row == 2 || r - row == 4 || c - col == 2 || c - col == 4)) {
                        if (!m[r][c]) return false;
                    } else if (r - row == 3 && c - col == 3) {
                        if (m[r][c]) return false;
                    } else {
                        if (m[r][c]) return false;
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 2; r < row + 9; r++) {
                for (int c = col - 2; c < col + 9; c++) {
                    if (r < row || r >= row + 7 || c < col || c >= col + 7) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                if (row < m.length - 1) {
                    sb.append('\n');
                }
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
            boolean[] bits = ModuleMatrix.readBits(m, m.length * m[0].length);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            int length = Byte.toUnsignedInt(bytes[0]);
            int checksum = Byte.toUnsignedInt(bytes[bytes.length - 1]);

            int calculatedChecksum = 0;
            for (int i = 1; i < length + 1; i++) {
                calculatedChecksum += Byte.toUnsignedInt(bytes[i]);
            }
            calculatedChecksum %= 256;

            return length <= bytes.length - 2 && checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[] bits = ModuleMatrix.readBits(m, m.length * m[0].length);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            int length = Byte.toUnsignedInt(bytes[0]);
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}