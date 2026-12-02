
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        // Encode payload
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix
        boolean[][] matrix = matrixHelper.newMatrix(21);

        // Reserve and place finder patterns
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);

        // Write payload into matrix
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
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedMatrix = renderAscii(matrix);

        System.out.println("Encoded Matrix:\n" + renderedMatrix);

        boolean valid = validate(matrix);
        System.out.println("Valid matrix: " + valid);

        String detectedPayload = detectPayload(matrix);
        System.out.println("Detected payload: " + detectedPayload);

        // Ensure the detected payload matches the original
        assert detectedPayload.equals(fixturePayload) : "Detected payload does not match the original";
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        byte checksum = (byte) (length % 256);

        for (byte b : payload) {
            checksum += b;
            checksum %= 256;
        }

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[payload.length + 1] = checksum;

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
        for (int i = 0; i < bits.length / 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 0x80 >> j;
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y : new int[]{0, 0, 0, 0, 0, 0, 0, 20, 20, 20, 20, 20, 20, 20, 0, 0, 0, 20, 20, 20}) {
            for (int x : new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 20, 20, 20, 20, 20, 20}) {
                m[y][x] = true; // Reserved for finder pattern
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, 14);
        fp.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length && i < order.size(); i++) {
            int[] pos = order.get(i);
            m[pos[1]][pos[0]] = bits[i];
        }
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[1]][pos[0]];
        }
        return bits;
    }

    private boolean isReserved(int x, int y) {
        return (x <= 6 && (y <= 6 || y >= 14)) || (x >= 14 && y <= 6);
    }
}

class FinderPattern {
    public static final int FINDER_SIZE = 7;

    public void apply(boolean[][] m, int row, int col) {
        for (int y = row; y < row + FINDER_SIZE; y++) {
            for (int x = col; x < col + FINDER_SIZE; x++) {
                if (((y - row == 0 || y - row == FINDER_SIZE - 1) && (x - col > 0 && x - col < FINDER_SIZE - 1)) ||
                    ((x - col == 0 || x - col == FINDER_SIZE - 1) && (y - row > 0 && y - row < FINDER_SIZE - 1))) {
                    m[y][x] = false;
                } else if (((y - row == 2 || y - row == FINDER_SIZE - 3) && (x - col > 1 && x - col < FINDER_SIZE - 2)) ||
                           ((x - col == 2 || x - col == FINDER_SIZE - 3) && (y - row > 1 && y - row < FINDER_SIZE - 2))) {
                    m[y][x] = true;
                } else if (y - row == FINDER_SIZE / 2 && x - col == FINDER_SIZE / 2) {
                    m[y][x] = false;
                } else {
                    m[y][x] = true;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = row; y < row + FINDER_SIZE; y++) {
            for (int x = col; x < col + FINDER_SIZE; x++) {
                if (m[y][x] != getTemplateValue(x - col, y - row)) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - 1; y < row + FINDER_SIZE + 1; y++) {
            for (int x = col - 1; x < col + FINDER_SIZE + 1; x++) {
                if (x < 0 || x >= 21 || y < 0 || y >= 21 ||
                    !(x < col || x >= col + FINDER_SIZE || y < row || y >= row + FINDER_SIZE)) {
                    cells.add(new int[]{x, y});
                }
            }
        }
        return cells;
    }

    private boolean getTemplateValue(int x, int y) {
        return (!((x <= 0 || x >= 6) && (y <= 0 || y >= 6)) &&
               !(((x <= 0 || x >= 6) && (y == 2 || y == FINDER_SIZE - 3)) ||
                 ((y <= 0 || y >= 6) && (x == 2 || x == FINDER_SIZE - 3))) &&
               !(x == FINDER_SIZE / 2 && y == FINDER_SIZE / 2));
    }
}

class Renderer {
    public static final char TRUE_CHAR = '#';
    public static final char FALSE_CHAR = '.';

    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean b : row) {
                sb.append(b ? TRUE_CHAR : FALSE_CHAR);
            }
            sb.append('\n');
        }
        return sb.toString().trim(); // Trim last newline
    }
}

class Validator {
    public static final int HEADER_BYTE_LENGTH = 1;
    public static final int CHECKSUM_BYTE_LENGTH = 1;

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
        FinderPattern fp = new FinderPattern();
        return fp.validate(matrix, 0, 0) &&
               fp.validate(matrix, 0, 14) &&
               fp.validate(matrix, 14, 0) &&
               checkQuietZone(fp, matrix, 0, 0) &&
               checkQuietZone(fp, matrix, 0, 14) &&
               checkQuietZone(fp, matrix, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        List<Boolean> dataCells = new ArrayList<>();

        for (int[] pos : order) {
            if (dataCells.size() < (matrixHelper.MATRIX_SIZE - HEADER_BYTE_LENGTH - CHECKSUM_BYTE_LENGTH) * 8) {
                dataCells.add(matrix[pos[1]][pos[0]]);
            }
        }
        boolean[] bits = dataCells.stream()
                                  .mapToBoolean(Boolean::booleanValue)
                                  .toArray();
        Byte[] payloadBytes = toBytes(bits);

        // Extract header length
        int header = payloadBytes[0];

        // Calculate checksum
        int calculatedChecksum = (header + ByteStreamUtils.sum(payloadBytes, 1, 1 + header)) % 256;
        return payloadBytes[header + 1] == calculatedChecksum;
    }

    private boolean checkQuietZone(FinderPattern fp, boolean[][] matrix, int row, int col) {
        for (int[] pos : fp.quietZoneCells(row, col)) {
            if (matrix[pos[0]][pos[1]]) return false;
        }
        return true;
    }

    private static Byte[] toBytes(boolean[] bits) {
        Byte[] bytes = new Byte[bits.length / 8];
        for (int i = 0; i < bits.length / 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 0x80 >> j;
                }
            }
        }
        return bytes;
    }
}

class Detector {
    public static final int HEADER_BYTE_LENGTH = 1;
    public static final int CHECKSUM_BYTE_LENGTH = 1;

    public String decode(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        List<Boolean> dataCells = new ArrayList<>();

        for (int[] pos : order) {
            if (dataCells.size() < (matrixHelper.MATRIX_SIZE - HEADER_BYTE_LENGTH - CHECKSUM_BYTE_LENGTH) * 8) {
                dataCells.add(matrix[pos[1]][pos[0]]);
            }
        }
        boolean[] bits = dataCells.stream()
                                  .mapToBoolean(Boolean::booleanValue)
                                  .toArray();
        Byte[] payloadBytes = toBytes(bits);

        // Extract header length
        int header = payloadBytes[0];

        // Verify checksum
        int calculatedChecksum = (header + ByteStreamUtils.sum(payloadBytes, 1, 1 + header)) % 256;
        if (payloadBytes[header + 1] != calculatedChecksum) {
            throw new IllegalArgumentException("Invalid checksum");
        }

        // Decode payload
        return new String(payloadBytes, 1, header, StandardCharsets.UTF_8);
    }

    private static Byte[] toBytes(boolean[] bits) {
        Byte[] bytes = new Byte[bits.length / 8];
        for (int i = 0; i < bits.length / 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 0x80 >> j;
                }
            }
        }
        return bytes;
    }
}

class ByteStreamUtils {
    public static int sum(Byte[] array, int startInclusive, int endExclusive) {
        int sum = 0;
        for (int i = startInclusive; i < endExclusive && i < array.length; i++) {
            sum += array[i];
        }
        return sum;
    }
}