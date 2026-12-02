import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_SIZE = 17; // 21*21 - finders - quiet zones - headers/checksums

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload == null || payload.length() > PAYLOAD_MAX_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum size or is null");
        }

        byte[] utf8Bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(utf8Bytes);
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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Matrix is invalid");
        }
        return new Detector().decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > PAYLOAD_MAX_SIZE) {
                throw new IllegalArgumentException("Payload too large");
            }

            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum = (byte) (checksum % 256);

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
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length must be multiple of 8");
            }

            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= (1 << (7 - (i % 8)));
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
            applyQuietZone(m, 0, 0);
            applyQuietZone(m, 0, m.length - 7);
            applyQuietZone(m, m.length - 7, 0);
        }

        private void applyQuietZone(boolean[][] m, int row, int col) {
            for (int r = Math.max(0, row - 1); r <= Math.min(m.length - 1, row + 7); r++) {
                for (int c = Math.max(0, col - 1); c <= Math.min(m.length - 1, col + 7); c++) {
                    m[r][c] = false;
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, m.length - 7);
            pattern.apply(m, m.length - 7, 0);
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
            // Check finder patterns and quiet zones
            return ((row < 7 && col < 7) ||
                    (row < 7 && col > MATRIX_SIZE - 8) ||
                    (row > MATRIX_SIZE - 8 && col < 7));
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Too many bits to write");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = cells.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(m.length);
            if (bitCount > cells.size()) {
                throw new IllegalArgumentException("Too many bits requested");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = cells.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (((r % 2 == 0 && c % 2 == 0) || (r % 2 == 1 && c % 2 == 1))) {
                        m[row + r][col + c] = true;
                    } else {
                        m[row + r][col + c] = false;
                    }
                }
            }
            m[row + 3][col + 3] = false;
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (((r % 2 == 0 && c % 2 == 0) || (r % 2 == 1 && c % 2 == 1))) {
                        if (!m[row + r][col + c]) return false;
                    } else {
                        if (m[row + r][col + c]) return false;
                    }
                }
            }
            return m[row + 3][col + 3] == false;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r < 0 || r >= MATRIX_SIZE || c < 0 || c >= MATRIX_SIZE) continue;
                    if (!((r >= row && r <= row + 6 && c >= col && c <= col + 6))) {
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
                for (int col = 0; col < m[0].length; col++) {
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
            return pattern.validate(m, 0, 0) &&
                   pattern.validate(m, 0, MATRIX_SIZE - 7) &&
                   pattern.validate(m, MATRIX_SIZE - 7, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mat = new ModuleMatrix();
            List<int[]> cells = mat.dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < 9) return false;

            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] pos = cells.get(i);
                headerBits[i] = m[pos[0]][pos[1]];
            }
            byte length = new BitEncoder().fromBitsToBytes(headerBits)[0];

            if (length > PAYLOAD_MAX_SIZE) return false;

            boolean[] payloadBits = new boolean[length * 8];
            for (int i = 0; i < length * 8; i++) {
                int[] pos = cells.get(i + 8);
                payloadBits[i] = m[pos[0]][pos[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);

            boolean[] checksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] pos = cells.get(length * 8 + 8 + i);
                checksumBits[i] = m[pos[0]][pos[1]];
            }
            byte checksum = new BitEncoder().fromBitsToBytes(checksumBits)[0];

            byte expectedChecksum = 0;
            for (byte b : payloadBytes) {
                expectedChecksum += b;
            }
            expectedChecksum = (byte) (expectedChecksum % 256);

            return checksum == expectedChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Matrix is invalid");
            }

            ModuleMatrix mat = new ModuleMatrix();
            List<int[]> cells = mat.dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < 9) return "";

            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] pos = cells.get(i);
                headerBits[i] = m[pos[0]][pos[1]];
            }
            byte length = new BitEncoder().fromBitsToBytes(headerBits)[0];

            if (length > PAYLOAD_MAX_SIZE) return "";

            boolean[] payloadBits = new boolean[length * 8];
            for (int i = 0; i < length * 8; i++) {
                int[] pos = cells.get(i + 8);
                payloadBits[i] = m[pos[0]][pos[1]];
            }
            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}