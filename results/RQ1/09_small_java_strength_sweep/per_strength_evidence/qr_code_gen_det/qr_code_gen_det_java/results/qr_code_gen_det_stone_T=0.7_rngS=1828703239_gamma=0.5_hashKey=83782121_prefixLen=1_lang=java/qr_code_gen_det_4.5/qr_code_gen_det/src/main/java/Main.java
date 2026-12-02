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

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String decodedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    static byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    static byte[] buildPacket(byte[] payload) {
        int length = payload.length;
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
            checksum &= 0xFF;
        }
        byte[] packet = new byte[2 + length];
        packet[0] = (byte) length;
        System.arraycopy(payload, 0, packet, 1, length);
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
        byte[] packet = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; ++i) {
            if (bits[i]) {
                packet[i / 8] |= 0x80 >> (i % 8);
            }
        }
        return packet;
    }
}

class ModuleMatrix {
    static final int MATRIX_SIZE = 21;

    static boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    static void reserveFinderZones(boolean[][] m) {
        for (int i = -2; i <= 9; ++i) {
            for (int j = -2; j <= 9; ++j) {
                if (i >= 0 && i < MATRIX_SIZE && j >= 0 && j < MATRIX_SIZE) {
                    m[i][j] = true;
                }
            }
            for (int k = MATRIX_SIZE - 9; k <= MATRIX_SIZE + 9; ++k) {
                if (i >= 0 && i < MATRIX_SIZE && k >= 0 && k < MATRIX_SIZE) {
                    m[i][k] = true;
                }
            }
            for (int l = -2; l <= 9; ++l) {
                if (j >= 0 && j < MATRIX_SIZE && l >= 0 && l < MATRIX_SIZE) {
                    m[MATRIX_SIZE - 9 + i][l] = true;
                }
            }
        }
    }

    static void placeFinderPatterns(boolean[][] m) {
        applyTemplate(m, 0, 0); // Top-left
        applyTemplate(m, 0, 14); // Top-right
        applyTemplate(m, 14, 0); // Bottom-left
    }

    private static void applyTemplate(boolean[][] m, int row, int col) {
        for (int i = -2; i <= 4; ++i) {
            for (int j = -2; j <= 4; ++j) {
                int template = ((i + 2) % 7 == 0 || (j + 2) % 7 == 0) ? 1 :
                               (i >= 0 && i <= 4 && j >= 0 && j <= 4) && (!((i == 1 || i == 3) && (j == 1 || j == 3))) ? 0 : 1;
                if (row + i >= 0 && row + i < MATRIX_SIZE && col + j >= 0 && col + j < MATRIX_SIZE) {
                    m[row + i][col + j] = (template == 1);
                }
            }
        }
    }

    static List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < size; ++i) {
            for (int j = 0; j < size; ++j) {
                if (!reservedCell(i, j)) {
                    order.add(new int[] { i, j });
                }
            }
        }
        return order;
    }

    private static boolean reservedCell(int row, int col) {
        return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
    }

    static void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload overflow");
        }
        for (int i = 0; i < bits.length; ++i) {
            int[] pos = order.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    static boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] result = new boolean[bitCount];
        for (int i = 0; i < bitCount; ++i) {
            int[] pos = order.get(i);
            result[i] = m[pos[0]][pos[1]];
        }
        return result;
    }
}

class FinderPattern {
    static void apply(boolean[][] m, int row, int col) {
        ModuleMatrix.applyTemplate(m, row, col);
    }

    static boolean validate(boolean[][] m, int row, int col) {
        for (int i = -2; i <= 4; ++i) {
            for (int j = -2; j <= 4; ++j) {
                int expected = ((i + 2) % 7 == 0 || (j + 2) % 7 == 0) ? 1 :
                               (i >= 0 && i <= 4 && j >= 0 && j <= 4) && (!((i == 1 || i == 3) && (j == 1 || j == 3))) ? 0 : 1;
                if (row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21) {
                    if ((expected == 1 && !m[row + i][col + j]) || (expected == 0 && m[row + i][col + j])) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    static List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int i = -2; i <= 9; ++i) {
            for (int j = -2; j <= 9; ++j) {
                if ((i < -2 || i > 7 || j < -2 || j > 7) &&
                    (row + i >= 0 && row + i < 21 && col + j >= 0 && col + j < 21)) {
                    quietZone.add(new int[] {row + i, col + j});
                }
            }
            for (int k = 14; k <= 25; ++k) {
                if ((i < -2 || i > 7 || k < -2 || k > 7) &&
                    (row + i >= 0 && row + i < 21 && k >= 0 && k < 21)) {
                    quietZone.add(new int[] {row + i, col + k - 14});
                }
            }
            for (int l = -2; l <= 9; ++l) {
                if ((i < -2 || i > 7 || l < -2 || l > 7) &&
                    (row + 14 + i >= 0 && row + 14 + i < 21 && l >= 0 && l < 21)) {
                    quietZone.add(new int[] {row + 14 + i, col + l});
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    static String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? "#" : ".");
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
        return m.length == 21 && m[0].length == 21;
    }

    static boolean checkFindersAndQuietZones(boolean[][] m) {
        return FinderPattern.validate(m, 0, 0) &&
               FinderPattern.validate(m, 0, 14) &&
               FinderPattern.validate(m, 14, 0);
    }

    static boolean checkHeaderAndChecksum(boolean[][] m) {
        boolean[][] subMatrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.writeBits(subMatrix, ModuleMatrix.readBits(m, 176));
        boolean[] packetBits = ModuleMatrix.readBits(subMatrix, 176);
        byte[] packet = BitEncoder.fromBitsToBytes(packetBits);
        
        int length = packet[0] & 0xFF;
        byte expectedChecksum = 0;
        for (int i = 1; i <= length; ++i) {
            expectedChecksum += packet[i];
        }
        byte actualChecksum = packet[length + 1];
        return length <= 174 && packet[length + 1] == expectedChecksum;
    }
}

class Detector {
    static String decode(boolean[][] m) {
        if (!Validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid QR matrix");
        }
        boolean[][] subMatrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.writeBits(subMatrix, ModuleMatrix.readBits(m, 176));
        boolean[] packetBits = ModuleMatrix.readBits(subMatrix, 176);
        byte[] packet = BitEncoder.fromBitsToBytes(packetBits);
        
        int length = packet[0] & 0xFF;
        byte[] payload = new byte[length];
        System.arraycopy(packet, 1, payload, 0, length);
        
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}