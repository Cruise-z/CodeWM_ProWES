
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to bits
        Byte[] packet = new BitEncoder().buildPacket(new BitEncoder().utf8Bytes(payload));
        boolean[] bits = new BitEncoder().toBitsMSB(toByteArray(packet));

        // Create matrix and place finder patterns
        boolean[][] matrix = new ModuleMatrix().newMatrix(21);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);

        // Write payload bits to matrix
        new ModuleMatrix().writeBits(matrix, bits);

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

    public static void main(String[] args) {
        // Example usage of the deterministic API
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String renderedMatrix = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure no external output
        // assert statements are used here for testing purposes within the main method
        assert isValid: "Matrix validation failed.";
        assert payload.equals(detectedPayload): "Detected payload does not match the original.";
    }

    private static byte[] toByteArray(Byte[] array) {
        byte[] result = new byte[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        return result;
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public Byte[] buildPacket(byte[] payload) {
        // Packet structure: [1 byte length][n bytes payload][1 byte checksum]
        Byte[] packet = new Byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = computeChecksum(payload);
        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] << j) & 0x80) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i += 8) {
            for (int j = 0; j < 8; j++) {
                if (bits[i + j]) {
                    bytes[i / 8] |= 1 << (7 - j);
                }
            }
        }
        return bytes;
    }

    private byte computeChecksum(byte[] payload) {
        return computeMod256Sum(payload);
    }

    private byte computeMod256Sum(byte[] array) {
        int sum = 0;
        for (byte b : array) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }
}

class ModuleMatrix {
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        // Reserve cells for finder patterns with quiet zones
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (r == 0 || r == 8 || c == 0 || c == 8) {
                    // Outer boundary
                    if (r >= 1 && r <= 7 && c >= 1 && c <= 7) {
                        // Inner boundary
                        if (r == 1 || r == 7 || c == 1 || c == 7) {
                            // Innermost boundary
                            continue;
                        } else if (r == 2 || r == 6 || c == 2 || c == 6) {
                            // Inner ring
                            continue;
                        } else if (r == 3 || r == 4 || c == 3 || c == 4) {
                            // Innermost center
                            continue;
                        } else if (r == 4 && c == 4) {
                            // White center
                            continue;
                        }
                    }
                    // Reserve quiet zones
                    if (r >= 0 && r <= 8 && c >= 0 && c <= 8) {
                        // Top-left
                        reservedCells(m, r, c);
                    } else if (r >= 0 && r <= 8 && c >= 12 && c <= 20) {
                        // Top-right
                        reservedCells(m, r, c);
                    } else if (r >= 12 && r <= 20 && c >= 0 && c <= 8) {
                        // Bottom-left
                        reservedCells(m, r, c);
                    }
                }
            }
        }
    }

    private void reservedCells(boolean[][] m, int row, int col) {
        m[row][col] = true; // Reserve as white
    }

    public void placeFinderPatterns(boolean[][] m) {
        new FinderPattern().apply(m, 0, 0);
        new FinderPattern().apply(m, 0, 14);
        new FinderPattern().apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (!isReservedOrQuieter(r, c)) {
                    order.add(new int[]{r, c});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(21);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow exceeds matrix capacity.");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(21);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReservedOrQuieter(int row, int col) {
        // Check for finder pattern and quiet zones
        return reservedCells(row, col) || reservedCells(row + 1, col) || reservedCells(row - 1, col)
                || reservedCells(row, col + 1) || reservedCells(row, col - 1)
                || reservedCells(row + 1, col + 1) || reservedCells(row - 1, col - 1)
                || reservedCells(row - 1, col + 1) || reservedCells(row + 1, col - 1);
    }

    private boolean reservedCells(int row, int col) {
        // Check for finder pattern placement
        return (row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
               (row >= 0 && row <= 6 && col >= 14 && col <= 20) ||
               (row >= 14 && row <= 20 && col >= 0 && col <= 6);
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // Place 7x7 outer black border
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                m[r][c] = (r == row || r == row + 6 || c == col || c == col + 6 || (r == row + 2 && c >= col + 2 && c <= col + 4)
                           || (r == row + 4 && c >= col + 2 && c <= col + 4) || (r >= row + 2 && r <= row + 4 && c == col + 2)
                           || (r >= row + 2 && r <= row + 4 && c == col + 4)) && (r != row + 3 || c != col + 3);
            }
        }
        // Place 1x1 white center
        m[row + 3][col + 3] = true;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate 7x7 outer black border and white center
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if (!((r == row || r == row + 6 || c == col || c == col + 6 || (r == row + 2 && c >= col + 2 && c <= col + 4)
                       || (r == row + 4 && c >= col + 2 && c <= col + 4) || (r >= row + 2 && r <= row + 4 && c == col + 2)
                       || (r >= row + 2 && r <= row + 4 && c == col + 4)) && (r != row + 3 || c != col + 3))
                        == m[r][c]) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21 && (r < row || r > row + 6 || c < col || c > col + 6)) {
                    quietZone.add(new int[]{r, c});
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
        return sb.toString();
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
        return new FinderPattern().validate(m, 0, 0) && new FinderPattern().validate(m, 0, 14)
               && new FinderPattern().validate(m, 14, 0) && new ModuleMatrix().newMatrix(21).equals(new ModuleMatrix().newMatrix(21));
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        Byte[] packet = new BitEncoder().fromBitsToBytes(moduleMatrix.readBits(m, dataCells.size()));
        return verifyPacketHeaderChecksum(packet);
    }

    private boolean verifyPacketHeaderChecksum(Byte[] packet) {
        // Verify header length and checksum validity
        return packet.length > 2 && packet[0] + 2 == packet.length && verifyChecksum(toByteArray(packet));
    }

    private boolean verifyChecksum(byte[] packet) {
        return new BitEncoder().computeChecksum(Arrays.copyOfRange(packet, 1, packet.length - 1)) == packet[packet.length - 1];
    }

    private byte[] toByteArray(Byte[] array) {
        byte[] result = new byte[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        return result;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix.");
        }
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        Byte[] packet = new BitEncoder().fromBitsToBytes(moduleMatrix.readBits(m, dataCells.size()));
        return new BitEncoder().verifyPacketHeaderChecksum(packet) ? utf8String(packet) : null;
    }

    private String utf8String(Byte[] packet) {
        return new String(packet.length > 2 ? toByteArray(Arrays.copyOfRange(packet, 1, packet.length - 1)) : new byte[0],
                           java.nio.charset.StandardCharsets.UTF_8);
    }

    private byte[] toByteArray(Byte[] array) {
        byte[] result = new byte[array.length];
        for (int i = 0; i < array.length; i++) {
            result[i] = array[i];
        }
        return result;
    }
}