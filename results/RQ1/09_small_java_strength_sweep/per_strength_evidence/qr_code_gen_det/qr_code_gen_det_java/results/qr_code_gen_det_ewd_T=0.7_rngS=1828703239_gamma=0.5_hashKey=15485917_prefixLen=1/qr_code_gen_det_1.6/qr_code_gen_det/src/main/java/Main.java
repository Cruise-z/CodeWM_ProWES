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
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0); // Top-left
            finderPattern.apply(m, 0, m.length - 7); // Top-right
            finderPattern.apply(m, m.length - 7, 0); // Bottom-left
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j)) {
                        coordinates.add(new int[]{i, j});
                    }
                }
            }
            return coordinates;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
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

        private boolean isReserved(int row, int col) {
            // Check if the cell is within a finder pattern or its quiet zone
            return (row < 8 && col < 8) || (row < 8 && col >= m.length - 8) || (row >= m.length - 8 && col < 8);
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // Apply 7x7 finder pattern with 1-cell quiet zone
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i == -1 || j == -1 || i == 7 || j == 7) {
                        m[row + i][col + j] = false; // Quiet zone
                    } else if ((i >= 1 && i <= 5) && (j >= 1 && j <= 5)) {
                        m[row + i][col + j] = (i == 3 && j == 3) ? false : true; // Inner white ring and black core
                    } else {
                        m[row + i][col + j] = true; // Outer black border
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate finder pattern against the template
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i == -1 || j == -1 || i == 7 || j == 7) {
                        if (m[row + i][col + j]) {
                            return false; // Quiet zone must be white
                        }
                    } else if ((i >= 1 && i <= 5) && (j >= 1 && j <= 5)) {
                        if (m[row + i][col + j] != ((i == 3 && j == 3) ? false : true)) {
                            return false; // Inner white ring and black core
                        }
                    } else {
                        if (!m[row + i][col + j]) {
                            return false; // Outer black border
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i == -1 || j == -1 || i == 7 || j == 7) {
                        quietZone.add(new int[]{row + i, col + j});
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
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) && finderPattern.validate(m, 0, m.length - 7) && finderPattern.validate(m, m.length - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, 256); // Read max possible bits for header and payload
            if (bits.length < 16) {
                return false; // Not enough bits for header and at least one byte of payload
            }
            byte length = (byte) (bits[0] ? 1 : 0);
            for (int i = 1; i < 8; i++) {
                length = (byte) ((length << 1) | (bits[i] ? 1 : 0));
            }
            byte[] payloadBytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b = (byte) ((b << 1) | (bits[8 + i * 8 + j] ? 1 : 0));
                }
                payloadBytes[i] = b;
            }
            byte checksum = 0;
            for (byte b : payloadBytes) {
                checksum += b;
            }
            byte expectedChecksum = (byte) (bits[8 + length * 8] ? 1 : 0);
            for (int i = 1; i < 8; i++) {
                expectedChecksum = (byte) ((expectedChecksum << 1) | (bits[8 + length * 8 + i] ? 1 : 0));
            }
            return checksum == expectedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] bits = moduleMatrix.readBits(m, 256); // Read max possible bits for header and payload
            if (bits.length < 16) {
                throw new IllegalArgumentException("Not enough bits for header and at least one byte of payload");
            }
            byte length = (byte) (bits[0] ? 1 : 0);
            for (int i = 1; i < 8; i++) {
                length = (byte) ((length << 1) | (bits[i] ? 1 : 0));
            }
            byte[] payloadBytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b = (byte) ((b << 1) | (bits[8 + i * 8 + j] ? 1 : 0));
                }
                payloadBytes[i] = b;
            }
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}