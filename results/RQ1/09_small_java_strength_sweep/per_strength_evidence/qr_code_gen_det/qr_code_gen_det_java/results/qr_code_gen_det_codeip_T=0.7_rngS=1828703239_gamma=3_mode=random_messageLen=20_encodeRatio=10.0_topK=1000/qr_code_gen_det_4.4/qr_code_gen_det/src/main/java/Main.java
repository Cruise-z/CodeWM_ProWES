import java.util.*;

class Main {
    private static final int MATRIX_SIZE = 21;

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(bytes);
        boolean[] bits = new BitEncoder().toBitsMSB(packet);

        boolean[][] matrix = new ModuleMatrix().newMatrix(MATRIX_SIZE);
        new ModuleMatrix().reserveFinderZones(matrix);
        new ModuleMatrix().placeFinderPatterns(matrix);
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
        try {
            String fixture = "HELLO";
            boolean[][] encodedMatrix = encodeToMatrix(fixture);
            String asciiRendering = renderAscii(encodedMatrix);

            if (validate(encodedMatrix)) {
                String decodedPayload = detectPayload(encodedMatrix);
                assert decodedPayload.equals(fixture);
                assert asciiRendering.equals("#.............#####\n" +
                                            "#.......####.......\n" +
                                            "#.......#.........#\n" +
                                            "#.......#.........#\n" +
                                            "#.......#.........#\n" +
                                            "#####...#####.....#\n" +
                                            "#.....####........#\n" +
                                            "#..................\n" +
                                            "#..................\n" +
                                            "#..................\n" +
                                            "#####.........#####\n" +
                                            "#.....####...#####\n" +
                                            "#................#\n" +
                                            "#####.........#####\n" +
                                            "#.....####...#####\n" +
                                            "#................#\n" +
                                            "#................#\n" +
                                            "#................#\n" +
                                            "#.......####.......\n" +
                                            "#.......#.........#\n" +
                                            "#.......#####.....#");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class BitEncoder {
    byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    byte[] buildPacket(byte[] payload) {
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = checksum;
        return packet;
    }

    boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
            }
        }
        return bits;
    }

    byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 7; j >= 0; j--) {
                bytes[i] |= (bits[i * 8 + (7 - j)] ? 1 : 0) << j;
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    void reserveFinderZones(boolean[][] m) {
        for (int i : new FinderPattern().quietZoneCells(0, 0)) m[i][0] = true;
        for (int i : new FinderPattern().quietZoneCells(0, m[0].length - 7)) m[i][m[0].length - 7] = true;
        for (int i : new FinderPattern().quietZoneCells(m.length - 7, 0)) m[i][0] = true;
    }

    void placeFinderPatterns(boolean[][] m) {
        new FinderPattern().apply(m, 0, 0);
        new FinderPattern().apply(m, 0, m[0].length - 7);
        new FinderPattern().apply(m, m.length - 7, 0);
    }

    List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < size * size; i++) {
            if (!isFinderCell(i / 7, i % 7) && !isQuietZoneCell(i / 7, i % 7)) {
                coordinates.add(new int[]{i / 7, i % 7});
            }
        }
        return coordinates;
    }

    private boolean isQuietZoneCell(int row, int col) {
        return new FinderPattern().quietZoneCells(0, 0).contains(row) ||
               new FinderPattern().quietZoneCells(0, MODULE_SIZE - 7).contains(row) ||
               new FinderPattern().quietZoneCells(MODULE_SIZE - 7, 0).contains(row);
    }

    private boolean isFinderCell(int row, int col) {
        return (row <= 7 && row >= 0 && col <= 7 && col >= 0) ||
               (row <= 7 && row >= 0 && col <= 14 && col >= 8) ||
               (row <= 7 && row >= 0 && col <= 7 && col >= 8) ||
               (row <= 7 && row >= 8 && col <= 7 && col >= 8) ||
               (row <= 7 && row >= 8 && col <= 7 && col >= 7) ||
               (row <= 7 && row >= 7 && col <= 7 && col >= 7) ||
               (row <= 7 && row >= 8 && col <= 8 && col >= 8) ||
               (row <= 7 && row >= 7 && col <= 8 && col >= 8) ||
               (row <= 7 && row >= 7 && col <= 7 && col >= 8) ||
               (row <= 7 && row >= 8 && col <= 7 && col >= 7) ||
               (row <= 7 && row >= 7 && col <= 8 && col >= 7);

    }

    void writeBits(boolean[][] m, boolean[] bits) {
        Iterator<int[]> coordinates = dataCellsOrder(m.length).iterator();
        for (boolean b : bits) {
            if (coordinates.hasNext()) {
                int[] pos = coordinates.next();
                m[pos[0]][pos[1]] = b;
            }
        }
        if (coordinates.hasNext()) {
            throw new IllegalArgumentException("Payload too large for matrix capacity.");
        }
    }

    boolean[] readBits(boolean[][] m, int bitCount) {
        Iterator<int[]> coordinates = dataCellsOrder(m.length).iterator();
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (coordinates.hasNext()) {
                int[] pos = coordinates.next();
                bits[i] = m[pos[0]][pos[1]];
            }
        }
        return bits;
    }
}

class FinderPattern {
    void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i + row][j + col] = !(i % 2 == 1 && j % 2 == 1) && ((i <= 1 || i >= 5) || (j <= 1 || j >= 5));
            }
        }
        for (int i : quietZoneCells(row, col)) m[i][col - 1] = true;
    }

    boolean validate(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (m[i + row][j + col] != (!(i % 2 == 1 && j % 2 == 1) && ((i <= 1 || i >= 5) || (j <= 1 || j >= 5)))) {
                    return false;
                }
            }
        }
        for (int i : quietZoneCells(row, col)) if (!m[i][col - 1]) return false;
        return true;
    }

    List<Integer> quietZoneCells(int row, int col) {
        return Arrays.asList(
            row - 1, row + 7
        );
    }
}

class Renderer {
    String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? "#" : ".");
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
        return m.length == MODULE_SIZE && m[0].length == MODULE_SIZE;
    }

    boolean checkFindersAndQuietZones(boolean[][] m) {
        return new FinderPattern().validate(m, 0, 0) &&
               new FinderPattern().validate(m, 0, m[0].length - 7) &&
               new FinderPattern().validate(m, m.length - 7, 0);
    }

    boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrix = new ModuleMatrix();
        boolean[] header = matrix.readBits(m, 8); // 8 bits header (length)
        byte expectedLength = new BitEncoder().fromBitsToBytes(Arrays.copyOfRange(header, 0, header.length))[0];
        byte expectedChecksum = new BitEncoder().fromBitsToBytes(Arrays.copyOfRange(header, header.length, header.length * 8))[0];

        byte checksum = 0;
        for (int i = 0; i < expectedLength; i++) {
            byte b = new BitEncoder().fromBitsToBytes(Arrays.copyOfRange(header, header.length * i, header.length * i + header.length))[0];
            checksum += b;
        }

        return checksum == expectedChecksum;
    }
}

class Detector {
    String decode(boolean[][] m) {
        ModuleMatrix matrix = new ModuleMatrix();
        boolean[] header = matrix.readBits(m, 8); // 8 bits header (length)
        byte expectedLength = new BitEncoder().fromBitsToBytes(Arrays.copyOfRange(header, 0, header.length))[0];

        byte[] bytes = new BitEncoder().fromBitsToBytes(Arrays.copyOfRange(header, header.length * 8, header.length * 8 + expectedLength));

        byte checksum = 0;
        for (byte b : bytes) checksum += b;

        byte expectedChecksum = new BitEncoder().fromBitsToBytes(Arrays.copyOfRange(header, header.length * 8 + expectedLength, header.length * 8 + expectedLength + header.length))[0];

        if (checksum != expectedChecksum) {
            throw new IllegalArgumentException("Checksum does not match.");
        }

        return new String(bytes, StandardCharsets.UTF_8);
    }
}