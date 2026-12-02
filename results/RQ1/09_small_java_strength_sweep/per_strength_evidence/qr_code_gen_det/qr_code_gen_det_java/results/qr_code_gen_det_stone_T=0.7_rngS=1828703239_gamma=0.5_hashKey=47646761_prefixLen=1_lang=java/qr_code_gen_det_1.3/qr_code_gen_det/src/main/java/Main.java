import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the flow works as expected
        assert ascii.equals("#######..........\n#....#.........\n#....#.........\n#....#.........\n#######.........\n...............\n...............\n...............\n...............\n...............\n...............\n...............\n...............\n...............\n...............\n...............\n...............\n...............\n...............\n...............\n...............");
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();

        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);
        boolean[][] matrix = moduleMatrix.newMatrix(21);

        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);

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
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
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
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 1 << (7 - j);
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_PATTERN_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; i++) {
            for (int j = 0; j < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                if (i < FINDER_PATTERN_SIZE && j < FINDER_PATTERN_SIZE) {
                    continue;
                }
                m[i][j] = false;
            }
            for (int j = MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE; j < MATRIX_SIZE; j++) {
                if (i < FINDER_PATTERN_SIZE && j >= MATRIX_SIZE - FINDER_PATTERN_SIZE) {
                    continue;
                }
                m[i][j] = false;
            }
        }
        for (int i = MATRIX_SIZE - FINDER_PATTERN_SIZE - QUIET_ZONE_SIZE; i < MATRIX_SIZE; i++) {
            for (int j = 0; j < FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; j++) {
                if (i >= MATRIX_SIZE - FINDER_PATTERN_SIZE && j < FINDER_PATTERN_SIZE) {
                    continue;
                }
                m[i][j] = false;
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, MATRIX_SIZE - FINDER_PATTERN_SIZE);
        finderPattern.apply(m, MATRIX_SIZE - FINDER_PATTERN_SIZE, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (isReservedCell(i, j)) {
                    continue;
                }
                order.add(new int[]{i, j});
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        int fpSize = FINDER_PATTERN_SIZE;
        int qzSize = QUIET_ZONE_SIZE;
        return (row < fpSize + qzSize && col < fpSize + qzSize) ||
               (row < fpSize + qzSize && col >= MATRIX_SIZE - fpSize - qzSize) ||
               (row >= MATRIX_SIZE - fpSize - qzSize && col < fpSize + qzSize);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int INNER_WHITE_SIZE = 5;
    private static final int CORE_BLACK_SIZE = 3;

    public void apply(boolean[][] m, int row, int col) {
        // Draw the outer black border
        for (int i = row; i < row + SIZE; i++) {
            for (int j = col; j < col + SIZE; j++) {
                m[i][j] = true;
            }
        }

        // Draw the inner white ring
        for (int i = row + 1; i < row + SIZE - 1; i++) {
            for (int j = col + 1; j < col + SIZE - 1; j++) {
                m[i][j] = false;
            }
        }

        // Draw the black core
        for (int i = row + 2; i < row + SIZE - 2; i++) {
            for (int j = col + 2; j < col + SIZE - 2; j++) {
                m[i][j] = true;
            }
        }

        // Draw the white center
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate the outer black border
        for (int i = row; i < row + SIZE; i++) {
            for (int j = col; j < col + SIZE; j++) {
                if (!m[i][j] && !(i >= row + 1 && i < row + SIZE - 1 && j >= col + 1 && j < col + SIZE - 1)) {
                    return false;
                }
            }
        }

        // Validate the inner white ring
        for (int i = row + 1; i < row + SIZE - 1; i++) {
            for (int j = col + 1; j < col + SIZE - 1; j++) {
                if (m[i][j]) {
                    return false;
                }
            }
        }

        // Validate the black core
        for (int i = row + 2; i < row + SIZE - 2; i++) {
            for (int j = col + 2; j < col + SIZE - 2; j++) {
                if (!m[i][j]) {
                    return false;
                }
            }
        }

        // Validate the white center
        return !m[row + 3][col + 3];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = row - 1; i <= row + SIZE; i++) {
            for (int j = col - 1; j <= col + SIZE; j++) {
                if ((i < row || i >= row + SIZE) || (j < col || j >= col + SIZE)) {
                    quietZone.add(new int[]{i, j});
                }
            }
        }
        return quietZone;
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
    private static final int HEADER_LENGTH = 1;
    private static final int CHECKSUM_LENGTH = 1;

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, 21 - FinderPattern.SIZE) &&
               finderPattern.validate(m, 21 - FinderPattern.SIZE, 0) &&
               checkQuietZones(m, 0, 0) &&
               checkQuietZones(m, 0, 21 - FinderPattern.SIZE) &&
               checkQuietZones(m, 21 - FinderPattern.SIZE, 0);
    }

    private boolean checkQuietZones(boolean[][] m, int row, int col) {
        FinderPattern finderPattern = new FinderPattern();
        for (int[] pos : finderPattern.quietZoneCells(row, col)) {
            if (pos[0] >= 0 && pos[0] < 21 && pos[1] >= 0 && pos[1] < 21) {
                if (m[pos[0]][pos[1]]) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] bits = moduleMatrix.readBits(m, HEADER_LENGTH * 8 + CHECKSUM_LENGTH * 8 + getPayloadLength(m));
        byte[] bytes = new BitEncoder().fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte checksum = bytes[length + HEADER_LENGTH];
        byte calculatedChecksum = 0;
        for (int i = HEADER_LENGTH; i < HEADER_LENGTH + length; i++) {
            calculatedChecksum += bytes[i];
        }
        calculatedChecksum %= 256;

        return length == getPayloadLength(m) && checksum == calculatedChecksum;
    }

    private int getPayloadLength(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] headerBits = moduleMatrix.readBits(m, HEADER_LENGTH * 8);
        byte[] headerBytes = new BitEncoder().fromBitsToBytes(headerBits);
        return headerBytes[0] & 0xFF;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        int payloadLength = getPayloadLength(m);
        boolean[] bits = moduleMatrix.readBits(m, payloadLength * 8 + HEADER_LENGTH * 8 + CHECKSUM_LENGTH * 8);
        byte[] packet = new BitEncoder().fromBitsToBytes(bits);

        byte checksum = packet[payloadLength + HEADER_LENGTH];
        byte calculatedChecksum = 0;
        for (int i = HEADER_LENGTH; i < HEADER_LENGTH + payloadLength; i++) {
            calculatedChecksum += packet[i];
        }
        calculatedChecksum %= 256;

        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        byte[] payload = Arrays.copyOfRange(packet, HEADER_LENGTH, HEADER_LENGTH + payloadLength);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }

    private int getPayloadLength(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] headerBits = moduleMatrix.readBits(m, HEADER_LENGTH * 8);
        byte[] headerBytes = new BitEncoder().fromBitsToBytes(headerBits);
        return headerBytes[0] & 0xFF;
    }

    private static final int HEADER_LENGTH = 1;
    private static final int CHECKSUM_LENGTH = 1;
}