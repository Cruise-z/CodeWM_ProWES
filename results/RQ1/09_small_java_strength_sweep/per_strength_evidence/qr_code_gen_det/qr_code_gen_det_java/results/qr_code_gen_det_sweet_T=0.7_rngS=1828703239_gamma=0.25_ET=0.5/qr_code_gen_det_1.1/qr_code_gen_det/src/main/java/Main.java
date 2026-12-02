import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderHelper = new FinderPattern();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix, finderHelper);
        matrixHelper.writeBits(matrix, bits);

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

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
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
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true; // Top-left
                    m[i][m.length - 7 + j] = true; // Top-right
                    m[m.length - 7 + i][j] = true; // Bottom-left
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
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

        private boolean isReserved(int row, int col) {
            // Check if the cell is part of a finder pattern or quiet zone
            return (row < 8 && col < 8) || (row < 8 && col >= (21 - 8)) || (row >= (21 - 8) && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coordinate = coordinates.get(i);
                m[coordinate[0]][coordinate[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coordinate = coordinates.get(i);
                bits[i] = m[coordinate[0]][coordinate[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean isBlack = (i == 0 || i == 6 || j == 0 || j == 6) ||
                                    (i == 1 || i == 5 || j == 1 || j == 5) ||
                                    (i == 2 || i == 4 || j == 2 || j == 4) ||
                                    (i == 3 && j == 3);
                    m[row + i][col + j] = isBlack;
                }
            }
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i == -1 || i == 7 || j == -1 || j == 7) {
                        m[row + i][col + j] = false; // Quiet zone
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) ||
                                      (i == 1 || i == 5 || j == 1 || j == 5) ||
                                      (i == 2 || i == 4 || j == 2 || j == 4) ||
                                      (i == 3 && j == 3);
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if ((i == -1 || i == 7 || j == -1 || j == 7) && m[row + i][col + j]) {
                        return false; // Quiet zone must be white
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZones = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i == -1 || i == 7 || j == -1 || j == 7) {
                        quietZones.add(new int[]{row + i, col + j});
                    }
                }
            }
            return quietZones;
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, m.length - 7) &&
                   fp.validate(m, m.length - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            List<int[]> coordinates = mm.dataCellsOrder(m.length);
            boolean[] bits = mm.readBits(m, coordinates.size());

            byte[] bytes = be.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            int expectedLength = bytes[0] & 0xFF;
            int actualLength = bytes.length - 2;
            if (expectedLength != actualLength) {
                return false;
            }
            byte checksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                checksum += bytes[i];
            }
            checksum %= 256;
            return checksum == (bytes[bytes.length - 1] & 0xFF);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            List<int[]> coordinates = mm.dataCellsOrder(m.length);
            boolean[] bits = mm.readBits(m, coordinates.size());

            byte[] bytes = be.fromBitsToBytes(bits);
            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid payload length");
            }
            int length = bytes[0] & 0xFF;
            if (length + 2 != bytes.length) {
                throw new IllegalArgumentException("Payload length mismatch");
            }
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}