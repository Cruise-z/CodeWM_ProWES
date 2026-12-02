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
        byte[] packet = bitEncoder.buildPacket(bitEncoder.utf8Bytes(payload));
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

    static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload too large");
            }
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            checksum %= 256;
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = (byte) checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            if (bits.length % 8 != 0) {
                throw new IllegalArgumentException("Bits length must be multiple of 8");
            }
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

    static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int x : new int[]{0, 0, 14}) {
                for (int y : new int[]{0, 14, 0}) {
                    for (int i = -1; i <= 7; i++) {
                        for (int j = -1; j <= 7; j++) {
                            if (x + i >= 0 && x + i < 21 && y + j >= 0 && y + j < 21) {
                                m[x + i][y + j] = (i == -1 || j == -1 || i == 7 || j == 7) || (i == 0 || j == 0 || i == 6 || j == 6) || (i == 1 || j == 1 || i == 5 || j == 5) || (i == 2 || j == 2 || i == 4 || j == 4) || (i == 3 && j == 3);
                            }
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int x : new int[]{0, 0, 14}) {
                for (int y : new int[]{0, 14, 0}) {
                    fp.apply(m, x, y);
                }
            }
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(21);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Not enough space for bits");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(21);
            if (bitCount > coordinates.size()) {
                throw new IllegalArgumentException("Too many bits requested");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            if ((row < 7 && col < 7) || (row < 7 && col >= 14) || (row >= 14 && col < 7)) {
                return true;
            }
            if (Math.abs(row - 10) <= 1 && Math.abs(col - 10) <= 1) {
                return true;
            }
            return false;
        }
    }

    static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            // Apply 7x7 pattern
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
                        m[row + i][col + j] = (i == -1 || j == -1 || i == 7 || j == 7) || (i == 0 || j == 0 || i == 6 || j == 6) || (i == 1 || j == 1 || i == 5 || j == 5) || (i == 2 || j == 2 || i == 4 || j == 4) || (i == 3 && j == 3);
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 pattern
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
                        boolean expected = (i == -1 || j == -1 || i == 7 || j == 7) || (i == 0 || j == 0 || i == 6 || j == 6) || (i == 1 || j == 1 || i == 5 || j == 5) || (i == 2 || j == 2 || i == 4 || j == 4) || (i == 3 && j == 3);
                        if (m[row + i][col + j] != expected) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -2; i <= 8; i++) {
                for (int j = -2; j <= 8; j++) {
                    if (i == -2 || j == -2 || i == 8 || j == 8) {
                        quietZone.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZone;
        }
    }

    static class Renderer {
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

    static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            for (int x : new int[]{0, 0, 14}) {
                for (int y : new int[]{0, 14, 0}) {
                    if (!fp.validate(m, x, y)) {
                        return false;
                    }
                    for (int[] qz : fp.quietZoneCells(x, y)) {
                        if (qz[0] >= 0 && qz[0] < 21 && qz[1] >= 0 && qz[1] < 21 && m[qz[0]][qz[1]]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 175);
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);

            if (bytes[0] > bytes.length - 2) {
                return false;
            }
            int expectedChecksum = 0;
            for (int i = 1; i < bytes[0] + 1; i++) {
                expectedChecksum += bytes[i] & 0xFF;
            }
            expectedChecksum %= 256;

            return expectedChecksum == (bytes[bytes[0] + 1] & 0xFF);
        }
    }

    static class Detector {
        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 175);
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);

            if (bytes[0] > bytes.length - 2) {
                throw new IllegalArgumentException("Invalid payload length");
            }

            byte[] payloadBytes = new byte[bytes[0]];
            System.arraycopy(bytes, 1, payloadBytes, 0, bytes[0]);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}