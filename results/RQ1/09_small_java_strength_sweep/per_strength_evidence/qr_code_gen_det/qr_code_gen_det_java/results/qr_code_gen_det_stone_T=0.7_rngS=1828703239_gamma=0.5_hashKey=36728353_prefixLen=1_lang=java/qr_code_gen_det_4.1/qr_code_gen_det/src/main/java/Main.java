import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(utf8Bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);
        
        boolean[][] matrix = new ModuleMatrix().newMatrix(21);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);
        
        if (bits.length > new ModuleMatrix().dataCellsOrder(21).size()) {
            throw new IllegalArgumentException("Payload overflow capacity");
        }
        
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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return new Detector().decode(matrix);
    }

    static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;
            
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[payload.length + 1] = checksum;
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
            for (int i = 0; i < bits.length; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i + j]) {
                        b |= 1 << (7 - j);
                    }
                }
                bytes[i / 8] = b;
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        private static final int MATRIX_SIZE = 21;
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row < FINDER_SIZE; row++) {
                for (int col = 0; col < FINDER_SIZE; col++) {
                    m[row][col] = true;
                    m[row][col + (MATRIX_SIZE - FINDER_SIZE)] = true;
                    m[row + (MATRIX_SIZE - FINDER_SIZE)][col] = true;
                }
            }
            addQuietZone(m, 0, 0);
            addQuietZone(m, 0, MATRIX_SIZE - FINDER_SIZE);
            addQuietZone(m, MATRIX_SIZE - FINDER_SIZE, 0);
        }

        private void addQuietZone(boolean[][] m, int startRow, int startCol) {
            for (int row = startRow - QUIET_ZONE; row <= startRow + FINDER_SIZE + QUIET_ZONE; row++) {
                for (int col = startCol - QUIET_ZONE; col <= startCol + FINDER_SIZE + QUIET_ZONE; col++) {
                    if (row >= 0 && col >= 0 && row < MATRIX_SIZE && col < MATRIX_SIZE) {
                        m[row][col] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            for (int row = 0; row < MATRIX_SIZE; row += (MATRIX_SIZE - FINDER_SIZE)) {
                for (int col = 0; col < MATRIX_SIZE; col += (MATRIX_SIZE - FINDER_SIZE)) {
                    if (!(row == 0 && col == (MATRIX_SIZE - FINDER_SIZE))) {
                        pattern.apply(m, row, col);
                    }
                }
            }
            // Center finder not used for 21x21 matrix
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(cellType(row, col))) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        private boolean isReserved(char type) {
            return type == 'f'; // 'f' stands for Finder
        }

        private char cellType(int row, int col) {
            if ((col < FINDER_SIZE || col >= MATRIX_SIZE - FINDER_SIZE) && (row < FINDER_SIZE || row >= MATRIX_SIZE - FINDER_SIZE)) {
                return 'f'; // Finder
            }
            return '.';
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] position = cells.get(i);
                m[position[0]][position[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bitCount; i++) {
                int[] position = cells.get(i);
                bits[i] = m[position[0]][position[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        private static final int FINDER_SIZE = 7;
        private static final int INNER_SQUARE = 5;
        private static final int CORE = 3;
        private static final int CENTER = 1;

        public void apply(boolean[][] m, int row, int col) {
            // Outer Border
            for (int r = row; r < row + FINDER_SIZE; r++) {
                for (int c = col; c < col + FINDER_SIZE; c++) {
                    m[r][c] = true;
                }
            }
            // White Inner Square
            for (int r = row + 1; r < row + INNER_SQUARE; r++) {
                for (int c = col + 1; c < col + INNER_SQUARE; c++) {
                    m[r][c] = false;
                }
            }
            // Dark Square
            for (int r = row + 2; r < row + CORE; r++) {
                for (int c = col + 2; c < col + CORE; c++) {
                    m[r][c] = true;
                }
            }
            // Center Dot
            m[row + 3][col + 3] = false;
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Check Outer Border
            for (int r = row; r < row + FINDER_SIZE; r++) {
                for (int c = col; c < col + FINDER_SIZE; c++) {
                    if (((r == row || r == row + FINDER_SIZE - 1 || c == col || c == col + FINDER_SIZE - 1) && !m[r][c])) {
                        return false;
                    }
                }
            }
            // Check White Inner Square
            for (int r = row + 1; r < row + INNER_SQUARE; r++) {
                for (int c = col + 1; c < col + INNER_SQUARE; c++) {
                    if (m[r][c]) {
                        return false;
                    }
                }
            }
            // Check Black Square
            for (int r = row + 2; r < row + CORE; r++) {
                for (int c = col + 2; c < col + CORE; c++) {
                    if (!m[r][c]) {
                        return false;
                    }
                }
            }
            // Check Center Dot
            return !m[row + 3][col + 3];
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + FINDER_SIZE; r++) {
                for (int c = col - 1; c <= col + FINDER_SIZE; c++) {
                    if (r >= 0 && col >= 0 && r < ModuleMatrix.MATRIX_SIZE && col < ModuleMatrix.MATRIX_SIZE) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }
    }

    static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean pixel : row) {
                    sb.append(pixel ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == ModuleMatrix.MATRIX_SIZE && 
                   m[0].length == ModuleMatrix.MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 0, 0) &&
                   pattern.validate(m, 0, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_SIZE) &&
                   pattern.validate(m, ModuleMatrix.MATRIX_SIZE - ModuleMatrix.FINDER_SIZE, 0);
            // Center finder not used for 21x21 matrix
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> cells = new ModuleMatrix().dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            boolean[] headerBytes = new ModuleMatrix().readBits(m, 8 + 8 + 8); // Length (1 byte) + Data (1 byte) + Checksum (1 byte)
            byte length = (byte) ((headerBytes[0] ? 0x80 : 0) |
                                  (headerBytes[1] ? 0x40 : 0) |
                                  (headerBytes[2] ? 0x20 : 0) |
                                  (headerBytes[3] ? 0x10 : 0) |
                                  (headerBytes[4] ? 0x08 : 0) |
                                  (headerBytes[5] ? 0x04 : 0) |
                                  (headerBytes[6] ? 0x02 : 0) |
                                  (headerBytes[7] ? 0x01 : 0));
            byte checksum = (byte) ((headerBytes[16] ? 0x80 : 0) |
                                   (headerBytes[17] ? 0x40 : 0) |
                                   (headerBytes[18] ? 0x20 : 0) |
                                   (headerBytes[19] ? 0x10 : 0) |
                                   (headerBytes[20] ? 0x08 : 0) |
                                   (headerBytes[21] ? 0x04 : 0) |
                                   (headerBytes[22] ? 0x02 : 0) |
                                   (headerBytes[23] ? 0x01 : 0));
            byte recalculatedChecksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = (byte) ((headerBytes[8 + (i * 8 + 0) % 8] ? 0x80 : 0) |
                                  (headerBytes[8 + (i * 8 + 1) % 8] ? 0x40 : 0) |
                                  (headerBytes[8 + (i * 8 + 2) % 8] ? 0x20 : 0) |
                                  (headerBytes[8 + (i * 8 + 3) % 8] ? 0x10 : 0) |
                                  (headerBytes[8 + (i * 8 + 4) % 8] ? 0x08 : 0) |
                                  (headerBytes[8 + (i * 8 + 5) % 8] ? 0x04 : 0) |
                                  (headerBytes[8 + (i * 8 + 6) % 8] ? 0x02 : 0) |
                                  (headerBytes[8 + (i * 8 + 7) % 8] ? 0x01 : 0));
                recalculatedChecksum += b;
            }
            recalculatedChecksum %= 256;
            return recalculatedChecksum == checksum;
        }
    }

    static class Detector {
        public String decode(boolean[][] m) {
            List<int[]> cells = new ModuleMatrix().dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
            boolean[] headerBytes = new ModuleMatrix().readBits(m, 8 + 8 + 8); // Length (1 byte) + Data (1 byte) + Checksum (1 byte)
            byte length = (byte) ((headerBytes[0] ? 0x80 : 0) |
                                  (headerBytes[1] ? 0x40 : 0) |
                                  (headerBytes[2] ? 0x20 : 0) |
                                  (headerBytes[3] ? 0x10 : 0) |
                                  (headerBytes[4] ? 0x08 : 0) |
                                  (headerBytes[5] ? 0x04 : 0) |
                                  (headerBytes[6] ? 0x02 : 0) |
                                  (headerBytes[7] ? 0x01 : 0));
            byte checksum = (byte) ((headerBytes[16] ? 0x80 : 0) |
                                   (headerBytes[17] ? 0x40 : 0) |
                                   (headerBytes[18] ? 0x20 : 0) |
                                   (headerBytes[19] ? 0x10 : 0) |
                                   (headerBytes[20] ? 0x08 : 0) |
                                   (headerBytes[21] ? 0x04 : 0) |
                                   (headerBytes[22] ? 0x02 : 0) |
                                   (headerBytes[23] ? 0x01 : 0));
            byte recalculatedChecksum = 0;
            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = (byte) ((headerBytes[8 + (i * 8 + 0) % 8] ? 0x80 : 0) |
                                  (headerBytes[8 + (i * 8 + 1) % 8] ? 0x40 : 0) |
                                  (headerBytes[8 + (i * 8 + 2) % 8] ? 0x20 : 0) |
                                  (headerBytes[8 + (i * 8 + 3) % 8] ? 0x10 : 0) |
                                  (headerBytes[8 + (i * 8 + 4) % 8] ? 0x08 : 0) |
                                  (headerBytes[8 + (i * 8 + 5) % 8] ? 0x04 : 0) |
                                  (headerBytes[8 + (i * 8 + 6) % 8] ? 0x02 : 0) |
                                  (headerBytes[8 + (i * 8 + 7) % 8] ? 0x01 : 0));
                bytes[i] = b;
                recalculatedChecksum += b;
            }
            recalculatedChecksum %= 256;
            if (recalculatedChecksum != checksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}