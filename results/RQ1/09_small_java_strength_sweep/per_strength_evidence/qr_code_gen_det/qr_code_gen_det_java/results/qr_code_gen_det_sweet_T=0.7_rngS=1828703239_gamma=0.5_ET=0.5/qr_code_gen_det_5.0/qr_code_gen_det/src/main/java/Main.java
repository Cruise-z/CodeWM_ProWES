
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
        byte checksum = computeChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    private byte computeChecksum(byte[] payload) {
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
                m[y][x] = true;    // Top-left
                m[y][m.length - 9 + x] = true;    // Top-right
                m[m.length - 9 + y][x] = true;    // Bottom-left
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
                if (isReserved(x, y)) {
                    continue;
                }
                dataCells.add(new int[]{y, x});
            }
        }
        return dataCells;
    }

    private boolean isReserved(int x, int y) {
        // Check for finder patterns and quiet zones
        return withinFinderPattern(x, y, 0, 0) || withinFinderPattern(x, y, 0, 14) || withinFinderPattern(x, y, 14, 0);
    }

    private boolean withinFinderPattern(int x, int y, int cx, int cy) {
        return Math.abs(x - cx) <= 9 && Math.abs(y - cy) <= 9;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            int[] cell = dataCells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = dataCells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // Place 7x7 outer black border
        for (int y = row - 3; y <= row + 3; y++) {
            for (int x = col - 3; x <= col + 3; x++) {
                if (Math.abs(y - row) == 3 || Math.abs(x - col) == 3) {
                    m[y][x] = true;
                }
            }
        }
        // Place 5x5 inner white ring
        for (int y = row - 2; y <= row + 2; y++) {
            for (int x = col - 2; x <= col + 2; x++) {
                if (Math.abs(y - row) == 2 || Math.abs(x - col) == 2) {
                    m[y][x] = false;
                }
            }
        }
        // Place 3x3 black core
        for (int y = row - 1; y <= row + 1; y++) {
            for (int x = col - 1; x <= col + 1; x++) {
                m[y][x] = true;
            }
        }
        // Place 1x1 white center
        m[row][col] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate 7x7 outer black border
        for (int y = row - 3; y <= row + 3; y++) {
            for (int x = col - 3; x <= col + 3; x++) {
                if (Math.abs(y - row) == 3 || Math.abs(x - col) == 3) {
                    if (!m[y][x]) {
                        return false;
                    }
                }
            }
        }
        // Validate 5x5 inner white ring
        for (int y = row - 2; y <= row + 2; y++) {
            for (int x = col - 2; x <= col + 2; x++) {
                if (Math.abs(y - row) == 2 || Math.abs(x - col) == 2) {
                    if (m[y][x]) {
                        return false;
                    }
                }
            }
        }
        // Validate 3x3 black core
        for (int y = row - 1; y <= row + 1; y++) {
            for (int x = col - 1; x <= col + 1; x++) {
                if (!m[y][x]) {
                    return false;
                }
            }
        }
        // Validate 1x1 white center
        return !m[row][col];
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int y = row - 4; y <= row + 4; y++) {
            for (int x = col - 4; x <= col + 4; x++) {
                if (Math.abs(y - row) == 4 || Math.abs(x - col) == 4) {
                    quietZone.add(new int[]{y, x});
                }
            }
        }
        return quietZone;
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
        return sb.toString().trim(); // Trim removes the final newline
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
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
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            headerBits[i] = m[dataCells.get(i)[0]][dataCells.get(i)[1]];
        }
        ByteLengthDecoder lengthDecoder = new ByteLengthDecoder();
        int headerLength = lengthDecoder.decode(headerBits);
        if (headerLength > 250) { // 250 because header+length+checksum takes 250 bits max
            return false;
        }
        boolean[] payloadBits = new boolean[headerLength * 8];
        for (int i = 0; i < payloadBits.length; i++) {
            payloadBits[i] = m[dataCells.get(8 + i)[0]][dataCells.get(8 + i)[1]];
        }
        boolean[] checksumBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            checksumBits[i] = m[dataCells.get(8 + payloadBits.length + i)[0]][dataCells.get(8 + payloadBits.length + i)[1]];
        }
        ByteLengthDecoder checksumDecoder = new ByteLengthDecoder();
        int computedChecksum = computeChecksum(fromBitsToBytes(payloadBits));
        return computedChecksum == checksumDecoder.decode(checksumBits);
    }

    private int computeChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        return checksum % 256;
    }

    private byte[] fromBitsToBytes(boolean[] bits) {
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

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        boolean[] headerBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            headerBits[i] = m[dataCells.get(i)[0]][dataCells.get(i)[1]];
        }
        ByteLengthDecoder lengthDecoder = new ByteLengthDecoder();
        int headerLength = lengthDecoder.decode(headerBits);
        boolean[] payloadBits = new boolean[headerLength * 8];
        for (int i = 0; i < payloadBits.length; i++) {
            payloadBits[i] = m[dataCells.get(8 + i)[0]][dataCells.get(8 + i)[1]];
        }
        return new String(fromBitsToBytes(payloadBits), java.nio.charset.StandardCharsets.UTF_8);
    }

    private byte[] fromBitsToBytes(boolean[] bits) {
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

class ByteLengthDecoder {
    public int decode(boolean[] bits) {
        int decodedValue = 0;
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                decodedValue |= 1 << (7 - i);
            }
        }
        return decodedValue;
    }
}