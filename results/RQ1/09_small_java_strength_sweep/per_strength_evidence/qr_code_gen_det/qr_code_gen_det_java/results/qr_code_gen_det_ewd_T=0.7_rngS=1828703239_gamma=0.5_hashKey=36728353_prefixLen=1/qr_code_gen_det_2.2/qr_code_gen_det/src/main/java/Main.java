import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - finders - quiet zones - headers/checksums

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }

        BitEncoder bitEncoder = new BitEncoder();
        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(MATRIX_SIZE);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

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

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload too long");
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

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 1 << (7 - (i % 8));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row < 7; row++) {
                for (int col = 0; col < 7; col++) {
                    m[row][col] = true; // top-left
                    m[row][m.length - 7 + col] = true; // top-right
                    m[m.length - 7 + row][col] = true; // bottom-left
                }
            }
            // Add quiet zones
            for (int qRow = -1; qRow <= 8; qRow++) {
                for (int qCol = -1; qCol <= 8; qCol++) {
                    if (qRow < 0 || qRow >= 7 || qCol < 0 || qCol >= 7) { // top-left
                        if (qRow + 7 >= 0 && qRow + 7 < m.length && qCol + 7 >= 0 && qCol + 7 < m.length) {
                            m[qRow + 7][qCol + 7] = false;
                        }
                    }
                    if (qRow < 0 || qRow >= 7 || qCol < m.length - 14 || qCol >= m.length - 7) { // top-right
                        if (qRow + 7 >= 0 && qRow + 7 < m.length && qCol + 7 >= 0 && qCol + 7 < m.length) {
                            m[qRow + 7][qCol + 7] = false;
                        }
                    }
                    if (qRow < m.length - 14 || qRow >= m.length - 7 || qCol < 0 || qCol >= 7) { // bottom-left
                        if (qRow + 7 >= 0 && qRow + 7 < m.length && qCol + 7 >= 0 && qCol + 7 < m.length) {
                            m[qRow + 7][qCol + 7] = false;
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0); // top-left
            pattern.apply(m, 0, m.length - 7); // top-right
            pattern.apply(m, m.length - 7, 0); // bottom-left
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        private boolean isReserved(int row, int col) {
            // Check if the position is part of any finder pattern or quiet zone
            return (row < 7 && col < 7) ||
                   (row < 7 && col > MATRIX_SIZE - 8) ||
                   (row > MATRIX_SIZE - 8 && col < 7);
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Too many bits to fit in matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = cells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            // 7x7 outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    m[r][c] = true;
                }
            }
            // 5x5 inner white ring
            for (int r = row + 1; r < row + 6; r++) {
                for (int c = col + 1; c < col + 6; c++) {
                    m[r][c] = false;
                }
            }
            // 3x3 black core
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    m[r][c] = true;
                }
            }
            // 1x1 white center
            m[row + 3][col + 3] = false;
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 pattern matches the expected template
            // Outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if ((r == row || r == row + 6 || c == col || c == col + 6) != m[r][c]) {
                        return false;
                    }
                }
            }
            // Inner white ring
            for (int r = row + 1; r < row + 6; r++) {
                for (int c = col + 1; c < col + 6; c++) {
                    if (m[r][c]) {
                        return false;
                    }
                }
            }
            // 3x3 black core
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    if (!m[r][c]) {
                        return false;
                    }
                }
            }
            // 1x1 white center
            if (m[row + 3][col + 3]) {
                return false;
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) continue;
                    if (!((r >= row && r < row + 7) && (c >= col && c < col + 7))) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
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
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            if (!pattern.validate(m, 0, 0) ||
                !pattern.validate(m, 0, MATRIX_SIZE - 7) ||
                !pattern.validate(m, MATRIX_SIZE - 7, 0)) {
                return false;
            }
            // Check quiet zones
            for (int qRow = -1; qRow <= 8; qRow++) {
                for (int qCol = -1; qCol <= 8; qCol++) {
                    if (qRow < 0 || qRow >= 7 || qCol < 0 || qCol >= 7) { // top-left
                        if (qRow + 7 >= 0 && qRow + 7 < m.length && qCol + 7 >= 0 && qCol + 7 < m.length) {
                            if (m[qRow + 7][qCol + 7]) return false;
                        }
                    }
                    if (qRow < 0 || qRow >= 7 || qCol < m.length - 14 || qCol >= m.length - 7) { // top-right
                        if (qRow + 7 >= 0 && qRow + 7 < m.length && qCol + 7 >= 0 && qCol + 7 < m.length) {
                            if (m[qRow + 7][qCol + 7]) return false;
                        }
                    }
                    if (qRow < m.length - 14 || qRow >= m.length - 7 || qCol < 0 || qCol >= 7) { // bottom-left
                        if (qRow + 7 >= 0 && qRow + 7 < m.length && qCol + 7 >= 0 && qCol + 7 < m.length) {
                            if (m[qRow + 7][qCol + 7]) return false;
                        }
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            BitEncoder bitEncoder = new BitEncoder();
            byte[] packet = bitEncoder.fromBitsToBytes(bits);
            if (packet.length < 2) {
                return false;
            }
            int length = Byte.toUnsignedInt(packet[0]);
            if (packet.length - 2 < length) {
                return false;
            }
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += packet[1 + i];
            }
            return checksum == Byte.toUnsignedInt(packet[1 + length]);
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, (PAYLOAD_MAX_LENGTH + 2) * 8);
            BitEncoder bitEncoder = new BitEncoder();
            byte[] packet = bitEncoder.fromBitsToBytes(bits);
            if (packet.length < 2) {
                throw new IllegalArgumentException("Incomplete packet");
            }
            int length = Byte.toUnsignedInt(packet[0]);
            if (packet.length - 2 < length) {
                throw new IllegalArgumentException("Payload truncated");
            }
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += packet[1 + i];
            }
            if (checksum != Byte.toUnsignedInt(packet[1 + length])) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(packet, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}