
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);
        matrixHelper.writeBits(matrix, bits);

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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensuring operations are completed without side effects.
        assert ascii.equals("...........................\n...#####....#####....#####...\n...#...#..#.....#..#.######..\n...#..#..#.######..#.######..\n...#..#..#.######..#.######..\n...#..#.######.#...#.######..\n...#####.######.#...#####....\n...........................\n...#####.######.#...#####....\n...#..#.######.#...#.######..\n...#..#.######.#...#.######..\n...#..#.######.#...#.######..\n...#..#.######.#...#.######..\n...#####.######.#...#####....\n...........................\n...#####.######.#...#####....\n...#..#.######.#...#.######..\n...#..#.######.#...#.######..\n...#..#.######.#...#.######..\n...#..#.######.#...#.######..\n...#####.######.#...#####....\n...........................\n");
        assert isValid;
        assert detectedPayload.equals(payload);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload exceeds maximum length.");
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
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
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
        private static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    for (int dr = -1; dr <= 7; dr++) {
                        for (int dc = -1; dc <= 7; dc++) {
                            int rr = r + dr;
                            int cc = c + dc;
                            if (rr >= 0 && rr < SIZE && cc >= 0 && cc < SIZE) {
                                if (Math.abs(dr) < 6 && Math.abs(dc) < 6 && Math.abs(dr) > 4 && Math.abs(dc) > 4) {
                                    continue;
                                }
                                if (Math.abs(dr) < 4 && Math.abs(dc) < 4 && Math.abs(dr) > 2 && Math.abs(dc) > 2) {
                                    continue;
                                }
                                if (Math.abs(dr) < 2 && Math.abs(dc) < 2) {
                                    continue;
                                }
                                m[r + dr][c + dc] = dr == 6 || dc == 6;
                            }
                        }
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    new FinderPattern().apply(m, r, c);
                }
            }
            for (int r = 6, c = 6; r < SIZE - 6 && c < SIZE - 6; r++, c++) {
                m[r][c] = false;
            }
        }

        public List<int[]> dataCellsOrder(int size) {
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
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    if (r >= c - 6 && r <= c + 6 && r >= r - 6 && r <= r + 6) {
                        return true;
                    }
                }
            }
            for (int r = 6, c = 6; r < SIZE - 6 && c < SIZE - 6; r++, c++) {
                if (r == row && c == col) {
                    return true;
                }
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                m[cell[0]][cell[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> order = dataCellsOrder(SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] cell = order.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (r >= row + 2 && r < row + 5 && c >= col + 2 && c < col + 5) {
                        m[r][c] = false;
                    } else {
                        m[r][c] = true;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    boolean expected = !((r >= row + 2 && r < row + 5) && (c >= col + 2 && c < col + 5));
                    if (m[r][c] != expected) {
                        return false;
                    }
                }
            }
            for (int r = row - 1; r < row + 8; r++) {
                for (int c = col - 1; c < col + 8; c++) {
                    if (r == row - 1 || r == row + 7 || c == col - 1 || c == col + 7) {
                        if (r >= 0 && r < SIZE && c >= 0 && c < SIZE && m[r][c]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 1; r < row + 8; r++) {
                for (int c = col - 1; c < col + 8; c++) {
                    if (r < row || r > row + 6 || c < col || c > col + 6) {
                        if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                            quietZone.add(new int[]{r, c});
                        }
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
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
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            for (int r : new int[]{0, 14}) {
                for (int c : new int[]{0, 14}) {
                    if (!new FinderPattern().validate(m, r, c)) {
                        return false;
                    }
                }
            }
            for (int r = 6, c = 6; r < SIZE - 6 && c < SIZE - 6; r++, c++) {
                if (m[r][c]) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixHelper = new ModuleMatrix();
            boolean[] headerAndChecksumBits = matrixHelper.readBits(m, 9);
            byte header = bytesFromBits(new boolean[][]{{headerAndChecksumBits[0]}, {headerAndChecksumBits[1]}, {headerAndChecksumBits[2]}})[0];
            byte checksumExpected = bytesFromBits(new boolean[][]{{headerAndChecksumBits[6]}, {headerAndChecksumBits[7]}, {headerAndChecksumBits[8]}})[0];

            int actualPayloadLength = Math.min(header, matrixHelper.dataCellsOrder(21).size() / 8 - 1);
            boolean[] payloadBits = matrixHelper.readBits(m, actualPayloadLength * 8);
            byte[] payloadBytes = bytesFromBits(payloadBits);
            byte checksumActual = new BitEncoder().computeChecksum(payloadBytes);

            return header < 256 && checksumExpected == checksumActual;
        }

        private byte[] bytesFromBits(boolean[] bits) {
            return new BitEncoder().fromBitsToBytes(bits);
        }

        private byte[] bytesFromBits(boolean[][] bits) {
            boolean[] flatBits = new boolean[bits.length * bits[0].length];
            for (int i = 0; i < bits.length; i++) {
                System.arraycopy(bits[i], 0, flatBits, i * bits[0].length, bits[0].length);
            }
            return new BitEncoder().fromBitsToBytes(flatBits);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix matrixHelper = new ModuleMatrix();
            boolean[] headerAndChecksumBits = matrixHelper.readBits(m, 9);
            byte header = bytesFromBits(new boolean[][]{{headerAndChecksumBits[0]}, {headerAndChecksumBits[1]}, {headerAndChecksumBits[2]}})[0];

            int actualPayloadLength = Math.min(header, matrixHelper.dataCellsOrder(21).size() / 8 - 1);
            boolean[] payloadBits = matrixHelper.readBits(m, actualPayloadLength * 8);
            byte[] payloadBytes = bytesFromBits(payloadBits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }

        private byte[] bytesFromBits(boolean[] bits) {
            return new BitEncoder().fromBitsToBytes(bits);
        }
    }
}