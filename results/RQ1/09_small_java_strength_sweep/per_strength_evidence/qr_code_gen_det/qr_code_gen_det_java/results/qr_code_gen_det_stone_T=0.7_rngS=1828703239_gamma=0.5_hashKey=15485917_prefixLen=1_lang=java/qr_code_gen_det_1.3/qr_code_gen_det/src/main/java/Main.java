import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRender = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int payloadLength = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += Byte.toUnsignedInt(b);
        }
        checksum %= 256;

        byte[] packet = new byte[payloadLength + 2];
        packet[0] = (byte) payloadLength;
        System.arraycopy(payload, 0, packet, 1, payloadLength);
        packet[payloadLength + 1] = (byte) checksum;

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

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        int[] finderPositions = {0, 14};
        for (int pos : finderPositions) {
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (pos + i >= 0 && pos + i < MATRIX_SIZE && pos + j >= 0 && pos + j < MATRIX_SIZE) {
                        m[pos + i][pos + j] = true; // Reserve finder zones
                    }
                }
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
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedCell(i, j)) {
                    coordinates.add(new int[]{i, j});
                }
            }
        }
        return coordinates;
    }

    private boolean isReservedCell(int row, int col) {
        int[] finderPositions = {0, 14};
        for (int pos : finderPositions) {
            if (Math.abs(row - pos) <= 7 && Math.abs(col - pos) <= 7) {
                return true;
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload overflows matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int i = -QUIET_ZONE; i <= FINDER_SIZE + QUIET_ZONE; i++) {
            for (int j = -QUIET_ZONE; j <= FINDER_SIZE + QUIET_ZONE; j++) {
                int r = row + i;
                int c = col + j;
                if (r >= 0 && r < ModuleMatrix.MATRIX_SIZE && c >= 0 && c < ModuleMatrix.MATRIX_SIZE) {
                    if (Math.abs(i) <= FINDER_SIZE && Math.abs(j) <= FINDER_SIZE) {
                        m[r][c] = (Math.abs(i) % 2 == 0 && Math.abs(j) % 2 == 0) || (Math.abs(i) == 3 && Math.abs(j) == 3);
                    } else {
                        m[r][c] = false; // Quiet zone
                    }
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int i = -QUIET_ZONE; i <= FINDER_SIZE + QUIET_ZONE; i++) {
            for (int j = -QUIET_ZONE; j <= FINDER_SIZE + QUIET_ZONE; j++) {
                int r = row + i;
                int c = col + j;
                if (r >= 0 && r < ModuleMatrix.MATRIX_SIZE && c >= 0 && c < ModuleMatrix.MATRIX_SIZE) {
                    if (Math.abs(i) <= FINDER_SIZE && Math.abs(j) <= FINDER_SIZE) {
                        if (!((Math.abs(i) % 2 == 0 && Math.abs(j) % 2 == 0) || (Math.abs(i) == 3 && Math.abs(j) == 3)) && m[r][c]) {
                            return false;
                        }
                    } else if (m[r][c]) {
                        return false; // Quiet zone should be white
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietCells = new ArrayList<>();
        for (int i = -QUIET_ZONE; i <= FINDER_SIZE + QUIET_ZONE; i++) {
            for (int j = -QUIET_ZONE; j <= FINDER_SIZE + QUIET_ZONE; j++) {
                if (Math.abs(i) > FINDER_SIZE || Math.abs(j) > FINDER_SIZE) {
                    quietCells.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietCells;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j] ? '#' : '.');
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
        return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        List<int[]> coordinates = matrixModule.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int headerLength = coordinates.size() < 9 ? 0 : 1; // Only handle payloads that fit in the matrix
        boolean[] bits = matrixModule.readBits(m, headerLength * 8 + 8); // Read header and first byte of payload
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false; // Not enough data for header and checksum
        }

        int expectedPayloadLength = Byte.toUnsignedInt(bytes[0]);
        if (expectedPayloadLength * 8 + headerLength * 8 + 8 > coordinates.size()) {
            return false; // Payload length exceeds available bits
        }

        bits = matrixModule.readBits(m, expectedPayloadLength * 8 + headerLength * 8 + 8);
        bytes = encoder.fromBitsToBytes(bits);

        int calculatedChecksum = 0;
        for (int i = 0; i < expectedPayloadLength; i++) {
            calculatedChecksum += Byte.toUnsignedInt(bytes[headerLength + i]);
        }
        calculatedChecksum %= 256;

        return calculatedChecksum == Byte.toUnsignedInt(bytes[headerLength + expectedPayloadLength]);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        List<int[]> coordinates = matrixModule.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);
        int headerLength = coordinates.size() < 9 ? 0 : 1; // Only handle payloads that fit in the matrix
        boolean[] bits = matrixModule.readBits(m, headerLength * 8 + 8); // Read header and first byte of payload
        byte[] bytes = encoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Not enough data for header and checksum");
        }

        int payloadLength = Byte.toUnsignedInt(bytes[0]);
        if (payloadLength * 8 + headerLength * 8 + 8 > coordinates.size()) {
            throw new IllegalArgumentException("Payload length exceeds available bits");
        }

        bits = matrixModule.readBits(m, payloadLength * 8 + headerLength * 8 + 8);
        bytes = encoder.fromBitsToBytes(bits);

        return new String(bytes, headerLength, payloadLength, java.nio.charset.StandardCharsets.UTF_8);
    }
}