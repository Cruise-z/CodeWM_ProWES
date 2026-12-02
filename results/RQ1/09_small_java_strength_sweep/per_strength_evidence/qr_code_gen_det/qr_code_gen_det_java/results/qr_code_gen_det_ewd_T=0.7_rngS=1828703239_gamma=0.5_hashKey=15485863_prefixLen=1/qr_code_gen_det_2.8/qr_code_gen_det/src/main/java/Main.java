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
            for (int i = 0, bitIndex = 0; i < packet.length; i++, bitIndex += 8) {
                byte b = packet[i];
                for (int j = 7; j >= 0; j--) {
                    bits[bitIndex + j] = (b & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            int length = bits.length / 8;
            byte[] bytes = new byte[length];
            for (int i = 0, bitIndex = 0; i < length; i++, bitIndex += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[bitIndex + j]) {
                        b |= (1 << (7 - j));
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
            int size = m.length;
            for (int r = -2; r < 9; r++) {
                for (int c = -2; c < 9; c++) {
                    if (r >= 0 && c >= 0 && r < size && c < size) {
                        m[r][c] = true;  // Reserve top-left
                    }
                    if (r >= 0 && c >= size - 9 && r < size && c < size) {
                        m[r][c] = true;  // Reserve top-right
                    }
                    if (r >= size - 9 && c >= 0 && r < size && c < size) {
                        m[r][c] = true;  // Reserve bottom-left
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);       // Top-left
            fp.apply(m, 0, m.length - 7);   // Top-right
            fp.apply(m, m.length - 7, 0);   // Bottom-left
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            int maxIndex = bits.length - 1;
            for (int i = 0; i <= maxIndex; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
            if (maxIndex < order.size() - 1) {
                throw new IllegalArgumentException("Payload data overflows the matrix capacity.");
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

        private static boolean isReserved(int r, int c) {
            int size = 7 + 2 * 2;  // Finder size + quiet zone
            return (r < size && c < size) ||  // Top-left
                   (r < size && c > r - size && c < size - 7 + r) ||  // Top-right
                   (r > r - size && c < size - 7 + r);  // Bottom-left
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            int[][] pattern = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
            };
            for (int r = 0; r < pattern.length; r++) {
                for (int c = 0; c < pattern[r].length; c++) {
                    m[row + r][col + c] = (pattern[r][c] == 1);
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            int[][] pattern = {
                {1, 1, 1, 1, 1, 1, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 1, 1, 1, 0, 1},
                {1, 0, 0, 0, 0, 0, 1},
                {1, 1, 1, 1, 1, 1, 1}
            };
            for (int r = 0; r < pattern.length; r++) {
                for (int c = 0; c < pattern[r].length; c++) {
                    if (m[row + r][col + c] != (pattern[r][c] == 1)) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = -2; r < 9; r++) {
                for (int c = -2; c < 9; c++) {
                    if ((r == -2 || r == 8) || (c == -2 || c == 8)) {
                        cells.add(new int[]{row + r, col + c});
                    }
                }
            }
            return cells;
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
            return checkDimensions(m) && 
                   checkFindersAndQuietZones(m) && 
                   checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && 
                   fp.validate(m, 0, m.length - 7) && 
                   fp.validate(m, m.length - 7, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            int length = readByte(m, 0, 0, false);
            int checksumIndex = 1 + length;
            int expectedChecksum = readByte(m, checksumIndex, length, false);
            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                actualChecksum += readByte(m, i + 1, length, false);
            }
            actualChecksum &= 0xFF;
            return actualChecksum == expectedChecksum;
        }

        private static int readByte(boolean[][] m, int startIndex, int length, boolean bigEndian) {
            int result = 0;
            for (int i = 0; i < 8; i++) {
                int index = startIndex * 8 + i;
                if (bigEndian) {
                    result <<= 1;
                }
                if (index < length * 8) {
                    int[] pos = ModuleMatrix.dataCellsOrder(m.length).get(index);
                    result |= (m[pos[0]][pos[1]] ? 1 : 0);
                }
                if (!bigEndian) {
                    result <<= 1;
                }
            }
            return result;
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Matrix validation failed");
            }

            int length = readByte(m, 0, 0, false);
            int checksumIndex = 1 + length;
            int checksum = readByte(m, checksumIndex, length, false);
            int actualChecksum = 0;
            List<Integer> payloadBytes = new ArrayList<>();
            for (int i = 0; i < length; i++) {
                int byteValue = readByte(m, i + 1, length, false);
                payloadBytes.add(byteValue);
                actualChecksum += byteValue;
            }
            actualChecksum &= 0xFF;
            if (checksum != actualChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            byte[] payloadArray = new byte[payloadBytes.size()];
            for (int i = 0; i < payloadBytes.size(); i++) {
                payloadArray[i] = payloadBytes.get(i).byteValue();
            }
            return new String(payloadArray, java.nio.charset.StandardCharsets.UTF_8);
        }

        private static int readByte(boolean[][] m, int startIndex, int length, boolean bigEndian) {
            int result = 0;
            for (int i = 0; i < 8; i++) {
                int index = startIndex * 8 + i;
                if (bigEndian) {
                    result <<= 1;
                }
                if (index < length * 8) {
                    int[] pos = ModuleMatrix.dataCellsOrder(m.length).get(index);
                    result |= (m[pos[0]][pos[1]] ? 1 : 0);
                }
                if (!bigEndian) {
                    result <<= 1;
                }
            }
            return result;
        }
    }
}