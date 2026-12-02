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
            System.arraycopy(new byte[]{length}, 0, packet, 0, 1);
            System.arraycopy(payload, 0, packet, 1, payload.length);
            System.arraycopy(new byte[]{checksum}, 0, packet, payload.length + 1, 1);
            
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 0x01) == 0x01;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                for (int j = 0; j < 8; j++) {
                    bytes[i / 8] |= (bits[i + (7 - j)] ? 0x01 : 0x00) << j;
                }
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                for (int j = 0; j < size; j++) {
                    row[j] = false;
                }
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            applyQuietZone(m, 0, 0);
            applyQuietZone(m, 0, 14);
            applyQuietZone(m, 14, 0);
        }

        private void applyQuietZone(boolean[][] m, int row, int col) {
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        m[r][c] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            new FinderPattern().apply(m, 0, 0);
            new FinderPattern().apply(m, 0, 14);
            new FinderPattern().apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!reserved(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        private boolean reserved(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        private static final boolean[][] PATTERN = {
                {true, true, true, true, true, true, true},
                {true, false, false, false, false, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, true, true, true, false, true},
                {true, false, false, false, false, false, true},
                {true, true, true, true, true, true, true}
        };

        public void apply(boolean[][] m, int row, int col) {
            for (int dr = 0; dr < 7; dr++) {
                for (int dc = 0; dc < 7; dc++) {
                    m[row + dr][col + dc] = PATTERN[dr][dc];
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int dr = 0; dr < 7; dr++) {
                for (int dc = 0; dc < 7; dc++) {
                    if (m[row + dr][col + dc] != PATTERN[dr][dc]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int dr = -1; dr <= 7; dr++) {
                for (int dc = -1; dc <= 7; dc++) {
                    if (dr < 0 || dr >= 7 || dc < 0 || dc >= 7) {
                        cells.add(new int[]{row + dr, col + dc});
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
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            return new FinderPattern().validate(m, 0, 0) &&
                   new FinderPattern().validate(m, 0, 14) &&
                   new FinderPattern().validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[][] copy = new boolean[21][];
            for (int row = 0; row < 21; row++) {
                copy[row] = new boolean[21];
                System.arraycopy(m[row], 0, copy[row], 0, 21);
            }
            boolean[] headerAndPayloadBits = new ModuleMatrix().readBits(copy, 8 * 3);
            byte[] headerAndPayloadBytes = new BitEncoder().fromBitsToBytes(headerAndPayloadBits);
            byte length = headerAndPayloadBytes[0];
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += headerAndPayloadBytes[i + 1];
            }
            checksum %= 256;
            return headerAndPayloadBytes[length + 1] == checksum;
        }
    }

    static class Detector {
        public String decode(boolean[][] m) {
            boolean[][] copy = new boolean[21][];
            for (int row = 0; row < 21; row++) {
                copy[row] = new boolean[21];
                System.arraycopy(m[row], 0, copy[row], 0, 21);
            }
            boolean[] headerAndPayloadBits = new ModuleMatrix().readBits(copy, 8 * 3);
            byte[] headerAndPayloadBytes = new BitEncoder().fromBitsToBytes(headerAndPayloadBits);
            byte length = headerAndPayloadBytes[0];
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += headerAndPayloadBytes[i + 1];
            }
            checksum %= 256;
            if (headerAndPayloadBytes[length + 1] != checksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            return new String(headerAndPayloadBytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}