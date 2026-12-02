import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output, just ensure the process runs without errors
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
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
                throw new IllegalArgumentException("Payload too long");
            }
            byte length = (byte) payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum = (checksum + b) % 256;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = (byte) checksum;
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
                        bytes[i] |= 1 << (7 - j);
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
            for (int row : new int[]{0, 0, 0, 0, 0, 0, 0, 14, 14, 14, 14, 14, 14, 14}) {
                for (int col : new int[]{0, 1, 2, 3, 4, 5, 6, 0, 1, 2, 3, 4, 5, 6}) {
                    m[row][col] = true;
                    m[row][20 - col] = true;
                    m[20 - row][col] = true;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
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

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = order.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = order.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            // Reserved cells for finder patterns and quiet zones
            return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // Apply 7x7 pattern
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    m[row + r][col + c] = (r == 0 || r == 6 || c == 0 || c == 6) || ((r == 3 && (c >= 2 && c <= 4)) || (c == 3 && (r >= 2 && r <= 4))) || (r == 3 && c == 3);
                }
            }
            // Apply 1-cell quiet zone
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if (r < 0 || r > 6 || c < 0 || c > 6) {
                        m[row + r][col + c] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 pattern
            for (int r = 0; r < 7; r++) {
                for (int c = 0; c < 7; c++) {
                    if (m[row + r][col + c] != ((r == 0 || r == 6 || c == 0 || c == 6) || ((r == 3 && (c >= 2 && c <= 4)) || (c == 3 && (r >= 2 && r <= 4))) || (r == 3 && c == 3))) {
                        return false;
                    }
                }
            }
            // Validate 1-cell quiet zone
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if ((r < 0 || r > 6 || c < 0 || c > 6) && m[row + r][col + c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = -1; r <= 7; r++) {
                for (int c = -1; c <= 7; c++) {
                    if (r < 0 || r > 6 || c < 0 || c > 6) {
                        quietZone.add(new int[]{row + r, col + c});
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
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 256); // Read enough bits for header and some payload
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int expectedLength = bytes[0] & 0xFF;
            if (bytes.length < expectedLength + 2) {
                return false;
            }
            int calculatedChecksum = 0;
            for (int i = 0; i < expectedLength; i++) {
                calculatedChecksum = (calculatedChecksum + bytes[1 + i]) % 256;
            }
            return bytes[1 + expectedLength] == (byte) calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 256); // Read enough bits for header and some payload
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);
            int expectedLength = bytes[0] & 0xFF;
            if (bytes.length < expectedLength + 2) {
                throw new IllegalArgumentException("Incomplete payload");
            }
            byte[] payload = new byte[expectedLength];
            System.arraycopy(bytes, 1, payload, 0, expectedLength);
            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}