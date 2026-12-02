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
        byte checksum = computeChecksum(payload);

        byte[] packet = new byte[payload.length + 2];
        packet[0] = lengthByte;

        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    private byte computeChecksum(byte[] bytes) {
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
                    continue;  
                }
                
                m[y][x] = true;  // Reserving space
            }
        }
        
        // Place quiet zones around finder patterns
        for (int dx = -1; dx <= 8; dx++) {
            for (int dy = -1; dy <= 8; dy++) {
                for (int pos : new int[]{0, MODULE_SIZE - 7}) {
                    safeSet(m, pos + dx, pos + dy, dx == 7 || dy == 7 ? false : dx < 7 && dy < 7 ? true : false);  
                    safeSet(m, pos + dx, MODULE_SIZE - 8 - dy, dx == 7 || dy == 7 ? false : dx < 7 && dy < 7 ? true : false);  
                    safeSet(m, MODULE_SIZE - 8 - dy, pos + dx, dx == 7 || dy == 7 ? false : dx < 7 && dy < 7 ? true : false);  
                }
            }
        }
    }

    private void safeSet(boolean[][] m, int row, int col, boolean value) {
        if (row >= 0 && row < MODULE_SIZE && col >= 0 && col < MODULE_SIZE) {
            m[col][row] = value;  
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        new FinderPattern().apply(m, 0, 0);      // Top Left
        new FinderPattern().apply(m, MODULE_SIZE - 7, MODULE_SIZE - 7);      // Bottom Left
        new FinderPattern().apply(m, MODULE_SIZE - 7, 0);      // Top Right
    }

    List<int[]> dataCellsOrder(int size) {
        // Implement row-major order excluding reserved cells
        // Placeholder implementation, assumes no cells are excluded for clarity
        List<int[]> coordinates = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                coordinates.add(new int[]{y, x});
            }
        }
        return coordinates;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCoordinates = dataCellsOrder(MODULE_SIZE);
        for (int i = 0; i < Math.min(bits.length, dataCoordinates.size()); i++) {
            m[dataCoordinates.get(i)[0]][dataCoordinates.get(i)[1]] = bits[i];
        }
        if (bits.length > dataCoordinates.size()) {
            throw new IllegalArgumentException("Too many bits to encode in available matrix data cells");
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        // Implement bit reading in reverse order
        // Placeholder implementation, assumes no cells are excluded for clarity
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            bits[i] = m[i/MODULE_SIZE][i%MODULE_SIZE]; 
        }
        return bits;  
    }
}

class FinderPattern {
    private static final boolean[][] FINDER_PATTERN = {
        {true , true , true , true , true , true , true },
        {true , false, false, false, false, false, true },
        {true , false, true , true , true , false, true },
        {true , false, true , false , true , false, true },
        {true , false, true , true , true , false, true },
        {true , false, false, false, false, false, true },
        {true , true , true , true , true , true , true },
    };

    void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_PATTERN.length; y++) {
            for (int x = 0; x < FINDER_PATTERN[y].length; x++) {
                m[y + row][x + col] = FINDER_PATTERN[y][x];
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_PATTERN.length; y++) {
            for (int x = 0; x < FINDER_PATTERN[y].length; x++) {
                if (FINDER_PATTERN[y][x] != m[y + row][x + col]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        // Placeholder implementation, assuming 1 cell quiet zone
        // Returns coordinates of cells in the 8x8 square centered at (row+3.5, col+3.5) excluding the 7x7 itself
        return new ArrayList<>(Arrays.asList(
            // Placeholder coordinates, needs proper calculation
            // Top Left
            new int[]{row - 1, col - 1},
            // Top Right
            new int[]{row - 1, col + 7},
            // Bottom Left
            new int[]{row + 7, col - 1},
            // Bottom Right
            new int[]{row + 7, col + 7},
            
            // Additional quiet cells
            // Top Mid
            new int[]{row - 1, col + 3},
            // Mid Left
            new int[]{row + 3, col - 1},
            
            // Mid Right
            new int[]{row + 3, col + 7},
            
            // Mid Right
            new int[]{row + 7, col + 3}
            // Mid
            // new int[]{row+3, col+3}
        ));  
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
        return checkDimensions(m) 
            && checkFindersAndQuietZones(m) 
            && checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        return new FinderPattern().validate(m, 0, 0) 
            && new FinderPattern().validate(m, MODULE_SIZE - 7, MODULE_SIZE - 7) 
            && new FinderPattern().validate(m, MODULE_SIZE - 7, 0) 
            // && validateQuietZones(m) // Placeholder, implement if required
            ;
    }

    boolean validateQuietZones(boolean[][] m) {
        // Placeholder implementation, needs proper validation logic for quiet zones around finder patterns
        return true;  
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] headerChecksumBits = moduleMatrix.readBits(m, 16);  // Assuming header and checksum are in first 16 bits

        byte expectedLength = toByte(Arrays.copyOfRange(headerChecksumBits, 0, 8));

        // Calculate actual length based on payload bytes
        byte calculatedChecksum;
        byte[] payloadBitsArray;
        try {
            payloadBitsArray = Arrays.copyOfRange(moduleMatrix.readBits(m, headerChecksumBits.length + expectedLength*8), 8, headerChecksumBits.length + expectedLength*8);  
        } catch (IndexOutOfBoundsException e) {
            // Handle error when payload bits exceed matrix capacity
            return false;
        }
        byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBitsArray);  
        byte calculatedChecksumFromPayload = new BitEncoder().computeChecksum(payloadBytes);

        byte actualChecksum = toByte(Arrays.copyOfRange(headerChecksumBits, headerChecksumBits.length - 8, headerChecksumBits.length));
        return expectedLength == payloadBytes.length && actualChecksum == calculatedChecksumFromPayload;
    }

    private byte toByte(boolean[] bits) {
        byte b = 0;
        for (boolean bit : bits) {
            b = (byte) ((b << 1) | (bit ? 1 : 0));
        }
        return b;
    }
}

class Detector {
    String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid QR Code matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        byte[] headerChecksumBytes = new BitEncoder().fromBitsToBytes(Arrays.copyOfRange(moduleMatrix.readBits(m, 16), 8, 16)); 
        byte expectedLength = headerChecksumBytes[0];

        byte[] payloadBitsArray;
        try {
            payloadBitsArray = Arrays.copyOfRange(moduleMatrix.readBits(m, headerChecksumBytes.length + expectedLength*8), 8, headerChecksumBytes.length + expectedLength*8);  
        } catch (IndexOutOfBoundsException e) {
            // Handle error when payload bits exceed matrix capacity
            throw new IllegalArgumentException("Invalid payload length");
        }
        byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBitsArray);  

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);  
    }
}