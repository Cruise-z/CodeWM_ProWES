import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

class Main {

    public static final int MATRIX_SIZE = 21;
    public static final int FINDER_SIZE = 7;
    public static final int QUIT_ZONE_SIZE = 1;

    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            System.out.println(renderAscii(matrix));
            if (validate(matrix)) {
                String decodedPayload = detectPayload(matrix);
                System.out.println(decodedPayload);
            } else {
                System.err.println("Invalid QR matrix");
            }
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        ModuleMatrix matrixBuilder = new ModuleMatrix(MATRIX_SIZE);
        matrixBuilder.reserveFinderZones(matrixBuilder.getMatrix());
        matrixBuilder.placeFinderPatterns();

        if (bits.length > matrixBuilder.getDataCells().size()) {
            throw new IllegalArgumentException("Payload overflow capacity.");
        }

        matrixBuilder.writeBits(bits);

        return matrixBuilder.getMatrix();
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
        byte lengthByte = (byte) payload.length;
        byte checkSumByte = (byte) ((byte) 0 + 0); // Initialize checksum
        for (byte b : payload) {
            checkSumByte += b;
        }
        byte[] packet = new byte[payload.length + 2];
        packet[0] = lengthByte;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checkSumByte;
        return packet;
    }

    public static boolean[] toBitsMSB(byte[] packet) {
        boolean[] result = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; ++i) {
            for (int j = 0; j < 8; ++j) {
                result[i * 8 + j] = ((packet[i] & (0x80 >>> j)) != 0);
            }
        }
        return result;
    }

    public static byte[] fromBitsToBytes(boolean[] bits) {
        byte[] result = new byte[bits.length / 8];
        for (int i = 0; i < result.length; ++i) {
            for (int j = 0; j < 8; ++j) {
                if (bits[i * 8 + j]) {
                    result[i] |= (0x80 >>> j);
                }
            }
        }
        return result;
    }
}

class ModuleMatrix {
    private final boolean[][] matrix;
    private final List<int[]> reservedCells;

    public ModuleMatrix(int size) {
        matrix = new boolean[size][size];
        reservedCells = new ArrayList<>();
    }

    public boolean[][] getMatrix() {
        return matrix;
    }

    public List<int[]> getDataCells() {
        return dataCellsOrder();
    }

    public List<int[]> reservedCells() {
        return reservedCells;
    }

    public void reserveFinderZones() {
        reserveRectangularArea(0, 0, FINDER_SIZE + 2 * QUIT_ZONE_SIZE, FINDER_SIZE + 2 * QUIT_ZONE_SIZE); // TL corner
        reserveRectangularArea(0, MATRIX_SIZE - FINDER_SIZE - QUIT_ZONE_SIZE, FINDER_SIZE + 2 * QUIT_ZONE_SIZE, FINDER_SIZE + 2 * QUIT_ZONE_SIZE); // TR corner
        reserveRectangularArea(MATRIX_SIZE - FINDER_SIZE - QUIT_ZONE_SIZE, 0, FINDER_SIZE + 2 * QUIT_ZONE_SIZE, FINDER_SIZE + 2 * QUIT_ZONE_SIZE); // BL corner
    }

    public void reserveRectangularArea(int rowStart, int colStart, int height, int width) {
        for (int i = rowStart; i < rowStart + height; ++i) {
            for (int j = colStart; j < colStart + width; ++j) {
                reservedCells.add(new int[]{i, j});
            }
        }
    }

    public void placeFinderPatterns() {
        applyTemplate(0, 0); // TL corner
        applyTemplate(0, MATRIX_SIZE - FINDER_SIZE); // TR corner
        applyTemplate(MATRIX_SIZE - FINDER_SIZE, 0); // BL corner
    }

    public List<int[]> dataCellsOrder() {
        List<int[]> order = new ArrayList<>();
        for (int i = 0; i < matrix.length; ++i) {
            for (int j = 0; j < matrix[0].length; ++j) {
                if (!reservedCells.contains(new int[]{i, j})) {
                    order.add(new int[]{i, j});
                }
            }
        }
        return order;
    }

    public void applyTemplate(int rowStart, int colStart) {
        FinderPattern.applyTemplate(matrix, rowStart, colStart);
    }

    public void writeBits(boolean[] bits) {
        List<int[]> order = dataCellsOrder();
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Insufficient space in matrix.");
        }
        for (int i = 0; i < bits.length; ++i) {
            matrix[order.get(i)[0]][order.get(i)[1]] = bits[i];
        }
    }

}

class FinderPattern {
    public static final boolean[][] TEMPLATE = {
        {true, true, true, true, true, true, true},
        {true, false, false, false, false, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, true, true, true, false, true},
        {true, false, false, false, false, false, true},
        {true, true, true, true, true, true, true}
    };
    public static final boolean[][] INNER_TEMPLATE = {
        {false, false, true, true, true, false, false},
        {false, true, true, true, true, true, false},
        {true, true, true, true, true, true, true},
        {true, true, true, true, true, true, true},
        {true, true, true, true, true, true, true},
        {false, true, true, true, true, true, false},
        {false, false, true, true, true, false, false},
    };
    public static final boolean[][] CORE_TEMPLATE = {
        {false, false, true, true, true, false, false},
        {false, true, true, true, true, true, false},
        {true, true, true, true, true, true, true},
        {true, true, true, true, true, true, true},
        {true, true, true, true, true, true, true},
        {false, true, true, true, true, true, false},
        {false, false, true, true, true, false, false},
    };
    public static final boolean[][] WHITE_CORE_TEMPLATE = {
        {false, false, true, true, true, false, false},
        {false, true, true, true, true, true, false},
        {true, true, true, true, true, true, true},
        {true, true, true, false, true, true, true},
        {true, true, true, true, true, true, true},
        {false, true, true, true, true, true, false},
        {false, false, true, true, true, false, false},
    };
    public static final boolean[][] WHITE_CENTER_TEMPLATE = {
        {false, false, true, true, true, false, false},
        {false, true, true, true, true, true, false},
        {true, true, true, true, true, true, true},
        {true, true, true, true, true, true, true},
        {true, true, true, true, true, true, true},
        {false, true, true, true, true, true, false},
        {false, false, true, true, true, false, false},
    };

    public static void applyTemplate(boolean[][] matrix, int rowStart, int colStart) {
        applyTemplate(matrix, rowStart, colStart, TEMPLATE);
    }

    public static void applyTemplate(boolean[][] matrix, int rowStart, int colStart, boolean[][] template) {
        for (int i = rowStart, row = 0; i < rowStart + FINDER_SIZE; ++i, ++row) {
            for (int j = colStart, col = 0; j < colStart + FINDER_SIZE; ++j, ++col) {
                matrix[i][j] = template[row][col];
            }
        }
    }

    public static boolean validate(boolean[][] matrix, int rowStart, int colStart) {
        return validateWithTemplate(matrix, rowStart, colStart, TEMPLATE);
    }

    public static boolean validateWithTemplate(boolean[][] matrix, int rowStart, int colStart, boolean[][] template) {
        for (int i = rowStart, row = 0; i < rowStart + FINDER_SIZE; ++i, ++row) {
            for (int j = colStart, col = 0; j < colStart + FINDER_SIZE; ++j, ++col) {
                if (matrix[i][j] != template[row][col]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static List<int[]> quietZoneCells(int rowStart, int colStart) {
        List<int[]> quietZoneCells = new ArrayList<>();
        for (int i = rowStart - QUIT_ZONE_SIZE; i < rowStart + FINDER_SIZE + QUIT_ZONE_SIZE; ++i) {
            for (int j = colStart - QUIT_ZONE_SIZE; j < colStart + FINDER_SIZE + QUIT_ZONE_SIZE; ++j) {
                if (i >= 0 && i < Main.MATRIX_SIZE && j >= 0 && j < Main.MATRIX_SIZE &&
                        ((i < rowStart) || (i >= rowStart + FINDER_SIZE)) ||
                        ((j < colStart) || (j >= colStart + FINDER_SIZE))) {
                    quietZoneCells.add(new int[]{i, j});
                }
            }
        }
        return quietZoneCells;
    }
}

class Renderer {

    public static String toAscii(boolean[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean cell : row) {
                if (cell) {
                    sb.append('#');
                } else {
                    sb.append('.');
                }
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {

    public static boolean isValid(boolean[][] matrix) {
        return checkDimensions(matrix) && 
               checkFindersAndQuietZones(matrix) && 
               checkHeaderAndChecksum(matrix);
    }

    public static boolean checkDimensions(boolean[][] matrix) {
        return matrix != null && matrix.length == Main.MATRIX_SIZE 
               && matrix[0] != null && matrix[0].length == Main.MATRIX_SIZE;
    }

    public static boolean checkFindersAndQuietZones(boolean[][] matrix) {
        return FinderPattern.validate(matrix, 0, 0) && 
               FinderPattern.validate(matrix, 0, Main.MATRIX_SIZE - Main.FINDER_SIZE) && 
               FinderPattern.validate(matrix, Main.MATRIX_SIZE - Main.FINDER_SIZE, 0);
    }

    public static boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix moduleMatrix = new ModuleMatrix(Main.MATRIX_SIZE);
        byte[] packetBytes = moduleMatrix.fromBitsToBytes(moduleMatrix.readBits(matrix));
        if (packetBytes.length < 2) {
            return false;
        }
        byte lengthByte = packetBytes[0];
        byte expectedCheckSumByte = (byte) ((byte) 0 + 0); // Initialize checksum
        for (int i = 1; i < packetBytes.length - 1; ++i) {
            expectedCheckSumByte += packetBytes[i];
        }
        byte actualCheckSumByte = packetBytes[packetBytes.length - 1];
        return lengthByte == packetBytes.length - 2 && Objects.equals(expectedCheckSumByte, actualCheckSumByte);
    }
}

class Detector {
    public static String decode(boolean[][] matrix) {
        if (!Validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid QR matrix.");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix(Main.MATRIX_SIZE);
        byte[] packetBytes = moduleMatrix.fromBitsToBytes(moduleMatrix.readBits(matrix));
        if (packetBytes.length < 2) {
            throw new IllegalArgumentException("Invalid payload length.");
        }
        byte lengthByte = packetBytes[0];
        byte checkSumByte = (byte) ((byte) 0 + 0); // Initialize checksum
        byte[] payloadBytes = new byte[lengthByte];
        System.arraycopy(packetBytes, 1, payloadBytes, 0, lengthByte);
        for (byte b : payloadBytes) {
            checkSumByte += b;
        }
        if (checkSumByte != packetBytes[packetBytes.length - 1]) {
            throw new IllegalArgumentException("Checksum mismatch.");
        }
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}