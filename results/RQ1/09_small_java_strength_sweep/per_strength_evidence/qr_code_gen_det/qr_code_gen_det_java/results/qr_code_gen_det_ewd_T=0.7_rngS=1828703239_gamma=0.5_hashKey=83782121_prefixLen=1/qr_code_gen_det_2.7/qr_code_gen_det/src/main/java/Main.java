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
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String decodedPayload = detectPayload(matrix);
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
        checksum %= 256;

        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;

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
    static final int FINDER_PATTERN_SIZE = 7;
    static final int QUIET_ZONE_SIZE = 1;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 3; ++i) {
            for (int x = -QUIET_ZONE_SIZE; x <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; ++x) {
                for (int y = -QUIET_ZONE_SIZE; y <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE; ++y) {
                    int row = (i == 0 ? y : (i == 1 ? y : y + 14));
                    int col = (i == 0 ? x : (i == 1 ? x + 14 : x));
                    if (row >= 0 && row < MATRIX_SIZE && col >= 0 && col < MATRIX_SIZE) {
                        m[row][col] = true;
                    }
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);       // Top-left
        FinderPattern.apply(m, 0, MATRIX_SIZE - 7); // Top-right
        FinderPattern.apply(m, MATRIX_SIZE - 7, 0); // Bottom-left
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size * size; ++i) {
            int row = i / size;
            int col = i % size;
            if (!isReserved(row, col)) {
                order.add(new int[]{row, col});
            }
        }
        return order;
    }

    private static boolean isReserved(int row, int col) {
        return ((row <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE || row >= MATRIX_SIZE - 7 - QUIET_ZONE_SIZE) &&
                (col <= FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE || col >= MATRIX_SIZE - 7 - QUIET_ZONE_SIZE)) &&
               !(((row >= MATRIX_SIZE - 7 - QUIET_ZONE_SIZE && row <= MATRIX_SIZE - 7 + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE) &&
                 (col >= MATRIX_SIZE - 7 - QUIET_ZONE_SIZE && col <= MATRIX_SIZE - 7 + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)) &&
                ((col >= MATRIX_SIZE - 7 - QUIET_ZONE_SIZE && col <= MATRIX_SIZE - 7 + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE) &&
                 (row >= MATRIX_SIZE - 7 - QUIET_ZONE_SIZE && row <= MATRIX_SIZE - 7 + FINDER_PATTERN_SIZE + QUIET_ZONE_SIZE)));
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflow or corruption detected");
        }
        for (int i = 0; i < bits.length; ++i) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bitCount) {
            throw new IllegalArgumentException("Payload overflow or corruption detected");
        }
        for (int i = 0; i < bitCount; ++i) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    static final boolean[][] PATTERN = {
        {true,  true,  true,  true,  true,  true,  true},
        {true,  false, false, false, false, false, true},
        {true,  false,  true,  true,  true,  false, true},
        {true,  false,  true,  false,  true,  false, true},
        {true,  false,  true,  true,  true,  false, true},
        {true,  false, false, false, false, false, true},
        {true,  true,  true,  true,  true,  true,  true}
    };

    static void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN.length; ++i) {
            for (int j = 0; j < PATTERN[0].length; ++j) {
                m[row + i][col + j] = PATTERN[i][j];
            }
        }
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < PATTERN.length; ++i) {
            for (int j = 0; j < PATTERN[0].length; ++j) {
                if (m[row + i][col + j] != PATTERN[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -MODULEMatrix.QUIET_ZONE_SIZE; i <= MODULEMatrix.FINDER_PATTERN_SIZE + MODULEMatrix.QUIET_ZONE_SIZE; ++i) {
            for (int j = -MODULEMatrix.QUIET_ZONE_SIZE; j <= MODULEMatrix.FINDER_PATTERN_SIZE + MODULEMatrix.QUIET_ZONE_SIZE; ++j) {
                if (Math.abs(i) == MODULEMatrix.QUIET_ZONE_SIZE || Math.abs(j) == MODULEMatrix.QUIET_ZONE_SIZE) {
                    int r = row + i;
                    int c = col + j;
                    if (r >= 0 && r < MODULEMatrix.MATRIX_SIZE && c >= 0 && c < MODULEMatrix.MATRIX_SIZE) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; ++i) {
            for (int j = 0; j < m[0].length; ++j) {
                sb.append(m[i][j] ? "#" : ".");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

class Validator {
    static boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    static boolean checkDimensions(boolean[][] m) {
        return m.length == MODULEMatrix.MATRIX_SIZE && m[0].length == MODULEMatrix.MATRIX_SIZE;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&           // Top-left
               FinderPattern.validate(m, 0, MODULEMatrix.MATRIX_SIZE - 7) &&   // Top-right
               FinderPattern.validate(m, MODULEMatrix.MATRIX_SIZE - 7, 0);    // Bottom-left
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 196);
        byte[] packet = BitEncoder.fromBitsToBytes(bits);

        if (packet.length < 2) {
            return false;
        }

        byte expectedLength = packet[0];
        byte expectedChecksum = packet[packet.length - 1];
        byte calculatedChecksum = 0;
        for (int i = 1; i < packet.length - 1; ++i) {
            calculatedChecksum += packet[i];
        }
        calculatedChecksum %= 256;

        return packet.length - 2 == expectedLength &&
               expectedChecksum == calculatedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.checkDimensions(m) || !Validator.checkFindersAndQuietZones(m)) {
            throw new IllegalArgumentException("Invalid finder patterns or matrix dimensions");
        }

        boolean[] bits = ModuleMatrix.readBits(m, 196);
        byte[] packet = BitEncoder.fromBitsToBytes(bits);

        if (packet.length < 2) {
            throw new IllegalArgumentException("Corrupted packet");
        }

        byte length = packet[0];
        byte checksum = packet[packet.length - 1];
        byte calculatedChecksum = 0;
        for (int i = 1; i < packet.length - 1; ++i) {
            calculatedChecksum += packet[i];
        }
        calculatedChecksum %= 256;

        if (length != packet.length - 2 || checksum != calculatedChecksum) {
            throw new IllegalArgumentException("Invalid header or checksum mismatch");
        }

        return new String(packet, 1, packet.length - 2, java.nio.charset.StandardCharsets.UTF_8);
    }
}