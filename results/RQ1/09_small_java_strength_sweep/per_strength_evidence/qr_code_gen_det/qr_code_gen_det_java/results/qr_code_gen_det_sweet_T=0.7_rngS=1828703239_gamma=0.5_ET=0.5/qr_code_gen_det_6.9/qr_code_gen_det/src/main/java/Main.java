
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
        assert isValid : "Matrix validation failed.";
        assert payload.equals(detectedPayload) : "Detected payload does not match the original.";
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
        List<Byte> packet = new ArrayList<>();
        packet.add((byte) payload.length); // Length
        for (byte b : payload) {
            packet.add(b); // Payload bytes
        }
        // Calculate checksum as sum of payload bytes modulo 256
        int checksum = payload.length;
        for (byte b : payload) {
            checksum += (b & 0xFF);
        }
        packet.add((byte) (checksum % 256)); // Checksum
        return packet.toArray(new Byte[0]);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >>> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - i % 8);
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
        for (int y = 0; y < 9; y++) {
            for (int x = 0; x < 9; x++) {
                m[y][x] = true; // Top-left
                m[y][m.length - 9 + x] = true; // Top-right
                m[m.length - 9 + y][x] = true; // Bottom-left
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, m.length - 7);
        fp.apply(m, m.length - 7, 0);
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

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(m.length);
        if (bits.length > order.size()) {
            throw new IllegalArgumentException("Payload overflow exceeds available data cells.");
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

    private boolean isReserved(int row, int col) {
        // Check top-left corner
        if (row < 9 && col < 9) return true;
        // Check top-right corner
        if (row < 9 && col > 11) return true;
        // Check bottom-left corner
        if (row > 11 && col < 9) return true;
        // Check horizontal quiet zones
        if (row == 6 || row == 0 || row == 20) {
            if (col >= 6 && col <= 14) return true;
        }
        // Check vertical quiet zones
        if (col == 6 || col == 0 || col == 20) {
            if (row >= 6 && row <= 14) return true;
        }
        return false;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                m[y][x] = true;
            }
        }
        // 5x5 inner white ring
        for (int y = row + 1; y < row + 6; y++) {
            for (int x = col + 1; x < col + 6; x++) {
                m[y][x] = false;
            }
        }
        // 3x3 black core
        for (int y = row + 2; y < row + 5; y++) {
            for (int x = col + 2; x < col + 5; x++) {
                m[y][x] = true;
            }
        }
        // 1x1 white center
        m[row + 3][col + 3] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate 7x7 outer black border
        for (int y = row; y < row + 7; y++) {
            for (int x = col; x < col + 7; x++) {
                if (y == row || y == row + 6 || x == col || x == col + 6) {
                    if (!m[y][x]) return false;
                } else if (y == row + 1 || y == row + 5 || x == col + 1 || x == col + 5) {
                    if (m[y][x]) return false;
                } else if (y == row + 2 || y == row + 4 || x == col + 2 || x == col + 4) {
                    if (!m[y][x]) return false;
                } else if (y == row + 3 && x == col + 3) {
                    if (m[y][x]) return false;
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        // Horizontal quiet zones
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if (y < row || y > row + 6 || x < col || x > col + 6) {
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
            for (boolean b : row) {
                sb.append(b ? '#' : '.');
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
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> order = mm.dataCellsOrder(21);
        // Read first byte as length
        Byte[] header = new Byte[1];
        for (int i = 0; i < 8; i++) {
            if (m[order.get(i)[0]][order.get(i)[1]]) {
                header[0] |= 1 << (7 - i);
            }
        }
        // Read payload bytes followed by checksum
        List<Byte> packet = new ArrayList<>(Arrays.asList(header));
        for (int i = 8; i < 8 + (header[0] & 0xFF) + 1; i++) {
            Byte payloadByte = 0;
            for (int j = 0; j < 8; j++) {
                if (m[order.get(i + j)[0]][order.get(i + j)[1]]) {
                    payloadByte |= 1 << (7 - j);
                }
            }
            packet.add(payloadByte);
        }
        // Validate checksum
        int sum = (header[0] & 0xFF);
        for (int i = 1; i < packet.size() - 1; i++) {
            sum += (packet.get(i) & 0xFF);
        }
        return new BitEncoder().toBitsMSB(new byte[]{(byte) (sum % 256)})[0] == packet.get(packet.size() - 1);
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!new Validator().isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix.");
        }
        ModuleMatrix mm = new ModuleMatrix();
        List<int[]> order = mm.dataCellsOrder(21);
        // Read first byte as length
        Byte[] header = new Byte[1];
        for (int i = 0; i < 8; i++) {
            if (m[order.get(i)[0]][order.get(i)[1]]) {
                header[0] |= 1 << (7 - i);
            }
        }
        // Read payload bytes followed by checksum
        List<Byte> packet = new ArrayList<>(Arrays.asList(header));
        for (int i = 8; i < 8 + (header[0] & 0xFF); i++) {
            Byte payloadByte = 0;
            for (int j = 0; j < 8; j++) {
                if (m[order.get(i + j)[0]][order.get(i + j)[1]]) {
                    payloadByte |= 1 << (7 - j);
                }
            }
            packet.add(payloadByte);
        }
        return new String(new BitEncoder().fromBitsToBytes(packet.subList(1, packet.size() - 1)), java.nio.charset.StandardCharsets.UTF_8);
    }
}