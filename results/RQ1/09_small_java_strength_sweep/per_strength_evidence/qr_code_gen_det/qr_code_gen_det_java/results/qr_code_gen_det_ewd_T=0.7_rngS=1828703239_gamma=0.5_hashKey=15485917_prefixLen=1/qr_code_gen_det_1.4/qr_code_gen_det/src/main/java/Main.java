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
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    m[y][x] = true; // Top-left
                    m[y][m.length - 7 + x] = true; // Top-right
                    m[m.length - 7 + y][x] = true; // Bottom-left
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
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReservedCell(y, x)) {
                        order.add(new int[]{y, x});
                    }
                }
            }
            return order;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Too many bits for matrix");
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

        private boolean isReservedCell(int row, int col) {
            // Check for finder patterns and quiet zones
            return isQuietZone(row, col) || isFinderPatternCell(row, col);
        }

        private boolean isQuietZone(int row, int col) {
            // 1-cell quiet zone around each finder pattern
            return (row >= 0 && row <= 8 && col >= 0 && col <= 8) || // Top-left
                   (row >= 0 && row <= 8 && col >= m.length - 8 && col <= m.length - 0) || // Top-right
                   (row >= m.length - 8 && row <= m.length - 0 && col >= 0 && col <= 8); // Bottom-left
        }

        private boolean isFinderPatternCell(int row, int col) {
            // 7x7 finder pattern cells
            return (row >= 0 && row <= 6 && col >= 0 && col <= 6) || // Top-left
                   (row >= 0 && row <= 6 && col >= m.length - 7 && col <= m.length - 1) || // Top-right
                   (row >= m.length - 7 && row <= m.length - 1 && col >= 0 && col <= 6); // Bottom-left
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // 7x7 finder pattern
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    m[row + y][col + x] = (y == 0 || y == 6 || x == 0 || x == 6) ^ (y == 3 && x == 3);
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 finder pattern
            for (int y = 0; y < 7; y++) {
                for (int x = 0; x < 7; x++) {
                    if (m[row + y][col + x] != ((y == 0 || y == 6 || x == 0 || x == 6) ^ (y == 3 && x == 3))) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            // 1-cell quiet zone around 7x7 finder pattern
            for (int y = -1; y <= 7; y++) {
                for (int x = -1; x <= 7; x++) {
                    if ((y < 0 || y > 6 || x < 0 || x > 6)) {
                        quietZone.add(new int[]{row + y, col + x});
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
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
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(m, 0, 0) && // Top-left
                   fp.validate(m, 0, m.length - 7) && // Top-right
                   fp.validate(m, m.length - 7, 0); // Bottom-left
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 256); // Read maximum possible bits
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false; // Not enough bytes for header and checksum
            }

            int payloadLength = bytes[0] & 0xFF;
            if (payloadLength > bytes.length - 2) {
                return false; // Payload length exceeds available bytes
            }

            byte calculatedChecksum = 0;
            for (int i = 0; i < payloadLength; i++) {
                calculatedChecksum += bytes[i + 1];
            }
            calculatedChecksum &= 0xFF;

            return calculatedChecksum == (bytes[bytes.length - 1] & 0xFF);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!validate(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 256); // Read maximum possible bits
            BitEncoder be = new BitEncoder();
            byte[] bytes = be.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                throw new IllegalArgumentException("Not enough bytes for header and checksum");
            }

            int payloadLength = bytes[0] & 0xFF;
            if (payloadLength > bytes.length - 2) {
                throw new IllegalArgumentException("Payload length exceeds available bytes");
            }

            byte[] payloadBytes = new byte[payloadLength];
            System.arraycopy(bytes, 1, payloadBytes, 0, payloadLength);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}