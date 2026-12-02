
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix, finderPattern);
        moduleMatrix.writeBits(matrix, bits);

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
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload exceeds maximum length of 255 bytes.");
        }
        byte[] header = {(byte) payload.length};
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        return concatenate(concatenate(header, payload), new byte[]{checksum});
    }

    private byte[] concatenate(byte[] a, byte[] b) {
        byte[] result = Arrays.copyOf(a, a.length + b.length);
        System.arraycopy(b, 0, result, a.length, b.length);
        return result;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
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
    public static final int SIZE = 21;
    private static final int[][] FINDER_PATTERN_COORDS = {{0, 0}, {0, 14}, {14, 0}};

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int[] coord : FINDER_PATTERN_COORDS) {
            for (int r = coord[0] - 1; r <= coord[0] + 7; r++) {
                for (int c = coord[1] - 1; c <= coord[1] + 7; c++) {
                    if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                        m[r][c] = false; // Reserve quiet zone as white
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m, FinderPattern fp) {
        for (int[] coord : FINDER_PATTERN_COORDS) {
            fp.apply(m, coord[0], coord[1]);
        }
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

    private boolean isReserved(int row, int col) {
        for (int[] coord : FINDER_PATTERN_COORDS) {
            int x = Math.abs(row - coord[0]);
            int y = Math.abs(col - coord[1]);
            if ((x <= 7 && y <= 7) || (x <= 1 && y <= 1)) {
                return true;
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity.");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int[][] PATTERN = {
        {1, 1, 1, 1, 1, 1, 1},
        {1, 0, 0, 0, 0, 0, 1},
        {1, 0, 1, 1, 1, 0, 1},
        {1, 0, 1, 1, 1, 0, 1},
        {1, 0, 1, 1, 1, 0, 1},
        {1, 0, 0, 0, 0, 0, 1},
        {1, 1, 1, 1, 1, 1, 1}
    };

    public void apply(boolean[][] m, int row, int col) {
        for (int r = 0; r < PATTERN.length; r++) {
            for (int c = 0; c < PATTERN[r].length; c++) {
                m[row + r][col + c] = PATTERN[r][c] == 1;
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < PATTERN.length; r++) {
            for (int c = 0; c < PATTERN[r].length; c++) {
                if (m[row + r][col + c] != (PATTERN[r][c] == 1)) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && r < ModuleMatrix.SIZE && c >= 0 && c < ModuleMatrix.SIZE &&
                    ((r < row || r > row + 6) || (c < col || c > col + 6))) {
                    cells.add(new int[]{r, c});
                }
            }
        }
        return cells;
    }
}

class Renderer {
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

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (int[] coord : ModuleMatrix.FINDER_PATTERN_COORDS) {
            if (!fp.validate(m, coord[0], coord[1])) {
                return false;
            }
            for (int[] quietCell : fp.quietZoneCells(coord[0], coord[1])) {
                if (m[quietCell[0]][quietCell[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        List<int[]> order = mm.dataCellsOrder(ModuleMatrix.SIZE);
        int headerSize = 8;
        int checksumSize = 8;
        int maxPayloadSize = (order.size() - headerSize - checksumSize) / 8;
        boolean[] headerBits = mm.readBits(m, headerSize);
        int payloadLength = be.fromBitsToBytes(headerBits)[0];

        if (payloadLength > maxPayloadSize) {
            return false;
        }

        int bitCount = headerSize + payloadLength * 8 + checksumSize;
        boolean[] payloadBits = mm.readBits(m, bitCount);
        byte[] payloadBytes = be.fromBitsToBytes(Arrays.copyOfRange(payloadBits, headerSize, bitCount - checksumSize));
        byte[] expectedChecksumBits = Arrays.copyOfRange(payloadBits, bitCount - checksumSize, bitCount);
        byte expectedChecksum = be.fromBitsToBytes(expectedChecksumBits)[0];

        byte calculatedChecksum = 0;
        for (byte b : payloadBytes) {
            calculatedChecksum += b;
        }

        return expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!Validator.checkDimensions(m) || !Validator.checkFindersAndQuietZones(m) || !Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix mm = new ModuleMatrix();
        BitEncoder be = new BitEncoder();
        List<int[]> order = mm.dataCellsOrder(ModuleMatrix.SIZE);
        int headerSize = 8;
        int checksumSize = 8;
        int bitCount = order.size() - headerSize - checksumSize;
        boolean[] payloadBits = mm.readBits(m, bitCount + headerSize + checksumSize);
        byte[] payloadBytes = be.fromBitsToBytes(Arrays.copyOfRange(payloadBits, headerSize, bitCount + headerSize));

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}