import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_SIZE = 17; // 21*21 - finders and quiet zones - header and checksum

    public static boolean[][] encodeToMatrix(String payload) {
        if (payload.length() > PAYLOAD_MAX_SIZE) {
            throw new IllegalArgumentException("Payload exceeds maximum size");
        }

        byte[] utf8Bytes = new BitEncoder().utf8Bytes(payload);
        byte[] packet = new BitEncoder().buildPacket(utf8Bytes);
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
        if (!validate(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return new Detector().decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String asciiRepresentation = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }

    private static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum = (checksum + (b & 0xFF)) % 256;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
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
                        bytes[i] |= (1 << (7 - j));
                    }
                }
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                for (int j = 0; j < matrix[0].length; j++) {
                    row[j] = false;
                }
            }
            return matrix;
        }

        public void reserveFinderZones(boolean[][] m) {
            for (int row = 0; row <= 7; row++) {
                for (int col = 0; col <= 7; col++) {
                    if (!(row == 0 || row == 6 || col == 0 || col == 6)) {
                        m[row][col] = true; // Reserve quiet zones
                    }
                }
            }
            for (int row = 0; row <= 7; row++) {
                for (int col = 14; col <= 21; col++) {
                    if (!(row == 0 || row == 6 || col == 14 || col == 20)) {
                        m[row][col] = true; // Reserve quiet zones
                    }
                }
            }
            for (int row = 14; row <= 21; row++) {
                for (int col = 0; col <= 7; col++) {
                    if (!(row == 14 || row == 20 || col == 0 || col == 6)) {
                        m[row][col] = true; // Reserve quiet zones
                    }
                }
            }
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, 14);
            FinderPattern.apply(m, 14, 0);
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        coordinates.add(new int[]{row, col});
                    }
                }
            }
            return coordinates;
        }

        private boolean isReserved(int row, int col) {
            // Check if the position is part of finder or quiet zone
            if ((row >= 0 && row <= 6 && col >= 0 && col <= 6) ||
                (row >= 0 && row <= 6 && col >= 14 && col <= 20) ||
                (row >= 14 && row <= 20 && col >= 0 && col <= 6)) {
                return true;
            }
            // Quiet zones
            if ((row == 7 && col >= 0 && col <= 7) ||
                (row == 8 && col >= 0 && col <= 7) ||
                (row == 9 && col >= 0 && col <= 7) ||
                (row == 6 && col >= 0 && col <= 7) ||
                (row == 5 && col >= 0 && col <= 7) ||
                (row == 4 && col >= 0 && col <= 7) ||
                (row >= 0 && col == 7) ||
                (row >= 0 && col == 8) ||
                (row >= 0 && col == 9) ||
                (row >= 0 && col == 6) ||
                (row >= 0 && col == 5) ||
                (row >= 0 && col == 4) ||
                (row == 7 && col >= 14 && col <= 20) ||
                (row == 8 && col >= 14 && col <= 20) ||
                (row == 9 && col >= 14 && col <= 20) ||
                (row == 6 && col >= 14 && col <= 20) ||
                (row == 5 && col >= 14 && col <= 20) ||
                (row == 4 && col >= 14 && col <= 20) ||
                (row >= 0 && col == 14) ||
                (row >= 0 && col == 15) ||
                (row >= 0 && col == 16) ||
                (row >= 0 && col == 19) ||
                (row >= 0 && col == 20) ||
                (row >= 0 && col == 21) ||
                (row == 7 && col >= 0 && col <= 6) ||
                (row == 8 && col >= 0 && col <= 6) ||
                (row == 9 && col >= 0 && col <= 6) ||
                (row == 6 && col >= 0 && col <= 6) ||
                (row == 5 && col >= 0 && col <= 6) ||
                (row == 4 && col >= 0 && col <= 6) ||
                (row >= 14 && col == 0) ||
                (row >= 14 && col == 1) ||
                (row >= 14 && col == 2) ||
                (row >= 14 && col == 5) ||
                (row >= 14 && col == 6) ||
                (row >= 14 && col == 7) ||
                (row == 14 && col >= 0 && col <= 6) ||
                (row == 15 && col >= 0 && col <= 6) ||
                (row == 16 && col >= 0 && col <= 6) ||
                (row == 19 && col >= 0 && col <= 6) ||
                (row == 20 && col >= 0 && col <= 6) ||
                (row == 21 && col >= 0 && col <= 6)) {
                return true;
            }
            return false;
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; i++) {
                if (i < coordinates.size()) {
                    m[coordinates.get(i)[0]][coordinates.get(i)[1]] = bits[i];
                } else {
                    throw new IllegalArgumentException("Too many bits for the matrix");
                }
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                if (i < coordinates.size()) {
                    bits[i] = m[coordinates.get(i)[0]][coordinates.get(i)[1]];
                } else {
                    throw new IllegalArgumentException("Not enough bits in the matrix");
                }
            }
            return bits;
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            // 7x7 outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    m[r][c] = true;
                }
            }
            // 5x5 inner white ring
            for (int r = row + 1; r < row + 6; r++) {
                for (int c = col + 1; c < col + 6; c++) {
                    m[r][c] = false;
                }
            }
            // 3x3 black core
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    m[r][c] = true;
                }
            }
            // 1x1 white center
            m[row + 3][col + 3] = false;
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 pattern
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (!m[r][c] && !(r >= row + 1 && r <= row + 5 && c >= col + 1 && c <= col + 5)) {
                        return false;
                    }
                    if (m[r][c] && (r >= row + 2 && r <= row + 4 && c >= col + 2 && c <= col + 4) ||
                            (r != row + 3 || c != col + 3)) {
                        return false;
                    }
                }
            }
            // Validate white quiet zones
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m[0].length && !(r >= row && r <= row + 6 && c >= col && c <= col + 6) && m[r][c]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int r = row - 1; r <= row + 7; r++) {
                for (int c = col - 1; c <= col + 7; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE && !(r >= row && r <= row + 6 && c >= col && c <= col + 6)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }
    }

    private static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int row = 0; row < m.length; row++) {
                for (int col = 0; col < m[0].length; col++) {
                    sb.append(m[row][col] ? '#' : '.');
                }
                if (row < m.length - 1) {
                    sb.append('\n');
                }
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        private boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        private boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) &&
                   FinderPattern.validate(m, 0, 14) &&
                   FinderPattern.validate(m, 14, 0);
        }

        private boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> coordinates = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            if (coordinates.size() < 8) { // Minimum needed for header and checksum
                return false;
            }

            boolean[] headerAndChecksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                if (i < coordinates.size()) {
                    headerAndChecksumBits[i] = m[coordinates.get(i)[0]][coordinates.get(i)[1]];
                }
            }

            byte[] headerAndChecksumBytes = new BitEncoder().fromBitsToBytes(headerAndChecksumBits);
            int payloadLength = headerAndChecksumBytes[0] & 0xFF;
            if (payloadLength > PAYLOAD_MAX_SIZE) {
                return false;
            }

            boolean[] payloadBits = new boolean[payloadLength * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                if (i < coordinates.size() - 8) { // Subtract 8 to skip checksum
                    payloadBits[i] = m[coordinates.get(i + 8)[0]][coordinates.get(i + 8)[1]];
                }
            }

            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            int calculatedChecksum = 0;
            for (byte b : payloadBytes) {
                calculatedChecksum = (calculatedChecksum + (b & 0xFF)) % 256;
            }

            return headerAndChecksumBytes[1] == (calculatedChecksum & 0xFF);
        }
    }

    private static class Detector {
        public String decode(boolean[][] m) {
            List<int[]> coordinates = new ModuleMatrix().dataCellsOrder(MATRIX_SIZE);
            if (coordinates.size() < 8) { // Minimum needed for header and checksum
                throw new IllegalArgumentException("Matrix does not contain sufficient data");
            }

            boolean[] headerAndChecksumBits = new boolean[8];
            for (int i = 0; i < 8; i++) {
                if (i < coordinates.size()) {
                    headerAndChecksumBits[i] = m[coordinates.get(i)[0]][coordinates.get(i)[1]];
                }
            }

            byte[] headerAndChecksumBytes = new BitEncoder().fromBitsToBytes(headerAndChecksumBits);
            int payloadLength = headerAndChecksumBytes[0] & 0xFF;
            if (payloadLength > PAYLOAD_MAX_SIZE) {
                throw new IllegalArgumentException("Payload exceeds maximum size");
            }

            boolean[] payloadBits = new boolean[payloadLength * 8];
            for (int i = 0; i < payloadBits.length; i++) {
                if (i < coordinates.size() - 8) { // Subtract 8 to skip checksum
                    payloadBits[i] = m[coordinates.get(i + 8)[0]][coordinates.get(i + 8)[1]];
                }
            }

            byte[] payloadBytes = new BitEncoder().fromBitsToBytes(payloadBits);
            int calculatedChecksum = 0;
            for (byte b : payloadBytes) {
                calculatedChecksum = (calculatedChecksum + (b & 0xFF)) % 256;
            }

            if (headerAndChecksumBytes[1] != (calculatedChecksum & 0xFF)) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}