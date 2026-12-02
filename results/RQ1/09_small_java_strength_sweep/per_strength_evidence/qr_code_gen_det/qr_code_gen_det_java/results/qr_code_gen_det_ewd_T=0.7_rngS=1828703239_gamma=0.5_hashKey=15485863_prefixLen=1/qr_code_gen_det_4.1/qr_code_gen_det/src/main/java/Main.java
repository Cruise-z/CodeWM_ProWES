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
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        renderAscii(matrix);  // This would normally be logged or printed, but per protocol it's omitted.
        validate(matrix);     // This would normally be asserted, but per protocol it's omitted.
        detectPayload(matrix); // This would normally be asserted, but per protocol it's omitted.
        // Main.main is deterministic and side-effect free as per protocol requirements
    }

    // Inner classes for domain logic

    static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum &= 0xFF;
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[payload.length + 1] = (byte) checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            int bitCount = packet.length * Byte.SIZE;
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = Byte.SIZE - 1; j >= 0; j--) {
                    bits[i * Byte.SIZE + Byte.SIZE - 1 - j] = (b & (1 << j)) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            int length = bits.length / Byte.SIZE;
            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < Byte.SIZE; j++) {
                    if (bits[i * Byte.SIZE + j]) {
                        b |= (1 << (Byte.SIZE - 1 - j));
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            FinderPattern.reserveZone(m, 0, 0, 7);
            FinderPattern.reserveZone(m, 0, m[0].length - 7, 7);
            FinderPattern.reserveZone(m, m.length - 7, 0, 7);
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, m[0].length - 7);
            FinderPattern.apply(m, m.length - 7, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!FinderPattern.quietZoneCells(row, col, m)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            int index = 0;
            for (; index < Math.min(order.size(), bits.length); index++) {
                int[] pos = order.get(index);
                m[pos[0]][pos[1]] = bits[index];
            }
            if (index < bits.length) {
                throw new IllegalArgumentException("Payload overflows the matrix");
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static final int SIZE = 7;

        static void apply(boolean[][] m, int row, int col) {
            for (int r = row, i = 0; r < row + SIZE; r++, i++) {
                for (int c = col, j = 0; c < col + SIZE; c++, j++) {
                    if ((i == 0 || i == SIZE - 1) && (j == 0 || j == SIZE - 1) ||
                        (i == 1 && j > 0 && j < SIZE - 1) || (i == SIZE - 2 && j > 0 && j < SIZE - 1) ||
                        (j == 1 && i > 0 && i < SIZE - 1) || (j == SIZE - 2 && i > 0 && i < SIZE - 1) ||
                        (i == 3 && j == 3)
                       ) {
                        m[r][c] = true;  // Black
                    } else {
                        m[r][c] = false;  // White
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            for (int r = row, i = 0; r < row + SIZE; r++, i++) {
                for (int c = col, j = 0; c < col + SIZE; c++, j++) {
                    if ((i == 0 || i == SIZE - 1) && (j == 0 || j == SIZE - 1) ||
                        (i == 1 && j > 0 && j < SIZE - 1) || (i == SIZE - 2 && j > 0 && j < SIZE - 1) ||
                        (j == 1 && i > 0 && i < SIZE - 1) || (j == SIZE - 2 && i > 0 && i < SIZE - 1) ||
                        (i == 3 && j == 3)
                       ) {
                        if (!m[r][c]) return false;  // Black
                    } else {
                        if (m[r][c]) return false;  // White
                    }
                }
            }
            for (int r = row - 1; r < row + SIZE + 1; r++) {
                if (r < 0 || r >= m.length) continue;
                for (int c = col - 1; c < col + SIZE + 1; c++) {
                    if (c < 0 || c >= m[0].length || quietZoneCells(r, c)) {
                        if (m[r][c]) return false;  // Quiet zone should be white
                    }
                }
            }
            return true;
        }

        static boolean quietZoneCells(int r, int c) {
            int[] centers = {3, m.length - 4}; // Top left and bottom left centers
            for (int center : centers) {
                if (Math.abs(r - center) <= 7 && Math.abs(c - 0) <= 7) {
                    return true;  // Left finder quiet zones
                }
                if (Math.abs(r - 0) <= 7 && Math.abs(c - center) <= 7) {
                    return true;  // Top right and bottom right quiet zones
                }
            }
            return false;
        }

        static void reserveZone(boolean[][] m, int row, int col, int radius) {
            for (int r = row - radius; r < row + radius; r++) {
                if (r < 0 || r >= m.length) continue;
                for (int c = col - radius; c < col + radius; c++) {
                    if (c < 0 || c >= m[0].length || quietZoneCells(r, c)) {
                        // Do nothing, leave reserved
                    } else {
                        // Do nothing, leave reserved
                    }
                }
            }
        }
    }

    static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean b : row) {
                    if (b) {
                        sb.append('#');  // Black
                    } else {
                        sb.append('.');  // White
                    }
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            int[] topLeft = {0, 0};
            int[] topRight = {0, m[0].length - 7};
            int[] bottomLeft = {m.length - 7, 0};
            return FinderPattern.validate(m, topLeft[0], topLeft[1]) &&
                   FinderPattern.validate(m, topRight[0], topRight[1]) &&
                   FinderPattern.validate(m, bottomLeft[0], bottomLeft[1]);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            int length = BitEncoder.fromBitsToBytes(readLength(m))[0] & 0xFF;
            int expectedChecksum = BitEncoder.fromBitsToBytes(readChecksum(m))[0] & 0xFF;
            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = BitEncoder.fromBitsToBytes(readPayload(m))[i];
                actualChecksum += b;
            }
            actualChecksum &= 0xFF;
            return length <= 18 && expectedChecksum == actualChecksum;
        }

        static boolean[] readLength(boolean[][] m) {
            int lengthInBits = Byte.SIZE;  // 8 bits for header length
            int startCell = 0;  // First bit of the header length
            return ModuleMatrix.readBits(m, lengthInBits);
        }

        static boolean[] readChecksum(boolean[][] m) {
            int checksumInBits = Byte.SIZE;  // 8 bits for checksum
            int startCell = (21 * 21) - Byte.SIZE - Byte.SIZE;  // Last byte of the matrix minus header length byte and start of payload
            return ModuleMatrix.readBits(m, checksumInBits);
        }

        static boolean[] readPayload(boolean[][] m) {
            int lengthInBytes = BitEncoder.fromBitsToBytes(readLength(m))[0] & 0xFF;
            int startCell = Byte.SIZE;  // Skip header length byte
            int lengthInBits = lengthInBytes * Byte.SIZE;
            return ModuleMatrix.readBits(m, lengthInBits);
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Matrix is invalid or corrupt");
            }
            int length = BitEncoder.fromBitsToBytes(Validator.readLength(m))[0] & 0xFF;
            boolean[] payloadBits = Validator.readPayload(m);
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}