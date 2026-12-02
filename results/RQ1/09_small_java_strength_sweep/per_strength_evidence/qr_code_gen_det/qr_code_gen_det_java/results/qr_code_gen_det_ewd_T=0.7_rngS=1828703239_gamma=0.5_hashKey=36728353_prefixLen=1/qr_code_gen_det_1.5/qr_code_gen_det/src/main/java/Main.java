import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = 17; // 21*21 - finders - quiet zones - header - checksum

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_LENGTH) {
            throw new IllegalArgumentException("Payload exceeds maximum length");
        }

        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(MATRIX_SIZE);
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

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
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
            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    if ((row == 0 || row == 6 || (1 <= row && row <= 5)) &&
                            (col == 0 || col == 6 || (1 <= col && col <= 5))) {
                        m[row][col] = true; // Reserved for TL finder
                    }
                    if ((row == 0 || row == 6 || (1 <= row && row <= 5)) &&
                            (col == 13 || col == 19 || (14 <= col && col <= 18))) {
                        m[row][col] = true; // Reserved for TR finder
                    }
                    if ((row == 13 || row == 19 || (14 <= row && row <= 18)) &&
                            (col == 0 || col == 6 || (1 <= col && col <= 5))) {
                        m[row][col] = true; // Reserved for BL finder
                    }
                }
            }
            addQuietZone(m, 0, 0);
            addQuietZone(m, 0, 14);
            addQuietZone(m, 14, 0);
        }

        private void addQuietZone(boolean[][] m, int topLeftRow, int topLeftCol) {
            for (int row = topLeftRow - 1; row <= topLeftRow + 7; row++) {
                for (int col = topLeftCol - 1; col <= topLeftCol + 7; col++) {
                    if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                        m[row][col] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            pattern.apply(m, 0, 0);
            pattern.apply(m, 0, 14);
            pattern.apply(m, 14, 0);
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

        private boolean isReserved(int row, int col) {
            return (row < 8 && col < 8) || (row < 8 && col > 12) || (row > 12 && col < 8);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if ((i == 0 || i == 6 || (1 <= i && i <= 5)) &&
                            (j == 0 || j == 6 || (1 <= j && j <= 5))) {
                        m[row + i][col + j] = true; // Outer border
                    } else if ((2 <= i && i <= 4) &&
                               (2 <= j && j <= 4)) {
                        m[row + i][col + j] = true; // Core
                    } else {
                        m[row + i][col + j] = false; // White space
                    }
                }
            }
            m[row + 3][col + 3] = false; // Center
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    boolean expected;
                    if ((i == 0 || i == 6 || (1 <= i && i <= 5)) &&
                            (j == 0 || j == 6 || (1 <= j && j <= 5))) {
                        expected = true; // Outer border
                    } else if ((2 <= i && i <= 4) &&
                               (2 <= j && j <= 4)) {
                        expected = true; // Core
                    } else if (i == 3 && j == 3) {
                        expected = false; // Center
                    } else {
                        expected = false; // White space
                    }
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = row - 1; i <= row + 7; i++) {
                for (int j = col - 1; j <= col + 7; j++) {
                    if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                        cells.add(new int[]{i, j});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[row].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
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
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern pattern = new FinderPattern();
            return pattern.validate(m, 0, 0) &&
                   pattern.validate(m, 0, 14) &&
                   pattern.validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> coordinates = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            if (coordinates.size() < 2) { // At least header and checksum
                return false;
            }
            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = coordinates.get(i);
                headerBits[i] = m[coord[0]][coord[1]];
            }
            BitEncoder bitEncoder = new BitEncoder();
            byte[] headerBytes = bitEncoder.fromBitsToBytes(headerBits);
            int payloadLength = Byte.toUnsignedInt(headerBytes[0]);

            if (payloadLength > PAYLOAD_MAX_LENGTH) {
                return false;
            }

            int bitCount = 8 + payloadLength * 8 + 8; // header + payload + checksum
            if (coordinates.size() < bitCount) {
                return false;
            }

            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }

            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            byte checksum = bytes[bytes.length - 1];

            byte calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i];
            }

            return checksum == calculatedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> coordinates = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            if (coordinates.size() < 2) { // At least header and checksum
                throw new IllegalArgumentException("Invalid payload");
            }
            boolean[] headerBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                int[] coord = coordinates.get(i);
                headerBits[i] = m[coord[0]][coord[1]];
            }
            BitEncoder bitEncoder = new BitEncoder();
            byte[] headerBytes = bitEncoder.fromBitsToBytes(headerBits);
            int payloadLength = Byte.toUnsignedInt(headerBytes[0]);

            if (payloadLength > PAYLOAD_MAX_LENGTH) {
                throw new IllegalArgumentException("Invalid payload length");
            }

            int bitCount = 8 + payloadLength * 8 + 8; // header + payload + checksum
            if (coordinates.size() < bitCount) {
                throw new IllegalArgumentException("Payload exceeds matrix capacity");
            }

            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }

            byte[] bytes = bitEncoder.fromBitsToBytes(bits);
            byte checksum = bytes[bytes.length - 1];

            byte calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i];
            }

            if (checksum != calculatedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            return new String(bytes, 1, payloadLength, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}