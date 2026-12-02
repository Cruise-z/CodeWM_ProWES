import java.util.*;

class Main {
    private static final int MATRIX_SIZE = 21;

    public static void main(String[] args) {
        // Example usage of public static methods for testing
        try {
            String payload = "HELLO";
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);

            // Ensure everything works as expected
            if (isValid && detectedPayload.equals(payload)) {
                System.out.println("Roundtrip successful");
            }
        } catch (IllegalArgumentException e) {
            // Handle potential exceptions during encoding, decoding, etc.
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);
        boolean[][] matrix = new ModuleMatrix().newMatrix(MATRIX_SIZE);

        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);
        new ModuleMatrix().writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > Byte.MAX_VALUE) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte lengthByte = (byte) payload.length;
            byte checksum = computeChecksum(payload);

            byte[] packet = new byte[payload.length + 2];
            packet[0] = lengthByte;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    if (bits[i * 8 + (7 - j)]) {
                        bytes[i] |= (1 << j);
                    }
                }
            }
            return bytes;
        }

        private byte computeChecksum(byte[] bytes) {
            byte checksum = 0;
            for (byte b : bytes) {
                checksum += b;
            }
            return checksum;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            applyTemplate(m, 0, 0, true);
            applyTemplate(m, 0, m.length - 7, true);
            applyTemplate(m, m.length - 7, 0, true);
        }

        public void placeFinderPatterns(boolean[][] m) {
            applyTemplate(m, 0, 0, false);
            applyTemplate(m, 0, m.length - 7, false);
            applyTemplate(m, m.length - 7, 0, false);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedFinderCell(i, j) && !isQuietZoneCell(i, j, size - 7, size - 7) &&
                            !isQuietZoneCell(i, j, 0, size - 7) && !isQuietZoneCell(i, j, size - 7, 0) &&
                            !isAlignmentCell(i, j, size - 7, size - 7) && !isAlignmentCell(i, j, 0, size - 7) &&
                            !isAlignmentCell(i, j, size - 7, 0) && !isTimingPatternCell(i, j) &&
                            !isDarkModuleCell(i, j, size - 7)) {
                        cells.add(new int[]{i, j});
                    }
                }
            }
            Collections.sort(cells, Comparator.<int[]>comparingInt(a -> a[0]).thenComparingInt(a -> a[1]));
            return cells;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataCells = dataCellsOrder(m.length);
            if (bits.length > dataCells.size() * 8) {
                throw new IllegalArgumentException("Too many bits for the matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                m[dataCells.get(i / 8)][dataCells.get(i / 8)][i % 8] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataCells = dataCellsOrder(m.length);
            if (bitCount / 8 > dataCells.size()) {
                throw new IllegalArgumentException("Too many bits requested");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[dataCells.get(i / 8)][dataCells.get(i / 8)][i % 8];
            }
            return bits;
        }

        private void applyTemplate(boolean[][] m, int row, int col, boolean quietZone) {
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length) {
                        if (Math.abs(i) <= 1 && Math.abs(j) <= 1 || Math.abs(i) >= 5 && Math.abs(j) >= 5 ||
                                Math.abs(i) == 3 && Math.abs(j) == 3 || i == 0 && j == 0) {
                            if (!quietZone || i == 0 && j == 0) {
                                m[row + i][col + j] = true;
                            } else {
                                m[row + i][col + j] = false;
                            }
                        } else {
                            if (quietZone) {
                                m[row + i][col + j] = false;
                            } else {
                                if (Math.abs(i) <= 3 && Math.abs(j) <= 3 || Math.abs(i) >= 3 && Math.abs(j) >= 3 ||
                                        i == 0 && j == 0) {
                                    m[row + i][col + j] = true;
                                } else {
                                    m[row + i][col + j] = false;
                                }
                            }
                        }
                    }
                }
            }
        }

        private boolean isReservedFinderCell(int row, int col) {
            return (row <= 7 && col <= 7) || (row <= 7 && col >= (MATRIX_SIZE - 8)) || (row >= (MATRIX_SIZE - 8) && col <= 7);
        }

        private boolean isQuietZoneCell(int row, int col, int finderRow, int finderCol) {
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (Math.abs(i) >= 8 && Math.abs(j) >= 8) continue;
                    if (row == finderRow + i && col == finderCol + j) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean isAlignmentCell(int row, int col, int finderRow, int finderCol) {
            // Placeholder implementation, adjust as necessary based on alignment patterns
            return (row == finderRow + 7 / 2 && col == finderCol + 7 / 2);
        }

        private boolean isTimingPatternCell(int row, int col) {
            // Timing pattern along rows 6 and columns 6
            if ((row == 6 && col > 7 && col < MATRIX_SIZE - 8) ||
                (row > 7 && row < MATRIX_SIZE - 8 && col == 6)) {
                return (row + col) % 2 == 0;
            }
            return false;
        }

        private boolean isDarkModuleCell(int row, int col, int finderBottomLeftCol) {
            // Dark module at position (MODULE_SIZE - 8, MODULE_SIZE - 8)
            if (row == MATRIX_SIZE - 8 && col == finderBottomLeftCol + 8) {
                return true;
            }
            return false;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? "#" : ".");
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            if (!checkDimensions(m)) {
                return false;
            }
            if (!checkFindersAndQuietZones(m)) {
                return false;
            }
            if (!checkHeaderAndChecksum(m)) {
                return false;
            }
            // Additional checks can be added here as necessary

            return true;
        }

        public boolean checkDimensions(boolean[][] m) {
            if (m.length != MATRIX_SIZE || Arrays.stream(m).anyMatch(row -> row.length != MATRIX_SIZE)) {
                return false;
            }
            return true;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            if (!new ModuleMatrix().isReservedFinderCell(0, 0) ||
                !new ModuleMatrix().isReservedFinderCell(0, MATRIX_SIZE - 7) ||
                !new ModuleMatrix().isReservedFinderCell(MATRIX_SIZE - 7, 0) ||
                !checkFinderPattern(m, 0, 0) ||
                !checkFinderPattern(m, 0, MATRIX_SIZE - 7) ||
                !checkFinderPattern(m, MATRIX_SIZE - 7, 0) ||
                !checkQuietZones(m)) {
                return false;
            }
            // Additional checks for other finder patterns and quiet zones can be implemented here
            return true;
        }

        public boolean checkFinderPattern(boolean[][] m, int row, int col) {
            // Implement FinderPattern.validate logic here
            // This is a placeholder implementation
            for (int i = 0; i <= 7; i++) {
                for (int j = 0; j <= 7; j++) {
                    boolean expected;
                    if (Math.abs(i - 7 / 2) <= 1 && Math.abs(j - 7 / 2) <= 1) {
                        expected = true;
                    } else {
                        expected = Math.abs(i - 7 / 2) >= 3 && Math.abs(j - 7 / 2) >= 3;
                    }
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean checkQuietZones(boolean[][] m) {
            // Implement FinderPattern.quietZoneCells logic here
            // This is a placeholder implementation
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (Math.abs(i) <= 8 && Math.abs(j) <= 8) continue;
                    if (((row == 7 / 2 && Math.abs(i - 7 / 2) <= 8) ||
                        (row - 7 / 2 == MATRIX_SIZE - 7 / 2 && Math.abs(i - 7 / 2) <= 8)) &&
                       ((col == 7 / 2 && Math.abs(j - 7 / 2) <= 8) ||
                        (col - 7 / 2 == MATRIX_SIZE - 7 / 2 && Math.abs(j - 7 / 2) <= 8))) {
                        return m[i][j] == false;
                    }
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            byte[] bytes = new BitEncoder().fromBitsToBytes(new ModuleMatrix().readBits(m, m.length * m[0].length));
            if (bytes.length < 2) {
                return false;
            }
            byte expectedLength = bytes[0];
            byte computedChecksum = new BitEncoder().computeChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));

            if (expectedLength != bytes.length - 2 || computedChecksum != bytes[bytes.length - 1]) {
                return false;
            }
            // Additional checks can be implemented here as necessary

            return true;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid QR Code matrix");
            }
            byte[] bytes = new BitEncoder().fromBitsToBytes(new ModuleMatrix().readBits(m, m.length * m[0].length - 8));

            // Verify payload length and checksum
            if (bytes.length == 0) {
                return "";
            }
            byte expectedLength = bytes[0];
            byte computedChecksum = new BitEncoder().computeChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));

            if (expectedLength != bytes.length - 2 || computedChecksum != bytes[bytes.length - 1]) {
                throw new IllegalArgumentException("Checksum failed");
            }

            // Decode the payload bytes back to the original text
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            String decodedPayload = new String(payloadBytes, StandardCharsets.UTF_8);
            if (decodedPayload.getBytes(StandardCharsets.UTF_8).length != payloadBytes.length) {
                throw new IllegalArgumentException("Invalid payload");
            }
            return decodedPayload;
        }
    }
}