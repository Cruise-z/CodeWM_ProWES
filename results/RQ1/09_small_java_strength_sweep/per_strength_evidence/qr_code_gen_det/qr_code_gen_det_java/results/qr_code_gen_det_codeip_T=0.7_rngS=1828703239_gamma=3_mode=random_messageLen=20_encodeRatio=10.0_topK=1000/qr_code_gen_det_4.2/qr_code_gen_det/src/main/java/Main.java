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
            String decodedPayload = detectPayload(matrix);

            // Ensure everything works as expected
            if (isValid && decodedPayload.equals(payload)) {
                System.out.println("Roundtrip success!");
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
            applyTemplate(m, 0, m[0].length - 7, true);
            applyTemplate(m, m[0].length - 7, 0, true);
        }

        public void placeFinderPatterns(boolean[][] m) {
            applyTemplate(m, 0, 0, true);
            applyTemplate(m, 0, m[0].length - 7, true);
            applyTemplate(m, m[0].length - 7, 0, true);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedFinderCell(i, j) && !isQuietZoneCell(i, j, size)) {
                        coordinates.add(new int[]{i, j});
                    }
                }
            }
            return coordinates;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            if (bits.length == 0) return;

            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > coordinates.size() * 8) {
                throw new IllegalArgumentException("Bits overflow the matrix capacity");
            }

            for (int i = 0; i < coordinates.size(); i++) {
                for (int b = 7; b >= 0; b--) {
                    if (i * 8 + (7 - b) >= bits.length) break;
                    m[coordinates.get(i)[0]][coordinates.get(i)[1]] = bits[i * 8 + (7 - b)];
                    coordinates.remove(coordinates.size() - 1);
                }
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            if (bitCount <= 0) return new boolean[0];

            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            if (bitCount > coordinates.size() * 8) {
                throw new IllegalArgumentException("BitCount overflows the matrix capacity");
            }

            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[coordinates.get(i / 8)][coordinates.get((i / 8))[1]];
            }
            return bits;
        }

        private void applyTemplate(boolean[][] m, int row, int col, boolean value) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (((i % 2 == 0) != (j % 2 == 0) && ((i + j) % 2 == 0))
                            || (Math.abs(i - 3) <= 1 && Math.abs(j - 3) <= 1)
                            || i == 3 && j == 3)
                        m[row + i][col + j] = value;
                }
            }
        }

        private void reserveCells(boolean[][] m, int row, int col, int size, boolean value) {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    m[row + i][col + j] = value;
                }
            }
        }

        private void reserveQuietZones(boolean[][] m) {
            for (int i : new int[]{0, m[0].length - 7}) {
                for (int j : new int[]{0, m[0].length - 7}) {
                    reserveCells(m, i - 1, j - 1, 9, true);
                }
            }
        }

        private void reserveCellQuietZones(List<int[]> coordinates, int row, int col) {
            for (int i : new int[]{row - 8, row + 7}) {
                for (int j : new int[]{col - 8, col + 7}) {
                    reserveCellsAround(coordinates, i, j, 8, true);
                }
            }
        }

        private void reserveCellsAround(List<int[]> coordinates, int row, int col, int size, boolean value) {
            for (int i = Math.max(0, row); i <= Math.min(MATRIX_SIZE, row + size - 1); i++) {
                for (int j = Math.max(0, col); j <= Math.min(MATRIX_SIZE, col + size - 1); j++) {
                    reserveCell(coordinates, i, j, value);
                }
            }
        }

        private void reserveCell(List<int[]> coordinates, int row, int col, boolean value) {
            for (Iterator<int[]> iter = coordinates.iterator(); iter.hasNext();) {
                int[] coordinate = iter.next();
                if (coordinate[0] == row && coordinate[1] == col) iter.remove();
            }
        }

        public boolean isReservedFinderCell(int row, int col) {
            for (int i : new int[]{0, MATRIX_SIZE - 7}) {
                for (int j : new int[]{0, MATRIX_SIZE - 7}) {
                    if (Math.abs(i - row) <= 7 && Math.abs(j - col) <= 7) return true;
                }
            }
            return Math.abs(row - 14) <= 7 && Math.abs(col - 0) <= 7;
        }

        public boolean isQuietZoneCell(int row, int col, int size) {
            for (int i : new int[]{0, size - 7}) {
                for (int j : new int[]{0, size - 7}) {
                    if (((row - i) >= -1 && row <= i + 8)
                            || ((col - j) >= -1 && col <= j + 8)) return true;
                }
            }
            if (((row - 14) >= -1 && row <= 14 + 8)
                    || ((col - 0) >= -1 && col <= 0 + 8)) return true;
            return false;
        }
    }

    private static class FinderPattern {
        public static final boolean[][] FINDER_PATTERN = new boolean[7][7];
        public static final boolean QUIET_ZONE = true;

        static {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    FINDER_PATTERN[i][j] =
                        (((i % 2 == 0) != (j % 2 == 0) && ((i + j) % 2 == 0))
                                || (Math.abs(i - 3) <= 1 && Math.abs(j - 3) <= 1)
                                || i == 3 && j == 3)
                        ? true : false;
                }
            }
        }

        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[row + i][col + j] = FINDER_PATTERN[i][j];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (m[row + i][col + j] != FINDER_PATTERN[i][j]) {
                        return false;
                    }
                }
            }
            // Additional quiet zone check needed
            for (int i : new int[]{-1, 8}) {
                for (int j : new int[]{-1, 8}) {
                    if (!((row + i >= 0) && row <= i + MATRIX_SIZE &&
                          (col + j >= 0) && col <= j + MATRIX_SIZE &&
                          m[row + i][col + j] == QUIET_ZONE)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i : new int[]{-1, 8}) {
                for (int j : new int[]{-1, 8}) {
                    for (int x = Math.max(0, row + i); x <= Math.min(MATRIX_SIZE, row + i + MATRIX_SIZE); x++) {
                        for (int y = Math.max(0, col + j); y <= Math.min(MATRIX_SIZE, col + j + MATRIX_SIZE); y++) {
                            cells.add(new int[]{x, y});
                        }
                    }
                }
            }
            return cells;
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
            return checkDimensions(m) 
                   && checkFindersAndQuietZones(m) 
                   && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == MATRIX_SIZE);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            for (int i : new int[]{0, m[0].length - 7}) {
                for (int j : new int[]{0, m[0].length - 7}) {
                    if (!new FinderPattern().validate(m, i, j)) return false;
                }
            }
            if (!new FinderPattern().validate(m, m[0].length - 7, 0)) return false;
            // Additional quiet zone check needed
            for (int i : new int[]{0, m[0].length - 7}) {
                for (int j : new int[]{0, m[0].length - 7}) {
                    for (int x = Math.max(0, i - 8); x <= Math.min(MATRIX_SIZE, i + MATRIX_SIZE + 7); x++) {
                        for (int y = Math.max(0, j - 8); y <= Math.min(MATRIX_SIZE, j + MATRIX_SIZE + 7); y++) {
                            if (!((x >= i) && x <= i + MATRIX_SIZE &&
                                  (y >= j) && y <= j + MATRIX_SIZE &&
                                  m[x][y])) return true; // Assuming all quiet zone cells are white (false).
                        }
                    }
                }
            }
            if (!((m[MATRIX_SIZE - 7][0] || m[MATRIX_SIZE][0])
                    || !(m[MATRIX_SIZE][0 - 7] || m[0 - 7][0]))) return true;
            if (!((m[MATRIX_SIZE][0 - 7] || m[0 - 7][0])
                    || !(m[MATRIX_SIZE][0 - 7] || m[0 - 7][0]))) return true;
            if (!((m[MATRIX_SIZE][0 - 7] || m[0 - 7][0])
                    || !(m[MATRIX_SIZE][0 - 7] || m[0 - 7][0]))) return true;
            // Assuming all quiet zone cells are white (false).
            // Additional checks can be implemented if required
            // Return true for valid, return false otherwise
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            byte[] bytes = new BitEncoder().fromBitsToBytes(
                    new ModuleMatrix().readBits(m, MODULE_SIZE * MODULE_SIZE * 8)
                    );
            if (bytes.length <= 2) return false;
            byte expectedLength = bytes[0];
            byte expectedChecksum = bytes[bytes.length - 1];
            
            byte checksum = new BitEncoder().computeChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));

            if (expectedLength != bytes.length - 2 || expectedChecksum != checksum) {
                return false;
            }
            return true;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) throw new IllegalArgumentException("Invalid QR Code matrix");
            byte[] bytes = new BitEncoder().fromBitsToBytes(
                        new ModuleMatrix().readBits(m, MODULE_SIZE * MODULE_SIZE * 8)
                    );
            if (bytes.length <= 2) throw new IllegalArgumentException("Invalid QR Code matrix");
            byte expectedLength = bytes[0];
            byte expectedChecksum = bytes[bytes.length - 1];
            
            byte checksum = new BitEncoder().computeChecksum(Arrays.copyOfRange(bytes, 1, bytes.length - 1));

            if (expectedLength != bytes.length - 2 || expectedChecksum != checksum) {
                throw new IllegalArgumentException("Checksum does not match");
            }
            byte[] dataBytes = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            
            String decodedPayload = new String(dataBytes, StandardCharsets.UTF_8);  
            if (decodedPayload.getBytes(StandardCharsets.UTF_8).length != expectedLength){
                throw new IllegalArgumentException("Invalid payload length");
            }
            return decodedPayload;
        }
    }
}