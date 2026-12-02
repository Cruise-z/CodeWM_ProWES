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
                    ((x >= (MODULE_SIZE - 7) && x < MODULE_SIZE) && (y >= (MODULE_SIZE - 7) && y < MODULE_SIZE)) ||  // Bottom Left
                    ((x >= (MODULE_SIZE - 7) && x < MODULE_SIZE) && (y >= 0 && y < 7))) {  // Top Right
                    continue; // Finder Zone Cells
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finder = new FinderPattern();
        finder.apply(m, 0, 0);        // Top Left
        finder.apply(m, MODULE_SIZE - 7, MODULE_SIZE - 7); // Bottom Left
        finder.apply(m, MODULE_SIZE - 7, 0);        // Top Right
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (((x >= 0 && x < 7) && (y >= 0 && y < 7)) ||  // Top Left
                    ((x >= (MODULE_SIZE - 7) && x < MODULE_SIZE) && (y >= (MODULE_SIZE - 7) && y < MODULE_SIZE)) ||  // Bottom Left
                    ((x >= (MODULE_SIZE - 7) && x < MODULE_SIZE) && (y >= 0 && y < 7))) {  // Top Right
                    continue; // Finder Zone Cells
                }
                coordinates.add(new int[]{y, x});
            }
        }
        return coordinates;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(MODULE_SIZE);
        for (int i = 0; i < Math.min(bits.length, dataCells.size()); i++) {
            m[dataCells.get(i)[0]][dataCells.get(i)[1]] = bits[i];
        }
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Data bits exceed matrix capacity.");
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> dataCells = dataCellsOrder(MODULE_SIZE);
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[dataCells.get(i)[0]][dataCells.get(i)[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int PATTERN_SIZE = 7;
    private static final boolean[] FINDER_PATTERN = {
        true , true , true , true , true , true , true ,
        true , false, false, false, false, false, true ,
        true , false, true , true , true , false, true ,
        true , false, true , false, true , false, true ,
        true , false, true , true , true , false, true ,
        true , false, false, false, false, false, true ,
        true , true , true , true , true , true , true 
    };

    void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < PATTERN_SIZE; y++) {
            for (int x = 0; x < PATTERN_SIZE; x++) {
                m[y + row][x + col] = FINDER_PATTERN[y * PATTERN_SIZE + x];
            }
        }
        for (int[] quietZoneCell : quietZoneCells(row, col)) {
            m[quietZoneCell[0]][quietZoneCell[1]] = false;
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < PATTERN_SIZE; y++) {
            for (int x = 0; x < PATTERN_SIZE; x++) {
                if (m[y + row][x + col] != FINDER_PATTERN[y * PATTERN_SIZE + x]) {
                    return false;
                }
            }
        }
        for (int[] quietZoneCell : quietZoneCells(row, col)) {
            if (m[quietZoneCell[0]][quietZoneCell[1]]) {
                return false;
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = -1; y < PATTERN_SIZE + 1; y++) {
            for (int x = -1; x < PATTERN_SIZE + 1; x++) {
                if (!((x >= 0 && x < PATTERN_SIZE) && (y >= 0 && y < PATTERN_SIZE))) {
                    cells.add(new int[]{row + y, col + x});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? "#" : ".");
            }
            sb.append("\n");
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
        FinderPattern finder = new FinderPattern();
        return finder.validate(m, 0, 0) &&
               finder.validate(m, Main.MODULE_SIZE - 7, Main.MODULE_SIZE - 7) &&
               finder.validate(m, Main.MODULE_SIZE - 7, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] headerChecksumBytes = moduleMatrix.readBits(m, 16);
        byte[] headerChecksumPacket = new BitEncoder().fromBitsToBytes(headerChecksumBytes);

        byte expectedLengthByte = headerChecksumPacket[0];
        byte expectedChecksumByte = headerChecksumPacket[1];

        byte actualPayloadLength = (byte) ((moduleMatrix.dataCellsOrder(Main.MODULE_SIZE).size() - 8) / 8 - 1);
        byte actualChecksumByte = new BitEncoder().calculateChecksum(moduleMatrix.readBits(m, actualPayloadLength));

        return (expectedLengthByte == actualPayloadLength && expectedChecksumByte == actualChecksumByte);
    }
}

class Detector {
    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid QR Code matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] dataBits = moduleMatrix.readBits(m, validator.checkHeaderAndChecksum(m) ? 8 : 16);
        byte[] packet = new BitEncoder().fromBitsToBytes(dataBits);

        byte payloadLengthByte = packet[0];
        byte checksum = packet[packet.length - 1];

        byte[] payloadBytes = Arrays.copyOfRange(packet, 1, packet.length - 1);
        byte calculatedChecksum = new BitEncoder().calculateChecksum(payloadBytes);

        if (checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}