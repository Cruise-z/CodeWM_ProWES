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
            for (int row = 0; row < 7 + 1; row++) {
                for (int col = 0; col < 7 + 1; col++) {
                    m[row][col] = true;    // Top-left
                    m[row][m.length - 7 + col - 1] = true;   // Top-right
                    m[m.length - 7 + row - 1][col] = true;   // Bottom-left
                }
            }
            for (int row = 0; row < 5; row++) {
                for (int col = 0; col < 5; col++) {
                    m[1 + row][1 + col] = false;    // Top-left
                    m[1 + row][m.length - 5 + col - 1] = false;   // Top-right
                    m[m.length - 5 + row - 1][1 + col] = false;   // Bottom-left
                }
            }
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    m[3 + row][3 + col] = true;    // Top-left
                    m[3 + row][m.length - 3 + col - 1] = true;   // Top-right
                    m[m.length - 3 + row - 1][3 + col] = true;   // Bottom-left
                }
            }
            m[4][4] = false;    // Top-left
            m[4][m.length - 4 - 1] = false;   // Top-right
            m[m.length - 4 - 1][4] = false;   // Bottom-left
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, m.length - 7);
            finderPattern.apply(m, m.length - 7, 0);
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
            // Check if the position is part of any finder or quiet zone
            return (row <= 7 && col <= 7) || (row <= 7 && col >= MATRIX_SIZE - 7) || (row >= MATRIX_SIZE - 7 && col <= 7);
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Too many bits to fit in matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] cell = cells.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (bitCount > cells.size()) {
                throw new IllegalArgumentException("Too many bits requested from matrix");
            }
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
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    m[r][c] = true; // Outer black border
                }
            }
            for (int r = row + 1; r < row + 6; r++) {
                for (int c = col + 1; c < col + 6; c++) {
                    m[r][c] = false; // Inner white ring
                }
            }
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    m[r][c] = true; // Inner black core
                }
            }
            m[row + 3][col + 3] = false; // White center
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 pattern matches the template
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if ((r - row == 0 || r - row == 6 || c - col == 0 || c - col == 6 || (r - row >= 2 && r - row <= 4 && c - col >= 2 && c - col <= 4))
                            && !m[r][c]) {
                        return false;
                    }
                    if (((r - row >= 1 && r - row <= 5 && c - col >= 1 && c - col <= 5) && r - row != 3 && c - col != 3)
                            && m[r][c]) {
                        return false;
                    }
                    if ((r - row == 3 && c - col == 3) && !m[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) continue;
                    if (r < row || r > row + 6 || c < col || c > col + 6) {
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
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            if (!finderPattern.validate(m, 0, 0) ||
                !finderPattern.validate(m, 0, MATRIX_SIZE - 7) ||
                !finderPattern.validate(m, MATRIX_SIZE - 7, 0)) {
                return false;
            }
            for (int[] quietZoneCell : finderPattern.quietZoneCells(0, 0)) {
                if (m[quietZoneCell[0]][quietZoneCell[1]]) {
                    return false;
                }
            }
            for (int[] quietZoneCell : finderPattern.quietZoneCells(0, MATRIX_SIZE - 7)) {
                if (m[quietZoneCell[0]][quietZoneCell[1]]) {
                    return false;
                }
            }
            for (int[] quietZoneCell : finderPattern.quietZoneCells(MATRIX_SIZE - 7, 0)) {
                if (m[quietZoneCell[0]][quietZoneCell[1]]) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> cells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < 9) { // Minimum to hold header and checksum
                return false;
            }
            boolean[] headerAndChecksumBits = new boolean[9];
            for (int i = 0; i < 9; i++) {
                int[] cell = cells.get(i);
                headerAndChecksumBits[i] = m[cell[0]][cell[1]];
            }
            byte[] headerAndChecksumBytes = new BitEncoder().fromBitsToBytes(headerAndChecksumBits);
            if (headerAndChecksumBytes.length != 9 / 8) {
                return false;
            }
            byte length = headerAndChecksumBytes[0];
            if (length > PAYLOAD_MAX_LENGTH) {
                return false;
            }
            boolean[] payloadBits = new boolean[length * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] cell = cells.get(9 + i);
                payloadBits[i] = m[cell[0]][cell[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            byte checksum = 0;
            for (byte b : payloadBytes) {
                checksum += b;
            }
            if (checksum != headerAndChecksumBytes[1]) {
                return false;
            }
            return true;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Matrix is invalid");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> cells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            boolean[] headerAndChecksumBits = new boolean[9];
            for (int i = 0; i < 9; i++) {
                int[] cell = cells.get(i);
                headerAndChecksumBits[i] = m[cell[0]][cell[1]];
            }
            byte[] headerAndChecksumBytes = new BitEncoder().fromBitsToBytes(headerAndChecksumBits);
            byte length = headerAndChecksumBytes[0];
            boolean[] payloadBits = new boolean[length * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                int[] cell = cells.get(9 + i);
                payloadBits[i] = m[cell[0]][cell[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}