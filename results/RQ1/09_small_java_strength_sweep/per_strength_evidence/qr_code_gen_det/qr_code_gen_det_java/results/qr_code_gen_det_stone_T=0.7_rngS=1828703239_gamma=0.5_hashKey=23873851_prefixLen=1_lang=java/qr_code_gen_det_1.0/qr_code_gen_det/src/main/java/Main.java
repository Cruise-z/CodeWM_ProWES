import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixGenerator = new ModuleMatrix();

        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixGenerator.newMatrix(21);
        matrixGenerator.reserveFinderZones(matrix);
        matrixGenerator.placeFinderPatterns(matrix);
        matrixGenerator.writeBits(matrix, bits);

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
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        if (length > 253) { // 255 - 1 (header) - 1 (checksum)
            throw new IllegalArgumentException("Payload too large");
        }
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
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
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
    private static final int SIZE = 21;
    private static final int[] FINDER_POSITIONS = {0, 7, 14};

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int pos : FINDER_POSITIONS) {
            for (int i = pos - 1; i <= pos + 7; i++) {
                for (int j = pos - 1; j <= pos + 7; j++) {
                    if (i >= 0 && i < SIZE && j >= 0 && j < SIZE) {
                        m[i][j] = true; // Mark reserved cells
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int pos : FINDER_POSITIONS) {
            for (int otherPos : FINDER_POSITIONS) {
                if (pos == 0 || otherPos == 0) {
                    finderPattern.apply(m, pos, otherPos);
                }
            }
        }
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

    private boolean isReserved(int row, int col) {
        for (int pos : FINDER_POSITIONS) {
            if (Math.abs(row - pos) <= 7 && Math.abs(col - pos) <= 7) {
                return true;
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> cells = dataCellsOrder(SIZE);
        if (bits.length > cells.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }
        for (int i = 0; i < bits.length; i++) {
            m[cells.get(i)[0]][cells.get(i)[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> cells = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[cells.get(i)[0]][cells.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i >= row && i < row + SIZE && j >= col && j < col + SIZE) {
                    m[i][j] = ((i % 2 == 0 && j % 2 == 0) || (i % 2 != 0 && j % 2 != 0));
                }
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] cell : quietZoneCells) {
            m[cell[0]][cell[1]] = false;
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (i >= row && i < row + SIZE && j >= col && j < col + SIZE) {
                    boolean expected = ((i % 2 == 0 && j % 2 == 0) || (i % 2 != 0 && j % 2 != 0));
                    if (m[i][j] != expected) {
                        return false;
                    }
                }
            }
        }
        List<int[]> quietZoneCells = quietZoneCells(row, col);
        for (int[] cell : quietZoneCells) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int i = row - QUIET_ZONE; i <= row + SIZE + QUIET_ZONE; i++) {
            for (int j = col - QUIET_ZONE; j <= col + SIZE + QUIET_ZONE; j++) {
                if (i < row || i >= row + SIZE || j < col || j >= col + SIZE) {
                    cells.add(new int[]{i, j});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j] ? '#' : '.');
            }
            if (i < m.length - 1) {
                sb.append('\n');
            }
        }
        return sb.toString();
    }
}

class Validator {
    private static final int MATRIX_SIZE = 21;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        for (int pos : ModuleMatrix.FINDER_POSITIONS) {
            for (int otherPos : ModuleMatrix.FINDER_POSITIONS) {
                if (pos == 0 || otherPos == 0) {
                    if (!finderPattern.validate(m, pos, otherPos)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixGenerator.dataCellsOrder(MATRIX_SIZE);
        int headerSize = 8;
        int checksumSize = 8;
        int dataSize = cells.size() - headerSize - checksumSize;
        boolean[] headerBits = matrixGenerator.readBits(m, headerSize);
        boolean[] dataBits = matrixGenerator.readBits(m, dataSize);
        boolean[] checksumBits = matrixGenerator.readBits(m, checksumSize);

        byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
        byte payloadLength = headerBytes[0];
        byte[] payloadBytes = encoder.fromBitsToBytes(dataBits);
        byte[] checksumBytes = encoder.fromBitsToBytes(checksumBits);

        if (payloadLength != payloadBytes.length) {
            return false;
        }

        byte calculatedChecksum = 0;
        for (byte b : payloadBytes) {
            calculatedChecksum += b;
        }
        calculatedChecksum %= 256;

        return calculatedChecksum == checksumBytes[0];
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix matrixGenerator = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> cells = matrixGenerator.dataCellsOrder(ModuleMatrix.SIZE);
        int headerSize = 8;
        int checksumSize = 8;
        int dataSize = cells.size() - headerSize - checksumSize;
        boolean[] headerBits = matrixGenerator.readBits(m, headerSize);
        boolean[] dataBits = matrixGenerator.readBits(m, dataSize);

        byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
        byte payloadLength = headerBytes[0];
        byte[] payloadBytes = encoder.fromBitsToBytes(dataBits);

        if (payloadLength != payloadBytes.length) {
            throw new IllegalArgumentException("Payload length mismatch");
        }

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}