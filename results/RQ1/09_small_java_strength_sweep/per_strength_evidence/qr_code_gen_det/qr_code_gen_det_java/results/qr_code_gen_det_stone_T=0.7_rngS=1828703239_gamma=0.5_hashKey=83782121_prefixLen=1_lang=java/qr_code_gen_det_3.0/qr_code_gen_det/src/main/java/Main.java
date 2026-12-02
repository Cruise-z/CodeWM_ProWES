import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Payload overflow or corruption detected");
        }

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String rendered = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detected = detectPayload(matrix);
    }

    static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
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

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 0x80 >> (i % 8);
                }
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int i = -2; i <= 8; i++) {
                for (int j = -2; j <= 8; j++) {
                    setIfInBounds(m, 0 + i, 0 + j, true); // TL
                    setIfInBounds(m, 0 + i, 14 + j, true); // TR
                    setIfInBounds(m, 14 + i, 0 + j, true); // BL
                }
            }
        }

        private static void setIfInBounds(boolean[][] matrix, int row, int col, boolean value) {
            if (row >= 0 && row < matrix.length && col >= 0 && col < matrix[row].length) {
                matrix[row][col] = value;
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0); // TL
            fp.apply(m, 0, 14); // TR
            fp.apply(m, 14, 0); // BL
        }

        static List<int[]> dataCellsOrder(int size) {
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
            return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static final boolean[][] TEMPLATE = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        static void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = TEMPLATE[i][j];
                }
            }
            for (int i = -2; i <= 8; i++) {
                for (int j = -2; j <= 8; j++) {
                    if ((Math.abs(i) == 2 || Math.abs(j) == 2) && Math.max(Math.abs(i), Math.abs(j)) != 2) {
                        setIfInBounds(m, row + i, col + j, false); // Quiet zone
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (m[row + i][col + j] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            for (int i = -2; i <= 8; i++) {
                for (int j = -2; j <= 8; j++) {
                    if ((Math.abs(i) == 2 || Math.abs(j) == 2) && Math.max(Math.abs(i), Math.abs(j)) != 2) {
                        if (m[row + i][col + j]) {
                            return false; // Quiet zone must be white
                        }
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -2; i <= 8; i++) {
                for (int j = -2; j <= 8; j++) {
                    if ((Math.abs(i) == 2 || Math.abs(j) == 2) && Math.max(Math.abs(i), Math.abs(j)) != 2) {
                        cells.add(new int[]{row + i, col + j});
                    }
                }
            }
            return cells;
        }
    }

    static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? "#" : ".");
                }
                sb.append("\n");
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
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] headerAndPayload = ModuleMatrix.readBits(m, 196);
            byte[] headerAndPayloadBytes = BitEncoder.fromBitsToBytes(headerAndPayload);
            byte length = headerAndPayloadBytes[0];
            byte checksum = headerAndPayloadBytes[length + 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += headerAndPayloadBytes[i];
            }
            calculatedChecksum %= 256;
            return length >= 0 && length <= 193 && checksum == calculatedChecksum;
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.checkDimensions(m) || !Validator.checkFindersAndQuietZones(m)) {
                throw new IllegalArgumentException("Invalid or corrupted matrix");
            }
            boolean[] headerAndPayload = ModuleMatrix.readBits(m, 196);
            byte[] headerAndPayloadBytes = BitEncoder.fromBitsToBytes(headerAndPayload);
            byte length = headerAndPayloadBytes[0];
            byte checksum = headerAndPayloadBytes[length + 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i <= length; i++) {
                calculatedChecksum += headerAndPayloadBytes[i];
            }
            calculatedChecksum %= 256;
            if (checksum != calculatedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(headerAndPayloadBytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}