
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to bits
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place bits
        ModuleMatrix matrixModule = new ModuleMatrix();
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
        // Example usage for deterministic flow
        String fixtureText = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixtureText);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedText = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        // Packet structure: [length:1 byte][payload...][checksum:1 byte]
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = computeChecksum(payload);
        return packet;
    }

    private byte computeChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
        }
        return (byte) (checksum % 256);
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
                bytes[i] <<= 1;
                if (bits[i * 8 + j]) {
                    bytes[i] |= 1;
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public static final int SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        // Reserve cells for the three corner 7x7 templates and their quiet zones
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                m[y][x] = (y == 6 || (x < 9 && ((y == 4 || y == 6))) || (y < 9 && ((x == 4 || x == 6))));
                m[y][SIZE - 9 + x] = (y == 6 || (x < 9 && ((y == 4 || y == 6))) || (y < 9 && ((x == 4 || x == 6))));
                m[SIZE - 9 + y][x] = (y == 6 || (x < 9 && ((y == 4 || y == 6))) || (y < 9 && ((x == 4 || x == 6))));
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);   // Top-left
        fp.apply(m, 0, 14); // Top-right
        fp.apply(m, 14, 0); // Bottom-left
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReservedCell(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    private boolean isReservedCell(int row, int col) {
        // Check if the cell is part of finder pattern or quiet zone
        return (row < 9 && col < 9) ||
               (row < 9 && col > 11) ||
               (row > 11 && col < 9);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE; x++) {
                m[row + y][col + x] = !((y == 0 || y == 6) || (x == 0 || x == 6)) ^ // Outer black
                                      (((y == 1 || y == 5) || (x == 1 || x == 5)) ^ // Inner white
                                      (((y == 2 || y == 4) || (x == 2 || x == 4)) ^ // Black core
                                      (y == 3 && x == 3))); // White center
            }
        }
        // Place quiet zone around the finder pattern
        for (int y = Math.max(0, row - QUIET_ZONE_SIZE); y < row + FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = Math.max(0, col - QUIET_ZONE_SIZE); x < col + FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                if (Math.abs(y - (row + 3)) > 4 || Math.abs(x - (col + 3)) > 4) {
                    m[y][x] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < FINDER_SIZE; y++) {
            for (int x = 0; x < FINDER_SIZE; x++) {
                boolean expected = !((y == 0 || y == 6) || (x == 0 || x == 6)) ^ // Outer black
                                   (((y == 1 || y == 5) || (x == 1 || x == 5)) ^ // Inner white
                                   (((y == 2 || y == 4) || (x == 2 || x == 4)) ^ // Black core
                                   (y == 3 && x == 3))); // White center
                if (m[row + y][col + x] != expected) {
                    return false;
                }
            }
        }
        // Check quiet zone is clear
        for (int y = Math.max(0, row - QUIET_ZONE_SIZE); y < row + FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = Math.max(0, col - QUIET_ZONE_SIZE); x < col + FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                if (Math.abs(y - (row + 3)) > 4 || Math.abs(x - (col + 3)) > 4) {
                    if (m[y][x]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = Math.max(0, row - QUIET_ZONE_SIZE); y < row + FINDER_SIZE + QUIET_ZONE_SIZE; y++) {
            for (int x = Math.max(0, col - QUIET_ZONE_SIZE); x < col + FINDER_SIZE + QUIET_ZONE_SIZE; x++) {
                if (Math.abs(y - (row + 3)) > 4 || Math.abs(x - (col + 3)) > 4) {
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
    private static final int PAYLOAD_INDEX = 1;
    private static final int PAYLOAD_LIMIT = 40; // 40 bytes is derived from max data cells available for user data

    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == ModuleMatrix.SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && // Top-left
               fp.validate(m, 0, 14) && // Top-right
               fp.validate(m, 14, 0); // Bottom-left
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        // Read payload length
        boolean[] headerBits = matrixModule.readBits(m, 8);
        byte[] headerPayload = encoder.fromBitsToBytes(headerBits);
        int payloadLength = (headerPayload[0] & 0xFF);

        // Read payload and checksum
        boolean[] payloadBits = matrixModule.readBits(m, (payloadLength + 1) * 8);
        byte[] payloadAndChecksum = encoder.fromBitsToBytes(payloadBits);
        byte[] payloadBytes = Arrays.copyOfRange(payloadAndChecksum, PAYLOAD_INDEX, payloadAndChecksum.length - 1);
        byte checksumByte = payloadAndChecksum[payloadAndChecksum.length - 1];

        // Verify payload length
        if (payloadLength > PAYLOAD_LIMIT) {
            return false;
        }

        // Verify checksum
        return computeChecksum(payloadBytes) == checksumByte;
    }

    private byte computeChecksum(byte[] payload) {
        int checksum = 0;
        for (byte b : payload) {
            checksum += (b & 0xFF);
        }
        return (byte) (checksum % 256);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        // Check validity first
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        // Extract data and convert bits back to ASCII
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();

        // Read payload length
        boolean[] headerBits = matrixModule.readBits(m, 8);
        byte[] headerPayload = encoder.fromBitsToBytes(headerBits);
        int payloadLength = (headerPayload[0] & 0xFF);

        // Read payload
        boolean[] payloadBits = matrixModule.readBits(m, (payloadLength + 1) * 8);
        byte[] payloadAndChecksum = encoder.fromBitsToBytes(payloadBits);
        byte[] payloadBytes = Arrays.copyOfRange(payloadAndChecksum, 1, payloadAndChecksum.length - 1);

        // Decode to ASCII
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}