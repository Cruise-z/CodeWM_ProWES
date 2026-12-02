import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure all operations are deterministic and side-effect-free
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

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
            int length = payload.length;
            byte checksum = calculateChecksum(payload);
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
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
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

        private byte calculateChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            return (byte) (checksum % 256);
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int x = 0; x < 8; x++) {
                for (int y = 0; y < 8; y++) {
                    if (!((x >= 1 && x <= 6 && y >= 1 && y <= 6) || (x >= 2 && x <= 5 && y >= 2 && y <= 5))) {
                        m[x][y] = true;
                        m[x][m.length - 1 - y] = true;
                        m[m.length - 1 - x][y] = true;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, 14);
            finderPattern.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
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

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload overflow");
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
            return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
        }
    }

    private static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                        boolean isQuietZone = i <= -QUIET_ZONE || i >= SIZE + QUIET_ZONE || j <= -QUIET_ZONE || j >= SIZE + QUIET_ZONE;
                        boolean isOuterBorder = (i == -QUIET_ZONE || i == SIZE + QUIET_ZONE || j == -QUIET_ZONE || j == SIZE + QUIET_ZONE);
                        boolean isInnerCore = (i >= 2 && i <= 4 && j >= 2 && j <= 4);
                        boolean isCenterDot = (i == 3 && j == 3);

                        if (isQuietZone) {
                            m[r][c] = false;
                        } else if (isOuterBorder || isInnerCore || isCenterDot) {
                            m[r][c] = !isInnerCore && !isCenterDot;
                        }
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                        boolean isQuietZone = i <= -QUIET_ZONE || i >= SIZE + QUIET_ZONE || j <= -QUIET_ZONE || j >= SIZE + QUIET_ZONE;
                        boolean isOuterBorder = (i == -QUIET_ZONE || i == SIZE + QUIET_ZONE || j == -QUIET_ZONE || j == SIZE + QUIET_ZONE);
                        boolean isInnerCore = (i >= 2 && i <= 4 && j >= 2 && j <= 4);
                        boolean isCenterDot = (i == 3 && j == 3);

                        if (isQuietZone && m[r][c]) {
                            return false;
                        } else if (isOuterBorder && !m[r][c]) {
                            return false;
                        } else if (isInnerCore && m[r][c]) {
                            return false;
                        } else if (isCenterDot && !m[r][c]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -QUIET_ZONE; i <= SIZE + QUIET_ZONE; i++) {
                for (int j = -QUIET_ZONE; j <= SIZE + QUIET_ZONE; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                        boolean isQuietZone = i <= -QUIET_ZONE || i >= SIZE + QUIET_ZONE || j <= -QUIET_ZONE || j >= SIZE + QUIET_ZONE;
                        if (isQuietZone) {
                            cells.add(new int[]{r, c});
                        }
                    }
                }
            }
            return cells;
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
            return finderPattern.validate(m, 0, 0) &&
                   finderPattern.validate(m, 0, 14) &&
                   finderPattern.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            List<int[]> coordinates = moduleMatrix.dataCellsOrder(21);
            int payloadLength = moduleMatrix.readBits(m, 8)[0];
            int expectedChecksumIndex = payloadLength + 9;
            if (expectedChecksumIndex > coordinates.size()) {
                return false;
            }
            boolean[] bits = moduleMatrix.readBits(m, expectedChecksumIndex);
            byte[] packet = bitEncoder.fromBitsToBytes(bits);
            byte calculatedChecksum = bitEncoder.calculateChecksum(new byte[payloadLength]);
            return calculatedChecksum == packet[payloadLength + 1];
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            BitEncoder bitEncoder = new BitEncoder();
            List<int[]> coordinates = moduleMatrix.dataCellsOrder(21);
            int payloadLength = moduleMatrix.readBits(m, 8)[0];
            int expectedChecksumIndex = payloadLength + 9;
            boolean[] bits = moduleMatrix.readBits(m, expectedChecksumIndex);
            byte[] packet = bitEncoder.fromBitsToBytes(bits);
            return new String(packet, 1, payloadLength, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}