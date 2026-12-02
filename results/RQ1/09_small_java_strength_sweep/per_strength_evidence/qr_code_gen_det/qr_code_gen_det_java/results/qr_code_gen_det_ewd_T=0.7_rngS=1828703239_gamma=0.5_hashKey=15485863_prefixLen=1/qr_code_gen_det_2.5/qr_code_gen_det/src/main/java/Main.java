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
        String detectedPayload = "";

        try {
            detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            detectedPayload = "Decoding failed: " + e.getMessage();
        }

        // This method is designed to be side-effect free as per the requirement.
        // Do not print or external IO here.
    }

    private static class BitEncoder {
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
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0, bitIndex = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 7; j >= 0; j--) {
                    bits[bitIndex++] = (b & (1 << j)) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0, bitIndex = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 7; j >= 0; j--) {
                    if (bits[bitIndex++]) {
                        b |= (1 << j);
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
            for (int row = -2; row <= 8; row++) {
                for (int col = -2; col <= 8; col++) {
                    if ((row >= 0 && row < 7 && col >= 0 && col < 7) ||
                        (row >= 0 && row < 7 && col >= 14 && col < 21) ||
                        (row >= 14 && row < 21 && col >= 0 && col < 7)) {
                        m[row][col] = true;  // Reserve Finder Zones
                    } else if ((row >= -2 && row <= 7 && col == 7) ||
                               (row >= -2 && row <= 7 && col == 13) ||
                               (row == 7 && col >= -2 && col <= 7) ||
                               (row == 7 && col >= 13 && col <= 21) ||
                               (row == 13 && col >= -2 && col <= 7) ||
                               (row == 13 && col >= 13 && col <= 21) ||
                               (row >= 0 && row < 7 && col == 6) ||
                               (row >= 0 && row < 7 && col == 14) ||
                               (row == 6 && col >= 0 && col < 7) ||
                               (row == 6 && col >= 14 && col <= 21) ||
                               (row == 14 && col >= 0 && col < 7) ||
                               (row == 14 && col >= 14 && col <= 21) ||
                               (row >= 0 && row < 7 && col == 7) ||
                               (row >= 0 && row < 7 && col == 13) ||
                               (row == 7 && col >= 0 && col < 7) ||
                               (row == 7 && col >= 13 && col <= 21) ||
                               (row == 13 && col >= 0 && col < 7) ||
                               (row == 13 && col >= 13 && col <= 21)) {
                        m[row][col] = false;  // Reserve Quiet Zone
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);   // Top-Left
            FinderPattern.apply(m, 0, 14);  // Top-Right
            FinderPattern.apply(m, 14, 0);  // Bottom-Left
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!FinderPattern.validate(m, row, col) && !FinderPattern.quietZoneCells(row, col).isEmpty()) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                m[order.get(i)[0]][order.get(i)[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[order.get(i)[0]][order.get(i)[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            int[] sizes = {7, 5, 3, 1};
            int[] colors = {true, false, true, false, true}; // Black White Black White Black

            for (int i = 0; i < sizes.length; i++) {
                int half = sizes[i] / 2;
                for (int r = -half; r <= half; r++) {
                    for (int c = -half; c <= half; c++) {
                        int rowIdx = row + r;
                        int colIdx = col + c;
                        if (rowIdx >= 0 && rowIdx < 21 && colIdx >= 0 && colIdx < 21) {
                            m[rowIdx][colIdx] = colors[i];
                        }
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            int[] sizes = {7, 5, 3, 1};
            int[] colors = {true, false, true, false, true}; // Black White Black White Black

            for (int i = 0; i < sizes.length; i++) {
                int half = sizes[i] / 2;
                for (int r = -half; r <= half; r++) {
                    for (int c = -half; c <= half; c++) {
                        int rowIdx = row + r;
                        int colIdx = col + c;
                        if (rowIdx >= 0 && rowIdx < 21 && colIdx >= 0 && colIdx < 21) {
                            if (m[rowIdx][colIdx] != colors[i]) {
                                return false;
                            }
                        }
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -8; r <= 8; r++) {
                for (int c = -8; c <= 8; c++) {
                    int rowIdx = row + r;
                    int colIdx = col + c;
                    if ((Math.abs(r) > 7 || Math.abs(c) > 7) && rowIdx >= 0 && rowIdx < 21 && colIdx >= 0 && colIdx < 21) {
                        cells.add(new int[]{rowIdx, colIdx});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m.length; col++) {
                    if (m[row][col]) {
                        sb.append('#');
                    } else {
                        sb.append('.');
                    }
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
            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int headerSize = 8; // 1 byte length header
            int checksumSize = 8; // 1 byte checksum
            int payloadSize = (order.size() - headerSize - checksumSize) / 8;

            boolean[] bits = ModuleMatrix.readBits(m, headerSize + checksumSize + payloadSize * 8);

            int length = 0;
            for (int i = 0; i < headerSize; i++) {
                length = (length << 1) | (bits[i] ? 1 : 0);
            }

            int checksum = 0;
            for (int i = headerSize; i < headerSize + payloadSize * 8; i++) {
                checksum += bits[i] ? 1 : 0;
            }
            checksum &= 0xFF;

            int expectedChecksum = 0;
            for (int i = headerSize + payloadSize * 8; i < headerSize + checksumSize + payloadSize * 8; i++) {
                expectedChecksum = (expectedChecksum << 1) | (bits[i] ? 1 : 0);
            }

            return length == payloadSize && checksum == expectedChecksum;
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int headerSize = 8; // 1 byte length header
            int checksumSize = 8; // 1 byte checksum
            int payloadSize = (order.size() - headerSize - checksumSize) / 8;

            boolean[] bits = ModuleMatrix.readBits(m, headerSize + checksumSize + payloadSize * 8);

            int length = 0;
            for (int i = 0; i < headerSize; i++) {
                length = (length << 1) | (bits[i] ? 1 : 0);
            }

            byte[] payloadBytes = BitEncoder.fromBitsToBytes(bits);

            int checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += payloadBytes[i];
            }
            checksum &= 0xFF;

            int expectedChecksum = payloadBytes[length] & 0xFF;
            if (checksum != expectedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            return new String(payloadBytes, 0, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}