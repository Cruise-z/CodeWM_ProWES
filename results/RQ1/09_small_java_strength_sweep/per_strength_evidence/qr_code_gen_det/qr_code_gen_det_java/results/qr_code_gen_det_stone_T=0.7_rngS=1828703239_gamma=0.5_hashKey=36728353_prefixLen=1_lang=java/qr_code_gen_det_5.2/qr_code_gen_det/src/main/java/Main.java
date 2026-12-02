import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = null;
        try {
            detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exception if needed
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > 255) {
            throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes.");
        }

        byte[] utf8Bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(utf8Bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);
        
        boolean[][] matrix = new ModuleMatrix().newMatrix(21);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);
        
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
            throw new IllegalArgumentException("Matrix is invalid.");
        }
        return new Detector().decode(matrix);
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
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 0x01) == 0x01;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / 8] |= 0x01 << (7 - (i % 8));
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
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
            for (int row = 0; row < 8; row++) {
                for (int col = 0; col < 8; col++) {
                    if (withinReservedCorner(row, col)) {
                        m[row][col] = true;
                    }
                }
            }
            for (int row = 0; row < 8; row++) {
                for (int col = 14; col < 21; col++) {
                    if (withinReservedCorner(row, col - 7)) {
                        m[row][col] = true;
                    }
                }
            }
            for (int row = 14; row < 21; row++) {
                for (int col = 0; col < 8; col++) {
                    if (withinReservedCorner(row - 7, col)) {
                        m[row][col] = true;
                    }
                }
            }
        }

        private boolean withinReservedCorner(int row, int col) {
            return (row >= 0 && col >= 0 && row < 7 && col < 7) ||
                   (row >= 0 && col >= 0 && row < 7 && col > 0 && col < 6) ||
                   (row >= 0 && col >= 0 && row > 0 && row < 6 && col < 7) ||
                   (row >= 0 && col >= 0 && row > 0 && col > 0 && col < 6 && row < 6) ||
                   (row >= 0 && col >= 0 && row > 0 && col > 0 && col < 6 && row > 0 && col > 0 && col < 5 && row < 5);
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
                    if (!m[row][col]) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload overflow.");
            }
            for (int i = 0; i < bits.length; i++) {
                m[coordinates.get(i)[0]][coordinates.get(i)[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bitCount > coordinates.size()) {
                throw new IllegalArgumentException("Bit count exceeds available cells.");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bits.length; i++) {
                bits[i] = m[coordinates.get(i)[0]][coordinates.get(i)[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int dr = -4; dr <= 3; dr++) {
                for (int dc = -4; dc <= 3; dc++) {
                    if (dr >= -2 && dr <= 2 && dc >= -2 && dc <= 2) {
                        m[row + dr][col + dc] = (dr + dc) % 2 != 0;
                    } else {
                        m[row + dr][col + dc] = true;
                    }
                }
            }
            m[row + 0][col + 0] = false;
            for (int d = -2; d <= 2; d++) {
                if (m[row + (-3)][col + (0 + d)]) {
                    throw new IllegalStateException("Quiet zone overlap.");
                }
                if (m[row + (0 + d)][col + (-3)]) {
                    throw new IllegalStateException("Quiet zone overlap.");
                }
                if (m[row + (0 + d)][col + 7]) {
                    throw new IllegalStateException("Quiet zone overlap.");
                }
                if (m[row + 7][col + (0 + d)]) {
                    throw new IllegalStateException("Quiet zone overlap.");
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int dr = -4; dr <= 3; dr++) {
                for (int dc = -4; dc <= 3; dc++) {
                    boolean expected;
                    if (dr >= -2 && dr <= 2 && dc >= -2 && dc <= 2) {
                        expected = (dr + dc) % 2 != 0;
                    } else {
                        expected = true;
                    }
                    if (m[row + dr][col + dc] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int d = -2; d <= 2; d++) {
                cells.add(new int[]{row + (-3), col + (0 + d)});
                cells.add(new int[]{row + (0 + d), col + (-3)});
                cells.add(new int[]{row + (0 + d), col + 7});
                cells.add(new int[]{row + 7, col + (0 + d)});
            }
            return cells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[0].length; col++) {
                    if (m[row][col]) {
                        sb.append('#');
                    } else {
                        sb.append('.');
                    }
                }
                if (row < m.length - 1) {
                    sb.append('\n');
                }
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
            return m != null && m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            return new FinderPattern().validate(m, 0, 0) &&
                   new FinderPattern().validate(m, 0, 14) &&
                   new FinderPattern().validate(m, 14, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] headerPlusPayloadWithChecksum = moduleMatrix.readBits(m, 520);
            byte length = (byte) ((headerPlusPayloadWithChecksum[0] << 7) | (headerPlusPayloadWithChecksum[1] ? 0x01 : 0x00) |
                                   (headerPlusPayloadWithChecksum[2] ? 0x02 : 0x00) | (headerPlusPayloadWithChecksum[3] ? 0x04 : 0x00) |
                                   (headerPlusPayloadWithChecksum[4] ? 0x08 : 0x00) | (headerPlusPayloadWithChecksum[5] ? 0x10 : 0x00) |
                                   (headerPlusPayloadWithChecksum[6] ? 0x20 : 0x00) | (headerPlusPayloadWithChecksum[7] ? 0x40 : 0x00) |
                                   (headerPlusPayloadWithChecksum[8] ? 0x80 : 0x00));
            if (length > 62) {
                return false;
            }
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (headerPlusPayloadWithChecksum[9 + i * 8 + j]) {
                        b |= 0x01 << (7 - j);
                    }
                }
                checksum += b;
            }
            byte providedChecksum = 0;
            for (int j = 0; j < 8; j++) {
                if (headerPlusPayloadWithChecksum[497 + j]) {
                    providedChecksum |= 0x01 << (7 - j);
                }
            }
            return checksum == providedChecksum;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] headerPlusPayloadWithChecksum = moduleMatrix.readBits(m, 520);
            byte length = (byte) ((headerPlusPayloadWithChecksum[0] << 7) | (headerPlusPayloadWithChecksum[1] ? 0x01 : 0x00) |
                                   (headerPlusPayloadWithChecksum[2] ? 0x02 : 0x00) | (headerPlusPayloadWithChecksum[3] ? 0x04 : 0x00) |
                                   (headerPlusPayloadWithChecksum[4] ? 0x08 : 0x00) | (headerPlusPayloadWithChecksum[5] ? 0x10 : 0x00) |
                                   (headerPlusPayloadWithChecksum[6] ? 0x20 : 0x00) | (headerPlusPayloadWithChecksum[7] ? 0x40 : 0x00) |
                                   (headerPlusPayloadWithChecksum[8] ? 0x80 : 0x00));
            if (length > 62) {
                throw new IllegalArgumentException("Length header exceeds maximum payload size.");
            }
            byte checksum = 0;
            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (headerPlusPayloadWithChecksum[9 + i * 8 + j]) {
                        b |= 0x01 << (7 - j);
                    }
                }
                checksum += b;
                bytes[i] = b;
            }
            byte providedChecksum = 0;
            for (int j = 0; j < 8; j++) {
                if (headerPlusPayloadWithChecksum[497 + j]) {
                    providedChecksum |= 0x01 << (7 - j);
                }
            }
            if (providedChecksum != checksum) {
                throw new IllegalArgumentException("Checksum verification failed.");
            }
            return new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}