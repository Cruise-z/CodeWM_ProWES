import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - finders - quiet zones - header - checksum

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }

        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(MATRIX_SIZE);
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

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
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
            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    if ((row == 0 || row == 6 || (1 <= row && row <= 5)) &&
                            (col == 0 || col == 6 || (1 <= col && col <= 5))) {
                        m[row][col] = true; // Reserved for TL finder
                    }
                    if ((row == 0 || row == 6 || (1 <= row && row <= 5)) &&
                            (col == 13 || col == 19 || (14 <= col && col <= 18))) {
                        m[row][col] = true; // Reserved for TR finder
                    }
                    if ((row == 13 || row == 19 || (14 <= row && row <= 18)) &&
                            (col == 0 || col == 6 || (1 <= col && col <= 5))) {
                        m[row][col] = true; // Reserved for BL finder
                    }
                }
            }
            addQuietZone(m, 0, 0);
            addQuietZone(m, 0, 14);
            addQuietZone(m, 14, 0);
        }

        private void addQuietZone(boolean[][] m, int topLeftRow, int topLeftCol) {
            for (int row = topLeftRow - 1; row <= topLeftRow + 7; row++) {
                for (int col = topLeftCol - 1; col <= topLeftCol + 7; col++) {
                    if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                        m[row][col] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, 14);
            finderPattern.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        private boolean isReserved(int row, int col) {
            // Check if the position is within a finder pattern or quiet zone
            return (row < 8 && col < 8) ||
                   (row < 8 && col > 12) ||
                   (row > 12 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    if ((r - row) % 2 == 0 && (c - col) % 2 == 0) {
                        m[r][c] = true; // Outer black border
                    } else if (((r - row) % 2 == 1 && (c - col) % 2 == 1) ||
                               ((r - row) == 2 && (c - col) == 2) ||
                               ((r - row) == 4 && (c - col) == 4)) {
                        m[r][c] = false; // Inner white ring
                    } else {
                        m[r][c] = true; // Inner black core and center
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate the finder pattern matches the template
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    boolean expected = false;
                    if ((r - row) % 2 == 0 && (c - col) % 2 == 0) {
                        expected = true; // Outer black border
                    } else if (((r - row) % 2 == 1 && (c - col) % 2 == 1) ||
                               ((r - row) == 2 && (c - col) == 2) ||
                               ((r - row) == 4 && (c - col) == 4)) {
                        expected = false; // Inner white ring
                    } else {
                        expected = true; // Inner black core and center
                    }
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            // Validate quiet zones
            for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) {
                        continue; // Out of bounds, ignore
                    }
                    if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
                        if (m[r][c]) {
                            return false; // Quiet zone should be white
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - QUIET_ZONE; r <= row + SIZE + QUIET_ZONE; r++) {
                for (int c = col - QUIET_ZONE; c <= col + SIZE + QUIET_ZONE; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) {
                        continue; // Out of bounds, ignore
                    }
                    if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) &&
                   finderPattern.validate(m, 0, 14) &&
                   finderPattern.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte length = bytes[0];
            if (length > PAYLOAD_MAX_LENGTH) {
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
            boolean[] bits = moduleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            byte length = bytes[0];
            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}