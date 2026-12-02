import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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
        String asciiRender = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        int payloadLength = payload.length;
        int checksum = 0;
        for (byte b : payload) {
            checksum += b & 0xFF;
        }
        checksum %= 256;

        byte[] packet = new byte[payloadLength + 2];
        packet[0] = (byte) payloadLength;
        System.arraycopy(payload, 0, packet, 1, payloadLength);
        packet[packet.length - 1] = (byte) checksum;

        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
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
    private static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[MATRIX_SIZE][MATRIX_SIZE];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                m[i][j] = true; // Top-left
                m[i][MATRIX_SIZE - 7 + j] = true; // Top-right
                m[MATRIX_SIZE - 7 + i][j] = true; // Bottom-left
            }
        }
        // Adding quiet zones
        addQuietZone(m, 0, 0);
        addQuietZone(m, 0, MATRIX_SIZE - 7);
        addQuietZone(m, MATRIX_SIZE - 7, 0);
    }

    private void addQuietZone(boolean[][] m, int startX, int startY) {
        for (int i = startX - 1; i <= startX + 7; i++) {
            for (int j = startY - 1; j <= startY + 7; j++) {
                if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                    m[i][j] = false;
                }
            }
        }
        for (int i = startX; i < startX + 7; i++) {
            for (int j = startY; j < startY + 7; j++) {
                m[i][j] = true;
            }
        }
        for (int i = startX + 2; i < startX + 5; i++) {
            for (int j = startY + 2; j < startY + 5; j++) {
                m[i][j] = false;
            }
        }
        m[startX + 3][startY + 3] = true;
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, MATRIX_SIZE - 7);
        fp.apply(m, MATRIX_SIZE - 7, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (!isReservedCell(i, j)) {
                    coordinates.add(new int[]{i, j});
                }
            }
        }
        return coordinates;
    }

    private boolean isReservedCell(int row, int col) {
        // Check finder patterns and quiet zones
        return (row < 7 && col < 7) || (row < 7 && col > MATRIX_SIZE - 8) || (row > MATRIX_SIZE - 8 && col < 7);
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        boolean[] bits = new boolean[bitCount];
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bitCount; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if ((i == 0 || i == 6 || j == 0 || j == 6) || 
                    (i >= 2 && i <= 4 && j >= 2 && j <= 4) || 
                    (i == 3 && j == 3)) {
                    m[row + i][col + j] = true;
                } else {
                    m[row + i][col + j] = false;
                }
            }
        }
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 21 && j >= 0 && j < 21 && (i < 0 || i > 6 || j < 0 || j > 6)) {
                    m[row + i][col + j] = false;
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate the exact 7x7 pattern and quiet zone
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                boolean expected = (i == 0 || i == 6 || j == 0 || j == 6) || 
                                  (i >= 2 && i <= 4 && j >= 2 && j <= 4) || 
                                  (i == 3 && j == 3);
                if (m[row + i][col + j] != expected) {
                    return false;
                }
            }
        }
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 21 && j >= 0 && j < 21 && (i < 0 || i > 6 || j < 0 || j > 6)) {
                    if (m[row + i][col + j]) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -1; i <= 7; i++) {
            for (int j = -1; j <= 7; j++) {
                if (i >= 0 && i < 21 && j >= 0 && j < 21 && (i < 0 || i > 6 || j < 0 || j > 6)) {
                    quietZone.add(new int[]{row + i, col + j});
                }
            }
        }
        return quietZone;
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
        return sb.toString();
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && 
               checkFindersAndQuietZones(m) && 
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && m[0].length == 21;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, 14) &&
               fp.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> coordinates = matrixModule.dataCellsOrder(21);
        
        int payloadLength = 0;
        for (int i = 0; i < 8; i++) {
            payloadLength = (payloadLength << 1) | (m[coordinates.get(i)[0]][coordinates.get(i)[1]] ? 1 : 0);
        }

        if (payloadLength > coordinates.size() / 8 - 3) {
            return false;
        }

        boolean[] bits = matrixModule.readBits(m, payloadLength * 8 + 16);
        byte[] packet = encoder.fromBitsToBytes(bits);

        int calculatedChecksum = 0;
        for (int i = 0; i < payloadLength; i++) {
            calculatedChecksum += packet[i] & 0xFF;
        }
        calculatedChecksum %= 256;

        return packet[payloadLength] == calculatedChecksum;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!Validator.checkHeaderAndChecksum(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix matrixModule = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> coordinates = matrixModule.dataCellsOrder(21);

        int payloadLength = 0;
        for (int i = 0; i < 8; i++) {
            payloadLength = (payloadLength << 1) | (m[coordinates.get(i)[0]][coordinates.get(i)[1]] ? 1 : 0);
        }

        boolean[] bits = matrixModule.readBits(m, payloadLength * 8 + 16);
        byte[] packet = encoder.fromBitsToBytes(bits);

        byte[] payload = new byte[payloadLength];
        System.arraycopy(packet, 0, payload, 0, payloadLength);

        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}