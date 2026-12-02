import java.util.*;

class Main {

    // Constants
    private static final int MATRIX_SIZE = 21;

    // API Methods

    /**
     * Encode a UTF-8 string into a 21x21 boolean matrix.
     */
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        boolean[][] matrix = new ModuleMatrix().newMatrix(MATRIX_SIZE);
        new ModuleMatrix().writeBits(matrix, bits);

        return matrix;
    }

    /**
     * Render the matrix as an ASCII string.
     */
    public static String renderAscii(boolean[][] matrix) {
        return new Renderer().toAscii(matrix);
    }

    /**
     * Validate that the matrix is a valid QR Code.
     */
    public static boolean validate(boolean[][] matrix) {
        return new Validator().isValid(matrix);
    }

    /**
     * Detect the original payload from the matrix.
     */
    public static String detectPayload(boolean[][] matrix) {
        return new Detector().decode(matrix);
    }

    /**
     * Entry point, demonstrates encoding, rendering, validation, and detection of a sample payload.
     */
    public static void main(String[] args) {
        try {
            String payload = "HELLO";
            boolean[][] encodedMatrix = encodeToMatrix(payload);

            String asciiRepresentation = renderAscii(encodedMatrix);

            if (validate(encodedMatrix)) {
                String decodedPayload = detectPayload(encodedMatrix);

                assert payload.equals(decodedPayload) : "Detected payload does not match original payload";
            }
        } catch (Exception e) {
            // Handle unexpected errors
            e.printStackTrace();
        }
    }
}

// Helpers

/**
 * Class responsible for converting strings into packets and back to bits.
 */
class BitEncoder {
    /**
     * Converts UTF-8 string into bytes.
     */
    byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    /**
     * Builds the packet with length and checksum.
     */
    byte[] buildPacket(byte[] payload) {
        byte checksum = 0;
        for (byte b : payload) checksum += b;

        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length; // 1 byte for the length

        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;

        return packet;
    }

    /**
     * Converts packet into a MSB-first array of bits.
     */
    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * Byte.SIZE];

        for (int i = 0; i < packet.length; i++) {
            for (int j = Byte.SIZE - 1; j >= 0; j--) { // Process in reverse for MSB
                bits[i * Byte.SIZE + Byte.SIZE - 1 - j] = (packet[i] & (0x1 << (Byte.SIZE - 1 - j))) != 0;
            }
        }

        return bits;
    }

    /**
     * Converts an array of bits back to an array of bytes.
     */
    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / Byte.SIZE];

        for (int i = 0; i < bytes.length; i++) {
            for (int j = Byte.SIZE - 1; j >= 0; j--) { // Process in reverse for MSB
                bytes[i] |= (bits[i * Byte.SIZE + Byte.SIZE - 1 - j]) ? (0x1 << (Byte.SIZE - 1 - j)) : 0;
            }
        }

        return bytes;
    }
}

/**
 * Class responsible for creating and manipulating the 21x21 module matrix.
 */
class ModuleMatrix {
    /**
     * Initializes a 21x21 module matrix.
     */
    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    /**
     * Reserve cells for the three finder patterns.
     */
    void reserveFinderZones(boolean[][] m) {
        applyFinderTemplate(m, 0, 0, true);
        applyFinderTemplate(m, 0, m[0].length - 7, true);
        applyFinderTemplate(m, m[0].length - 7, 0, true);
    }

    /**
     * Place finder patterns.
     */
    void placeFinderPatterns(boolean[][] m) {
        applyFinderTemplate(m, 0, 0, false);
        applyFinderTemplate(m, 0, m[0].length - 7, false);
        applyFinderTemplate(m, m[0].length - 7, 0, false);
    }

    /**
     * Generates the order in which cells are filled with data.
     */
    List<int[]> dataCellsOrder(int size) {
        List<int[]> cells = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isFinderCell(x, y) && !isQuietZoneCell(x, y)) cells.add(new int[]{y, x});
            }
        }
        return cells;
    }

    /**
     * Fills the matrix with data bits.
     */
    void writeBits(boolean[][] m, boolean[] bits) {
        Iterator<int[]> cellIterator = dataCellsOrder(m[0].length).iterator();

        for (boolean b : bits) {
            if (!cellIterator.hasNext()) throw new IllegalArgumentException("Payload too large for matrix.");

            int[] cellPosition = cellIterator.next();
            m[cellPosition[0]][cellPosition[1]] = b;
        }
    }

    /**
     * Extracts data bits from the matrix.
     */
    boolean[] readBits(boolean[][] m, int bitCount) {
        Iterator<int[]> cellIterator = dataCellsOrder(m[0].length).iterator();

        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (!cellIterator.hasNext()) throw new IllegalArgumentException("Bit read out-of-bounds.");

            int[] cellPosition = cellIterator.next();
            bits[i] = m[cellPosition[0]][cellPosition[1]];
        }
        return bits;
    }

    /**
     * Checks whether a cell is part of a Finder Pattern.
     */
    private boolean isFinderCell(int x, int y) {
        return (y < 7 && x < 7) ||
               (y < 7 && x > (m[y].length - 7 - 1) ) ||
               (y > (m[y].length - 7 - 1) && x < 7 );
    }

    /**
     * Checks whether a cell is part of a Quiet Zone.
     */
    private boolean isQuietZoneCell(int x, int y) {
        return (y < 8 && x < 8) ||
               (y < 8 && x > (m[y].length - 8 - 1) ) ||
               (y > (m[y].length - 8 - 1) && x < 8 ) ||
               (y < 8 && x == 7 ) ||
               (y < 8 && x == (m[y].length - 8 - 1) ) ||
               (y > (m[y].length - 8 - 1) && x == 7 ) ||
               (y > (m[y].length - 8 - 1) && x == (m[y].length - 8 - 1) ) ||
               (y == 7  && x < 8 ) ||
               (y == 7  && x > (m[y].length - 8 - 1) ) ||
               (y > (m[y].length - 8 - 1) && x == 7 ) ||
               (y > (m[y].length - 8 - 1) && x == (m[y].length - 8 - 1) ) ||
               (y > (m[y].length - 8 - 1) && x < (m[y].length - 8 - 1) ) ||
               (y < (m[y].length - 8 - 1) && x == 7 ) ||
               (y < (m[y].length - 8 - 1) && x == (m[y].length - 8 - 1) ) ||
               (y < (m[y].length - 8 - 1) && x < (m[y].length - 8 - 1) ) ||
               (y > (m[y].length - 8 - 1) && x < (m[y].length - 8 - 1) ) ||
               (y < (m[y].length - 8 - 1) && x > (m[y].length - 8 - 1) ) ||
               (y > (m[y].length - 8 - 1) && x > (m[y].length - 8 - 1) ) ||
               (y < (m[y].length - 8 - 1) && x == 8 ) ||
               (y > (m[y].length - 8 - 1) && x == 8 ) ||
               (y < (m[y].length - 8 - 1) && x == (m[y].length - 8 - 2) ) ||
               (y > (m[y].length - 8 - 1) && x == (m[y].length - 8 - 2));
    }

    /**
     * Helper function to apply the template of a Finder Pattern.
     */
    private void applyFinderTemplate(boolean[][] m, int row, int col, boolean reserveOnly) {
        for (int y = 0; y < FinderPattern.FINDER_PATTERN.length; y++) {
            for (int x = 0; x < FinderPattern.FINDER_PATTERN[y].length; x++) {
                m[y + row][x + col] = FinderPattern.FINDER_PATTERN[y][x] || m[y + row][x + col];
                m[y + row][x + col] &= !isQuietZoneCell(x + col, y + row) || m[y + row][x + col];
                m[y + row][x + col] &= !isFinderCell(x + col, y + row) || m[y + row][x + col];
                m[y + row][x + col] = reserveOnly && m[y + row][x + col];
            }
        }
    }
}

/**
 * Class representing a Finder Pattern.
 */
final class FinderPattern {
    // Finder template: true for black, false for white
    // 7x7 outer black, 5x5 center white, 3x3 inner black, 1x1 inner white
    private static final boolean[][] FINDER_PATTERN = new boolean[][]{
        { true , true , true , true , true , true , true },
        { true , false, false, false, false, false, true },
        { true , false, true , true , true , false, true },
        { true , false, true , false , true , false, true },
        { true , false, true , true , true , false, true },
        { true , false, false, false, false, false, true },
        { true , true , true , true , true , true , true },
    };

    /**
     * Validates the presence of a Finder Pattern.
     */
    boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < Finder_PATTERN.length; y++) {
            for (int x = 0; x < Finder_PATTERN[y].length; x++) {
                if (m[y + row][x + col] != Finder_PATTERN[y][x]) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Finds cells that need to be quiet.
     */
    List<int[]> quietZoneCells(int row, int col) {
        // Finder patterns are at (0,0), (0,14), and (14,0) with quiet zones around them
        // Implement quietZoneCells if future needs demand it
        return new ArrayList<>();
    }
}

/**
 * Class responsible for converting a matrix into an ASCII rendering string.
 */
final class Renderer {
    /**
     * Converts module matrix to an ASCII string for visualization.
     */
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

/**
 * Class responsible for validating the matrix.
 */
final class Validator {
    /**
     * Checks whether a matrix is a valid QR Code.
     */
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) 
            && new FinderPattern().validate(m, 0, 0) 
            && new FinderPattern().validate(m, 0, m[0].length - 7)
            && new FinderPattern().validate(m, m[0].length - 7, 0) 
            && checkFindersAndQuietZones(m) 
            && checkHeaderAndChecksum(m);
    }

    /**
     * Checks dimensions of matrix.
     */
    boolean checkDimensions(boolean[][] m) {
        return m.length == MODULE_SIZE 
            && Arrays.stream(m).allMatch(row -> row.length == MODULE_SIZE);
    }

    /**
     * Checks Finder patterns and quiet zones integrity.
     */
    boolean checkFindersAndQuietZones(boolean[][] m) {
        return new FinderPattern().validate(m, 0, 0) 
            && new FinderPattern().validate(m, 0, m[0].length - 7) 
            && new FinderPattern().validate(m, m[0].length - 7, 0);
    }

    /**
     * Checks header and checksum validity.
     */
    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        byte[] bytes = new BitEncoder().fromBitsToBytes(
            moduleMatrix.readBits(m, Main.MATRIX_SIZE * Main.MATRIX_SIZE)
        );

        // Check header
        byte expectedLength = bytes[0];
        byte checksum = bytes[bytes.length - 1];

        // Check length fits within matrix capacity
        byte actualPayloadLength = (byte) ((bytes.length - 2));
        byte calculatedChecksum = 0;
        for (int i = 1; i <= actualPayloadLength; i++) calculatedChecksum += bytes[i];

        return actualPayloadLength == expectedLength && calculatedChecksum == checksum;
    }
}

/**
 * Class responsible for detecting payloads in matrices.
 */
final class Detector {
    /**
     * Decodes a matrix back to the original payload, throwing an IllegalArgumentException
     * if the matrix is invalid or corrupted.
     */
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) throw new IllegalArgumentException("Invalid or corrupted QR Code matrix.");

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        byte[] bytes = new BitEncoder().fromBitsToBytes(
            moduleMatrix.readBits(m, Main.MATRIX_SIZE * Main.MATRIX_SIZE)
        );

        // Remove length header and checksum
        byte payloadLength = bytes[0];
        byte checksum = bytes[bytes.length - 1];

        byte actualPayloadLength = bytes.length == 255 ? payloadLength : ((byte) ((bytes.length - 2))); // Assuming max 255
        byte calculatedChecksum = 0;
        for (int i = 1; i <= actualPayloadLength; i++) calculatedChecksum += bytes[i];

        // Verify payload length and checksum
        if (payloadLength != actualPayloadLength || checksum != calculatedChecksum)
            throw new IllegalArgumentException("Header and checksum mismatch during decode.");

        return new String(Arrays.copyOfRange(bytes, 1, bytes.length - 1), StandardCharsets.UTF_8);
    }
}