import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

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

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String rendered = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        byte length = (byte) payload.length;
        byte checksum = calculateChecksum(payload);
        byte[] packet = new byte[payload.length + 2];
        packet[0] = length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += (b & 0xFF);
        }
        return (byte) (sum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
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
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                m[y][x] = true; // Top-left
                m[y][m.length - 7 + x] = true; // Top-right
                m[m.length - 7 + y][x] = true; // Bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0); // Top-left
        fp.apply(m, 0, m.length - 7); // Top-right
        fp.apply(m, m.length - 7, 0); // Bottom-left
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    private boolean isReserved(int y, int x) {
        return (y < 8 && x < 8) || (y < 8 && x >= (21 - 8)) || (y >= (21 - 8) && x < 8);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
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
    public void apply(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                if (y == 0 || y == 6 || x == 0 || x == 6) {
                    m[row + y][col + x] = true; // Outer black border
                } else if (y == 1 || y == 5 || x == 1 || x == 5) {
                    m[row + y][col + x] = false; // Inner white ring
                } else if (y == 2 || y == 4 || x == 2 || x == 4) {
                    m[row + y][col + x] = true; // Inner black core
                } else {
                    m[row + y][col + x] = false; // White center
                }
            }
        }
        // Apply quiet zone
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if (y < 0 || y > 6 || x < 0 || x > 6) {
                    m[row + y][col + x] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int y = 0; y < 7; y++) {
            for (int x = 0; x < 7; x++) {
                boolean expected;
                if (y == 0 || y == 6 || x == 0 || x == 6) {
                    expected = true; // Outer black border
                } else if (y == 1 || y == 5 || x == 1 || x == 5) {
                    expected = false; // Inner white ring
                } else if (y == 2 || y == 4 || x == 2 || x == 4) {
                    expected = true; // Inner black core
                } else {
                    expected = false; // White center
                }
                if (m[row + y][col + x] != expected) {
                    return false;
                }
            }
        }
        // Validate quiet zone
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if (y < 0 || y > 6 || x < 0 || x > 6) {
                    if (m[row + y][col + x]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = -1; y <= 7; y++) {
            for (int x = -1; x <= 7; x++) {
                if (y < 0 || y > 6 || x < 0 || x > 6) {
                    cells.add(new int[]{row + y, col + x});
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
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && // Top-left
               fp.validate(m, 0, m.length - 7) && // Top-right
               fp.validate(m, m.length - 7, 0); // Bottom-left
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        List<int[]> order = moduleMatrix.dataCellsOrder(m.length);
        int bitCount = order.size() * 8;
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);
        if (bytes.length < 2) {
            return false;
        }
        byte length = bytes[0];
        byte checksum = bytes[bytes.length - 1];
        byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
        return length == payload.length && checksum == bitEncoder.calculateChecksum(payload);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Validator validator = new Validator();
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        BitEncoder bitEncoder = new BitEncoder();
        List<int[]> order = moduleMatrix.dataCellsOrder(m.length);
        int bitCount = order.size() * 8;
        boolean[] bits = moduleMatrix.readBits(m, bitCount);
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);
        byte length = bytes[0];
        byte[] payload = Arrays.copyOfRange(bytes, 1, bytes.length - 1);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}