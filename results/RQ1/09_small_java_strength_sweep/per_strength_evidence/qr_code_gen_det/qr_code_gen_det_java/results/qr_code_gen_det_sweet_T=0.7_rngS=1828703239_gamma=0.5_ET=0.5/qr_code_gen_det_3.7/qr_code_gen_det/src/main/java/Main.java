
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to bits
        BitEncoder encoder = new BitEncoder();
        byte[] packet = encoder.buildPacket(encoder.utf8Bytes(payload));
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place finder patterns
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        // Write bits to matrix
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity.");
        }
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
        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix.");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedMatrix = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No IO or external effects; simply ensure the operations work as expected
        assert isValid && fixturePayload.equals(detectedPayload) : "Main failed validation or detection.";
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        return (byte) (checksum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        int index = 0;
        for (byte b : packet) {
            for (int i = 7; i >= 0; i--) {
                bits[index++] = ((b >> i) & 1) == 1;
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
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                m[y][x] = true; // Reserve top-left
                m[y][m.length - 9 + x] = true; // Reserve top-right
                m[m.length - 9 + y][x] = true; // Reserve bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, m.length - 7);
        fp.apply(m, m.length - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> dataCells = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(x, y)) {
                    dataCells.add(new int[]{x, y});
                }
            }
        }
        return dataCells;
    }

    private boolean isReserved(int x, int y) {
        return (x <= 7 && y <= 7) || (x >= 14 && y <= 7) || (x <= 7 && y >= 14);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            int[] cell = dataCells.get(i);
            m[cell[1]][cell[0]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = dataCells.get(i);
            bits[i] = m[cell[1]][cell[0]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                if (((y - row) % 2 == 0 && (x - col) % 2 == 0) || (y - row == 3 && x - col == 3)) {
                    m[y][x] = false;
                } else {
                    m[y][x] = true;
                }
            }
        }
        // Apply quiet zone
        for (int[] cell : quietZoneCells(row, col)) {
            m[cell[0]][cell[1]] = false;
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                if (((y - row) % 2 == 0 && (x - col) % 2 == 0) || (y - row == 3 && x - col == 3)) {
                    if (m[y][x]) {
                        return false;
                    }
                } else if (!m[y][x]) {
                    return false;
                }
            }
        }
        // Validate quiet zone
        for (int[] cell : quietZoneCells(row, col)) {
            if (m[cell[0]][cell[1]]) {
                return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if (y < row || y > row + 6 || x < col || x > col + 6) {
                    cells.add(new int[]{y, x});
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
        return sb.toString().trim();
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(m.length);
        boolean[] bits = moduleMatrix.readBits(m, Math.min(dataCells.size(), 256));

        // Extract header, payload, checksum
        byte header = (byte) ((bits[0] << 7) | (bits[1] << 6) | (bits[2] << 5) | (bits[3] << 4) | (bits[4] << 3) |
                             (bits[5] << 2) | (bits[6] << 1) | (bits[7]));
        byte checksum = (byte) ((bits[bits.length - 8] << 7) | (bits[bits.length - 7] << 6) | (bits[bits.length - 6] << 5) |
                                (bits[bits.length - 5] << 4) | (bits[bits.length - 4] << 3) |
                                (bits[bits.length - 3] << 2) | (bits[bits.length - 2] << 1) | bits[bits.length - 1]);
        byte[] payloadBits = Arrays.copyOfRange(bits, 8, bits.length - 8);
        byte[] payload = new BitEncoder().fromBitsToBytes(payloadBits);

        // Validate header and checksum
        return header == payload.length && checksum == new BitEncoder().calculateChecksum(payload);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(m.length);
        boolean[] bits = moduleMatrix.readBits(m, Math.min(dataCells.size(), 256));

        // Extract header, payload, checksum
        byte header = (byte) ((bits[0] << 7) | (bits[1] << 6) | (bits[2] << 5) | (bits[3] << 4) | (bits[4] << 3) |
                             (bits[5] << 2) | (bits[6] << 1) | (bits[7]));
        byte[] payloadBits = Arrays.copyOfRange(bits, 8, bits.length - 8);
        byte[] payload = new BitEncoder().fromBitsToBytes(payloadBits);

        // Validate header length
        if (header != payload.length) {
            throw new IllegalArgumentException("Invalid matrix header length.");
        }

        // Calculate checksum
        byte checksum = (byte) ((bits[bits.length - 8] << 7) | (bits[bits.length - 7] << 6) | (bits[bits.length - 6] << 5) |
                                (bits[bits.length - 5] << 4) | (bits[bits.length - 4] << 3) |
                                (bits[bits.length - 3] << 2) | (bits[bits.length - 2] << 1) | bits[bits.length - 1]);
        byte calculatedChecksum = new BitEncoder().calculateChecksum(payload);

        // Validate checksum
        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Invalid matrix checksum.");
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}