import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String asciiRender = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No output, just ensure the process runs without errors
        if (!valid || !fixture.equals(detectedPayload)) {
            throw new IllegalStateException("Encoding, validation, or detection failed");
        }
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
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > 255) {
                throw new IllegalArgumentException("Payload too long");
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = calculateChecksum(payload);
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
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + j]) {
                        b |= 1 << (7 - j);
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }

        private byte calculateChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum = (checksum + b) % 256;
            }
            return (byte) checksum;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    m[y][x] = true; // Reserve top-left finder pattern
                    m[y][m.length - 7 + x] = true; // Reserve top-right finder pattern
                    m[m.length - 7 + y][x] = true; // Reserve bottom-left finder pattern
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, m.length - 7);
            fp.apply(m, m.length - 7, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReservedCell(x, y)) {
                        coordinates.add(new int[]{y, x});
                    }
                }
            }
            return coordinates;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bitCount > coordinates.size()) {
                throw new IllegalArgumentException("Bit count exceeds available cells");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int x, int y) {
            // Check if cell (x, y) is within any of the reserved areas
            if ((x >= 0 && x <= 6 && y >= 0 && y <= 6) || // Top-left finder pattern
                (x >= m.length - 7 && x <= m.length - 1 && y >= 0 && y <= 6) || // Top-right finder pattern
                (x >= 0 && x <= 6 && y >= m.length - 7 && y <= m.length - 1)) { // Bottom-left finder pattern
                return true;
            }
            // Check for quiet zones (1-cell white area around finder patterns)
            if ((x >= -1 && x <= 7 && y >= -1 && y <= 7) || // Top-left quiet zone
                (x >= m.length - 8 && x <= m.length && y >= -1 && y <= 7) || // Top-right quiet zone
                (x >= -1 && x <= 7 && y >= m.length - 8 && y <= m.length)) { // Bottom-left quiet zone
                return true;
            }
            return false;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            // Apply 7x7 pattern with concentric squares
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    m[row + y][col + x] = (x == 0 || y == 0 || x == 6 || y == 6 || (x == 3 && y == 3) || 
                                            (x == 2 && y >= 2 && y <= 4) || (x == 4 && y >= 2 && y <= 4) || 
                                            (y == 2 && x >= 2 && x <= 4) || (y == 4 && x >= 2 && x <= 4));
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Validate the exact 7x7 pattern
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    boolean expected = (x == 0 || y == 0 || x == 6 || y == 6 || (x == 3 && y == 3) || 
                                        (x == 2 && y >= 2 && y <= 4) || (x == 4 && y >= 2 && y <= 4) || 
                                        (y == 2 && x >= 2 && x <= 4) || (y == 4 && x >= 2 && x <= 4));
                    if (m[row + y][col + x] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            // Return cells for the quiet zone around a finder pattern
            List<int[]> quietZone = new ArrayList<>();
            for (int y = -1; y <= 7; y++) {
                for (int x = -1; x <= 7; x++) {
                    if (!(x >= 0 && x <= 6 && y >= 0 && y <= 6)) { // Exclude the finder pattern itself
                        quietZone.add(new int[]{row + y, col + x});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int y = 0; y < m.length; y++) {
                for (int x = 0; x < m[y].length; x++) {
                    sb.append(m[y][x] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(m, 0, 0) || !fp.validate(m, 0, m.length - 7) || !fp.validate(m, m.length - 7, 0)) {
                return false;
            }
            // Check if quiet zones are clear
            List<int[]> quietZoneTopLeft = fp.quietZoneCells(0, 0);
            List<int[]> quietZoneTopRight = fp.quietZoneCells(0, m.length - 7);
            List<int[]> quietZoneBottomLeft = fp.quietZoneCells(m.length - 7, 0);

            for (int[] cell : quietZoneTopLeft) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : quietZoneTopRight) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            for (int[] cell : quietZoneBottomLeft) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length && m[cell[0]][cell[1]]) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 256); // Read enough bits for header, payload, and checksum

            if (bits.length < 9) {
                return false; // Not enough bits for header and at least one byte of payload and checksum
            }

            int payloadLength = (bits[0] ? 1 : 0) * 128 +
                                (bits[1] ? 1 : 0) * 64 +
                                (bits[2] ? 1 : 0) * 32 +
                                (bits[3] ? 1 : 0) * 16 +
                                (bits[4] ? 1 : 0) * 8 +
                                (bits[5] ? 1 : 0) * 4 +
                                (bits[6] ? 1 : 0) * 2 +
                                (bits[7] ? 1 : 0) * 1;

            if (bits.length < payloadLength * 8 + 9) {
                return false; // Not enough bits for the specified payload length and checksum
            }

            boolean[] payloadBits = new boolean[payloadLength * 8];
            System.arraycopy(bits, 8, payloadBits, 0, payloadBits.length);

            byte[] payloadBytes = be.fromBitsToBytes(payloadBits);
            byte calculatedChecksum = be.calculateChecksum(payloadBytes);
            byte actualChecksum = (byte) ((bits[8 + payloadLength * 8] ? 1 : 0) * 128 +
                                         (bits[9 + payloadLength * 8] ? 1 : 0) * 64 +
                                         (bits[10 + payloadLength * 8] ? 1 : 0) * 32 +
                                         (bits[11 + payloadLength * 8] ? 1 : 0) * 16 +
                                         (bits[12 + payloadLength * 8] ? 1 : 0) * 8 +
                                         (bits[13 + payloadLength * 8] ? 1 : 0) * 4 +
                                         (bits[14 + payloadLength * 8] ? 1 : 0) * 2 +
                                         (bits[15 + payloadLength * 8] ? 1 : 0) * 1);

            return calculatedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Matrix is invalid");
            }

            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 256); // Read enough bits for header, payload, and checksum

            if (bits.length < 9) {
                throw new IllegalArgumentException("Not enough bits for header and at least one byte of payload and checksum");
            }

            int payloadLength = (bits[0] ? 1 : 0) * 128 +
                                (bits[1] ? 1 : 0) * 64 +
                                (bits[2] ? 1 : 0) * 32 +
                                (bits[3] ? 1 : 0) * 16 +
                                (bits[4] ? 1 : 0) * 8 +
                                (bits[5] ? 1 : 0) * 4 +
                                (bits[6] ? 1 : 0) * 2 +
                                (bits[7] ? 1 : 0) * 1;

            if (bits.length < payloadLength * 8 + 9) {
                throw new IllegalArgumentException("Not enough bits for the specified payload length and checksum");
            }

            boolean[] payloadBits = new boolean[payloadLength * 8];
            System.arraycopy(bits, 8, payloadBits, 0, payloadBits.length);

            byte[] payloadBytes = be.fromBitsToBytes(payloadBits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}