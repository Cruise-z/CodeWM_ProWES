import java.util.ArrayList;
import java.util.List;

class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, bits);

        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Payload overflow or corruption detected");
        }

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String renderedMatrix = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String decodedPayload = detectPayload(matrix);
            // No side effects, just ensuring the methods work as expected
        } catch (IllegalArgumentException e) {
            // Exception handling as per the requirement
        }
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; ++i) {
            for (int j = 0; j < 8; ++j) {
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; ++i) {
            if (bits[i]) {
                bytes[i / 8] |= 0x80 >>> (i % 8);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    static final int MATRIX_SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        reserveSquare(m, 0, 0); // Top-left finder pattern
        reserveSquare(m, 0, MATRIX_SIZE - 7); // Top-right finder pattern
        reserveSquare(m, MATRIX_SIZE - 7, 0); // Bottom-left finder pattern
    }

    private static void reserveSquare(boolean[][] m, int startX, int startY) {
        for (int i = -1; i < 8; ++i) {
            for (int j = -1; j < 8; ++j) {
                if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                    continue; // Inside the 7x7 template, skip
                }
                setIfInBounds(m, startX + i, startY + j, true); // Reserve for quiet zone or finder edge
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        placePattern(m, 0, 0); // Top-left finder pattern
        placePattern(m, 0, MATRIX_SIZE - 7); // Top-right finder pattern
        placePattern(m, MATRIX_SIZE - 7, 0); // Bottom-left finder pattern
    }

    private static void placePattern(boolean[][] m, int startX, int startY) {
        final boolean[][] pattern = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        for (int i = 0; i < 7; ++i) {
            for (int j = 0; j < 7; ++j) {
                setIfInBounds(m, startX + i, startY + j, pattern[i][j]);
            }
        }
    }

    private static void setIfInBounds(boolean[][] m, int x, int y, boolean value) {
        if (x >= 0 && x < m.length && y >= 0 && y < m[0].length) {
            m[x][y] = value;
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
                if (!isReserved(i, j)) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    private static boolean isReserved(int x, int y) {
        return (x >= 0 && x < 7 && y >= 0 && y < 7) ||  // Top-left finder pattern
               (x >= MATRIX_SIZE - 7 && x < MATRIX_SIZE && y >= MATRIX_SIZE - 7) ||  // Bottom-right corner (no top-right as per spec)
               (x >= MATRIX_SIZE - 7 && x < MATRIX_SIZE && y >= 0 && y < 7) ||  // Bottom-left finder pattern
               (Math.abs(x - 13) < 7 && Math.abs(y - 13) < 7) && Math.max(Math.abs(x - 13), Math.abs(y - 13)) >= 5;  // Quiet zone around center finders (spec does not mention center but often seen)
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Insufficient space in matrix to encode payload");
        }
        for (int i = 0; i < bits.length; ++i) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bitCount) {
            throw new IllegalArgumentException("Insufficient bits available to decode payload");
        }
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; ++i) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static final boolean[][] TEMPLATE = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };
    static final int SIZE = 7;

    static void apply(boolean[][] m, int row, int col) {
        ModuleMatrix.placePattern(m, row, col);
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < SIZE; ++i) {
            for (int j = 0; j < SIZE; ++j) {
                if (m[row + i][col + j] != TEMPLATE[i][j]) {
                    return false;
                }
            }
        }
        return validateQuietZone(m, row, col);
    }

    static boolean validateQuietZone(boolean[][] m, int row, int col) {
        return ModuleMatrix.isWhite(m, row - 1, col - 1, SIZE + 2, SIZE + 2, SIZE - 1, SIZE - 1);
    }

    static List<int[]> quietZoneCells(int row, int col) {
        return ModuleMatrix.getCellRange(row - 1, col - 1, SIZE + 1, SIZE + 1);
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; ++i) {
            for (int j = 0; j < m[0].length; ++j) {
                sb.append(m[i][j] ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && 
               FinderPattern.validate(m, 0, 0) && 
               FinderPattern.validate(m, 0, m[0].length - 7) && 
               FinderPattern.validate(m, m[0].length - 7, 0) && 
               checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) && 
               FinderPattern.validate(m, 0, m[0].length - 7) && 
               FinderPattern.validate(m, m[0].length - 7, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] headerAndPayloadWithChecksum = ModuleMatrix.readBits(m, 193); // 1 byte header, 191 bytes payload, 1 byte checksum
        byte length = (byte) ((headerAndPayloadWithChecksum[0] & 0xFF) & 0x00FF);
        byte calculatedChecksum = 0;
        byte[] payload = new byte[length];

        if (headerAndPayloadWithChecksum.length < 193 || length > payload.length) {
            return false;
        }

        System.arraycopy(BitEncoder.fromBitsToBytes(headerAndPayloadWithChecksum), 1, payload, 0, length);
        
        for (byte b : payload) {
            calculatedChecksum += b;
        }

        byte receivedChecksum = (byte) ((headerAndPayloadWithChecksum[192] & 0xFF) & 0x00FF);
        
        return calculatedChecksum == receivedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }

        boolean[] headerAndPayloadWithChecksum = ModuleMatrix.readBits(m, 193); // 1 byte header, 191 bytes payload, 1 byte checksum
        byte length = (byte) ((headerAndPayloadWithChecksum[0] & 0xFF) & 0x00FF);
        byte calculatedChecksum = 0;
        byte[] payload = new byte[length];

        if (headerAndPayloadWithChecksum.length < 193 || length > payload.length) {
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }

        System.arraycopy(BitEncoder.fromBitsToBytes(headerAndPayloadWithChecksum), 1, payload, 0, length);
        
        for (byte b : payload) {
            calculatedChecksum += b;
        }

        byte receivedChecksum = (byte) ((headerAndPayloadWithChecksum[192] & 0xFF) & 0x00FF);
        
        if (calculatedChecksum != receivedChecksum) {
            throw new IllegalArgumentException("Invalid or corrupted matrix");
        }

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}