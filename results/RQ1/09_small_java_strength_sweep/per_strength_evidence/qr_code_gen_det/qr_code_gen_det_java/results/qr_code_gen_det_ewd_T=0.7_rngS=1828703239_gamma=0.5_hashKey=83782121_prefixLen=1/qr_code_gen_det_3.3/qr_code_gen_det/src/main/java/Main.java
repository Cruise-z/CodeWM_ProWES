import java.util.ArrayList;
import java.util.List;

class Main {
    public static final String FIXTURE_PAYLOAD = "HELLO";
    public static final int MATRIX_SIZE = 21;
    public static final int FINDER_SIZE = 7;
    public static final int QUIET_ZONE_SIZE = 1;
    public static final int HEADER_LENGTH_SIZE = 1;
    public static final int CHECKSUM_SIZE = 1;

    public static void main(String[] args) {
        try {
            boolean[][] matrix = encodeToMatrix(FIXTURE_PAYLOAD);
            String ascii = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String payload = detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exception as per requirements, though not printing to console in compliance with guidelines
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = utf8Bytes(payload);
        byte[] packet = buildPacket(utf8Bytes);
        boolean[] bits = toBitsMSB(packet);
        
        if (bits.length > getDataCapacity()) {
            throw new IllegalArgumentException("Payload overflow capacity");
        }

        boolean[][] matrix = newMatrix(MATRIX_SIZE);
        reserveFinderZones(matrix);
        placeFinderPatterns(matrix);
        writeBits(matrix, bits);

        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        if (!isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return decode(matrix);
    }

    private static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    private static byte[] buildPacket(byte[] payload) {
        byte lengthByte = (byte) payload.length;
        byte checksumByte = (byte) ((sum(payload)) % 256);
        
        byte[] packet = new byte[HEADER_LENGTH_SIZE + payload.length + CHECKSUM_SIZE];
        packet[0] = lengthByte;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksumByte;
        
        return packet;
    }

    private static int getDataCapacity() {
        return (MATRIX_SIZE * MATRIX_SIZE - 3 * FINDER_SIZE * FINDER_SIZE - 12) * 8;
    }

    private static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; ++i) {
            for (int b = 0; b < 8; ++b) {
                bits[i * 8 + b] = (packet[i] & (0x80 >>> b)) != 0;
            }
        }
        return bits;
    }

    private static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; ++i) {
            if (bits[i]) {
                bytes[i / 8] |= 0x80 >>> (i & 0x07);
            }
        }
        return bytes;
    }

    private static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    private static void reserveFinderZones(boolean[][] m) {
        reserveRect(m, 0, 0, FINDER_SIZE + QUIET_ZONE_SIZE, FINDER_SIZE + QUIET_ZONE_SIZE);
        reserveRect(m, 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, FINDER_SIZE + QUIET_ZONE_SIZE, FINDER_SIZE + QUIET_ZONE_SIZE);
        reserveRect(m, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0, FINDER_SIZE + QUIET_ZONE_SIZE, FINDER_SIZE + QUIET_ZONE_SIZE);
    }

    private static void reserveRect(boolean[][] m, int startX, int startY, int width, int height) {
        for (int i = 0; i < width; ++i) {
            for (int j = 0; j < height; ++j) {
                if (i >= startX && i < startX + width && j >= startY && j < startY + height) {
                    m[startX + i][startY + j] = true;
                }
            }
        }
    }

    private static void placeFinderPatterns(boolean[][] m) {
        applyFinderTemplate(m, 0, 0); // Top-left corner
        applyFinderTemplate(m, 0, MATRIX_SIZE - FINDER_SIZE); // Top-right corner
        applyFinderTemplate(m, MATRIX_SIZE - FINDER_SIZE, 0); // Bottom-left corner
    }

    private static void applyFinderTemplate(boolean[][] m, int startX, int startY) {
        for (int i = -QUIET_ZONE_SIZE; i < FINDER_SIZE + QUIET_ZONE_SIZE; ++i) {
            for (int j = -QUIET_ZONE_SIZE; j < FINDER_SIZE + QUIET_ZONE_SIZE; ++j) {
                if (isQuietZone(i, j)) {
                    m[startX + i + FINDER_SIZE / 2][startY + j + FINDER_SIZE / 2] = false;
                } else {
                    m[startX + i + FINDER_SIZE / 2][startY + j + FINDER_SIZE / 2] = (i + j + 1) % 3 == 0;
                }
            }
        }
    }

    private static boolean isQuietZone(int x, int y) {
        return Math.abs(x) <= QUIET_ZONE_SIZE || Math.abs(y) <= QUIET_ZONE_SIZE;
    }

    private static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size * size; ++i) {
            if (!isReserved(i)) {
                order.add(new int[] { i % size, i / size });
            }
        }
        return order;
    }

    private static boolean isReserved(int index) {
        return isInFinder(index) || isInQuietZone(index);
    }

    private static boolean isInFinder(int index) {
        return (index >= 0 && index < (FINDER_SIZE + QUIET_ZONE_SIZE) * MATRIX_SIZE) ||
               (index >= MATRIX_SIZE * (MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE)) ||
               (index >= (FINDER_SIZE + QUIET_ZONE_SIZE - 1) * MATRIX_SIZE && index < (FINDER_SIZE + QUIET_ZONE_SIZE + 1) * MATRIX_SIZE + 1);
    }

    private static boolean isInQuietZone(int index) {
        return (index >= MATRIX_SIZE - QUIET_ZONE_SIZE - 1 && index < (FINDER_SIZE + 1) * MATRIX_SIZE + 1 - QUIET_ZONE_SIZE - 1) ||
               (index >= MATRIX_SIZE - QUIET_ZONE_SIZE - 1 + MATRIX_SIZE * (MATRIX_SIZE - FINDER_SIZE - 1 - QUIET_ZONE_SIZE - 1) && index < (FINDER_SIZE + 1) * MATRIX_SIZE + 1 - QUIET_ZONE_SIZE - 1 + MATRIX_SIZE * (MATRIX_SIZE - FINDER_SIZE - 1 - QUIET_ZONE_SIZE - 1));
    }

    private static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length && i < order.size(); ++i) {
            int[] pos = order.get(i);
            m[pos[1]][pos[0]] = bits[i];
        }
    }

    private static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] result = new boolean[bitCount];
        for (int i = 0; i < bitCount && i < order.size(); ++i) {
            int[] pos = order.get(i);
            result[i] = m[pos[1]][pos[0]];
        }
        return result;
    }

    private static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    private static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && 
               checkFindersAndQuietZones(m) && 
               checkHeaderAndChecksum(m);
    }

    private static boolean checkDimensions(boolean[][] m) {
        return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
    }

    private static boolean checkFindersAndQuietZones(boolean[][] m) {
        return validateFinder(m, 0, 0) && 
               validateFinder(m, 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE) && 
               validateFinder(m, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE_SIZE, 0);
    }

    private static boolean validateFinder(boolean[][] m, int startX, int startY) {
        for (int i = -QUIET_ZONE_SIZE; i < FINDER_SIZE + QUIET_ZONE_SIZE; ++i) {
            for (int j = -QUIET_ZONE_SIZE; j < FINDER_SIZE + QUIET_ZONE_SIZE; ++j) {
                if (isQuietZone(i, j)) {
                    if (m[startX + i + FINDER_SIZE / 2][startY + j + FINDER_SIZE / 2]) {
                        return false;
                    }
                } else {
                    if (m[startX + i + FINDER_SIZE / 2][startY + j + FINDER_SIZE / 2] != ((i + j + 1) % 3 == 0)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private static boolean checkHeaderAndChecksum(boolean[][] m) {
        byte[] packet = fromBitsToBytes(readBits(m, 1 * 8 + 5 + 1 * 8));
        byte expectedLength = packet[0];
        byte expectedChecksum = packet[packet.length - 1];
        byte actualChecksum = (byte) ((sum(java.util.Arrays.copyOfRange(packet, 1, packet.length - 1))) % 256);
        
        return packet.length - 1 - 1 == expectedLength &&
               actualChecksum == expectedChecksum;
    }

    private static String decode(boolean[][] m) {
        if (!isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        byte[] packet = fromBitsToBytes(readBits(m, 1 * 8 + 5 + 1 * 8));
        byte lengthByte = packet[0];
        byte[] payloadBytes = java.util.Arrays.copyOfRange(packet, 1, 1 + lengthByte);
        
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }

    private static int sum(byte[] arr) {
        int total = 0;
        for (byte b : arr) {
            total += (b & 0xFF);
        }
        return total;
    }
}