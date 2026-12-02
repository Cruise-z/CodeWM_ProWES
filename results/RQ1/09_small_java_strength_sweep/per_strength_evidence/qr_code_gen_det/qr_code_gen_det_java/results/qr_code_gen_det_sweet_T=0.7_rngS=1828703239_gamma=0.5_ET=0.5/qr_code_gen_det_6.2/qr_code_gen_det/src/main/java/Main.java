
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

        // Write payload bits to matrix
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Payload overflow");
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
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        // Example usage of the functions
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedMatrix = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the matrix can be rendered back to the original payload
        // No IO or external effects
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        // Packet structure: [1 byte length][payload][1 byte checksum]
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = computeChecksum(payload);
        return packet;
    }

    private byte computeChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += b & 0xFF;
        }
        return (byte) (sum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 0x80 >> j;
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
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                m[r][c] = true;          // Top-left corner
                m[r][m.length - 9 + c] = true;    // Top-right corner
                m[m.length - 9 + r][c] = true;    // Bottom-left corner
            }
        }
        // Ensure quiet zones around the finders are false
        for (int r = -1; r <= 9; r++) {
            for (int c = -1; c <= 9; c++) {
                if (r >= 0 && r < 9 && c >= 0 && c < 9) continue; // Inside the finder pattern
                if (r >= -1 && r <= 9 && c >= -1 && c <= 9) m[r + 0][c + 0] = false;    // Top-left corner
                if (r >= -1 && r <= 9 && c >= 9 && c <= 20) m[r + 0][c - 9] = false;    // Top-right corner
                if (r >= 9 && r <= 20 && c >= -1 && c <= 9) m[r - 9][c + 0] = false;    // Bottom-left corner
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern pattern = new FinderPattern();
        pattern.apply(m, 0, 0);
        pattern.apply(m, 0, 14);
        pattern.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> dataCells = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReservedCell(r, c)) {
                    dataCells.add(new int[]{r, c});
                }
            }
        }
        return dataCells;
    }

    private boolean isReservedCell(int row, int col) {
        // Check for finder patterns and quiet zones
        return finderPatternCell(row, col) || quietZoneCell(row, col);
    }

    private boolean finderPatternCell(int row, int col) {
        return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
    }

    private boolean quietZoneCell(int row, int col) {
        // Check for 1-cell quiet zones around the finders
        return quietZoneCellHelper(row, col, 0, 0) || quietZoneCellHelper(row, col, 0, 14) || quietZoneCellHelper(row, col, 14, 0);
    }

    private boolean quietZoneCellHelper(int row, int col, int topLeftRow, int topLeftCol) {
        return (row >= topLeftRow - 1 && row <= topLeftRow + 9 && col >= topLeftCol - 1 && col <= topLeftCol + 9) &&
               !(row >= topLeftRow && row <= topLeftRow + 7 && col >= topLeftCol && col <= topLeftCol + 7);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            if (i >= dataCells.size()) break;
            int[] cell = dataCells.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= dataCells.size()) break;
            int[] cell = dataCells.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                m[r][c] = (r == row || r == row + 6 || c == col || c == col + 6 || 
                           (r == row + 1 && (c == col + 1 || c == col + 5)) || 
                           (r == row + 2 && (c == col + 2 || c == col + 4)) || 
                           (r == row + 3 && c == col + 3) || 
                           (r == row + 4 && (c == col + 2 || c == col + 4)) || 
                           (r == row + 5 && (c == col + 1 || c == col + 5)));
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate 7x7 outer black border, 5x5 inner white ring, 3x3 black core, 1x1 white center
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (r == row || r == row + 6 || c == col || c == col + 6 || 
                    (r == row + 1 && (c == col + 1 || c == col + 5)) || 
                    (r == row + 2 && (c == col + 2 || c == col + 4)) || 
                    (r == row + 3 && c == col + 3) || 
                    (r == row + 4 && (c == col + 2 || c == col + 4)) || 
                    (r == row + 5 && (c == col + 1 || c == col + 5))) {
                    if (!m[r][c]) return false;
                } else if (m[r][c]) return false;
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= row && r <= row + 6 && c >= col && c <= col + 6) continue; // Inside the finder pattern
                if (r >= row - 1 && r <= row + 7 && c >= col - 1 && c <= col + 7) quietZone.add(new int[]{r, c});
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
        return sb.toString().trim(); // Trim last newline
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
        FinderPattern pattern = new FinderPattern();
        return pattern.validate(m, 0, 0) && pattern.validate(m, 0, 14) && pattern.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        // Read first byte for length and the rest until payload + checksum length
        boolean[] headerBits = new boolean[8];
        System.arraycopy(moduleMatrix.readBits(m, 9), 0, headerBits, 0, 8);
        byte[] header = new BitEncoder().fromBitsToBytes(headerBits);
        int payloadLength = header[0] & 0xFF;
        // Read payload and checksum bits
        boolean[] payloadBits = new boolean[payloadLength * 8];
        System.arraycopy(moduleMatrix.readBits(m, 9 + payloadLength * 8), 0, payloadBits, 0, payloadBits.length);
        byte[] payload = new BitEncoder().fromBitsToBytes(payloadBits);
        // Read checksum byte
        boolean[] checksumBits = new boolean[8];
        System.arraycopy(moduleMatrix.readBits(m, 9 + (payloadLength + 1) * 8), 0, checksumBits, 0, 8);
        byte[] checksumArray = new BitEncoder().fromBitsToBytes(checksumBits);
        byte checksum = checksumArray[0];

        // Verify checksum
        return new BitEncoder().computeChecksum(payload) == checksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        // Read first byte for length and the rest until payload + checksum length
        boolean[] headerBits = new boolean[8];
        System.arraycopy(moduleMatrix.readBits(m, 9), 0, headerBits, 0, 8);
        byte[] header = new BitEncoder().fromBitsToBytes(headerBits);
        int payloadLength = header[0] & 0xFF;
        // Read payload bits
        boolean[] payloadBits = new boolean[payloadLength * 8];
        System.arraycopy(moduleMatrix.readBits(m, 9 + payloadLength * 8), 0, payloadBits, 0, payloadBits.length);
        byte[] payload = new BitEncoder().fromBitsToBytes(payloadBits);
        // Read checksum byte
        boolean[] checksumBits = new boolean[8];
        System.arraycopy(moduleMatrix.readBits(m, 9 + (payloadLength + 1) * 8), 0, checksumBits, 0, 8);
        byte[] checksumArray = new BitEncoder().fromBitsToBytes(checksumBits);
        byte checksum = checksumArray[0];

        // Verify checksum
        if (new BitEncoder().computeChecksum(payload) != checksum) {
            throw new IllegalArgumentException("Invalid checksum");
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}