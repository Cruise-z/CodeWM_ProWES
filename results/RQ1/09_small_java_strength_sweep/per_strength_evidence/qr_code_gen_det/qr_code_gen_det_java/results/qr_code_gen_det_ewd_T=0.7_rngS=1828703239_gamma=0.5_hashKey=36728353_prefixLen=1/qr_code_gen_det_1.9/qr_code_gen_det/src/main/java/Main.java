import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - finders - quiet zones - header - checksum

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }

        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(MATRIX_SIZE);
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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            if (payload.length > PAYLOAD_MAX_LENGTH) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte length = (byte) payload.length;
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private static byte calculateChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum & 0xFF);
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length / 8; i++) {
                for (int j = 0; j < 8; j++) {
                    bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + j] ? 1 : 0));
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
            for (int row = 0; row <= 7; row++) {
                for (int col = 0; col <= 7; col++) {
                    m[row][col] = true; // Reserve top-left
                    m[row][m.length - 7 + col] = true; // Reserve top-right
                    m[m.length - 7 + row][col] = true; // Reserve bottom-left
                }
            }
            for (int row = 8; row <= 13; row++) {
                for (int col = 8; col <= 13; col++) {
                    m[row][col] = false; // Unreserve inner white area of top-left
                    m[row][m.length - 13 + col] = false; // Unreserve inner white area of top-right
                    m[m.length - 13 + row][col] = false; // Unreserve inner white area of bottom-left
                }
            }
            for (int row = 9; row <= 11; row++) {
                for (int col = 9; col <= 11; col++) {
                    m[row][col] = true; // Reserve inner black core of top-left
                    m[row][m.length - 11 + col] = true; // Reserve inner black core of top-right
                    m[m.length - 11 + row][col] = true; // Reserve inner black core of bottom-left
                }
            }
            for (int row = 10; row <= 10; row++) {
                for (int col = 10; col <= 10; col++) {
                    m[row][col] = false; // Unreserve white center of top-left
                    m[row][m.length - 10 + col] = false; // Unreserve white center of top-right
                    m[m.length - 10 + row][col] = false; // Unreserve white center of bottom-left
                }
            }
            // Reserve quiet zones
            for (int row = 0; row <= 8; row++) {
                for (int col = 8; col <= 8; col++) {
                    m[row][col] = false;
                    m[row][m.length - 8 + col] = false;
                    m[m.length - 8 + row][col] = false;
                }
            }
            for (int row = 7; row <= 7; row++) {
                for (int col = 0; col <= 7; col++) {
                    m[row][col] = false;
                    m[row][m.length - 7 + col] = false;
                    m[m.length - 7 + row][col] = false;
                }
            }
            for (int row = 8; row <= 8; row++) {
                for (int col = 0; col <= 7; col++) {
                    m[row][col] = false;
                    m[row][m.length - 7 + col] = false;
                    m[m.length - 7 + row][col] = false;
                }
            }
            for (int row = 0; row <= 7; row++) {
                for (int col = 7; col <= 7; col++) {
                    m[row][col] = false;
                    m[row][m.length - 7 + col] = false;
                    m[m.length - 7 + row][col] = false;
                }
            }
            for (int row = 14; row <= 14; row++) {
                for (int col = 0; col <= 7; col++) {
                    m[row][col] = false;
                }
            }
            for (int col = 14; col <= 14; col++) {
                for (int row = 0; row <= 7; row++) {
                    m[row][col] = false;
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, m.length - 7);
            FinderPattern.apply(m, m.length - 7, 0);
        }

        public static List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        private static boolean isReserved(int row, int col) {
            // Top-left
            if ((row >= 0 && row <= 7) && (col >= 0 && col <= 7)) return true;
            // Top-right
            if ((row >= 0 && row <= 7) && (col >= 14 && col <= 21)) return true;
            // Bottom-left
            if ((row >= 14 && row <= 21) && (col >= 0 && col <= 7)) return true;
            // Quiet zones
            if ((row >= 0 && row <= 8) && (col == 8)) return true;
            if ((row == 7) && (col >= 0 && col <= 8)) return true;
            if ((row == 8) && (col >= 0 && col <= 8)) return true;
            if ((row >= 0 && row <= 8) && (col == 7)) return true;
            if ((row == 14) && (col >= 0 && col <= 7)) return true;
            if ((col == 14) && (row >= 0 && col <= 7)) return true;
            return false;
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Too many bits to write");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            if (bitCount > coordinates.size()) {
                throw new IllegalArgumentException("Too many bits requested");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (((r - row) % 2 == 0 && (c - col) % 2 == 0) ||
                            ((r - row) % 2 != 0 && (c - col) % 2 != 0)) {
                        m[r][c] = true;
                    } else {
                        m[r][c] = false;
                    }
                }
            }
            // Center white pixel
            m[row + 3][col + 3] = false;
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    boolean expected;
                    if (((r - row) % 2 == 0 && (c - col) % 2 == 0) ||
                            ((r - row) % 2 != 0 && (c - col) % 2 != 0)) {
                        expected = true;
                    } else {
                        expected = false;
                    }
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            // Check center white pixel
            return !m[row + 3][col + 3];
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) continue;
                    if (!((r >= row && r <= row + 6) && (c >= col && c <= col + 6))) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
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
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) &&
                   FinderPattern.validate(m, 0, m.length - 7) &&
                   FinderPattern.validate(m, m.length - 7, 0) &&
                   checkQuietZone(m, FinderPattern.quietZoneCells(0, 0)) &&
                   checkQuietZone(m, FinderPattern.quietZoneCells(0, m.length - 7)) &&
                   checkQuietZone(m, FinderPattern.quietZoneCells(m.length - 7, 0));
        }

        private static boolean checkQuietZone(boolean[][] m, List<int[]> quietZone) {
            for (int[] coord : quietZone) {
                if (m[coord[0]][coord[1]]) {
                    return false;
                }
            }
            return true;
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            byte length = bytes[0];
            if (length > PAYLOAD_MAX_LENGTH || length < 0) {
                return false;
            }
            byte checksum = bytes[bytes.length - 1];
            byte calculatedChecksum = BitEncoder.calculateChecksum(bytes, 1, length);
            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] bits = ModuleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            byte length = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            if (checksum != BitEncoder.calculateChecksum(bytes, 1, length)) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}