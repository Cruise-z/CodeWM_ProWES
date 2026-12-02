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

            // Ensure everything works as expected
            assert isValid;
            assert payload.equals(detectedPayload);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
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
        return Renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return Validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return Detector.decode(matrix);
    }
}

class BitEncoder {
    public static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public static byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        checksum %= 256;

        byte[] packet = new byte[length + 2];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
        packet[length + 1] = (byte) checksum;
        return packet;
    }

    public static boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    public static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 1 << (7 - j);
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    public static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public static void reserveFinderZones(boolean[][] m) {
        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 7; col++) {
                m[row][col] = true;
                m[row][SIZE - 7 + col] = true;
                m[SIZE - 7 + row][col] = true;
            }
        }
    }

    public static void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, SIZE - 7);
        fp.apply(m, SIZE - 7, 0);
    }

    public static List<int[]> dataCellsOrder(int size) {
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

    private static boolean isReserved(int row, int col) {
        return (row < 7 && col < 7) || (row < 7 && col >= size - 7) || (row >= size - 7 && col < 7);
    }

    public static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] pos = order.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    private static final int SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public void apply(boolean[][] m, int row, int col) {
        for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                if (r < 0 || r >= SIZE + 2 * QUIET_ZONE || c < 0 || c >= SIZE + 2 * QUIET_ZONE) {
                    continue;
                }
                if (r == 0 || r == SIZE + 2 * QUIET_ZONE - 1 || c == 0 || c == SIZE + 2 * QUIET_ZONE - 1) {
                    m[row + r][col + c] = true;
                } else if (r == 1 || r == SIZE + 2 * QUIET_ZONE - 2 || c == 1 || c == SIZE + 2 * QUIET_ZONE - 2) {
                    m[row + r][col + c] = false;
                } else if (r == 2 || r == SIZE + 2 * QUIET_ZONE - 3 || c == 2 || c == SIZE + 2 * QUIET_ZONE - 3) {
                    m[row + r][col + c] = true;
                } else if (r == 3 && c == 3) {
                    m[row + r][col + c] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                if (r < 0 || r >= SIZE + 2 * QUIET_ZONE || c < 0 || c >= SIZE + 2 * QUIET_ZONE) {
                    continue;
                }
                boolean expected = false;
                if (r == 0 || r == SIZE + 2 * QUIET_ZONE - 1 || c == 0 || c == SIZE + 2 * QUIET_ZONE - 1) {
                    expected = true;
                } else if (r == 1 || r == SIZE + 2 * QUIET_ZONE - 2 || c == 1 || c == SIZE + 2 * QUIET_ZONE - 2) {
                    expected = false;
                } else if (r == 2 || r == SIZE + 2 * QUIET_ZONE - 3 || c == 2 || c == SIZE + 2 * QUIET_ZONE - 3) {
                    expected = true;
                } else if (r == 3 && c == 3) {
                    expected = false;
                }
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                if ((r == -QUIET_ZONE || r == SIZE + QUIET_ZONE || c == -QUIET_ZONE || c == SIZE + QUIET_ZONE)
                        && (r >= 0 && r < SIZE + 2 * QUIET_ZONE && c >= 0 && c < SIZE + 2 * QUIET_ZONE)) {
                    cells.add(new int[]{row + r, col + c});
                }
            }
        }
        return cells;
    }
}

class Renderer {
    public static String toAscii(boolean[][] m) {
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
    public static boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public static boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    public static boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, 21 - 7) && fp.validate(m, 21 - 7, 0);
    }

    public static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int expectedLength = bytes[0] & 0xFF;
        int expectedChecksum = bytes[expectedLength + 1] & 0xFF;
        int actualChecksum = 0;
        for (int i = 0; i < expectedLength; i++) {
            actualChecksum += bytes[i + 1] & 0xFF;
        }
        actualChecksum %= 256;

        return expectedChecksum == actualChecksum;
    }
}

class Detector {
    public static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] bits = ModuleMatrix.readBits(m, 21 * 21);
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}