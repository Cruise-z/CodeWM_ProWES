import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        try {
            String payload = "HELLO";
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle potential exceptions during encoding, validation, or detection
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(utf8Bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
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
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bytes.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + (7 - j)] ? 1 : 0));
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
            for (int i = 0; i <= 7; i++) {
                for (int j = 0; j <= 7; j++) {
                    if (i >= 1 && i <= 5 && j >= 1 && j <= 5) continue; // skip inner white
                    if (i >= 2 && i <= 4 && j >= 2 && j <= 4) continue; // skip inner black
                    if (i == 3 && j == 3) continue; // skip center white
                    reserveCell(m, i, j);
                    reserveCell(m, i, m.length - 7 + j);
                    reserveCell(m, m.length - 7 + i, j);
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            applyFinderPattern(m, 0, 0);
            applyFinderPattern(m, 0, m.length - 7);
            applyFinderPattern(m, m.length - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(m, i, j)) {
                        coordinates.add(new int[]{i, j});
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
                m[coordinates.get(i)[0]][coordinates.get(i)[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[coordinates.get(i)[0]][coordinates.get(i)[1]];
            }
            return bits;
        }

        private void reserveCell(boolean[][] m, int row, int col) {
            if (row >= 0 && row < m.length && col >= 0 && col < m.length) {
                m[row][col] = true; // Placeholder value to indicate reservation
            }
        }

        private void applyFinderPattern(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (i % 2 == 0) {
                        m[row + i][col + j] = true;
                    } else {
                        if (j % 2 == 0) {
                            m[row + i][col + j] = true;
                        } else {
                            if (i == 3 || j == 3) {
                                m[row + i][col + j] = true;
                            } else {
                                m[row + i][col + j] = false;
                            }
                        }
                    }
                }
            }
        }

        private boolean isReserved(boolean[][] m, int row, int col) {
            // Check if the cell is part of a reserved zone
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                        if (m[r][c]) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            // Finder patterns are already applied by ModuleMatrix
        }

        public boolean validate(boolean[][] m, int row, int col) {
            // Validation logic for finder patterns
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    if (i % 2 == 0) {
                        if (!m[row + i][col + j]) {
                            return false;
                        }
                    } else {
                        if (j % 2 == 0) {
                            if (!m[row + i][col + j]) {
                                return false;
                            }
                        } else {
                            if (i != 3 && j != 3) {
                                if (m[row + i][col + j]) {
                                    return false;
                                }
                            } else {
                                if (!m[row + i][col + j]) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    cells.add(new int[]{row + i, col + j});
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
                   fp.validate(m, m.length - 7, 0) &&
                   checkQuietZones(m, fp, 0, 0) &&
                   checkQuietZones(m, fp, 0, m.length - 7) &&
                   checkQuietZones(m, fp, m.length - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 256); // Read enough bits for header, payload, and checksum
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            if (bytes.length < 2) {
                return false;
            }
            byte expectedLength = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i];
            }
            return expectedLength == (bytes.length - 2) && checksum == calculatedChecksum;
        }

        private boolean checkQuietZones(boolean[][] m, FinderPattern fp, int row, int col) {
            for (int[] cell : fp.quietZoneCells(row, col)) {
                if (cell[0] >= 0 && cell[0] < m.length && cell[1] >= 0 && cell[1] < m.length) {
                    if (Math.abs(cell[0] - row) <= 7 && Math.abs(cell[1] - col) <= 7) continue; // Inside finder pattern
                    if (m[cell[0]][cell[1]]) return false; // Quiet zone must be white
                }
            }
            return true;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix matrix = new ModuleMatrix();
            boolean[] bits = matrix.readBits(m, 256); // Read enough bits for header, payload, and checksum
            byte[] bytes = new BitEncoder().fromBitsToBytes(bits);
            byte expectedLength = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i];
            }
            if (expectedLength != (bytes.length - 2) || checksum != calculatedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }
            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}