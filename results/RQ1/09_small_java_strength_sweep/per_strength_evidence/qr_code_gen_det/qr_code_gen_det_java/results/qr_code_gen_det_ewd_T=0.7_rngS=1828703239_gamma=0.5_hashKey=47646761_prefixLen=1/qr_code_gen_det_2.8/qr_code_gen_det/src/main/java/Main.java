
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
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = checksum;
            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            int bitLength = packet.length * 8;
            boolean[] bits = new boolean[bitLength];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = ((packet[i] >> j) & 1) == 1;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; i += 8) {
                byte byteValue = 0;
                for (int j = 0; j < 8; j++) {
                    byteValue |= (bits[i + j] ? 1 : 0) << (7 - j);
                }
                bytes[i / 8] = byteValue;
            }
            return bytes;
        }

        private byte calculateChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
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

        void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    int topRightRow = i;
                    int topRightCol = SIZE - 7 + j;
                    int bottomLeftRow = SIZE - 7 + i;
                    int bottomLeftCol = j;

                    reserveCell(m, i, j);
                    reserveCell(m, topRightRow, topRightCol);
                    reserveCell(m, bottomLeftRow, bottomLeftCol);
                }
            }
            // Add quiet zone
            addQuietZones(m, 0, 0);
            addQuietZones(m, 0, SIZE - 7);
            addQuietZones(m, SIZE - 7, 0);
        }

        private void addQuietZones(boolean[][] m, int startRow, int startCol) {
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    int quietRow = startRow + i;
                    int quietCol = startCol + j;
                    if (quietRow >= 0 && quietRow < SIZE && quietCol >= 0 && quietCol < SIZE) {
                        if (!(i >= 0 && i < 7 && j >= 0 && j < 7)) {
                            m[quietRow][quietCol] = false;
                        }
                    }
                }
            }
        }

        private void reserveCell(boolean[][] m, int row, int col) {
            m[row][col] = true;
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, SIZE - 7);
            finderPattern.apply(m, SIZE - 7, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    int[] coordinate = {i, j};
                    if (!isReservedCell(coordinate, SIZE)) {
                        order.add(coordinate);
                    }
                }
            }
            return order;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflows capacity");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] coordinate = order.get(i);
                m[coordinate[0]][coordinate[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (bitCount > order.size()) {
                throw new IllegalArgumentException("Requested bits exceed available cells");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] coordinate = order.get(i);
                bits[i] = m[coordinate[0]][coordinate[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int[] coordinate, int size) {
            int x = coordinate[0];
            int y = coordinate[1];

            // Top left
            if ((x < 8 && y < 8) || // Finder pattern
                (x == 6 && (y == 6 || y == 8 || y == 9)) || // Quiet zones around finder
                (x == 5 && (y == 6 || y == 9)) ||
                (x == 4 && (y == 6 || y == 9)) ||
                (x == 3 && (y == 6 || y == 9)) ||
                (x == 2 && (y == 6 || y == 9)) ||
                (x == 1 && (y == 6 || y == 9)) ||
                (x == 0 && (y == 6 || y == 9)) ||
                (x == 6 && y == 5) || // Vertical quiet zone
                (x == 6 && y == 4) ||
                (x == 6 && y == 3) ||
                (x == 6 && y == 2) ||
                (x == 6 && y == 1) ||
                (x == 6 && y == 0)) {

                return true;
            }

            // Top right
            if ((x < 8 && y > size - 9 && y < size - 1) || // Finder pattern
                ((y == size - 6 || y == size - 8 || y == size - 9) && (x == 6 || x == 5 || x == 4 || x == 3 || x == 2 || x == 1 || x == 0)) || // Quiet zones around finder
                ((y == size - 5 || y == size - 9) && (x == 6))) {

                return true;
            }

            // Bottom left
            if ((x > size - 9 && y < 8) || // Finder pattern
                ((y == 6 || y == 5 || y == 4 || y == 3 || y == 2 || y == 1 || y == 0) && (x == size - 6 || x == size - 5 || x == size - 4 || x == size - 3 || x == size - 2)) || // Quiet zones around finder
                ((y == 6) && (x == size - 9))) {

                return true;
            }

            return false;
        }
    }

    static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            // Black 7x7 outer border
            for (int i = row; i < row + 7; i++) {
                for (int j = col; j < col + 7; j++) {
                    m[i][j] = true;
                }
            }
            // White 5x5 middle ring
            for (int i = row + 1; i < row + 6; i++) {
                for (int j = col + 1; j < col + 6; j++) {
                    m[i][j] = false;
                }
            }
            // Black 3x3 core
            for (int i = row + 2; i < row + 5; i++) {
                for (int j = col + 2; j < col + 5; j++) {
                    m[i][j] = true;
                }
            }
            // White center point
            m[row + 3][col + 3] = false;
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Black 7x7 outer border
            for (int i = row; i < row + 7; i++) {
                for (int j = col; j < col + 7; j++) {
                    if ((i == row || i == row + 6 || j == col || j == col + 6)) {
                        if (!m[i][j]) {
                            return false;
                        }
                    }
                }
            }
            // White 5x5 middle ring
            for (int i = row + 1; i < row + 6; i++) {
                for (int j = col + 1; j < col + 6; j++) {
                    if ((i == row + 1 || i == row + 5 || j == col + 1 || j == col + 5)) {
                        if (m[i][j]) {
                            return false;
                        }
                    }
                }
            }
            // Black 3x3 core
            for (int i = row + 2; i < row + 5; i++) {
                for (int j = col + 2; j < col + 5; j++) {
                    if ((i == row + 2 || i == row + 4 || j == col + 2 || j == col + 4)) {
                        if (!m[i][j]) {
                            return false;
                        }
                    }
                }
            }
            // White center point
            if (m[row + 3][col + 3]) {
                return false;
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietCells = new ArrayList<>();
            for (int i = row - 1; i <= row + 7; i++) {
                for (int j = col - 1; j <= col + 7; j++) {
                    if ((i >= row && i < row + 7) && (j >= col && j < col + 7)) {
                        continue; // Skip finder pattern itself
                    }
                    quietCells.add(new int[]{i, j});
                }
            }
            return quietCells;
        }
    }

    static class Renderer {
        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    sb.append(m[i][j] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            if (!(finderPattern.validate(m, 0, 0) &&
                  finderPattern.validate(m, 0, 14) &&
                  finderPattern.validate(m, 14, 0))) {
                return false;
            }
            // Ensure quiet zones are all white
            for (int[] quietCell : finderPattern.quietZoneCells(0, 0)) {
                int x = quietCell[0];
                int y = quietCell[1];
                if (x >= 0 && x < 21 && y >= 0 && y < 21 && m[x][y]) {
                    return false;
                }
            }
            for (int[] quietCell : finderPattern.quietZoneCells(0, 14)) {
                int x = quietCell[0];
                int y = quietCell[1];
                if (x >= 0 && x < 21 && y >= 0 && y < 21 && m[x][y]) {
                    return false;
                }
            }
            for (int[] quietCell : finderPattern.quietZoneCells(14, 0)) {
                int x = quietCell[0];
                int y = quietCell[1];
                if (x >= 0 && x < 21 && y >= 0 && y < 21 && m[x][y]) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixModule = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            boolean[] bits = matrixModule.readBits(m, 21 * 21 - 6 * 7 * 7 + 6 * 5);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                return false;
            }
            int expectedLength = bytes[0];
            int actualLength = bytes.length - 2;

            if (expectedLength != actualLength) {
                return false;
            }

            byte checksum = bytes[bytes.length - 1];
            byte calculatedChecksum = encoder.calculateChecksum(Arrays.copyOf(bytes, bytes.length - 1));

            return checksum == calculatedChecksum;
        }
    }

    static class Detector {
        String decode(boolean[][] m) {
            Validator validator = new Validator();
            BitEncoder encoder = new BitEncoder();
            ModuleMatrix matrixModule = new ModuleMatrix();

            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[] bits = matrixModule.readBits(m, 21 * 21 - 6 * 7 * 7 + 6 * 5);
            byte[] bytes = encoder.fromBitsToBytes(bits);

            if (bytes.length < 2) {
                throw new IllegalArgumentException("Invalid payload length");
            }
            int payloadLength = bytes[0];
            byte checksum = bytes[bytes.length - 1];

            byte[] payloadBytes = Arrays.copyOfRange(bytes, 1, 1 + payloadLength);
            byte calculatedChecksum = encoder.calculateChecksum(payloadBytes);

            if (checksum != calculatedChecksum) {
                throw new IllegalArgumentException("Invalid checksum");
            }

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}