import java.util.ArrayList;
import java.util.List;

## src/main/java/Main.java
public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final byte MAX_PAYLOAD_SIZE = 17;
    private static final byte FINDER_PATTERN_SIZE = 7;
    private static final byte QUIET_ZONE_SIZE = 1;
    private static final String TEST_PAYLOAD = "HELLO";

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > MAX_PAYLOAD_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum capacity");
        }

        byte[] utf8Bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(utf8Bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);
        boolean[][] matrix = new ModuleMatrix().newMatrix(MATRIX_SIZE);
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

    public static void main(String[] args) {
        boolean[][] matrix = encodeToMatrix(TEST_PAYLOAD);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload;

        try {
            detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            detectedPayload = null;
        }

        // No output or external I/O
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
            checksum = (byte) (checksum % 256);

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
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length / 8; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (bits[i * 8 + (7 - j)]) {
                        b |= (1 << j);
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                for (int j = 0; j < matrix.length; j++) {
                    row[j] = false;
                }
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row <= MATRIX_SIZE - FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; row++) {
                for (int col = 0; col <= MATRIX_SIZE - FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; col++) {
                    if ((row == 0 && col == 0) ||
                        (row == 0 && col == MATRIX_SIZE - FINDER_PATTERN_SIZE) ||
                        (row == MATRIX_SIZE - FINDER_PATTERN_SIZE && col == 0)) {
                        setQuietZone(m, row, col);
                    }
                }
            }
        }

        public void setQuietZone(boolean[][] m, int row, int col) {
            for (int qr = row; qr < row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qr++) {
                for (int qc = col; qc < col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qc++) {
                    if (qr < row + QUIET_ZONE_SIZE || qr >= row + QUIET_ZONE_SIZE + FINDER_PATTERN_SIZE ||
                            qc < col + QUIET_ZONE_SIZE || qc >= col + QUIET_ZONE_SIZE + FINDER_PATTERN_SIZE) {
                        m[qr][qc] = false;
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE);
            fp.apply(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        cells.add(new int[]{row, col});
                    }
                }
            }
            return cells;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bits.length) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coord = cells.get(i);
                m[coord[0]][coord[1]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> cells = dataCellsOrder(MATRIX_SIZE);
            if (cells.size() < bitCount) {
                throw new IllegalArgumentException("Bit count exceeds available cells");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coord = cells.get(i);
                bits[i] = m[coord[0]][coord[1]];
            }
            return bits;
        }

        private boolean isReserved(int row, int col) {
            for (int qr = row; qr < row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qr++) {
                for (int qc = col; qc < col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qc++) {
                    if ((qr < row + QUIET_ZONE_SIZE || qr >= row + QUIET_ZONE_SIZE + FINDER_PATTERN_SIZE ||
                            qc < col + QUIET_ZONE_SIZE || qc >= col + QUIET_ZONE_SIZE + FINDER_PATTERN_SIZE) ||
                            (qr < row || qr >= row + FINDER_PATTERN_SIZE ||
                            qc < col || qc >= col + FINDER_PATTERN_SIZE)) {
                        continue;
                    }
                    return true;
                }
            }
            return false;
        }
    }

    private static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            for (int qr = row; qr < row + FINDER_PATTERN_SIZE; qr++) {
                for (int qc = col; qc < col + FINDER_PATTERN_SIZE; qc++) {
                    boolean isEdge = qr == row || qr == row + FINDER_PATTERN_SIZE - 1 ||
                                     qc == col || qc == col + FINDER_PATTERN_SIZE - 1;
                    boolean isInnerWhiteEdge = qr == row + 1 || qr == row + FINDER_PATTERN_SIZE - 2 ||
                                              qc == col + 1 || qc == col + FINDER_PATTERN_SIZE - 2;
                    boolean isInnerBlackCore = qr == row + 2 || qr == row + FINDER_PATTERN_SIZE - 3 ||
                                              qc == col + 2 || qc == col + FINDER_PATTERN_SIZE - 3;
                    boolean isCenterPixel = qr == row + 3 && qc == col + 3;
                    if (isEdge) {
                        m[qr][qc] = true;
                    } else if (isInnerWhiteEdge) {
                        m[qr][qc] = false;
                    } else if (isInnerBlackCore) {
                        m[qr][qc] = true;
                    } else if (isCenterPixel) {
                        m[qr][qc] = false;
                    }
                }
            }
        }

        public boolean validate(boolean[][] m, int row, int col) {
            for (int qr = row; qr < row + FINDER_PATTERN_SIZE; qr++) {
                for (int qc = col; qc < col + FINDER_PATTERN_SIZE; qc++) {
                    boolean isEdge = qr == row || qr == row + FINDER_PATTERN_SIZE - 1 ||
                                     qc == col || qc == col + FINDER_PATTERN_SIZE - 1;
                    boolean isInnerWhiteEdge = qr == row + 1 || qr == row + FINDER_PATTERN_SIZE - 2 ||
                                              qc == col + 1 || qc == col + FINDER_PATTERN_SIZE - 2;
                    boolean isInnerBlackCore = qr == row + 2 || qr == row + FINDER_PATTERN_SIZE - 3 ||
                                              qc == col + 2 || qc == col + FINDER_PATTERN_SIZE - 3;
                    boolean isCenterPixel = qr == row + 3 && qc == col + 3;
                    if (isEdge && !m[qr][qc]) return false;
                    if (isInnerWhiteEdge && m[qr][qc]) return false;
                    if (isInnerBlackCore && !m[qr][qc]) return false;
                    if (isCenterPixel && m[qr][qc]) return false;
                }
            }
            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int qr = row; qr < row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qr++) {
                for (int qc = col; qc < col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qc++) {
                    if (qr < row || qr >= row + FINDER_PATTERN_SIZE ||
                            qc < col || qc >= col + FINDER_PATTERN_SIZE) {
                        cells.add(new int[]{qr, qc});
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
            if (!checkDimensions(m)) return false;
            if (!checkFindersAndQuietZones(m)) return false;
            if (!checkHeaderAndChecksum(m)) return false;
            return true;
        }

        public boolean checkDimensions(boolean[][] m) {
            if (m.length != MATRIX_SIZE) return false;
            for (int row = 0; row < m.length; row++) {
                if (m[row].length != MATRIX_SIZE) return false;
            }
            return true;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            if (!fp.validate(m, 0, 0) ||
                !fp.validate(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE) ||
                !fp.validate(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0)) {
                return false;
            }
            for (int qr = 0; qr < MATRIX_SIZE; qr++) {
                for (int qc = 0; qc < MATRIX_SIZE; qc++) {
                    if (!m[qr][qc]) continue;
                    if (!inReservedOrQuietZone(qr, qc)) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean inReservedOrQuietZone(int row, int col) {
            for (int qr = row; qr < row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qr++) {
                for (int qc = col; qc < col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; qc++) {
                    if ((qr < row || qr >= row + FINDER_PATTERN_SIZE ||
                            qc < col || qc >= col + FINDER_PATTERN_SIZE) ||
                            (qr < row || qr >= row + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE ||
                            qc < col || qc >= col + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> cells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            if (cells.size() <= 8) return false;
            boolean[] headerAndPayloadBits = new boolean[cells.size()];
            for (int i = 0; i < cells.size(); i++) {
                int[] coord = cells.get(i);
                headerAndPayloadBits[i] = m[coord[0]][coord[1]];
            }
            BitEncoder be = new BitEncoder();
            byte[] headerAndPayloadBytes = be.fromBitsToBytes(headerAndPayloadBits);
            if (headerAndPayloadBytes.length <= 2) return false;
            byte length = headerAndPayloadBytes[0];
            if (length > MAX_PAYLOAD_SIZE) return false;
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += headerAndPayloadBytes[i + 1];
            }
            checksum = (byte) (checksum % 256);
            if (checksum != headerAndPayloadBytes[length + 1]) return false;
            return true;
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            if (!new Validator().isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            List<int[]> cells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            if (cells.size() <= 8) throw new IllegalArgumentException("Payload too short");
            boolean[] headerAndPayloadBits = new boolean[cells.size()];
            for (int i = 0; i < cells.size(); i++) {
                int[] coord = cells.get(i);
                headerAndPayloadBits[i] = m[coord[0]][coord[1]];
            }
            BitEncoder be = new BitEncoder();
            byte[] headerAndPayloadBytes = be.fromBitsToBytes(headerAndPayloadBits);
            if (headerAndPayloadBytes.length <= 2) throw new IllegalArgumentException("Payload too short");
            byte length = headerAndPayloadBytes[0];
            if (length > MAX_PAYLOAD_SIZE) throw new IllegalArgumentException("Payload too long");
            byte checksum = 0;
            for (int i = 0; i < length; i++) {
                checksum += headerAndPayloadBytes[i + 1];
            }
            checksum = (byte) (checksum % 256);
            if (checksum != headerAndPayloadBytes[length + 1]) throw new IllegalArgumentException("Checksum mismatch");
            String result = new String(headerAndPayloadBytes, 1, length, java.nio.charset.StandardCharsets.UTF_8);
            if (!checkHeaderConsistency(result, headerAndPayloadBytes)) throw new IllegalArgumentException("Header inconsistency");
            return result;
        }

        private boolean checkHeaderConsistency(String result, byte[] headerAndPayloadBytes) {
            if (result.length() != headerAndPayloadBytes[0]) return false;
            for (int i = 0; i < result.length(); i++) {
                if ((byte) result.charAt(i) != headerAndPayloadBytes[i + 1]) return false;
            }
            return true;
        }
    }
}