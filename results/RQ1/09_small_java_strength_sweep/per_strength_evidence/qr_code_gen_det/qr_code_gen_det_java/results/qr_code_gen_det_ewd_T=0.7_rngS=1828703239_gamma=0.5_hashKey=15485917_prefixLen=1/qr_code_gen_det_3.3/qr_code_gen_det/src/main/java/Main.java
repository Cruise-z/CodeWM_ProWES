import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output, just deterministic operations
        assert valid;
        assert fixture.equals(detectedPayload);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] packet = bitEncoder.buildPacket(bitEncoder.utf8Bytes(payload));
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
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum(payload);
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0, k = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 7; j >= 0; j--, k++) {
                    bits[k] = (b & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length is not multiple of 8");
            }
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0, k = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++, k++) {
                    if (bits[k]) {
                        b |= 1 << (7 - j);
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }

        private byte checksum(byte[] payload) {
            byte sum = 0;
            for (byte b : payload) {
                sum += b;
            }
            return sum;
        }
    }

    private static class ModuleMatrix {
        public static final int SIZE = 21;
        public static final int QUIET_ZONE = 1;
        public static final int FINDER_SIZE = 7;
        
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            int qz = QUIET_ZONE;
            int fs = FINDER_SIZE;

            // Top-left
            clearZone(m, 0 - qz, 0 - qz, fs + 2 * qz, fs + 2 * qz);
            
            // Top-right
            clearZone(m, 0 - qz, SIZE - fs + qz, fs + 2 * qz, fs + 2 * qz);
            
            // Bottom-left
            clearZone(m, SIZE - fs + qz, 0 - qz, fs + 2 * qz, fs + 2 * qz);
        }

        private void clearZone(boolean[][] m, int startRow, int startCol, int rows, int cols) {
            for (int i = 0; i < rows; i++) {
                int r = startRow + i;
                if (r < 0 || r >= SIZE) continue;
                for (int j = 0; j < cols; j++) {
                    int c = startCol + j;
                    if (c < 0 || c >= SIZE) continue;
                    m[r][c] = false; // Reserve by setting to false (white)
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);  // Top-left
            fp.apply(m, 0, 14);  // Top-right
            fp.apply(m, 14, 0);  // Bottom-left
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            // Row-major, skipping reserved cells for finder and quiet zones
            // This is a simplified implementation, assuming reserved cells are already marked as false (white)
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!m[row][col]) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Bit count too large for matrix");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;
        
        public void apply(boolean[][] m, int row, int col) {
            // Apply 3x3 black core at (3,3) position of the template
            for (int i = 0; i < SIZE; i++) {
                int r = row + i;
                if (r < 0 || r >= m.length) continue;
                for (int j = 0; j < SIZE; j++) {
                    int c = col + j;
                    if (c < 0 || c >= m[r].length) continue;
                    if (((i == 0 || j == 0 || i == SIZE - 1 || j == SIZE - 1)) ||
                        ((i == 3 && j >= 2 && j <= 4) || (j == 3 && i >= 2 && i <= 4))) {
                        m[r][c] = true; // Black
                    } else {
                        m[r][c] = false; // White
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate the pattern matches the expected template with quiet zones
            if (!isQuietZone(m, row - QUIET_ZONE, col - QUIET_ZONE, QUIET_ZONE, QUIET_ZONE)) return false;
            if (!isQuietZone(m, row - QUIET_ZONE, col + SIZE, QUIET_ZONE, QUIET_ZONE)) return false;
            if (!isQuietZone(m, row + SIZE, col - QUIET_ZONE, QUIET_ZONE, QUIET_ZONE)) return false;
            
            // Validate the core finder pattern
            for (int i = 0; i < SIZE; i++) {
                int r = row + i;
                if (r < 0 || r >= m.length) continue;
                for (int j = 0; j < SIZE; j++) {
                    int c = col + j;
                    if (c < 0 || c >= m[r].length) continue;
                    if ((((i == 0 || j == 0 || i == SIZE - 1 || j == SIZE - 1)) ||
                         ((i == 3 && j >= 2 && j <= 4) || (j == 3 && i >= 2 && i <= 4))) != m[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean isQuietZone(boolean[][] m, int startRow, int startCol, int rows, int cols) {
            for (int i = 0; i < rows; i++) {
                int r = startRow + i;
                if (r < 0 || r >= m.length) continue;
                for (int j = 0; j < cols; j++) {
                    int c = startCol + j;
                    if (c < 0 || c >= m[r].length) continue;
                    if (m[r][c]) {
                        return false; // Expected white
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZoneCells = new ArrayList<>();
            // Gather cells in the quiet zones surrounding the finder pattern
            gatherQuietZone(m -> quietZoneCells.add(new int[]{m[0], m[1]}), row - QUIET_ZONE, col - QUIET_ZONE, QUIET_ZONE, QUIET_ZONE);
            gatherQuietZone(m -> quietZoneCells.add(new int[]{m[0], m[1]}), row - QUIET_ZONE, col + SIZE, QUIET_ZONE, QUIET_ZONE);
            gatherQuietZone(m -> quietZoneCells.add(new int[]{m[0], m[1]}), row + SIZE, col - QUIET_ZONE, QUIET_ZONE, QUIET_ZONE);
            return quietZoneCells;
        }

        private void gatherQuietZone(CoordinateConsumer consumer, int startRow, int startCol, int rows, int cols) {
            for (int i = 0; i < rows; i++) {
                int r = startRow + i;
                if (r < 0 || r >= ModuleMatrix.SIZE) continue;
                for (int j = 0; j < cols; j++) {
                    int c = startCol + j;
                    if (c < 0 || c >= ModuleMatrix.SIZE) continue;
                    consumer.consume(new int[]{r, c});
                }
            }
        }

        @FunctionalInterface
        interface CoordinateConsumer {
            void consume(int[] coordinates);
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
            if (!checkDimensions(m)) return false;
            if (!checkFindersAndQuietZones(m)) return false;
            if (!checkHeaderAndChecksum(m)) return false;
            return true;
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(m, 0, 0)) return false; // Top-left
            if (!fp.validate(m, 0, 14)) return false; // Top-right
            if (!fp.validate(m, 14, 0)) return false; // Bottom-left
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            int bitCount = (m[0][0] ? 0 : 1) * 8 + (m[0][1] ? 0 : 1) * 4 + (m[0][2] ? 0 : 1) * 2 + (m[0][3] ? 0 : 1);
            if (bitCount > 255) {
                return false; // Invalid header length
            }
            byte[] packet = be.fromBitsToBytes(mm.readBits(m, bitCount + 3)); // Header, payload, checksum
            if (packet.length < 3) {
                return false; // Header or checksum is missing
            }
            if (bitCount != packet[0]) {
                return false; // Header does not match actual length
            }
            if (be.checksum(sliceArray(packet, 1, packet.length - 2)) != packet[packet.length - 1]) {
                return false; // Checksum mismatch
            }
            return true;
        }

        private byte[] sliceArray(byte[] array, int start, int end) {
            if (end > array.length || start < 0 || end - start < 0) {
                throw new IllegalArgumentException("Invalid range");
            }
            byte[] slice = new byte[end - start];
            System.arraycopy(array, start, slice, 0, end - start);
            return slice;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Matrix is not valid");
            }
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            Validator val = new Validator();

            // Read the first 4 bits for the header length
            boolean[] lengthBits = mm.readBits(m, 4);
            int bitCount = 0;
            for (int i = 0; i < lengthBits.length; i++) {
                bitCount |= lengthBits[i] ? (1 << (3 - i)) : 0;
            }
            if (bitCount > 255) {
                throw new IllegalArgumentException("Payload too large");
            }
            // Read the full packet
            boolean[] packetBits = mm.readBits(m, bitCount + 3);
            byte[] packet = be.fromBitsToBytes(packetBits);
            
            if (!val.checkHeaderAndChecksum(new ModuleMatrix() {
                @Override
                public boolean[][] newMatrix(int size) {
                    return m;
                }

                @Override
                public void reserveFinderZones(boolean[][] m) {}

                @Override
                public void placeFinderPatterns(boolean[][] m) {}

                @Override
                public List<int[]> dataCellsOrder(int size) {
                    return super.dataCellsOrder(size);
                }

                @Override
                public void writeBits(boolean[][] m, boolean[] bits) {}

                @Override
                public boolean[] readBits(boolean[][] m, int bitCount) {
                    return packetBits;
                }
            })) {
                throw new IllegalArgumentException("Header or checksum mismatch");
            }
            
            // Decode the payload
            String result = new String(be.fromBitsToBytes(mm.readBits(m, bitCount)), java.nio.charset.StandardCharsets.UTF_8);
            
            if (!result.equals(be.utf8Bytes(result))) {
                throw new IllegalArgumentException("Decoding failure");
            }
            return result;
        }

        public boolean validate(boolean[][] m) {
            Validator validator = new Validator();
            return validator.isValid(m);
        }
    }
}