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
        for (int row = 1; row <= 5; row++) {
            for (int col = 1; col <= 5; col++) {
                m[row][col] = false;
                m[row][SIZE - 7 + col] = false;
                m[SIZE - 7 + row][col] = false;
            }
        }
        for (int row = 2; row <= 4; row++) {
            for (int col = 2; col <= 4; col++) {
                m[row][col] = true;
                m[row][SIZE - 7 + col] = true;
                m[SIZE - 7 + row][col] = true;
            }
        }
        m[3][3] = false;
        m[3][SIZE - 7 + 3] = false;
        m[SIZE - 7 + 3][3] = false;
    }

    public static void placeFinderPatterns(boolean[][] m) {
        FinderPattern.apply(m, 0, 0);
        FinderPattern.apply(m, 0, SIZE - 7);
        FinderPattern.apply(m, SIZE - 7, 0);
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
        return (row < 7 && col < 7) || (row < 7 && col > SIZE - 7 - 1) || (row > SIZE - 7 - 1 && col < 7);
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
    public static void apply(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if ((r - row) % 2 == 0) {
                    if ((c - col) % 2 == 0) {
                        m[r][c] = true;
                    } else {
                        m[r][c] = false;
                    }
                } else {
                    if ((c - col) % 2 == 0) {
                        m[r][c] = false;
                    } else {
                        m[r][c] = true;
                    }
                }
            }
        }
        m[row + 3][col + 3] = false;
    }

    public static boolean validate(boolean[][] m, int row, int col) {
        for (int r = row; r < row + 7; r++) {
            for (int c = col; c < col + 7; c++) {
                if ((r - row) % 2 == 0) {
                    if ((c - col) % 2 == 0) {
                        if (!m[r][c]) return false;
                    } else {
                        if (m[r][c]) return false;
                    }
                } else {
                    if ((c - col) % 2 == 0) {
                        if (m[r][c]) return false;
                    } else {
                        if (!m[r][c]) return false;
                    }
                }
            }
        }
        return !m[row + 3][col + 3];
    }

    public static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 1; r <= row + 7; r++) {
            for (int c = col - 1; c <= col + 7; c++) {
                if (r < 0 || r >= ModuleMatrix.SIZE || c < 0 || c >= ModuleMatrix.SIZE) continue;
                if (!((r >= row && r < row + 7) && (c >= col && c < col + 7))) {
                    quietZone.add(new int[]{r, c});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int row = 0; row < m.length; row++) {
            for (int col = 0; col < m[row].length; col++) {
                sb.append(m[row][col] ? '#' : '.');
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
        return m.length == ModuleMatrix.SIZE && m[0].length == ModuleMatrix.SIZE;
    }

    public static boolean checkFindersAndQuietZones(boolean[][] m) {
        if (!FinderPattern.validate(m, 0, 0)) return false;
        if (!FinderPattern.validate(m, 0, ModuleMatrix.SIZE - 7)) return false;
        if (!FinderPattern.validate(m, ModuleMatrix.SIZE - 7, 0)) return false;

        List<int[]> quietZoneTL = FinderPattern.quietZoneCells(0, 0);
        List<int[]> quietZoneTR = FinderPattern.quietZoneCells(0, ModuleMatrix.SIZE - 7);
        List<int[]> quietZoneBL = FinderPattern.quietZoneCells(ModuleMatrix.SIZE - 7, 0);

        for (int[] pos : quietZoneTL) {
            if (m[pos[0]][pos[1]]) return false;
        }
        for (int[] pos : quietZoneTR) {
            if (m[pos[0]][pos[1]]) return false;
        }
        for (int[] pos : quietZoneBL) {
            if (m[pos[0]][pos[1]]) return false;
        }

        return true;
    }

    public static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[] bits = ModuleMatrix.readBits(m, 2 * 8 + 1); // length + payload + checksum
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        int checksum = bytes[length + 1] & 0xFF;
        int calculatedChecksum = 0;
        for (int i = 0; i < length; i++) {
            calculatedChecksum += bytes[i + 1] & 0xFF;
        }
        calculatedChecksum %= 256;

        return length <= ModuleMatrix.dataCellsOrder(ModuleMatrix.SIZE).size() / 8 - 2 && checksum == calculatedChecksum;
    }
}

class Detector {
    public static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        boolean[] bits = ModuleMatrix.readBits(m, 2 * 8 + 1); // length + payload + checksum
        byte[] bytes = BitEncoder.fromBitsToBytes(bits);

        int length = bytes[0] & 0xFF;
        byte[] payloadBytes = new byte[length];
        System.arraycopy(bytes, 1, payloadBytes, 0, length);

        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}