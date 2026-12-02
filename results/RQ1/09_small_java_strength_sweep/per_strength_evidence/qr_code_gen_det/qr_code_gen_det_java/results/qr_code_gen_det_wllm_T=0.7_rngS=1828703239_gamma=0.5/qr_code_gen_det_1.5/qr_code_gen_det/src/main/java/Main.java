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
        matrixHelper.placeFinderPatterns(matrix);

        // Write data bits to matrix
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
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String rendered = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detected = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        byte checksum = (byte) (Arrays.stream(payload).sum() & 0xFF);
        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = checksum;
        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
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
        for (int y = 0; y < 8; y++) {
            for (int x = 0; x < 8; x++) {
                m[y][x] = true;
                m[y][MATRIX_SIZE - 1 - x] = true;
                m[MATRIX_SIZE - 1 - y][x] = true;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, MATRIX_SIZE - 7);
        fp.apply(m, MATRIX_SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReservedCell(x, y)) {
                    order.add(new int[]{x, y});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[1]][pos[0]] = bits[i];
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

    private boolean isReservedCell(int x, int y) {
        return (x < 8 && y < 8) || (x > MATRIX_SIZE - 9 && y < 8) || (x < 8 && y > MATRIX_SIZE - 9);
    }
}

class FinderPattern {
    public static final int SIZE = 7;
    public static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int y = row - QUIET_ZONE; y <= row + SIZE + QUIET_ZONE; y++) {
            for (int x = col - QUIET_ZONE; x <= col + SIZE + QUIET_ZONE; x++) {
                if (y >= 0 && y < ModuleMatrix.MATRIX_SIZE && x >= 0 && x < ModuleMatrix.MATRIX_SIZE) {
                    boolean isBlack = (x >= row && x <= row + SIZE && y >= col && y <= col + SIZE &&
                            !((x >= row + 2 && x <= row + 4 && y >= col + 2 && y <= col + 4) ||
                                    (x < row + 2 || x > row + 4 || y < col + 2 || y > col + 4)));
                    m[y][x] = isBlack;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = row - QUIET_ZONE; y <= row + SIZE + QUIET_ZONE; y++) {
            for (int x = col - QUIET_ZONE; x <= col + SIZE + QUIET_ZONE; x++) {
                if (y >= 0 && y < ModuleMatrix.MATRIX_SIZE && x >= 0 && x < ModuleMatrix.MATRIX_SIZE) {
                    boolean isBlack = (x >= row && x <= row + SIZE && y >= col && y <= col + SIZE &&
                            !((x >= row + 2 && x <= row + 4 && y >= col + 2 && y <= col + 4) ||
                                    (x < row + 2 || x > row + 4 || y < col + 2 || y > col + 4)));
                    if (m[y][x] != isBlack) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZoneCells = new ArrayList<>();
        for (int y = row - QUIET_ZONE; y <= row + SIZE + QUIET_ZONE; y++) {
            for (int x = col - QUIET_ZONE; x <= col + SIZE + QUIET_ZONE; x++) {
                if (y < row || y > row + SIZE || x < col || x > col + SIZE) {
                    quietZoneCells.add(new int[]{x, y});
                }
            }
        }
        return quietZoneCells;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().trim();
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, ModuleMatrix.MATRIX_SIZE - 7) && fp.validate(m, ModuleMatrix.MATRIX_SIZE - 7, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int headerLength = order.size() > 0 ? 1 : 0;
        int payloadLength = order.size() > 1 ? Math.min(order.size() - 2, 255) : 0;
        boolean[] bits = matrixHelper.readBits(m, headerLength + payloadLength + 1);
        if (headerLength == 0) {
            return false;
        }
        int length = bits[0] ? 1 : 0;
        byte[] payload = encoder.fromBitsToBytes(Arrays.copyOfRange(bits, 1, 1 + payloadLength));
        byte checksum = (byte) (Arrays.stream(payload).sum() & 0xFF);
        return bits[1 + payloadLength] == ((checksum & 0xFF) == 1);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();

        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int headerLength = order.size() > 0 ? 1 : 0;
        int payloadLength = order.size() > 1 ? Math.min(order.size() - 2, 255) : 0;
        boolean[] bits = matrixHelper.readBits(m, headerLength + payloadLength + 1);
        byte[] payload = encoder.fromBitsToBytes(Arrays.copyOfRange(bits, 1, 1 + payloadLength));

        return new String(payload, StandardCharsets.UTF_8);
    }
}