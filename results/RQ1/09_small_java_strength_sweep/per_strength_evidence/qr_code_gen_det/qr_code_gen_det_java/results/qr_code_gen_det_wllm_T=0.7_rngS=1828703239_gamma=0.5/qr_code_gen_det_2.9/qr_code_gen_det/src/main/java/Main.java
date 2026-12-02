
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
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String renderedMatrix = renderAscii(matrix);

        if (validate(matrix)) {
            String detectedPayload = detectPayload(matrix);
            if (!payload.equals(detectedPayload)) {
                throw new IllegalStateException("Detected payload does not match the input");
            }
        } else {
            throw new IllegalArgumentException("Failed to validate the matrix");
        }
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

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
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        int byteLength = (bits.length + 7) / 8;
        byte[] packet = new byte[byteLength];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                packet[i / 8] |= 0x80 >> (i % 8);
            }
        }
        return packet;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                if (x < 2 || x > 4 || y < 2 || y > 4 || (x == 2 && y == 2) || (x == 4 && y == 4)) {
                    setCell(matrix, 0, 0, x, y);
                }
                if (x < 2 || x > 4 || y < 2 || y > 4 || (x == 2 && y == 2) || (x == 4 && y == 4)) {
                    setCell(matrix, 0, 14, x, y);
                }
                if (x < 2 || x > 4 || y < 2 || y > 4 || (x == 2 && y == 2) || (x == 4 && y == 4)) {
                    setCell(matrix, 14, 0, x, y);
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix, FinderPattern pattern) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                pattern.apply(matrix, 0, 0, x, y);
                pattern.apply(matrix, 0, 14, x, y);
                pattern.apply(matrix, 14, 0, x, y);
            }
        }
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            if (dataCells.size() <= i) {
                throw new IllegalArgumentException("Payload overflow");
            }
            setCell(matrix, dataCells.get(i)[0], dataCells.get(i)[1], bits[i]);
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (dataCells.size() <= i) {
                throw new IllegalArgumentException("Payload underflow");
            }
            bits[i] = getCell(matrix, dataCells.get(i)[0], dataCells.get(i)[1]);
        }
        return bits;
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    cells.add(new int[]{x, y});
                }
            }
        }
        return cells;
    }

    private boolean isReserved(int x, int y) {
        return (x < 8 && y < 8) || (x < 8 && y > 12) || (x > 12 && y < 8);
    }

    private boolean getCell(boolean[][] matrix, int x, int y) {
        return matrix[x][y];
    }

    private void setCell(boolean[][] matrix, int x, int y, boolean value) {
        matrix[x][y] = value;
    }
}

class FinderPattern {
    public static final int FINDER_PATTERN_SIZE = 7;

    public void apply(boolean[][] matrix, int row, int col, int x, int y) {
        boolean value = (x + y) % 2 == 0 || (x >= 2 && x <= 4 && y >= 2 && y <= 4);
        ModuleMatrix.setCell(matrix, row + x, col + y, value);
    }
}

class Renderer {
    public String toAscii(boolean[][] matrix) {
        StringBuilder builder = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean cell : row) {
                builder.append(cell ? "#" : ".");
            }
            builder.append("\n");
        }
        return builder.toString().trim();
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
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);

        // Read header byte (length)
        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            headerBits[i] = ModuleMatrix.getCell(matrix, dataCells.get(i)[0], dataCells.get(i)[1]);
        }
        byte length = (byte) BitEncoder.fromBitsToBytes(headerBits)[0];

        // Read payload bytes
        boolean[] payloadBits = new boolean[length * 8];
        for (int i = 0; i < payloadBits.length; i++) {
            payloadBits[i] = ModuleMatrix.getCell(matrix, dataCells.get(8 + i)[0], dataCells.get(8 + i)[1]);
        }
        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);

        // Read checksum byte
        boolean[] checksumBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            checksumBits[i] = ModuleMatrix.getCell(matrix, dataCells.get(8 + length * 8 + i)[0], dataCells.get(8 + length * 8 + i)[1]);
        }
        byte checksum = (byte) BitEncoder.fromBitsToBytes(checksumBits)[0];

        // Verify checksum
        byte calculatedChecksum = 0;
        for (byte b : payloadBytes) {
            calculatedChecksum += b;
        }
        calculatedChecksum %= 256;

        return length <= ModuleMatrix.MATRIX_SIZE - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] matrix, Validator validator) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        List<int[]> dataCells = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);

        // Read header byte (length)
        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            headerBits[i] = ModuleMatrix.getCell(matrix, dataCells.get(i)[0], dataCells.get(i)[1]);
        }
        byte length = (byte) BitEncoder.fromBitsToBytes(headerBits)[0];

        // Read payload bytes
        boolean[] payloadBits = new boolean[length * 8];
        for (int i = 0; i < payloadBits.length; i++) {
            payloadBits[i] = ModuleMatrix.getCell(matrix, dataCells.get(8 + i)[0], dataCells.get(8 + i)[1]);
        }
        byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);

        return new String(payloadBytes, StandardCharsets.UTF_8);
    }
}