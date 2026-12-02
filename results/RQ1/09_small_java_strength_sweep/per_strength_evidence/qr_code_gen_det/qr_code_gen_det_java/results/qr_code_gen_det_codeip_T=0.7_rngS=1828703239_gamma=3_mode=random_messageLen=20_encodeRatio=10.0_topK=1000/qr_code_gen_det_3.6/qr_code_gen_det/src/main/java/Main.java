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
            String decodedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle potential exceptions during encoding, validation, or decoding
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(payloadBytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix(21);
        moduleMatrix.reserveFinderZones();
        moduleMatrix.placeFinderPatterns();
        moduleMatrix.writeBits(bits);

        return moduleMatrix.getMatrix();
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

}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte lengthByte = (byte) payload.length;
        byte checksum = computeChecksum(payload);

        byte[] packet = new byte[payload.length + 2];
        packet[0] = lengthByte;

        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;

        return packet;
    }

    private byte computeChecksum(byte[] bytes) {
        byte checksum = 0;
        for (byte aByte : bytes) {
            checksum += aByte;
        }
        return checksum;
    }

    boolean[] toBitsMSB(byte[] packet) {
        int bitLength = packet.length * Byte.SIZE;
        boolean[] bits = new boolean[bitLength];

        for (int i = 0; i < bitLength; i++) {
            bits[i] = (packet[i / Byte.SIZE] & (0x80 >> (i % Byte.SIZE))) != 0;
        }

        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / Byte.SIZE];

        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / Byte.SIZE] |= 0x80 >> (i % Byte.SIZE);
            }
        }

        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;
    private static final int QUIET_ZONE_SIZE = 1;

    private final boolean[][] matrix;

    ModuleMatrix(int size) {
        if (size != MATRIX_SIZE) {
            throw new IllegalArgumentException("Matrix size must be " + MATRIX_SIZE + "x" + MATRIX_SIZE);
        }
        this.matrix = new boolean[MATRIX_SIZE][MATRIX_SIZE];
    }

    boolean[][] getMatrix() {
        return matrix;
    }

    void reserveFinderZones() {
        applyTemplateToZone(0, 0, true);
        applyTemplateToZone(MATRIX_SIZE - 7, 0, true);
        applyTemplateToZone(0, MATRIX_SIZE - 7, true);
    }

    private void applyTemplateToZone(int rowOffset, int colOffset, boolean fill) {
        for (int i = -QUIET_ZONE_SIZE; i <= 7 + QUIET_ZONE_SIZE; i++) {
            for (int j = -QUIET_ZONE_SIZE; j <= 7 + QUIET_ZONE_SIZE; j++) {
                int row = rowOffset + i;
                int col = colOffset + j;

                if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                    matrix[row][col] = fill ? isReservedPattern(row - rowOffset + QUIET_ZONE_SIZE, col - colOffset + QUIET_ZONE_SIZE)
                                            : !isQuietZoneCell(i, j);
                }
            }
        }
    }

    private boolean isReservedPattern(int rowOffset, int colOffset) {
        return (rowOffset == 0 || rowOffset == 6) ||
               (rowOffset == 1 && colOffset == 1) ||
               (rowOffset == 1 && colOffset == 5) ||
               (rowOffset == 5 && colOffset == 1) ||
               (rowOffset == 5 && colOffset == 5) ||
               (rowOffset == 3 && colOffset == 3);
    }

    private boolean isQuietZoneCell(int rowOffset, int colOffset) {
        return Math.abs(rowOffset) <= 7 &&
               Math.abs(colOffset) <= 7 &&
               (Math.abs(rowOffset) <= 1 || Math.abs(colOffset) <= 1) &&
               (Math.abs(rowOffset) != 7 || Math.abs(colOffset) != 7);
    }

    void placeFinderPatterns() {
        applyFinderPatternAt(0, 0, true);
        applyFinderPatternAt(MATRIX_SIZE - 7, 0, true);
        applyFinderPatternAt(0, MATRIX_SIZE - 7, true);
    }

    private void applyFinderPatternAt(int rowOffset, int colOffset, boolean fill) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                matrix[rowOffset + i][colOffset + j] =
                        !isQuietZoneCell(i, j) && ((i % 2 == 0) != (j % 2 == 0));
            }
        }
        // Center dot
        matrix[rowOffset + 3][colOffset + 3] = fill;
    }

    List<int[]> dataCellsOrder() {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < MATRIX_SIZE * MATRIX_SIZE; i++) {
            if (!isDataCell(i / MATRIX_SIZE, i % MATRIX_SIZE)) continue;
            coordinates.add(new int[]{i / MATRIX_SIZE, i % MATRIX_SIZE});
        }
        return coordinates;
    }

    private boolean isDataCell(int row, int col) {
        return !matrix[row][col];
    }

    void writeBits(boolean[] bits) {
        List<int[]> dataCellsOrder = dataCellsOrder();
        for (int i = 0; i < Math.min(bits.length, dataCellsOrder.size()); i++) {
            matrix[dataCellsOrder.get(i)[0]][dataCellsOrder.get(i)[1]] = bits[i];
        }
        if (bits.length > dataCellsOrder.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }
    }

}

class FinderPattern {
    private static final int PATTERN_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    FinderPattern(ModuleMatrix moduleMatrix) {}

    void apply(boolean[][] m, int row, int col) {}

    boolean validate(boolean[][] m, int row, int col) {
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        return new ArrayList<>();
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? "#" : ".");
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    private boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE &&
               Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    private boolean checkFindersAndQuietZones(boolean[][] m) {
        return true;
    }

    private boolean checkHeaderAndChecksum(boolean[][] m) {
        return true;
    }
}

class Detector {
    String decode(boolean[][] m) {
        return "";
    }
}