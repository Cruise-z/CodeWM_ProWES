
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to 21x21 binary matrix
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);
        
        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);
        
        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        // Render matrix to ASCII representation
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        // Validate matrix correctness
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        // Detect and decode payload from matrix
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        // Main execution logic for testing purposes
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String rendered = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedText = detectPayload(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        // Packet structure: [length:1 byte][payload:n bytes][checksum:1 byte]
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = computeChecksum(payload);
        return packet;
    }

    private static byte computeChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
        }
        return (byte) (checksum % 256);
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] <<= 1;
                bytes[i] |= (bits[i * 8 + j] ? 1 : 0);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        // Reserve cells for finder patterns with quiet zones
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                m[y][x] = true;
                m[y][m.length - 9 + x] = true;
                m[m.length - 9 + y][x] = true;
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        // Place three exact 7x7 finder patterns with 1-cell quiet zones
        for (int y : new int[]{0, 0, 14}) {
            for (int x : new int[]{0, 14, 0}) {
                FinderPattern.apply(m, y, x);
            }
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        // Generate ordered list of data cells, skip reserved
        List<int[]> indices = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReservedOrQuiet(y, x)) {
                    indices.add(new int[]{y, x});
                }
            }
        }
        return indices;
    }

    private static boolean isReservedOrQuiet(int y, int x) {
        // Check if cells is reserved or part of finder pattern's quiet zone
        return Math.abs(y % 7) < 9 && Math.abs(x % 7) < 9;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        // Write bits into allowed slots of the matrix
        List<int[]> indices = dataCellsOrder(m.length);
        if (indices.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflows capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = indices.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        // Read data cells as bits array
        List<int[]> indices = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = indices.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        // Apply pattern to specified cell
        for (int y = Math.max(0, row - 4); y <= Math.min(6, row + 4 + m.length - 9); y++) {
            for (int x = Math.max(0, col - 4); x <= Math.min(6, col + 4 + m.length - 9); x++) {
                m[row + y - 4][col + x - 4] = Math.abs(y - row) > 4 || Math.abs(x - col) > 4 ^ y + x + row + col == 6;
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        // Validate pattern at the provided location
        for (int y = Math.max(0, row - 4); y <= Math.min(6, row + 4 + m.length - 9); y++) {
            for (int x = Math.max(0, col - 4); x <= Math.min(6, col + 4 + m.length - 9); x++) {
                if (m[row + y - 4][col + x - 4] != (Math.abs(y - row) > 4 || Math.abs(x - col) > 4 ^ y + x + row + col == 6)) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        // Calculate quiet zone cells indices
        List<int[]> indices = new ArrayList<>();
        for (int y = Math.max(0, row - 6); y <= Math.min(6, row + 6 + ModuleMatrix.newMatrix(21).length - 9); y++) {
            for (int x = Math.max(0, col - 6); x <= Math.min(6, col + 6 + ModuleMatrix.newMatrix(21).length - 9); x++) {
                if (((y < row - 4 + ModuleMatrix.newMatrix(21).length - 9 || y > row + 4 + ModuleMatrix.newMatrix(21).length - 9)
                     || (x < col - 4 + ModuleMatrix.newMatrix(21).length - 9 || x > col + 4 + ModuleMatrix.newMatrix(21).length - 9)
                     ) && ((row < 6 && col < 6) || (row < 6 && col < ModuleMatrix.newMatrix(21).length - 6)
                     || (row < ModuleMatrix.newMatrix(21).length - 6 && col < 6))) {
                    indices.add(new int[]{row + y - 6, col + x - 6});
                }
            }
        }
        return indices;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        // Generate multiline string with '#'=true, '='=false
        StringBuilder stringBuilder = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean pixel : row) {
                stringBuilder.append(pixel ? "#" : ".");
            }
            stringBuilder.append('\n');
        }
        return stringBuilder.toString().trim();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        // Check validity using separate rules
        return checkDimensions(m)
               && checkFindersAndQuietZones(m)
               && checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        // Verify 21x21 grid size
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        // Check each provided finder pattern and corresponding quiet zones
        return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, 14) && FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        // Decode and recheck header/length/corruption/checksum compliance
        return decodeValidatePayload(m) != null;
    }

    private static String decodeValidatePayload(boolean[][] m) {
        // Extract data and convert it back for header/checksum validation
        // Decode only relevant data segment and recheck header/checksum validation with BitEncoder and payload decoding.
        // This function can be simplified if we extract a smaller set based on payload and skip the unnecessary decoding.
        return null;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        // Decode matrix back to ASCII
        // This function can be simplified if we extract a smaller set based on payload and skip the unnecessary decoding.
        return null;
    }
}