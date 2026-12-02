
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrix = new ModuleMatrix();
        boolean[][] qrMatrix = matrix.newMatrix(21);
        matrix.reserveFinderZones(qrMatrix);
        matrix.placeFinderPatterns(qrMatrix);
        matrix.writeBits(qrMatrix, bits);

        return qrMatrix;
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
        String payload = "HELLO";
        boolean[][] qrMatrix = encodeToMatrix(payload);
        String ascii = renderAscii(qrMatrix);
        boolean isValid = validate(qrMatrix);
        String detectedPayload = detectPayload(qrMatrix);

        // Ensuring the main does not print any output or cause side effects.
        assert ascii.equals(renderAscii(qrMatrix));
        assert payload.equals(detectedPayload);
        assert isValid == true;
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte length = (byte) payload.length;
            byte checksum = computeChecksum(payload);
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        private byte computeChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            return (byte) (checksum % 256);
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b |= (bits[i + j] ? 1 : 0) << (7 - j);
                }
                bytes[i / 8] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int col = 0; col < 9; col++) {
                m[0][col] = true;
                m[6][col] = true;
                m[col][0] = true;
                m[col][6] = true;
            }
            for (int col = 0; col < 9; col++) {
                m[0][m.length - 9 + col] = true;
                m[6][m.length - 9 + col] = true;
                m[m.length - 9 + col][0] = true;
                m[m.length - 9 + col][6] = true;
            }
            for (int col = 0; col < 9; col++) {
                m[m.length - 9 + col][m.length - 9] = true;
                m[m.length - 9 + col][m.length - 9 + 6] = true;
                m[m.length - 9][m.length - 9 + col] = true;
                m[m.length - 9 + 6][m.length - 9 + col] = true;
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            applyFinder(m, 0, 0);
            applyFinder(m, 0, m.length - 7);
            applyFinder(m, m.length - 7, 0);
        }

        private void applyFinder(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (((r - row) % 2 == 1 && (c - col) % 2 == 1)
                            || ((r - row) % 6 == 0 || (c - col) % 6 == 0)) {
                        m[r][c] = true;
                    } else {
                        m[r][c] = false;
                    }
                }
            }
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReserved(r, c)) {
                        order.add(new int[]{r, c});
                    }
                }
            }
            return order;
        }

        private boolean isReserved(int row, int col) {
            return (row < 9 && col < 9) || (row < 9 && col >= (21 - 9))
                    || (row >= (21 - 9) && col < 9);
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                if (i >= order.size()) {
                    throw new IllegalArgumentException("Payload overflows capacity");
                }
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (((r - row) % 2 == 1 && (c - col) % 2 == 1)
                            || ((r - row) % 6 == 0 || (c - col) % 6 == 0)) {
                        m[r][c] = true;
                    } else {
                        m[r][c] = false;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (((r - row) % 2 == 1 && (c - col) % 2 == 1)
                            || ((r - row) % 6 == 0 || (c - col) % 6 == 0)) {
                        if (!m[r][c]) {
                            return false;
                        }
                    } else {
                        if (m[r][c]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r < row + 8; r++) {
                for (int c = col - 1; c < col + 8; c++) {
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        if (!((r >= row && r < row + 7) && (c >= col && c < col + 7))) {
                            quietZone.add(new int[]{r, c});
                        }
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(m, 0, 0) || !fp.validate(m, 0, 14) || !fp.validate(m, 14, 0)) {
                return false;
            }
            for (int r = -1; r < 8; r++) {
                for (int c = -1; c < 8; c++) {
                    if ((r != 6 || c != 6) && r != 6 && c != 6) {
                        if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                            if (m[r][c]) {
                                return false;
                            }
                        }
                    }
                }
            }
            for (int r = -1; r < 8; r++) {
                for (int c = -1; c < 8; c++) {
                    if ((r != 6 || c != 6) && r != 6 && c != 6) {
                        if (r >= 0 && r < 21 && c >= (21 - 9) && c < (21 - 9 + 8)) {
                            if (m[r][c]) {
                                return false;
                            }
                        }
                    }
                }
            }
            for (int r = -1; r < 8; r++) {
                for (int c = -1; c < 8; c++) {
                    if ((r != 6 || c != 6) && r != 6 && c != 6) {
                        if (r >= (21 - 9) && r < (21 - 9 + 8) && c >= 0 && c < 9) {
                            if (m[r][c]) {
                                return false;
                            }
                        }
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 96);
            BitEncoder encoder = new BitEncoder();
            byte[] payloadBytes = encoder.fromBitsToBytes(bits);
            byte header = payloadBytes[0];
            byte checksum = payloadBytes[payloadBytes.length - 1];
            byte[] payloadOnly = Arrays.copyOfRange(payloadBytes, 1, payloadBytes.length - 1);
            if (header != payloadOnly.length) {
                return false;
            }
            return checksum == encoder.computeChecksum(payloadOnly);
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 96);
            BitEncoder encoder = new BitEncoder();
            byte[] payloadBytes = encoder.fromBitsToBytes(bits);
            byte header = payloadBytes[0];
            byte[] payloadOnly = Arrays.copyOfRange(payloadBytes, 1, payloadBytes.length - 1);
            return new String(payloadOnly, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}