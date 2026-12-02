import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no IO operations here
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        Validator validator = new Validator();
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload too large");
            }
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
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
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            // Reserve zones for finder patterns
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true; // Top-left
                    m[i][m.length - 7 + j] = true; // Top-right
                    m[m.length - 7 + i][j] = true; // Bottom-left
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0); // Top-left
            finderPattern.apply(m, 0, m.length - 7); // Top-right
            finderPattern.apply(m, m.length - 7, 0); // Bottom-left
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j)) {
                        coordinates.add(new int[]{i, j});
                    }
                }
            }
            return coordinates;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            // Check if the cell is within a finder pattern or its quiet zone
            return (row < 8 && col < 8) || (row < 8 && col >= m.length - 8) || (row >= m.length - 8 && col < 8);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // Apply 7x7 finder pattern
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = (i == 0 || j == 0 || i == 6 || j == 6 || (i == 3 && j == 3));
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 finder pattern
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (m[row + i][col + j] != ((i == 0 || j == 0 || i == 6 || j == 6 || (i == 3 && j == 3)))) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            // Return quiet zone cells for a finder pattern
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i < 0 || j < 0 || i > 6 || j > 6) && isValidCoordinate(row + i, col + j)) {
                        quietZone.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZone;
        }

        private boolean isValidCoordinate(int row, int col) {
            // Check if coordinate is within matrix bounds
            return row >= 0 && row < 21 && col >= 0 && col < 21;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            if (!finderPattern.validate(m, 0, 0) || !finderPattern.validate(m, 0, m.length - 7) || !finderPattern.validate(m, m.length - 7, 0)) {
                return false;
            }
            // Check quiet zones
            for (int[] cell : finderPattern.quietZoneCells(0, 0)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : finderPattern.quietZoneCells(0, m.length - 7)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : finderPattern.quietZoneCells(m.length - 7, 0)) {
                if (m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, 256); // Read up to 256 bits for header and data
            BitEncoder bitEncoder = new BitEncoder();
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }
            byte length = bytes[0];
            if (length + 2 > bytes.length) {
                return false;
            }
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += bytes[i + 1];
            }
            return checksum == bytes[length + 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, 256); // Read up to 256 bits for header and data
            BitEncoder bitEncoder = new BitEncoder();
            byte[] bytes = bitEncoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                throw new IllegalArgumentException("Corrupted header");
            }
            byte length = bytes[0];
            if (length + 2 > bytes.length) {
                throw new IllegalArgumentException("Corrupted data");
            }
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += bytes[i + 1];
            }
            if (checksum != bytes[length + 1]) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(bytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }

        private boolean validate(boolean[][] m) {
            Validator validator = new Validator();
            return validator.isValid(m);
        }
    }
}