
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

        // Write payload bits to matrix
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
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no external output
        // System.out.println(renderedMatrix); // Commented out for no external output
        // System.out.println("Valid: " + valid); // Commented out for no external output
        // System.out.println("Detected: " + detectedPayload); // Commented out for no external output
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        byte[] header = {(byte) payload.length};
        byte checksum = calculateChecksum(payload);
        return concatenate(header, payload, checksum);
    }

    private byte calculateChecksum(byte[] payload) {
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return checksum;
    }

    private byte[] concatenate(byte[] header, byte[] payload, byte checksum) {
        byte[] packet = new byte[header.length + payload.length + 1];
        System.arraycopy(header, 0, packet, 0, header.length);
        System.arraycopy(payload, 0, packet, header.length, payload.length);
        packet[packet.length - 1] = checksum;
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
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 0x80 >> (i % 8);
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

    public void reserveFinderZones(boolean[][] matrix) {
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                markQuietZone(matrix, y, x);
                markFinderPattern(matrix, y, x);
            }
        }
    }

    private void markQuietZone(boolean[][] matrix, int yStart, int xStart) {
        for (int y = yStart - 1; y <= yStart + 7; y++) {
            for (int x = xStart - 1; x <= xStart + 7; x++) {
                if (y < 0 || y >= MATRIX_SIZE || x < 0 || x >= MATRIX_SIZE) continue;
                if (y == yStart - 1 || y == yStart + 7 || x == xStart - 1 || x == xStart + 7) {
                    matrix[y][x] = false;
                }
            }
        }
    }

    private void markFinderPattern(boolean[][] matrix, int yStart, int xStart) {
        for (int y = yStart; y < yStart + 7; y++) {
            for (int x = xStart; x < xStart + 7; x++) {
                if (y < 0 || y >= MATRIX_SIZE || x < 0 || x >= MATRIX_SIZE) continue;
                if (((y - yStart) % 2 == 0 && (x - xStart) % 2 == 0) ||
                        y == yStart || y == yStart + 6 || x == xStart || x == xStart + 6 ||
                        y == yStart + 3 && x == xStart + 3) {
                    matrix[y][x] = true;
                } else {
                    matrix[y][x] = false;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix) {
        // Already marked in reserveFinderZones
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isFinderOrReserved(y, x) && (y != 6 || x < 6 || x > 14)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    private boolean isFinderOrReserved(int y, int x) {
        return (y < 7 && x < 7) || (y < 7 && x > 14) || (y > 14 && x < 7);
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            matrix[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload underflow");
            }
            bits[i] = matrix[order.get(i)[0]][order.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public static final int TEMPLATE_SIZE = 7;

    public void apply(boolean[][] matrix, int row, int col) {
        // Already marked in ModuleMatrix::markFinderPattern and markQuietZone
    }

    public boolean validate(boolean[][] matrix, int row, int col) {
        for (int y = row; y < row + TEMPLATE_SIZE; y++) {
            for (int x = col; x < col + TEMPLATE_SIZE; x++) {
                if (y < 0 || y >= ModuleMatrix.MATRIX_SIZE || x < 0 || x >= ModuleMatrix.MATRIX_SIZE) continue;
                if (((y - row) % 2 == 0 && (x - col) % 2 == 0) ||
                        y == row || y == row + 6 || x == col || x == col + 6 ||
                        y == row + 3 && x == col + 3) {
                    if (!matrix[y][x]) {
                        return false;
                    }
                } else if (matrix[y][x]) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if (y < 0 || y >= ModuleMatrix.MATRIX_SIZE || x < 0 || x >= ModuleMatrix.MATRIX_SIZE) continue;
                if (y == row - 1 || y == row + 7 || x == col - 1 || x == col + 7) {
                    cells.add(new int[]{y, x});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    public String toAscii(boolean[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean pixel : row) {
                sb.append(pixel ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().trim();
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
        FinderPattern fp = new FinderPattern();
        return fp.validate(matrix, 0, 0) &&
               fp.validate(matrix, 0, 14) &&
               fp.validate(matrix, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        List<Boolean> dataBits = new ArrayList<>();

        // Read data bits
        for (int[] cell : order) {
            if (dataBits.size() < 256 * 8) { // Enough for header+data+checksum
                dataBits.add(matrix[cell[0]][cell[1]]);
            }
        }

        // Extract header, data, checksum
        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            headerBits[i] = dataBits.get(i);
        }
        int headerValue = (headerBits[0] ? 0x80 : 0) +
                          (headerBits[1] ? 0x40 : 0) +
                          (headerBits[2] ? 0x20 : 0) +
                          (headerBits[3] ? 0x10 : 0) +
                          (headerBits[4] ? 0x08 : 0) +
                          (headerBits[5] ? 0x04 : 0) +
                          (headerBits[6] ? 0x02 : 0) +
                          (headerBits[7] ? 0x01 : 0);
        byte[] payloadBytes = new byte[headerValue];
        for (int i = 0; i < payloadBytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (dataBits.get((i + 1) * 8 - j - 1)) {
                    payloadBytes[i] |= 0x01 << j;
                }
            }
        }
        byte checksumByte = dataBits.subList(headerBits.length + payloadBytes.length * 8, headerBits.length + payloadBytes.length * 8 + 8)
                                  .stream()
                                  .mapToInt(bool -> bool ? 1 : 0)
                                  .reduce(0, (acc, val) -> (acc << 1) + val).byteValue();
        return encoder.calculateChecksum(payloadBytes) == checksumByte;
    }
}

class Detector {
    public String decode(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        List<Boolean> dataBits = new ArrayList<>();

        // Read data bits
        for (int[] cell : order) {
            if (dataBits.size() < 256 * 8) { // Enough for header+data+checksum
                dataBits.add(matrix[cell[0]][cell[1]]);
            }
        }

        // Extract header, data, checksum
        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            headerBits[i] = dataBits.get(i);
        }
        int headerValue = (headerBits[0] ? 0x80 : 0) +
                          (headerBits[1] ? 0x40 : 0) +
                          (headerBits[2] ? 0x20 : 0) +
                          (headerBits[3] ? 0x10 : 0) +
                          (headerBits[4] ? 0x08 : 0) +
                          (headerBits[5] ? 0x04 : 0) +
                          (headerBits[6] ? 0x02 : 0) +
                          (headerBits[7] ? 0x01 : 0);
        byte[] payloadBytes = new byte[headerValue];
        for (int i = 0; i < payloadBytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (dataBits.get((i + 1) * 8 - j - 1)) {
                    payloadBytes[i] |= 0x01 << j;
                }
            }
        }
        return new String(payloadBytes, StandardCharsets.UTF_8);
    }
}