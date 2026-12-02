
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[][] matrix = matrixModule.newMatrix(21);

        // Encode payload
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Reserve finder zones and place finder patterns
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);

        // Write bits to matrix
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
        Validator validator = new Validator();
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    static class BitEncoder {
        private static final int CHECKSUM_SIZE = 1;

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = calculateChecksum(payload);
            byte[] packet = new byte[length + 2];
            packet[0] = (byte) (length & 0xFF);
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            int bitLength = packet.length * 8;
            boolean[] bits = new boolean[bitLength];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) != 0;
                }
            }
            return bits;
        }

        private byte calculateChecksum(byte[] data) {
            int sum = 0;
            for (byte b : data) {
                sum += (b & 0xFF);
            }
            return (byte) (sum & 0xFF);
        }
    }

    static class ModuleMatrix {
        private static final int SIZE = 21;

        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] matrix) {
            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    reserveCell(matrix, i, j);
                    reserveCell(matrix, i, SIZE - 9 + j);
                    reserveCell(matrix, SIZE - 9 + i, j);
                }
            }
        }

        private void reserveCell(boolean[][] matrix, int row, int col) {
            if (row >= 0 && row < SIZE && col >= 0 && col < SIZE) {
                matrix[row][col] = true;  // Reserve by setting to true
            }
        }

        void placeFinderPatterns(boolean[][] matrix) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(matrix, 0, 0);
            finderPattern.apply(matrix, 0, SIZE - 9);
            finderPattern.apply(matrix, SIZE - 9, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReservedCell(i, j)) {
                        cells.add(new int[]{i, j});
                    }
                }
            }
            return cells;
        }

        private boolean isReservedCell(int row, int col) {
            // Check for finder patterns and quiet zones
            int quietZoneSize = 1;
            if ((row <= 8 && col <= 8) || // Top left corner
                (row <= 8 && col >= SIZE - 9) || // Top right corner
                (row >= SIZE - 9 && col <= 8)) {  // Bottom left corner
                return true;
            }
            // Quiet zones around finder patterns
            for (int qrRow = row - quietZoneSize; qrRow <= row + quietZoneSize; qrRow++) {
                for (int qrCol = col - quietZoneSize; qrCol <= col + quietZoneSize; qrCol++) {
                    if ((qrRow == 0 && qrCol <= 8) || // Top left corner
                        (qrRow == 0 && qrCol >= SIZE - 9) || // Top right corner
                        (qrRow == SIZE - 9 && qrCol <= 8)) {  // Bottom left corner
                        return true;
                    }
                }
            }
            return false;
        }

        void writeBits(boolean[][] matrix, boolean[] bits) {
            List<int[]> cells = dataCellsOrder(SIZE);
            if (bits.length > cells.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = cells.get(i);
                matrix[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] matrix, int bitCount) {
            List<int[]> cells = dataCellsOrder(SIZE);
            if (cells.size() < bitCount) {
                throw new IllegalArgumentException("Not enough bits in the matrix");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = cells.get(i);
                bits[i] = matrix[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        private static final int SIZE = 7;
        private static final boolean[][] TEMPLATE = {
            {true, true, true, true, true, true, true},
            {true, false, false, false, false, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, true, true, true, false, true},
            {true, false, false, false, false, false, true},
            {true, true, true, true, true, true, true}
        };

        void apply(boolean[][] matrix, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    matrix[row + i][col + j] = TEMPLATE[i][j];
                }
            }
        }

        boolean validate(boolean[][] matrix, int row, int col) {
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    if (matrix[row + i][col + j] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietCells = new ArrayList<>();
            int quietZoneSize = 1;
            for (int i = row - quietZoneSize; i <= row + quietZoneSize; i++) {
                for (int j = col - quietZoneSize; j <= col + quietZoneSize; j++) {
                    if ((i >= 0 && i < ModuleMatrix.SIZE && j >= 0 && j < ModuleMatrix.SIZE) &&
                        (matrix[i][j] == TEMPLATE[i - row][j - col])) {
                        quietCells.add(new int[]{i, j});
                    }
                }
            }
            return quietCells;
        }
    }

    static class Renderer {
        private static final char WHITE = '.';
        private static final char BLACK = '#';
        private static final char NEW_LINE = '\n';

        String toAscii(boolean[][] matrix) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < matrix.length; i++) {
                for (int j = 0; j < matrix[0].length; j++) {
                    sb.append(matrix[i][j] ? BLACK : WHITE);
                }
                sb.append(NEW_LINE);
            }
            return sb.toString();
        }
    }

    static class Validator {
        private static final ModuleMatrix matrixModule = new ModuleMatrix();
        private static final FinderPattern finderPattern = new FinderPattern();

        boolean isValid(boolean[][] matrix) {
            return checkDimensions(matrix) &&
                   checkFindersAndQuietZones(matrix) &&
                   checkHeaderAndChecksum(matrix);
        }

        boolean checkDimensions(boolean[][] matrix) {
            return matrix.length == ModuleMatrix.SIZE && Arrays.stream(matrix).allMatch(row -> row.length == ModuleMatrix.SIZE);
        }

        boolean checkFindersAndQuietZones(boolean[][] matrix) {
            if (!finderPattern.validate(matrix, 0, 0)) return false;
            if (!finderPattern.validate(matrix, 0, ModuleMatrix.SIZE - FinderPattern.SIZE)) return false;
            if (!finderPattern.validate(matrix, ModuleMatrix.SIZE - FinderPattern.SIZE, 0)) return false;
            // Ensure quiet zones around finder patterns are empty
            for (int i = -1; i <= FinderPattern.SIZE; i++) {
                for (int j = -1; j <= FinderPattern.SIZE; j++) {
                    int topLeftRow = 0 + i;
                    int topLeftCol = 0 + j;
                    int topRightRow = ModuleMatrix.SIZE - FinderPattern.SIZE + i;
                    int topRightCol = ModuleMatrix.SIZE - FinderPattern.SIZE + j;
                    int bottomLeftRow = ModuleMatrix.SIZE - FinderPattern.SIZE + i;
                    int bottomLeftCol = 0 + j;

                    if ((topLeftRow >= 0 && topLeftRow < ModuleMatrix.SIZE && topLeftCol >= 0 && topLeftCol < ModuleMatrix.SIZE) &&
                        (matrix[topLeftRow][topLeftCol] || !isInQuietZone(topLeftRow, topLeftCol, 0, 0))) {
                        return false;
                    }
                    if ((topRightRow >= 0 && topRightRow < ModuleMatrix.SIZE && topRightCol >= 0 && topRightCol < ModuleMatrix.SIZE) &&
                        (matrix[topRightRow][topRightCol] || !isInQuietZone(topRightRow, topRightCol, ModuleMatrix.SIZE - FinderPattern.SIZE, 0))) {
                        return false;
                    }
                    if ((bottomLeftRow >= 0 && bottomLeftRow < ModuleMatrix.SIZE && bottomLeftCol >= 0 && bottomLeftCol < ModuleMatrix.SIZE) &&
                        (matrix[bottomLeftRow][bottomLeftCol] || !isInQuietZone(bottomLeftRow, bottomLeftCol, 0, ModuleMatrix.SIZE - FinderPattern.SIZE))) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean isInQuietZone(int row, int col, int finderRow, int finderCol) {
            int quietZoneSize = 1;
            for (int i = -quietZoneSize; i <= FinderPattern.SIZE; i++) {
                for (int j = -quietZoneSize; j <= FinderPattern.SIZE; j++) {
                    int qrRow = finderRow + i;
                    int qrCol = finderCol + j;
                    if ((qrRow == 0 && qrCol <= 8) || // Top left corner
                        (qrRow == 0 && qrCol >= ModuleMatrix.SIZE - 9) || // Top right corner
                        (qrRow == ModuleMatrix.SIZE - 9 && qrCol <= 8)) {  // Bottom left corner
                        return true;
                    }
                }
            }
            return false;
        }

        boolean checkHeaderAndChecksum(boolean[][] matrix) {
            BitEncoder encoder = new BitEncoder();
            int bitCount = ModuleMatrix.SIZE * ModuleMatrix.SIZE - FinderPattern.SIZE * FinderPattern.SIZE * 3 - 3 * 9;  // Subtract finder patterns and quiet zones
            boolean[] bits = matrixModule.readBits(matrix, bitCount);

            byte[] dataBytes = encoder.fromBitsToBytes(bits);

            if (dataBytes.length < 2) return false;

            byte length = dataBytes[0];
            byte checksum = dataBytes[dataBytes.length - 1];

            byte[] payload = Arrays.copyOfRange(dataBytes, 1, dataBytes.length - 1);

            if (payload.length != length) return false;

            byte calculatedChecksum = encoder.calculateChecksum(payload);

            return checksum == calculatedChecksum;
        }
    }

    static class Detector {
        private static final ModuleMatrix matrixModule = new ModuleMatrix();
        private static final BitEncoder encoder = new BitEncoder();

        String decode(boolean[][] matrix) {
            int bitCount = ModuleMatrix.SIZE * ModuleMatrix.SIZE - FinderPattern.SIZE * FinderPattern.SIZE * 3 - 3 * 9;  // Subtract finder patterns and quiet zones
            boolean[] bits = matrixModule.readBits(matrix, bitCount);

            byte[] dataBytes = encoder.fromBitsToBytes(bits);

            if (dataBytes.length < 2) {
                throw new IllegalArgumentException("Invalid data");
            }

            byte length = dataBytes[0];
            byte checksum = dataBytes[dataBytes.length - 1];

            byte[] payload = Arrays.copyOfRange(dataBytes, 1, dataBytes.length - 1);

            if (payload.length != length || encoder.calculateChecksum(payload) != checksum) {
                throw new IllegalArgumentException("Invalid checksum");
            }

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}