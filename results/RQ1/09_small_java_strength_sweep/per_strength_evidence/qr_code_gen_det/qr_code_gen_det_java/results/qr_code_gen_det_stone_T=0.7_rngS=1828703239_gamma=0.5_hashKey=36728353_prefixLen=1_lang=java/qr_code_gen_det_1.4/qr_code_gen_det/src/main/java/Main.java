import java.util.ArrayList;
import java.util.List;

class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String asciiRender = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exception if needed
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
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
        Detector detector = new Detector();
        return detector.decode(matrix);
    }
}

class BitEncoder {
    private static final int HEADER_SIZE = 1;
    private static final int CHECKSUM_SIZE = 1;

    byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[HEADER_SIZE + payload.length + CHECKSUM_SIZE];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, HEADER_SIZE, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * Byte.SIZE];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < Byte.SIZE; j++) {
                bits[i * Byte.SIZE + j] = (packet[i] & (1 << (Byte.SIZE - 1 - j))) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / Byte.SIZE];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < Byte.SIZE; j++) {
                if (bits[i * Byte.SIZE + j]) {
                    bytes[i] |= (1 << (Byte.SIZE - 1 - j));
                }
            }
        }
        return bytes;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < FINDER_SIZE + QUIET_ZONE; row++) {
            for (int col = 0; col < FINDER_SIZE + QUIET_ZONE; col++) {
                if (row < SIZE && col < SIZE) {
                    m[row][col] = true;
                }
                if (row < SIZE && col >= SIZE - FINDER_SIZE - QUIET_ZONE) {
                    m[row][col - SIZE + FINDER_SIZE + QUIET_ZONE] = true;
                }
                if (row >= SIZE - FINDER_SIZE - QUIET_ZONE && col < SIZE) {
                    m[row - SIZE + FINDER_SIZE + QUIET_ZONE][col] = true;
                }
            }
        }
    }

    void placeFinderPatterns(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        finderPattern.apply(m, 0, 0);
        finderPattern.apply(m, 0, SIZE - FINDER_SIZE);
        finderPattern.apply(m, SIZE - FINDER_SIZE, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                if (!isReserved(row, col)) {
                    order.add(new int[]{row, col});
                }
            }
        }
        return order;
    }

    void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] position = order.get(i);
            m[position[0]][position[1]] = bits[i];
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] position = order.get(i);
            bits[i] = m[position[0]][position[1]];
        }
        return bits;
    }

    private boolean isReserved(int row, int col) {
        return (row < FINDER_SIZE + QUIET_ZONE && col < FINDER_SIZE + QUIET_ZONE) ||
               (row < FINDER_SIZE + QUIET_ZONE && col >= SIZE - FINDER_SIZE - QUIET_ZONE) ||
               (row >= SIZE - FINDER_SIZE - QUIET_ZONE && col < FINDER_SIZE + QUIET_ZONE);
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE = 1;

    void apply(boolean[][] m, int row, int col) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if ((r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) || 
                    (r == 1 || r == SIZE - 2 || c == 1 || c == SIZE - 2) ||
                    (r == 3 && c == 3)) {
                    m[row + r][col + c] = true;
                } else {
                    m[row + r][col + c] = false;
                }
            }
        }
        for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                if (r < 0 || r >= ModuleMatrix.SIZE || c < 0 || c >= ModuleMatrix.SIZE) continue;
                if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
                    m[row + r][col + c] = false;
                }
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                boolean expected = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) || 
                                   (r == 1 || r == SIZE - 2 || c == 1 || c == SIZE - 2) ||
                                   (r == 3 && c == 3);
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                if (r < 0 || r >= ModuleMatrix.SIZE || c < 0 || c >= ModuleMatrix.SIZE) continue;
                if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
                    if (m[row + r][col + c]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                if (r < 0 || r >= ModuleMatrix.SIZE || c < 0 || c >= ModuleMatrix.SIZE) continue;
                if (r < row || r >= row + SIZE || c < col || c >= col + SIZE) {
                    quietZone.add(new int[]{row + r, col + c});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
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
    boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.SIZE && 
               m[0].length == ModuleMatrix.SIZE;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern finderPattern = new FinderPattern();
        return finderPattern.validate(m, 0, 0) &&
               finderPattern.validate(m, 0, ModuleMatrix.SIZE - FinderPattern.SIZE) &&
               finderPattern.validate(m, ModuleMatrix.SIZE - FinderPattern.SIZE, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] headerAndPayload = moduleMatrix.readBits(m, (ModuleMatrix.SIZE * ModuleMatrix.SIZE) - FinderPattern.SIZE * FinderPattern.SIZE * 3 - FinderPattern.QUIET_ZONE * 8);
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(headerAndPayload);
        if (bytes.length < BitEncoder.HEADER_SIZE + BitEncoder.CHECKSUM_SIZE) {
            return false;
        }
        int payloadLength = bytes[0] & 0xFF;
        byte expectedChecksum = bitEncoder.calculateChecksum(java.util.Arrays.copyOfRange(bytes, BitEncoder.HEADER_SIZE, BitEncoder.HEADER_SIZE + payloadLength));
        byte actualChecksum = bytes[bytes.length - BitEncoder.CHECKSUM_SIZE];
        return expectedChecksum == actualChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] headerAndPayload = moduleMatrix.readBits(m, (ModuleMatrix.SIZE * ModuleMatrix.SIZE) - FinderPattern.SIZE * FinderPattern.SIZE * 3 - FinderPattern.QUIET_ZONE * 8);
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(headerAndPayload);
        int payloadLength = bytes[0] & 0xFF;
        byte checksum = bytes[bytes.length - BitEncoder.CHECKSUM_SIZE];
        byte[] payloadBytes = java.util.Arrays.copyOfRange(bytes, BitEncoder.HEADER_SIZE, BitEncoder.HEADER_SIZE + payloadLength);
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}