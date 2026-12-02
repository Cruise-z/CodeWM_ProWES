
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        // Encode payload to bits
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place finder patterns
        boolean[][] matrix = matrixHelper.newMatrix(21);
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix, finderPattern);

        // Write bits to matrix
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
        Validator validator = new Validator();
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        return detector.decode(matrix, validator);
    }

    public static void main(String[] args) {
        // Example usage of the API
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String renderedMatrix = renderAscii(matrix);

        // Validate and detect payload
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no external I/O
        // System.out.println(renderedMatrix);
        // System.out.println("Valid: " + valid);
        // System.out.println("Detected Payload: " + detectedPayload);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload overflow");
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = (byte) (calculateChecksum(payload));
        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 0x80 >> j;
                }
            }
        }
        return bytes;
    }

    private int calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += b & 0xFF;
        }
        return sum % 256;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (i == 0 || i == 8 || j == 0 || j == 8) {
                    setCell(matrix, i, j, true);
                } else if (i == 1 || i == 7 || j == 1 || j == 7) {
                    setCell(matrix, i, j, false);
                } else if (i == 2 || i == 6 || j == 2 || j == 6) {
                    setCell(matrix, i, j, true);
                } else if (i == 3 || i == 5 || j == 3 || j == 5) {
                    setCell(matrix, i, j, false);
                } else if (i == 4 || j == 4) {
                    setCell(matrix, i, j, true);
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix, FinderPattern pattern) {
        pattern.apply(matrix, 0, 0);
        pattern.apply(matrix, 0, 14);
        pattern.apply(matrix, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReserved(r, c)) {
                    order.add(new int[]{r, c});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            setCell(matrix, order.get(i)[0], order.get(i)[1], bits[i]);
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            bits[i] = getCell(matrix, order.get(i)[0], order.get(i)[1]);
        }
        return bits;
    }

    private boolean isReserved(int row, int col) {
        // Check corners
        return (row < 9 && col < 9) ||
               (row < 9 && col > 11) ||
               (row > 11 && col < 9);
    }

    private boolean getCell(boolean[][] matrix, int row, int col) {
        return matrix[row][col];
    }

    private void setCell(boolean[][] matrix, int row, int col, boolean value) {
        matrix[row][col] = value;
    }
}

class FinderPattern {
    public static final int FINDER_SIZE = 7;
    public static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] matrix, int row, int col) {
        for (int r = row - QUIET_ZONE_SIZE; r < row + FINDER_SIZE + QUIET_ZONE_SIZE; r++) {
            for (int c = col - QUIET_ZONE_SIZE; c < col + FINDER_SIZE + QUIET_ZONE_SIZE; c++) {
                if (r >= 0 && r < matrix.length && c >= 0 && c < matrix.length) {
                    int fr = r - (row - QUIET_ZONE_SIZE);
                    int fc = c - (col - QUIET_ZONE_SIZE);
                    if (fr < 0 || fr >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE || fc < 0 || fc >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE) {
                        continue;
                    }

                    if (isFinderCell(fr, fc)) {
                        matrix[r][c] = true;
                    } else if (isQuietZoneCell(fr, fc)) {
                        matrix[r][c] = false;
                    } else if (isInnerRingCell(fr, fc)) {
                        matrix[r][c] = false;
                    } else if (isCoreCell(fr, fc)) {
                        matrix[r][c] = true;
                    } else if (isCenterCell(fr, fc)) {
                        matrix[r][c] = false;
                    }
                }
            }
        }
    }

    public boolean validate(boolean[][] matrix, int row, int col) {
        for (int r = row - QUIET_ZONE_SIZE; r < row + FINDER_SIZE + QUIET_ZONE_SIZE; r++) {
            for (int c = col - QUIET_ZONE_SIZE; c < col + FINDER_SIZE + QUIET_ZONE_SIZE; c++) {
                if (r >= 0 && r < matrix.length && c >= 0 && c < matrix.length) {
                    int fr = r - (row - QUIET_ZONE_SIZE);
                    int fc = c - (col - QUIET_ZONE_SIZE);
                    if (fr < 0 || fr >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE || fc < 0 || fc >= FINDER_SIZE + 2 * QUIET_ZONE_SIZE) {
                        continue;
                    }

                    if (isFinderCell(fr, fc) && !matrix[r][c]) {
                        return false;
                    } else if (isQuietZoneCell(fr, fc) && matrix[r][c]) {
                        return false;
                    } else if (isInnerRingCell(fr, fc) && matrix[r][c]) {
                        return false;
                    } else if (isCoreCell(fr, fc) && !matrix[r][c]) {
                        return false;
                    } else if (isCenterCell(fr, fc) && matrix[r][c]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - QUIET_ZONE_SIZE; r < row + FINDER_SIZE + QUIET_ZONE_SIZE; r++) {
            for (int c = col - QUIET_ZONE_SIZE; c < col + FINDER_SIZE + QUIET_ZONE_SIZE; c++) {
                if (r >= 0 && r < ModuleMatrix.MATRIX_SIZE && c >= 0 && c < ModuleMatrix.MATRIX_SIZE) {
                    int fr = r - (row - QUIET_ZONE_SIZE);
                    int fc = c - (col - QUIET_ZONE_SIZE);
                    if (isQuietZoneCell(fr, fc)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
        }
        return cells;
    }

    private boolean isFinderCell(int fr, int fc) {
        return (fr == 0 || fr == FINDER_SIZE - 1 || fr == FINDER_SIZE + 2 * QUIET_ZONE_SIZE - 1 ||
                fc == 0 || fc == FINDER_SIZE - 1 || fc == FINDER_SIZE + 2 * QUIET_ZONE_SIZE - 1);
    }

    private boolean isQuietZoneCell(int fr, int fc) {
        return (fr == 0 || fr == FINDER_SIZE - 1 + 2 * QUIET_ZONE_SIZE || fr == FINDER_SIZE - 2 || fr == FINDER_SIZE - 2 + 2 * QUIET_ZONE_SIZE ||
                fc == 0 || fc == FINDER_SIZE - 1 + 2 * QUIET_ZONE_SIZE || fc == FINDER_SIZE - 2 || fc == FINDER_SIZE - 2 + 2 * QUIET_ZONE_SIZE);
    }

    private boolean isInnerRingCell(int fr, int fc) {
        return (fr >= 2 && fr <= 4 || fr >= 2 + 2 * QUIET_ZONE_SIZE && fr <= 4 + 2 * QUIET_ZONE_SIZE ||
                fc >= 2 && fc <= 4 || fc >= 2 + 2 * QUIET_ZONE_SIZE && fc <= 4 + 2 * QUIET_ZONE_SIZE);
    }

    private boolean isCoreCell(int fr, int fc) {
        return (fr >= 3 && fr <= 3 + 2 * QUIET_ZONE_SIZE || fc >= 3 && fc <= 3 + 2 * QUIET_ZONE_SIZE);
    }

    private boolean isCenterCell(int fr, int fc) {
        return fr == 3 && fc == 3 || fr == 3 && fc == 3 + 2 * QUIET_ZONE_SIZE || fr == 3 + 2 * QUIET_ZONE_SIZE && fc == 3 || fr == 3 + 2 * QUIET_ZONE_SIZE && fc == 3 + 2 * QUIET_ZONE_SIZE;
    }
}

class Renderer {
    public String toAscii(boolean[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean cell : row) {
                sb.append(cell ? "#" : ".");
            }
            sb.append("\n");
        }
        return sb.toString().trim(); // Trim last newline
    }
}

class Validator {
    public boolean isValid(boolean[][] matrix) {
        return checkDimensions(matrix) &&
               checkFindersAndQuietZones(matrix) &&
               checkHeaderAndChecksum(matrix);
    }

    public boolean checkDimensions(boolean[][] matrix) {
        return matrix.length == ModuleMatrix.MATRIX_SIZE &&
               Arrays.stream(matrix).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] matrix) {
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(matrix, 0, 0) &&
               pattern.validate(matrix, 0, 14) &&
               pattern.validate(matrix, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        if (order.size() < 2) {
            return false;
        }

        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            headerBits[i] = matrixHelper.getCell(matrix, order.get(i)[0], order.get(i)[1]);
        }
        byte header = (byte) BitEncoder.bitsToByte(headerBits);
        if (header < 0 || header > order.size() - 9) { // 9 for header, checksum, and reserved
            return false;
        }

        boolean[] payloadBits = new boolean[header * 8];
        for (int i = 0; i < payloadBits.length; i++) {
            payloadBits[i] = matrixHelper.getCell(matrix, order.get(8 + i)[0], order.get(8 + i)[1]);
        }
        byte[] payload = new BitEncoder().fromBitsToBytes(payloadBits);
        byte checksumByte = payload[payload.length - 1];

        // Recalculate checksum
        int recalculatedChecksum = 0;
        for (byte b : payload) {
            recalculatedChecksum += b & 0xFF;
        }
        recalculatedChecksum %= 256;

        return checksumByte == recalculatedChecksum;
    }
}

class Detector {
    public static final int HEADER_BYTE_SIZE = 1;
    public static final int CHECKSUM_BYTE_SIZE = 1;

    public String decode(boolean[][] matrix, Validator validator) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        if (order.size() < 2) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        // Read header
        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            headerBits[i] = matrixHelper.getCell(matrix, order.get(i)[0], order.get(i)[1]);
        }
        int header = BitEncoder.bitsToByte(headerBits);
        if (header < 0 || header > order.size() - 9) { // 9 for header, checksum, and reserved
            throw new IllegalArgumentException("Invalid header");
        }

        // Read payload
        boolean[] payloadBits = new boolean[header * 8];
        for (int i = 0; i < payloadBits.length; i++) {
            payloadBits[i] = matrixHelper.getCell(matrix, order.get(HEADER_BYTE_SIZE * 8 + i)[0], order.get(HEADER_BYTE_SIZE * 8 + i)[1]);
        }
        byte[] payload = new BitEncoder().fromBitsToBytes(payloadBits);
        byte checksumByte = payload[payload.length - 1];

        // Validate checksum
        int recalculatedChecksum = 0;
        for (int i = 0; i < payload.length - CHECKSUM_BYTE_SIZE; i++) {
            recalculatedChecksum += payload[i] & 0xFF;
        }
        recalculatedChecksum %= 256;

        if (checksumByte != recalculatedChecksum) {
            throw new IllegalArgumentException("Invalid checksum");
        }

        return new String(payload, 0, payload.length - CHECKSUM_BYTE_SIZE, StandardCharsets.UTF_8);
    }
}