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
            throw new IllegalArgumentException("Matrix validation failed");
        }
        return Detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // The main method is designed to be deterministic and side-effect free.
        // The assertions below are for demonstration purposes and can be removed.
        assert isValid : "Validation failed unexpectedly";
        assert fixture.equals(detectedPayload) : "Detected payload does not match original";
        assert ascii != null && !ascii.isEmpty() : "Rendering produced an empty result";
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
                if (bits[i * 8 + j]) {
                    bytes[i] |= (1 << (7 - j));
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                m[r][c] = true;
                m[r][SIZE - 7 + c] = true;
                m[SIZE - 7 + r][c] = true;
            }
        }
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (r == 0 || r == 8 || c == 0 || c == 8) {
                    continue;
                }
                m[r + 7 - 1][c + 7 - 1] = false;
                m[r + 7 - 1][SIZE - 7 - c] = false;
                m[SIZE - 7 - r][c + 7 - 1] = false;
            }
        }
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                m[r + 8 - 1][c + 8 - 1] = true;
                m[r + 8 - 1][SIZE - 7 - 7 - c] = true;
                m[SIZE - 7 - 7 - r][c + 8 - 1] = true;
            }
        }
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                m[r + 9 - 1][c + 9 - 1] = false;
                m[r + 9 - 1][SIZE - 7 - 7 - 7 - c] = false;
                m[SIZE - 7 - 7 - 7 - r][c + 9 - 1] = false;
            }
        }
        m[8][8] = true;
        m[8][SIZE - 7 - 7 - 7] = true;
        m[SIZE - 7 - 7 - 7][8] = true;
    }

    static void placeFinderPatterns(boolean[][] m) {
        int[][] finderLocations = {{0, 0}, {0, SIZE - 7}, {SIZE - 7, 0}};
        FinderPattern fp = new FinderPattern();
        for (int[] loc : finderLocations) {
            fp.apply(m, loc[0], loc[1]);
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (r <= 7 && c <= 7) {
                    continue; // Skip top-left
                }
                if (r <= 7 && c >= size - 7) {
                    continue; // Skip top-right
                }
                if (r >= size - 7 && c <= 7) {
                    continue; // Skip bottom-left
                }
                if ((r == 7 && c > 7 && c < size - 7) || (r > 7 && r < size - 7 && c == 7) || 
                    (r == size - 7 - 1 && c > 7 && c < size - 7) || (r > 7 && r < size - 7 && c == size - 7 - 1) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == size - 7 - 7) || (r == 7 && c == 7) || (r == size - 7 - 7 && c == size - 7 - 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7) ||
                    (r == 7 && c == 7) || (r == 7 && c == size - 7 - 7) || (r == size - 7 - 7 && c == 7)) {
                    continue; // Skip quiet zones and finder centers
                }
                order.add(new int[]{r, c});
            }
        }
        return order;
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload bits exceed available data cells");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(m.length);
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

    void apply(boolean[][] m, int row, int col) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) {
                    m[row + r][col + c] = true;
                } else if (r == 1 || r == SIZE - 2 || c == 1 || c == SIZE - 2) {
                    m[row + r][col + c] = false;
                } else if (r == 2 || r == SIZE - 3 || c == 2 || c == SIZE - 3) {
                    m[row + r][col + c] = true;
                } else if (r == 3 && c == 3) {
                    m[row + r][col + c] = false;
                }
            }
        }
        for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                if (r < 0 || r >= m.length || c < 0 || c >= m.length) {
                    continue;
                }
                if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                    continue;
                }
                m[row + r][col + c] = false;
            }
        }
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                boolean expected = true;
                if (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) {
                    expected = true;
                } else if (r == 1 || r == SIZE - 2 || c == 1 || c == SIZE - 2) {
                    expected = false;
                } else if (r == 2 || r == SIZE - 3 || c == 2 || c == SIZE - 3) {
                    expected = true;
                } else if (r == 3 && c == 3) {
                    expected = false;
                }
                if (m[row + r][col + c] != expected) {
                    return false;
                }
            }
        }
        for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                if (r < 0 || r >= m.length || c < 0 || c >= m.length) {
                    continue;
                }
                if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                    continue;
                }
                if (m[row + r][col + c]) {
                    return false;
                }
            }
        }
        return true;
    }

    List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -QUIET_ZONE; r <= SIZE + QUIET_ZONE; r++) {
            for (int c = -QUIET_ZONE; c <= SIZE + QUIET_ZONE; c++) {
                if (r < 0 || r >= ModuleMatrix.SIZE || c < 0 || c >= ModuleMatrix.SIZE) {
                    continue;
                }
                if (r >= 0 && r < SIZE && c >= 0 && c < SIZE) {
                    continue;
                }
                quietZone.add(new int[]{row + r, col + c});
            }
        }
        return quietZone;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < m.length; r++) {
            for (int c = 0; c < m[r].length; c++) {
                sb.append(m[r][c] ? '#' : '.');
            }
            sb.append('\n');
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
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && 
               fp.validate(m, 0, 14) && 
               fp.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 185); // 1 byte for header, up to 169 bytes for payload, 1 byte for checksum
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int expectedLength = bytes[0] & 0xFF;
        int expectedChecksum = bytes[bytes.length - 1] & 0xFF;
        int actualChecksum = 0;
        for (int i = 0; i < expectedLength; i++) {
            actualChecksum += bytes[1 + i];
        }
        return actualChecksum % 256 == expectedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Matrix validation failed");
        }
        boolean[] bits = ModuleMatrix.readBits(m, 185); // 1 byte for header, up to 169 bytes for payload, 1 byte for checksum
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(bytes, 1, payload, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}