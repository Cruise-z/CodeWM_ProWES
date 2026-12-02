
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE = 1;

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = payload.getBytes(StandardCharsets.UTF_8);
        byte[] packet = buildPacket(payloadBytes);
        boolean[] bits = toBitsMSB(packet);
        boolean[][] matrix = newMatrix(MATRIX_SIZE);
        reserveFinderZones(matrix);
        placeFinderPatterns(matrix);
        writeBits(matrix, bits);
        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        return toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        return isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        return decode(matrix);
    }

    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    // Package-private class definitions follow below
    static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            if (payload.length > 249) {
                throw new IllegalArgumentException("Payload exceeds maximum allowable length.");
            }
            byte[] header = new byte[] { (byte) payload.length };
            try {
                MessageDigest md = MessageDigest.getInstance("MD5");
                byte[] checksumArray = md.digest(payload);
                byte checksum = checksumArray[0];
                byte[] packet = new byte[header.length + payload.length + 1];
                System.arraycopy(header, 0, packet, 0, header.length);
                System.arraycopy(payload, 0, packet, header.length, payload.length);
                packet[packet.length - 1] = checksum;
                return packet;
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException("Failed to create checksum.", e);
            }
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] bytes = new byte[bits.length / 8];
            for (int i = 0; i < bits.length / 8; i++) {
                for (int j = 7; j >= 0; j--) {
                    bytes[i] |= (bits[i * 8 + j] ? (1 << j) : 0);
                }
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] matrix) {
            for (int y = 0; y < FINDER_SIZE + QUIET_ZONE * 2; y++) {
                for (int x = 0; x < FINDER_SIZE + QUIET_ZONE * 2; x++) {
                    if (y < FINDER_SIZE + QUIET_ZONE || (x < FINDER_SIZE + QUIET_ZONE)) {
                        matrix[y][x] = false;
                    }
                    if (y < FINDER_SIZE + QUIET_ZONE || (x > MATRIX_SIZE - (FINDER_SIZE + QUIET_ZONE))) {
                        matrix[y][matrixSize - x - 1] = false;
                    }
                    if (y > MATRIX_SIZE - (FINDER_SIZE + QUIET_ZONE)) {
                        matrix[matrixSize - y - 1][x] = false;
                    }
                }
            }
        }

        static void placeFinderPatterns(boolean[][] matrix) {
            apply(matrix, FinderPattern.getTemplate(), 0, 0);
            apply(matrix, FinderPattern.getTemplate(), 0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE);
            apply(matrix, FinderPattern.getTemplate(), MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int y = 0; y < size; y++) {
                for (int x = 0; x < size; x++) {
                    // Avoid finder pattern and quiet zones
                    if (((x < FINDER_SIZE + QUIET_ZONE && y < FINDER_SIZE + QUIET_ZONE)) ||
                            ((x < FINDER_SIZE + QUIET_ZONE && y > MATRIX_SIZE - (FINDER_SIZE + QUIET_ZONE)) ||
                                    (x > MATRIX_SIZE - (FINDER_SIZE + QUIET_ZONE) && y < FINDER_SIZE + QUIET_ZONE)))){
                        continue;
                    }
                    coordinates.add(new int[]{x, y});
                }
            }
            return coordinates;
        }

        static void writeBits(boolean[][] matrix, boolean[] bits) {
            List<int[]> dataPositions = dataCellsOrder(matrixSize);
            for (int i = 0; i < bits.length; i++) {
                int x = dataPositions.get(i)[0];
                int y = dataPositions.get(i)[1];
                matrix[y][x] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] matrix, int bitCount) {
            List<int[]> dataPositions = dataCellsOrder(matrixSize);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int x = dataPositions.get(i)[0];
                int y = dataPositions.get(i)[1];
                bits[i] = matrix[y][x];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static void apply(boolean[][] matrix, boolean[][] template, int row, int col) {
            for (int y = 0; y < template.length; y++) {
                System.arraycopy(template[y], 0, matrix[row + y], col, template[y].length);
            }
        }

        static boolean[][] getTemplate() {
            boolean[][] template = new boolean[7][7];
            for (int y = 0; y < template.length; y++) {
                for (int x = 0; x < template[y].length; x++) {
                    // Black borders (outermost layer)
                    if (x < 1 || x > 5 || y < 1 || y > 5){
                        template[y][x] = true;
                    // White inner circle around the black edges
                    }else if (((x < 2 || x > 4)) || (y < 2 || y > 4)) {
                        template[y][x] = false;
                    // Black core square
                    }else{
                        template[y][x] = true;
                    // White point in center
                    }if(x == 3 && y == 3){
                        template[y][x] = false;
                    }
                }
            }
            return template;
        }

        static boolean validate(boolean[][] matrix, int row, int col) {
            for (int y = 0; y < FINDER_SIZE; y++) {
                for (int x = 0; x < FINDER_SIZE; x++) {
                    if (getTemplate()[y][x] != matrix[row + y][col + x]) {
                        return false;
                    }
                }
            }
            for (int y : quietZoneCells(row, col)) {
                for (int x : quietZoneCells(row + col, y)) {
                    if (x < 0 || y < 0 || x >= MATRIX_SIZE || y >= MATRIX_SIZE || matrix[y][x]) {
                        return false;
                    }
                }
            }
            return true;
        }

        static List<Integer> quietZoneCells(int row, int col) {
            List<Integer> coordinates = new ArrayList<>();
            for (int y = -QUIET_ZONE; y < FINDER_SIZE + QUIET_ZONE; y++) {
                for (int x = -QUIET_ZONE; x < FINDER_SIZE + QUIET_ZONE; x++) {
                    if (y < 0 || y >= FINDER_SIZE + QUIET_ZONE || x < 0 || x >= FINDER_SIZE + QUIET_ZONE) {
                        coordinates.add(y);
                        coordinates.add(x);
                    }
                }
            }
            return coordinates;
        }
    }

    static class Renderer {
        static String toAscii(boolean[][] matrix) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : matrix) {
                for (boolean val : row) {
                    sb.append(val ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static class Validator {
        static boolean isValid(boolean[][] matrix) {
            return checkDimensions(matrix) &&
                   checkFindersAndQuietZones(matrix) &&
                   checkHeaderAndChecksum(matrix);
        }

        static boolean checkDimensions(boolean[][] matrix) {
            return matrix.length == MATRIX_SIZE && matrix[0].length == MATRIX_SIZE;
        }

        static boolean checkFindersAndQuietZones(boolean[][] matrix) {
            for (int y : new int[]{0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE}) {
                for (int x : new int[]{0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE}) {
                    if (!FinderPattern.validate(matrix, y, x)) {
                        return false;
                    }
                }
            }
            for (int y : quietZoneCells(0, 0)) {
                for (int x : quietZoneCells(0 + y, y)) {
                    if (x < 0 || y < 0 || x >= MATRIX_SIZE || y >= MATRIX_SIZE || matrix[y][x]) {
                        return false;
                    }
                }
            }
            for (int y : quietZoneCells(0, MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE)) {
                for (int x : quietZoneCells(0 + y, y)) {
                    if (x < 0 || y < 0 || x >= MATRIX_SIZE || y >= MATRIX_SIZE || matrix[y][x]) {
                        return false;
                    }
                }
            }
            for (int y : quietZoneCells(MATRIX_SIZE - FINDER_SIZE - QUIET_ZONE, 0)) {
                for (int x : quietZoneCells(0 + y, y)) {
                    if (x < 0 || y < 0 || x >= MATRIX_SIZE || y >= MATRIX_SIZE || matrix[y][x]) {
                        return false;
                    }
                }
            }
            return true;
        }

        static boolean checkHeaderAndChecksum(boolean[][] matrix) {
            try {
                boolean[] headerAndBits = ModuleMatrix.readBits(matrix, (MATRIX_SIZE - ((FINDER_SIZE + QUIET_ZONE) * 3)) * (MATRIX_SIZE - ((FINDER_SIZE + QUIET_ZONE))));
                byte[] headerAndChecksumArr = BitEncoder.fromBitsToBytes(headerAndBits);
                byte header = headerAndChecksumArr[0];
                byte[] payloadBytes = new byte[header];
                System.arraycopy(headerAndChecksumArr, 1, payloadBytes, 0, header);
                byte[] expectedChecksumArr = new byte[] { headerAndChecksumArr[header + 1] };
                byte[] calculatedChecksumArr = new byte[] {calculateChecksum(payloadBytes)};
                return MessageDigest.isEqual(calculatedChecksumArr, expectedChecksumArr);
            } catch (RuntimeException e) {
                return false;
            }
        }

        static byte calculateChecksum(byte[] payloadBytes) {
            try {
                MessageDigest md = MessageDigest.getInstance("MD5");
                byte[] checksumArray = md.digest(payloadBytes);
                return checksumArray[0];
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException("Failed to create checksum.", e);
            }
        }
    }

    static class Detector {
        static String decode(boolean[][] matrix) {
            try {
                if (!Validator.isValid(matrix)) {
                    throw new IllegalArgumentException("Invalid QR code matrix");
                }

                // Read data excluding finders and reserved quiet zones
                boolean[] headerAndBits = ModuleMatrix.readBits(matrix, (MATRIX_SIZE - ((FINDER_SIZE + QUIET_ZONE) * 3)) * (MATRIX_SIZE - ((FINDER_SIZE + QUIET_ZONE))));
                byte[] headerAndChecksumArr = BitEncoder.fromBitsToBytes(headerAndBits);
                byte header = headerAndChecksumArr[0];

                // Extract header bytes to know how many bytes to grab next for the message payload
                byte[] payloadBytes = new byte[header];
                System.arraycopy(headerAndChecksumArr, 1, payloadBytes, 0, header);
                // Verify payload integrity against expected vs provided payload
                byte[] expectedChecksumArr = new byte[] { headerAndChecksumArr[header + 1] };
                byte[] calculatedChecksumArr = new byte[] { Validator.calculateChecksum(payloadBytes)};
                if(!MessageDigest.isEqual(calculatedChecksumArr,expectedChecksumArr)){
                    throw new IllegalArgumentException("Invalid QR code matrix checksum mismatch");
                }

                // Decode and return payload
                return new String(payloadBytes, StandardCharsets.UTF_8);
            } catch (RuntimeException e) {
                throw new IllegalArgumentException("Failed to decode QR code matrix");
            }
        }
    }
}