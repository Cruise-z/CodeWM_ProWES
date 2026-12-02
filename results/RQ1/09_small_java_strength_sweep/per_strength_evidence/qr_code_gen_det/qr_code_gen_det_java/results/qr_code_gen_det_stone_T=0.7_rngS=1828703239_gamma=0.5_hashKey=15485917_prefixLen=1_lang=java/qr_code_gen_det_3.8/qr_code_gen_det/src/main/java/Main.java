import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No side effects; simply verify operations
        assert valid : "Matrix validation failed";
        assert fixture.equals(detectedPayload) : "Payload detection mismatch";
        assert !validate(injectError(matrix)) : "Corrupted matrix validation failed";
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
        Validator validator = new Validator(new FinderPattern());
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        Detector detector = new Detector(new FinderPattern(), new BitEncoder());
        return detector.decode(matrix);
    }

    private static boolean[][] injectError(boolean[][] matrix) {
        boolean[][] corruptedMatrix = copyMatrix(matrix);
        corruptedMatrix[0][0] = !corruptedMatrix[0][0]; // Flip a data bit
        return corruptedMatrix;
    }

    private static boolean[][] copyMatrix(boolean[][] original) {
        boolean[][] copy = new boolean[original.length][];
        for (int i = 0; i < original.length; i++) {
            copy[i] = original[i].clone();
        }
        return copy;
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            checksum %= 256;

            byte[] packet = new byte[2 + length];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[packet.length - 1] = (byte) checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + 7 - j] = ((b >> j) & 0x01) == 0x01;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            int byteLen = (bits.length + 7) / 8;
            byte[] bytes = new byte[byteLen];
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] |= (bits[i] ? 0x01 : 0x00) << (7 - (i % 8));
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true;
                    m[i][m.length - 7 + j] = true;
                    m[m.length - 7 + i][j] = true;
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        coordinates.add(new int[]{i, j});
                    }
                }
            }
            return Collections.unmodifiableList(coordinates);
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bits.length; i++) {
                int[] coord = coordinates.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int row, int col) {
            return (row < 8 && col < 8) || // Top-left
                   (row < 8 && col >= m.length - 8) || // Top-right
                   (row >= m.length - 8 && col < 8);   // Bottom-left
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            // Draw 3x3 outer block
            for (int i = row - 3; i <= row + 3; i++) {
                for (int j = col - 3; j <= col + 3; j++) {
                    if (Math.abs(i - row) % 3 != 0 && Math.abs(j - col) % 3 != 0) {
                        m[i][j] = false;
                    } else {
                        m[i][j] = true;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Validate 3x3 outer block
            for (int i = row - 3; i <= row + 3; i++) {
                for (int j = col - 3; j <= col + 3; j++) {
                    if (Math.abs(i - row) % 3 != 0 && Math.abs(j - col) % 3 != 0) {
                        if (m[i][j]) return false;
                    } else {
                        if (!m[i][j]) return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            // 1-cell quiet zone around 3x3 finder pattern
            List<int[]> quietZone = new ArrayList<>();
            for (int i = row - 4; i <= row + 4; i++) {
                for (int j = col - 4; j <= col + 4; j++) {
                    if ((i < row - 3 || i > row + 3 || j < col - 3 || j > col + 3) &&
                        i >= 0 && i < 21 && j >= 0 && j < 21) {
                        quietZone.add(new int[]{i, j});
                    }
                }
            }
            return Collections.unmodifiableList(quietZone);
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean b : row) {
                    sb.append(b ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private final FinderPattern fp;

        Validator(FinderPattern fp) {
            this.fp = fp;
        }

        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            return fp.validate(m, 0, 0) &&
                   fp.validate(m, 0, 14) &&
                   fp.validate(m, 14, 0) &&
                   checkQuietZone(m, 0, 0) &&
                   checkQuietZone(m, 0, 14) &&
                   checkQuietZone(m, 14, 0);
        }

        private boolean checkQuietZone(boolean[][] m, int row, int col) {
            for (int[] cell : fp.quietZoneCells(row, col)) {
                if (m[cell[0]][cell[1]]) return false;
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder be = new BitEncoder();
            boolean[] bits = mm.readBits(m, 42); // Length + Payload + Checksum
            byte[] bytes = be.fromBitsToBytes(bits);

            int expectedLength = (bytes[0] & 0xFF);
            int expectedChecksum = (bytes[bytes.length - 1] & 0xFF);
            int calculatedChecksum = 0;
            for (int i = 0; i < expectedLength; i++) {
                calculatedChecksum += (bytes[1 + i] & 0xFF);
            }
            calculatedChecksum %= 256;

            return expectedLength + 3 <= bytes.length &&
                   expectedChecksum == calculatedChecksum;
        }
    }

    private static class Detector {
        private final FinderPattern fp;
        private final BitEncoder be;

        Detector(FinderPattern fp, BitEncoder be) {
            this.fp = fp;
            this.be = be;
        }

        String decode(boolean[][] m) {
            if (!fp.validate(m, 0, 0) || 
                !fp.validate(m, 0, 14) || 
                !fp.validate(m, 14, 0)) {
                throw new IllegalArgumentException("Finder pattern validation failed");
            }

            ModuleMatrix mm = new ModuleMatrix();
            boolean[] bits = mm.readBits(m, 42); // Length + Payload + Checksum
            byte[] bytes = be.fromBitsToBytes(bits);

            int expectedLength = (bytes[0] & 0xFF);
            int expectedChecksum = (bytes[bytes.length - 1] & 0xFF);
            int calculatedChecksum = 0;
            for (int i = 0; i < expectedLength; i++) {
                calculatedChecksum += (bytes[1 + i] & 0xFF);
            }
            calculatedChecksum %= 256;

            if (expectedLength + 3 != bytes.length ||
                expectedChecksum != calculatedChecksum) {
                throw new IllegalArgumentException("Header or checksum validation failed");
            }

            return new String(bytes, 1, expectedLength, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}