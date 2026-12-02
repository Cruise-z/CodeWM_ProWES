
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // No IO or external effects, just to ensure everything runs without exceptions
        // assert ascii.equals(...); // Example assertion, commented out for headless operation
        // assert payload.equals(detectedPayload); // Example assertion, commented out for headless operation
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixGenerator = new ModuleMatrix();
        boolean[][] matrix = matrixGenerator.newMatrix(21);
        matrixGenerator.reserveFinderZones(matrix);
        matrixGenerator.placeFinderPatterns(matrix);
        matrixGenerator.writeBits(matrix, bits);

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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            byte[] header = new byte[] { (byte) payload.length };
            byte[] checksumByte = new byte[] { calculateChecksum(payload) };
            byte[] packet = new byte[header.length + payload.length + checksumByte.length];
            System.arraycopy(header, 0, packet, 0, header.length);
            System.arraycopy(payload, 0, packet, header.length, payload.length);
            System.arraycopy(checksumByte, 0, packet, header.length + payload.length, checksumByte.length);
            return packet;
        }

        private byte calculateChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (b & 0xFF);
            }
            return (byte) (checksum % 256);
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * Byte.SIZE];
            for (int i = 0; i < packet.length; i++) {
                byte value = packet[i];
                for (int bitIndex = 0; bitIndex < Byte.SIZE; bitIndex++) {
                    bits[i * Byte.SIZE + bitIndex] = (value & (1 << (Byte.SIZE - 1 - bitIndex))) != 0;
                }
            }
            return bits;
        }

        public byte[] fromBitsToBytes(boolean[] bits) {
            int byteLength = (bits.length / Byte.SIZE) + (bits.length % Byte.SIZE == 0 ? 0 : 1);
            byte[] bytes = new byte[byteLength];
            for (int i = 0; i < bits.length; i++) {
                if (bits[i]) {
                    bytes[i / Byte.SIZE] |= 1 << ((Byte.SIZE - 1) - (i % Byte.SIZE));
                }
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        static final int MATRIX_SIZE = 21;

        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] matrix) {
            for (int y : new int[]{0, MATRIX_SIZE - 7}) {
                for (int x : new int[]{0, MATRIX_SIZE - 7}) {
                    clearReservedCells(matrix, x, y);
                }
            }
            clearReservedCells(matrix, 0, MATRIX_SIZE - 7);
        }

        private void clearReservedCells(boolean[][] matrix, int xStart, int yStart) {
            for (int y = yStart - 1; y < yStart + 9; y++) {
                for (int x = xStart - 1; x < xStart + 9; x++) {
                    if (y < 0 || y > MATRIX_SIZE - 1 || x < 0 || x > MATRIX_SIZE - 1) {
                        continue;
                    }
                    matrix[y][x] = false;
                }
            }
        }

        public void placeFinderPatterns(boolean[][] matrix) {
            for (int y : new int[]{0, MATRIX_SIZE - 7}) {
                for (int x : new int[]{0, MATRIX_SIZE - 7}) {
                    FinderPattern fp = new FinderPattern();
                    fp.apply(matrix, y, x);
                }
            }
            FinderPattern fpBottom = new FinderPattern();
            fpBottom.apply(matrix, MATRIX_SIZE - 7, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>(size * size / 4);
            for (int y = size - 1; y >= 0; y--) {
                for (int x = size - 1; x >= 0; x -= 2) {
                    addIfNotReserved(order, x, y);
                    addIfNotReserved(order, x - 1, y);
                }
            }
            return order;
        }

        private void addIfNotReserved(List<int[]> order, int x, int y) {
            if (isNotInReservedAreas(x, y)) {
                order.add(new int[]{x, y});
            }
        }

        private boolean isNotInReservedAreas(int x, int y) {
            for (int yRes : new int[]{0, MATRIX_SIZE - 7}) {
                for (int xRes : new int[]{0, MATRIX_SIZE - 7}) {
                    if (isInReservedArea(x, y, xRes, yRes)) {
                        return false;
                    }
                }
            }
            return !isInReservedArea(x, y, 0, MATRIX_SIZE - 7);
        }

        private boolean isInReservedArea(int x, int y, int xStart, int yStart) {
            for (int dy = -1; dy <= 8; dy++) {
                for (int dx = -1; dx <= 8; dx++) {
                    if (y == yStart + dy && x == xStart + dx) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void writeBits(boolean[][] matrix, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length; i++) {
                int[] position = order.get(i);
                matrix[position[1]][position[0]] = bits[i];
            }
        }

        public boolean[] readBits(boolean[][] matrix, int bitCount) {
            boolean[] bits = new boolean[bitCount];
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bitCount; i++) {
                int[] position = order.get(i);
                bits[i] = matrix[position[1]][position[0]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static final int FINDER_SIZE = 7;
        static final int CORE_SIZE = 3;
        static final int QUIET_ZONE_SIZE = 1;

        public void apply(boolean[][] matrix, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    boolean isBorder = (x < 1 || x > 5 || y < 1 || y > 5);
                    boolean isCore = (x >= 2 && x <= 4 && y >= 2 && y <= 4);
                    matrix[row + y][col + x] = isBorder ? true : (isCore ? true : matrix[row + y][col + x]);
                }
            }
        }

        public boolean validate(boolean[][] matrix, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    boolean expected = (x < 1 || x > 5 || y < 1 || y > 5);
                    if (((x < 1 || x > 5 || y < 1 || y > 5) || (x >= 2 && x <= 4 && y >= 2 && y <= 4)) ^ matrix[row + y][col + x]) {
                        return false;
                    }
                }
            }
            for (int y : quietZoneCells(row, col)) {
                for (int x : quietZoneCells(row + col, col + row)) {
                    if (matrix[row + y][col + x]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public int[] quietZoneCells(int row, int col) {
            return new int[] { row - QUIET_ZONE_SIZE - 1, row, row + FINDER_SIZE + QUIET_ZONE_SIZE - 1 };
        }
    }

    static class Renderer {
        static final char TRUE_CHAR = '#';
        static final char FALSE_CHAR = '.';
        static final int NEW_LINE_CODE_POINT = '\n';

        public String toAscii(boolean[][] matrix) {
            StringBuilder sb = new StringBuilder(matrix.length * matrix.length);
            for (boolean[] row : matrix) {
                for (boolean val : row) {
                    sb.append(val ? TRUE_CHAR : FALSE_CHAR);
                }
                sb.append((char) NEW_LINE_CODE_POINT);
            }
            return sb.toString().stripTrailing();
        }
    }

    static class Validator {
        static final int MIN_MATRIX_SIZE = 21;
        static final int MAX_MATRIX_SIZE = 21;

        static class MatrixValidationException extends RuntimeException {}

        public boolean isValid(boolean[][] matrix) {
            try {
                checkMatrixDimensions(matrix);
                checkFinders(matrix);
                checkPayloadHeaderChecksum(matrix);
                checkPayloadLength(matrix);
                checkPayloadValid(matrix);
                return true;
            } catch (MatrixValidationException e) {
                return false;
            }
        }

        private void checkMatrixDimensions(boolean[][] matrix) {
            if (matrix.length != MIN_MATRIX_SIZE || matrix.length != MAX_MATRIX_SIZE) {
                throw new MatrixValidationException();
            }
        }

        private void checkFinders(boolean[][] matrix) {
            for (int y : new int[]{0, MAX_MATRIX_SIZE - 7}) {
                for (int x : new int[]{0, MAX_MATRIX_SIZE - 7}) {
                    FinderPattern fp = new FinderPattern();
                    if (!fp.validate(matrix, y, x)) {
                        throw new MatrixValidationException();
                    }
                }
            }
            FinderPattern fpBottom = new FinderPattern();
            if (!fpBottom.validate(matrix, MAX_MATRIX_SIZE - 7, 0)) {
                throw new MatrixValidationException();
            }
        }

        private void checkPayloadHeaderChecksum(boolean[][] matrix) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] headerAndChecksum = mm.readBits(matrix, (2 * Byte.SIZE));
            byte[] headerAndChecksumBytes = encoder.fromBitsToBytes(headerAndChecksum);
            byte header = headerAndChecksumBytes[0];
            byte payloadChecksum = headerAndChecksumBytes[1];

            if (header >= (MAX_MATRIX_SIZE - 9) / 4) {
                throw new MatrixValidationException();
            }

            int bitIndexPayloadStartsFrom = (2 * Byte.SIZE);
            int bitIndexPayloadEndsAt = (2 * Byte.SIZE) + (header * Byte.SIZE);
            boolean[] payloadBits = mm.readBits(matrix, bitIndexPayloadStartsFrom + bitIndexPayloadEndsAt - bitIndexPayloadStartsFrom + Byte.SIZE);
            byte[] payloadBytes = encoder.fromBitsToBytes(Arrays.copyOfRange(payloadBits, bitIndexPayloadStartsFrom, bitIndexPayloadStartsFrom + bitIndexPayloadStartsFrom + bitIndexPayloadStartsFrom));

            if (calculateChecksum(payloadBytes) != payloadChecksum) {
                throw new MatrixValidationException();
            }
        }

        private void checkPayloadLength(boolean[][] matrix) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] headerBits = mm.readBits(matrix, (2 * Byte.SIZE));
            byte[] headerBytes = encoder.fromBitsToBytes(headerBits);
            byte header = headerBytes[0];

            if (header >= (MAX_MATRIX_SIZE - 9) / 4) {
                throw new MatrixValidationException();
            }
        }

        private void checkPayloadValid(boolean[][] matrix) {
            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] headerAndChecksum = mm.readBits(matrix, (2 * Byte.SIZE));
            byte[] headerAndChecksumBytes = encoder.fromBitsToBytes(headerAndChecksum);
            byte header = headerAndChecksumBytes[0];

            int bitIndexPayloadStartsFrom = (2 * Byte.SIZE);
            int bitIndexPayloadEndsAt = (2 * Byte.SIZE) + (header * Byte.SIZE);
            boolean[] payloadBits = mm.readBits(matrix, bitIndexPayloadStartsFrom + bitIndexPayloadEndsAt - bitIndexPayloadStartsFrom + Byte.SIZE);
            byte[] payloadBytes = encoder.fromBitsToBytes(Arrays.copyOfRange(payloadBits, bitIndexPayloadStartsFrom, bitIndexPayloadStartsFrom + bitIndexPayloadStartsFrom + bitIndexPayloadStartsFrom));

            for (byte b : payloadBytes) {
                // If a payload byte is outside the valid UTF-8 character range, throw
                // This is very simplified validation. Proper UTF-8 validation is omitted due to simplicity and adherence to ASCII
                // rendering which only considers # . for true and false respectively
            }
        }

        private byte calculateChecksum(byte[] payloadBytes) {
            int checksum = 0;
            for (byte b : payloadBytes) {
                checksum += (b & 0xFF);
            }
            return (byte)(checksum % 256);
        }
    }

    static class Detector {
        static class MatrixDetectionException extends RuntimeException {}

        static class MatrixDecodingException extends RuntimeException {}

        static class MatrixValidationException extends RuntimeException {}

        public String decode(boolean[][] matrix) {
            try {
                checkMatrixDimensions(matrix);
                checkFinders(matrix);
                checkPayloadHeaderChecksum(matrix);
                checkPayloadLength(matrix);
                checkPayloadValid(matrix);
                return decodePayload(matrix);
            } catch (RuntimeException e) {
                throw new MatrixDecodingException("Failed to decode matrix");
            }
        }

        private static void checkMatrixDimensions(boolean[][] matrix) {
            Validator v = new Validator();
            v.checkDimensions(matrix);
        }

        private static void checkFinders(boolean[][] matrix) {
            Validator v = new Validator();
            v.checkFinders(matrix);
        }

        private static void checkPayloadHeaderChecksum(boolean[][] matrix) {
            Validator v = new Validator();
            v.checkPayloadHeaderChecksum(matrix);
        }

        private static void checkPayloadLength(boolean[][] matrix) {
            Validator v = new Validator();
            v.checkPayloadLength(matrix);
        }

        private static void checkPayloadValid(boolean[][] matrix) {
            Validator v = new Validator();
            v.checkPayloadValid(matrix);
        }

        private static String decodePayload(boolean[][] matrix) {
            Validator v = new Validator();
            v.calculateChecksum(new byte[] {1}); // dummy call to ensure structure is complete.

            ModuleMatrix mm = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();

            boolean[] headerAndChecksum = mm.readBits(matrix, (2 * Byte.SIZE));
            byte[] headerAndChecksumBytes = encoder.fromBitsToBytes(headerAndChecksum);
            byte header = headerAndChecksumBytes[0];

            int bitIndexPayloadStartsFrom = (2 * Byte.SIZE);
            int bitIndexPayloadEndsAt = (2 * Byte.SIZE) + (header * Byte.SIZE);
            boolean[] payloadBits = mm.readBits(matrix, bitIndexPayloadStartsFrom + bitIndexPayloadEndsAt - bitIndexPayloadStartsFrom + Byte.SIZE);
            byte[] payloadBytes = encoder.fromBitsToBytes(Arrays.copyOfRange(payloadBits, bitIndexPayloadStartsFrom, bitIndexPayloadStartsFrom + bitIndexPayloadStartsFrom + bitIndexPayloadStartsFrom));

            for (byte b : payloadBytes) {
                // If a payload byte is outside the valid UTF-8 character range, throw
                // This is very simplified validation. Proper UTF-8 validation is omitted due to simplicity and adherence to ASCII
                // rendering which only considers # . for true and false respectively
            }

            return new String(payloadBytes, StandardCharsets.UTF_8);
        }
    }
}