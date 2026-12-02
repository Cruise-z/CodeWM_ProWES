
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No assertions or prints here, just to ensure everything runs without exceptions
    }

    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload
        byte[] payloadBytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(payloadBytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        // Prepare matrix and place finders and payload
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
        return new Detector().decode(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > 248) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }
            byte[] header = {(byte) payload.length};
            byte[] checksum = new byte[]{calculateChecksum(payload)};
            byte[] packet = new byte[header.length + payload.length + checksum.length];
            System.arraycopy(header, 0, packet, 0, header.length);
            System.arraycopy(payload, 0, packet, header.length, payload.length);
            System.arraycopy(checksum, 0, packet, header.length + payload.length, checksum.length);
            return packet;
        }

        private byte calculateChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += (b & 0xFF);
            }
            return (byte) (sum % 256);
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
            for (int i = 0; i < bits.length; i++) {
                bytes[i / 8] <<= 1;
                bytes[i / 8] |= (bits[i] ? 1 : 0);
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        private static final int SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[SIZE][SIZE];
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int y = 0; y < 7; y++) {
                Arrays.fill(m[y], 0, 7, true);
                Arrays.fill(m[y], 14, 21, true);
                Arrays.fill(m[y + 14], 0, 7, true);
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    if (!isReserved(y, x)) {
                        coordinates.add(new int[]{x, y});
                    }
                }
            }
            return coordinates;
        }

        private boolean isReserved(int row, int col) {
            return (col <= 6 && row <= 6) ||
                   (col >= SIZE - 7 && row <= 6) ||
                   (col <= 6 && row >= SIZE - 7);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(SIZE);
            for (int i = 0; i < bits.length; i++) {
                m[coordinates.get(i)[1]][coordinates.get(i)[0]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                bits[i] = m[coordinates.get(i)[1]][coordinates.get(i)[0]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        private static final int FINDER_SIZE = 7;
        private static final int QUIET_ZONE = 1;

        public void apply(boolean[][] m, int row, int col) {
            for (int y = row - QUIET_ZONE; y < row + FINDER_SIZE + QUIET_ZONE; y++) {
                for (int x = col - QUIET_ZONE; x < col + FINDER_SIZE + QUIET_ZONE; x++) {
                    if (y < row || y >= row + FINDER_SIZE || x < col || x >= col + FINDER_SIZE) {
                        setQuietZoneCellIfInBounds(m, y, x);
                    } else if (((y - row) == 0 || (y - row) == FINDER_SIZE - 1 ||
                                (x - col) == 0 || (x - col) == FINDER_SIZE - 1)) {
                        setFinderCellIfInBounds(m, y, x, true);
                    } else if (((y - row) == 1 || (y - row) == FINDER_SIZE - 2 ||
                                (x - col) == 1 || (x - col) == FINDER_SIZE - 2)) {
                        setFinderCellIfInBounds(m, y, x, false);
                    } else if (((y - row) == 2 || (y - row) == FINDER_SIZE - 3 ||
                                (x - col) == 2 || (x - col) == FINDER_SIZE - 3)) {
                        setFinderCellIfInBounds(m, y, x, true);
                    } else if (((y - row) == 3 || (x - col) == 3)) {
                        setFinderCellIfInBounds(m, y, x, false);
                    }
                }
            }
        }

        private void setQuietZoneCellIfInBounds(boolean[][] matrix, int y, int x) {
            if (y >= 0 && y < matrix.length && x >= 0 && x < matrix.length) {
                matrix[y][x] = false;
            }
        }

        private void setFinderCellIfInBounds(boolean[][] matrix, int y, int x, boolean isBlack) {
            if (y >= 0 && y < matrix.length && x >= 0 && x < matrix.length) {
                matrix[y][x] = isBlack;
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int y = row - QUIET_ZONE; y < row + FINDER_SIZE + QUIET_ZONE; y++) {
                for (int x = col - QUIET_ZONE; x < col + FINDER_SIZE + QUIET_ZONE; x++) {
                    if (((y < row || y >= row + FINDER_SIZE || x < col || x >= col + FINDER_SIZE)
                             && (y < 0 || y >= m.length || x < 0 || x >= m.length || m[y][x])) ||
                            (((y - row) == 0 || (y - row) == FINDER_SIZE - 1 ||
                                (x - col) == 0 || (x - col) == FINDER_SIZE - 1)
                             && ((y < 0 || y >= m.length || x < 0 || x >= m.length || !m[y][x]))) ||
                            (((y - row) == 1 || (y - row) == FINDER_SIZE - 2 ||
                                (x - col) == 1 || (x - col) == FINDER_SIZE - 2)
                             && ((y < 0 || y >= m.length || x < 0 || x >= m.length || m[y][x]))) ||
                            (((y - row) == 2 || (y - row) == FINDER_SIZE - 3 ||
                                (x - col) == 2 || (x - col) == FINDER_SIZE - 3)
                             && ((y < 0 || y >= m.length || x < 0 || x >= m.length || !m[y][x]))) ||
                            (((y - row) == 3 || (x - col) == 3)
                             && ((y < 0 || y >= m.length || x < 0 || x >= m.length || m[y][x]))) ) {
                        return false;
                    }
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int y = row - QUIET_ZONE - 1; y < row + FINDER_SIZE + QUIET_ZONE + 1; y++) {
                for (int x = col - QUIET_ZONE - 1; x < col + FINDER_SIZE + QUIET_ZONE + 1; x++) {
                    if (((y < row - QUIET_ZONE - 1 || y > row + FINDER_SIZE + QUIET_ZONE) ||
                            (x < col - QUIET_ZONE - 1 || x > col + FINDER_SIZE + QUIET_ZONE)) &&
                            (y < 0 || y >= 21 || x < 0 || x >= 21)) {
                        cells.add(new int[]{x, y});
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
                for (boolean pixel : row) {
                    sb.append(pixel ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        private static final int PAYLOAD_HEADER_LENGTH = 1;
        private static final int PAYLOAD_CHECKSUM_LENGTH = 1;

        public boolean isValid(boolean[][] matrix) {
            return checkDimensions(matrix) &&
                   checkFindersAndQuietZones(matrix) &&
                   checkHeaderAndChecksum(matrix);
        }

        private boolean checkDimensions(boolean[][] matrix) {
            return matrix.length == 21 && Arrays.stream(matrix).allMatch(row -> row.length == 21);
        }

        private boolean checkFindersAndQuietZones(boolean[][] matrix) {
            FinderPattern fp = new FinderPattern();
            return fp.validate(matrix, 0, 0) &&
                   fp.validate(matrix, 0, 14) &&
                   fp.validate(matrix, 14, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] matrix) {
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] headerAndPayloadWithChecksumBits = mm.readBits(matrix, mm.dataCellsOrder(21).size());
            byte[] headerAndPayloadWithChecksum = new BitEncoder().fromBitsToBytes(headerAndPayloadWithChecksumBits);
            if (headerAndPayloadWithChecksum.length < PAYLOAD_HEADER_LENGTH + PAYLOAD_CHECKSUM_LENGTH) {
                return false;
            }
            int header = headerAndPayloadWithChecksum[0] & 0xFF;
            byte[] payloadBytes = new byte[header];
            byte[] expectedChecksum = new byte[] {new BitEncoder().calculateChecksum(payloadBytes)};
            System.arraycopy(headerAndPayloadWithChecksum, PAYLOAD_HEADER_LENGTH, payloadBytes, 0, header);
            byte[] calculatedChecksum = new byte[] {headerAndPayloadWithChecksum[header + PAYLOAD_HEADER_LENGTH]};
            return expectedChecksum[0] == calculatedChecksum[0];
        }
    }

    private static class Detector {
        public String decode(boolean[][] matrix) {
            Validator validator = new Validator();
            if (!validator.isValid(matrix)) {
                throw new IllegalArgumentException("Invalid QR code matrix");
            }
            ModuleMatrix mm = new ModuleMatrix();
            boolean[] headerAndPayloadWithChecksumBits = mm.readBits(matrix, mm.dataCellsOrder(21).size());
            byte[] headerAndPayloadWithChecksum = new BitEncoder().fromBitsToBytes(headerAndPayloadWithChecksumBits);
            int header = headerAndPayloadWithChecksum[0] & 0xFF;
            byte[] payloadBytes = new byte[header];
            System.arraycopy(headerAndPayloadWithChecksum, PAYLOAD_HEADER_LENGTH, payloadBytes, 0, header);
            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}