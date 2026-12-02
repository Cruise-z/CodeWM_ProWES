import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no IO operations here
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
                throw new IllegalArgumentException("Payload too large");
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
            // Reserve zones for finder patterns
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true; // Top-left
                    m[i][m.length - 7 + j] = true; // Top-right
                    m[m.length - 7 + i][j] = true; // Bottom-left
                }
            }
            // Reserve quiet zones
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    if (i >= 0 && i < 7 && j >= m.length - 8 && j <= m.length - 1) continue;
                    if (i >= m.length - 8 && i <= m.length - 1 && j >= 0 && j < 7) continue;
                    if (i >= 0 && i <= m.length - 1 && j >= 0 && j <= m.length - 1) {
                        m[i][j] = false; // Quiet zone
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0); // Top-left
            fp.apply(m, 0, m.length - 7); // Top-right
            fp.apply(m, m.length - 7, 0); // Bottom-left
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
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            // Check if the cell is within any of the reserved areas
            return (row < 8 && col < 8) || (row < 8 && col >= m.length - 8) || (row >= m.length - 8 && col < 8);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // Apply the 7x7 pattern
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || j == 0 || j == 6) || (i == 3 && j == 3)) {
                        m[row + i][col + j] = true; // Black
                    } else {
                        m[row + i][col + j] = false; // White
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate the 7x7 pattern
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (((i == 0 || i == 6 || j == 0 || j == 6) || (i == 3 && j == 3)) != m[row + i][col + j]) {
                        return false;
                    }
                }
            }
            // Validate quiet zones
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    if (i >= 0 && i < 7 && j >= m.length - 8 && j <= m.length - 1) continue;
                    if (i >= m.length - 8 && i <= m.length - 1 && j >= 0 && j < 7) continue;
                    if (m[row + i][col + j]) {
                        return false; // Quiet zone should be white
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 8; i++) {
                for (int j = -1; j <= 8; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    if (i >= 0 && i < 7 && j >= 14 && j <= 21) continue;
                    if (i >= 14 && i <= 21 && j >= 0 && j < 7) continue;
                    quietZone.add(new int[]{row + i, col + j});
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
            return fp.validate(m, 0, 0) && fp.validate(m, 0, m.length - 7) && fp.validate(m, m.length - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 256); // Read up to 256 bits
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false; // Not enough bytes for header and checksum
            }
            int expectedLength = bytes[0] & 0xFF;
            if (bytes.length < expectedLength + 2) {
                return false; // Not enough bytes for payload
            }
            byte checksum = 0;
            for (int i = 0; i < expectedLength; i++) {
                checksum += bytes[i + 1];
            }
            return checksum == bytes[expectedLength + 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 256); // Read up to 256 bits
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Not enough bytes for header and checksum");
            }
            int payloadLength = bytes[0] & 0xFF;
            if (bytes.length < payloadLength + 2) {
                throw new IllegalArgumentException("Not enough bytes for payload");
            }
            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}