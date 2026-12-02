import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        try {
            String payload = "HELLO";
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRendering = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String decodedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle potential exceptions during encoding, validation, or decoding
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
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
    private static final int MAX_PAYLOAD_SIZE = 18; // 21x21 - 7x7 (top left) - 7x7 (top right) - 7x7 (bottom left) - 3 (reserved) / 8 - 2 (length and checksum) 

    byte[] utf8Bytes(String s) {
        byte[] bytes = s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        if (bytes.length > MAX_PAYLOAD_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum size.");
        }
        return bytes;
    }

    byte[] buildPacket(byte[] payload) {
        byte lengthByte = (byte) payload.length;
        byte checksum = calculateChecksum(payload);

        byte[] packet = new byte[payload.length + 2];
        packet[0] = lengthByte;

        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;

        return packet;
    }

    private byte calculateChecksum(byte[] bytes) {
        byte checksum = 0;
        for (byte b : bytes) {
            checksum += b;
        }
        return checksum;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bytes[i] |= (bits[i * 8 + (7 - j)] ? 1 : 0) << j;
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int MODULE_SIZE = 21;

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int x = 0; x < MODULE_SIZE; x++) {
            for (int y = 0; y < MODULE_SIZE; y++) {
                if (((x >= 0 && x < 7) && (y >= 0 && y < 7)) ||  // Top Left
                    ((x >= (MODULE_SIZE - 7) && x < MODULE_SIZE) && (y >= 0 && y < 7)) ||  // Top Right
                    ((x >= 0 && x < 7) && (y >= (MODULE_SIZE - 7) && y < MODULE_SIZE))) {   // Bottom Left
                    m[y][x] = true;
                }
            }
        }
        // Create quiet zones around finder patterns
        for (int x = -1; x <= 7; x++) {
            for (int y = -1; y <= 7; y++) {
                if (((x >= 0 && x < MODULE_SIZE) && (y >= 0 && y < MODULE_SIZE) &&
                      !((x >= 0 && x < 7) && (y >= 0 && y < 7))) ||  // Top Left
                    (((x >= (MODULE_SIZE - 8) && x < MODULE_SIZE + 1) && (y >= 0 && y < MODULE_SIZE) &&
                      !((x >= (MODULE_SIZE - 7) && x < MODULE_SIZE) && (y >= 0 && y < 7))) ||  // Top Right
                    (((x >= 0 && x < MODULE_SIZE) && (y >= (MODULE_SIZE - 8) && y < MODULE_SIZE + 1) &&
                      !((x >= 0 && x < 7) && (y >= (MODULE_SIZE - 7) && y < MODULE_SIZE))))) {   // Bottom Left
                    if (x >= 0 && x < MODULE_SIZE && y >= 0 && y < MODULE_SIZE) {
                        m[y][x] = false;
                    }
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        new FinderPattern().apply(m, 0, 0);
        new FinderPattern().apply(m, MODULE_SIZE - 7, 0);
        new FinderPattern().apply(m, 0, MODULE_SIZE - 7);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!((x >= 0 && x < 7) && (y >= 0 && y < 7)) ||  // Top Left
                    !((x >= (MODULE_SIZE - 7) && x < MODULE_SIZE) && (y >= 0 && y < 7)) ||  // Top Right
                    !((x >= 0 && x < 7) && (y >= (MODULE_SIZE - 7) && y < MODULE_SIZE))) {   // Bottom Left
                    coordinates.add(new int[]{y, x});
                }
            }
        }
        return coordinates;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(MODULE_SIZE);
        for (int i = 0; i < Math.min(bits.length, coordinates.size()); i++) {
            m[coordinates.get(i)[0]][coordinates.get(i)[1]] = bits[i];
        }
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Too many bits to fit in available cells");
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(MODULE_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[coordinates.get(i)[0]][coordinates.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final boolean[][] FINDER_PATTERN = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };

    private static final boolean[][] QUIET_ZONE_TEMPLATE = {
        {false, false, false, false, false, false, false, false, false},
        {false, true , true , true , true , true , true , false, false},
        {false, true , false, false, false, false, true , false, false},
        {false, true , false, true , true , false, true , false, false},
        {false, true , false, true , true , false, true , false, false},
        {false, true , false, true , true , false, true , false, false},
        {false, true , false, false, false, false, true , false, false},
        {false, true , true , true , true , true , true , false, false},
        {false, false, false, false, false, false, false, false, false}
    };

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - 1; y < row + 8; y++) {
            for (int x = col - 1; x < col + 8; x++) {
                cells.add(new int[]{y, x});
            }
        }
        return cells;
    }

    void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_PATTERN.length; y++) {
            for (int x = 0; x < FINDER_PATTERN[y].length; x++) {
                m[row + y][col + x] = FINDER_PATTERN[y][x];
            }
        }
        for (int y = 0; y < QUIET_ZONE_TEMPLATE.length; y++) {
            for (int x = 0; x < QUIET_ZONE_TEMPLATE[y].length; x++) {
                m[row + y - 1][col + x - 1] = QUIET_ZONE_TEMPLATE[y][x] & !m[row + y - 1][col + x - 1];
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_PATTERN.length; y++) {
            for (int x = 0; x < FINDER_PATTERN[y].length; x++) {
                if (m[row + y][col + x] != FINDER_PATTERN[y][x]) {
                    return false;
                }
            }
        }
        return true;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? "#" : ".");
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        return new FinderPattern().validate(m, 0, 0) &&
               new FinderPattern().validate(m, 21 - 7, 0) &&
               new FinderPattern().validate(m, 0, 21 - 7);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] headerPlusBits = moduleMatrix.readBits(m, 8 + BitEncoder.MAX_PAYLOAD_SIZE * 8 + 8);
        byte[] headerPlusPayload = new BitEncoder().fromBitsToBytes(headerPlusBits);
        byte expectedLengthByte = headerPlusPayload[0];
        byte expectedChecksumByte = headerPlusPayload[headerPlusPayload.length - 1];
        byte calculatedChecksumByte = new BitEncoder().calculateChecksum(Arrays.copyOfRange(headerPlusPayload, 1, headerPlusPayload.length - 1));

        return (expectedLengthByte == (Byte) headerPlusPayload.length - 2 && expectedChecksumByte == calculatedChecksumByte);
    }
}

class Detector {
    String decode(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] headerPlusBits = moduleMatrix.readBits(m, 8 + BitEncoder.MAX_PAYLOAD_SIZE * 8 + 8);
        byte[] headerPlusPayload = new BitEncoder().fromBitsToBytes(headerPlusBits);
        byte expectedLengthByte = headerPlusPayload[0];
        byte expectedChecksumByte = headerPlusPayload[headerPlusPayload.length - 1];
        byte calculatedChecksumByte = new BitEncoder().calculateChecksum(Arrays.copyOfRange(headerPlusPayload, 1, headerPlusPayload.length - 1));

        if (expectedChecksumByte != calculatedChecksumByte) {
            throw new IllegalArgumentException("Checksum does not match.");
        }

        byte[] payloadBytes = Arrays.copyOfRange(headerPlusPayload, 1, headerPlusPayload.length - 1);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}