
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[][] matrix = matrixModule.newMatrix(21);

        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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
            String fixturePayload = "HELLO";
            boolean[][] matrix = encodeToMatrix(fixturePayload);
            renderAscii(matrix);
            validate(matrix);
            detectPayload(matrix);
        } catch (IllegalArgumentException e) {
            // Handle exception according to project requirements
        }
    }

    static class BitEncoder {
        private static final int HEADER_LENGTH_SIZE = 1;
        private static final int CHECKSUM_SIZE = 1;

        byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            byte[] lengthHeader = new byte[]{(byte) payload.length};
            byte checksum = computeChecksum(payload);
            byte[] checksumBytes = new byte[]{checksum};

            byte[] packet = new byte[HEADER_LENGTH_SIZE + payload.length + CHECKSUM_SIZE];
            System.arraycopy(lengthHeader, 0, packet, 0, HEADER_LENGTH_SIZE);
            System.arraycopy(payload, 0, packet, HEADER_LENGTH_SIZE, payload.length);
            System.arraycopy(checksumBytes, 0, packet, HEADER_LENGTH_SIZE + payload.length, CHECKSUM_SIZE);

            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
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
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b |= (bits[i + j] ? 1 : 0) << (7 - j);
                }
                bytes[i / 8] = b;
            }
            return bytes;
        }

        private byte computeChecksum(byte[] payload) {
            int sum = 0;
            for (byte b : payload) {
                sum += b & 0xFF;
            }
            return (byte) (sum % 256);
        }
    }

    static class ModuleMatrix {
        private static final int SIZE = 21;
        private static final int[][] FINDER_PATTERN_POSITIONS = {{0, 0}, {0, 14}, {14, 0}};

        boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                Arrays.fill(row, false);
            }
            return matrix;
        }

        void reserveFinderZones(boolean[][] m) {
            for (int[] pos : FINDER_PATTERN_POSITIONS) {
                for (int i = pos[0] - 1; i <= pos[0] + 7; i++) {
                    for (int j = pos[1] - 1; j <= pos[1] + 7; j++) {
                        if (i >= 0 && i < SIZE && j >= 0 && j < SIZE) {
                            m[i][j] = true; // Reserve the cell
                        }
                    }
                }
            }
        }

        void placeFinderPatterns(boolean[][] m) {
            for (int[] pos : FINDER_PATTERN_POSITIONS) {
                applyFinderPattern(m, pos[0], pos[1]);
            }
        }

        void applyFinderPattern(boolean[][] m, int row, int col) {
            for (int i = row; i < row + 7; i++) {
                for (int j = col; j < col + 7; j++) {
                    int relativeRow = i - row;
                    int relativeCol = j - col;
                    if ((relativeRow == 0 || relativeRow == 6) || (relativeCol == 0 || relativeCol == 6)) {
                        m[i][j] = true;
                    } else if ((relativeRow == 1 || relativeRow == 5) || (relativeCol == 1 || relativeCol == 5)) {
                        m[i][j] = false;
                    } else if ((relativeRow == 2 || relativeRow == 4) || (relativeCol == 2 || relativeCol == 4)) {
                        m[i][j] = true;
                    } else if ((relativeRow == 3) && (relativeCol == 3)) {
                        m[i][j] = false;
                    }
                }
            }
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

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Payload too large for matrix");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(SIZE);
            if (order.size() < bitCount) {
                throw new IllegalArgumentException("Invalid bit count requested");
            }
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private boolean isReservedCell(int row, int col) {
            for (int[] pos : FINDER_PATTERN_POSITIONS) {
                int x = pos[0];
                int y = pos[1];
                if ((row >= x - 1 && row <= x + 7) && (col >= y - 1 && col <= y + 7)) {
                    return true;
                }
            }
            return false;
        }
    }

    static class FinderPattern {
        private static final int SIZE = 7;
        private static final int QUIET_ZONE_SIZE = 1;

        void apply(boolean[][] m, int row, int col) {
            // Apply the finder pattern template
            for (int i = row; i < row + SIZE; i++) {
                for (int j = col; j < col + SIZE; j++) {
                    int relativeRow = i - row;
                    int relativeCol = j - col;
                    if ((relativeRow == 0 || relativeRow == 6) || (relativeCol == 0 || relativeCol == 6)) {
                        m[i][j] = true;
                    } else if ((relativeRow == 1 || relativeRow == 5) || (relativeCol == 1 || relativeCol == 5)) {
                        m[i][j] = false;
                    } else if ((relativeRow == 2 || relativeRow == 4) || (relativeCol == 2 || relativeCol == 4)) {
                        m[i][j] = true;
                    } else if ((relativeRow == 3) && (relativeCol == 3)) {
                        m[i][j] = false;
                    }
                }
            }
            // Apply the quiet zone
            for (int i = row - QUIET_ZONE_SIZE; i <= row + SIZE + QUIET_ZONE_SIZE; i++) {
                for (int j = col - QUIET_ZONE_SIZE; j <= col + SIZE + QUIET_ZONE_SIZE; j++) {
                    if ((i >= 0 && i < 21 && j >= 0 && j < 21) && (Math.abs(i - row) > 6 || Math.abs(j - col) > 6)) {
                        m[i][j] = false;
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            // Validate the finder pattern template
            for (int i = row; i < row + SIZE; i++) {
                for (int j = col; j < col + SIZE; j++) {
                    int relativeRow = i - row;
                    int relativeCol = j - col;
                    boolean expected;
                    if ((relativeRow == 0 || relativeRow == 6) || (relativeCol == 0 || relativeCol == 6)) {
                        expected = true;
                    } else if ((relativeRow == 1 || relativeRow == 5) || (relativeCol == 1 || relativeCol == 5)) {
                        expected = false;
                    } else if ((relativeRow == 2 || relativeRow == 4) || (relativeCol == 2 || relativeCol == 4)) {
                        expected = true;
                    } else if ((relativeRow == 3) && (relativeCol == 3)) {
                        expected = false;
                    } else {
                        continue;
                    }
                    if (m[i][j] != expected) {
                        return false;
                    }
                }
            }
            // Validate the quiet zone
            for (int i = row - QUIET_ZONE_SIZE; i <= row + SIZE + QUIET_ZONE_SIZE; i++) {
                for (int j = col - QUIET_ZONE_SIZE; j <= col + SIZE + QUIET_ZONE_SIZE; j++) {
                    if ((i >= 0 && i < 21 && j >= 0 && j < 21) && (Math.abs(i - row) > 6 || Math.abs(j - col) > 6)) {
                        if (m[i][j]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZoneCells = new ArrayList<>();
            for (int i = row - QUIET_ZONE_SIZE; i <= row + SIZE + QUIET_ZONE_SIZE; i++) {
                for (int j = col - QUIET_ZONE_SIZE; j <= col + SIZE + QUIET_ZONE_SIZE; j++) {
                    if ((i >= 0 && i < 21 && j >= 0 && j < 21) && (Math.abs(i - row) > 6 || Math.abs(j - col) > 6)) {
                        quietZoneCells.add(new int[]{i, j});
                    }
                }
            }
            return quietZoneCells;
        }
    }

    static class Renderer {
        private static final char BLACK_CHAR = '#';
        private static final char WHITE_CHAR = '.';
        private static final String NEW_LINE = "\n";

        String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? BLACK_CHAR : WHITE_CHAR);
                }
                sb.append(NEW_LINE);
            }
            return sb.toString();
        }
    }

    static class Validator {
        private static final int SIZE = 21;

        boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                    && checkFindersAndQuietZones(m)
                    && checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            if (m.length != SIZE) {
                return false;
            }
            for (boolean[] row : m) {
                if (row.length != SIZE) {
                    return false;
                }
            }
            return true;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            for (int[] pos : ModuleMatrix.FINDER_PATTERN_POSITIONS) {
                if (!finderPattern.validate(m, pos[0], pos[1])) {
                    return false;
                }
            }
            return true;
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            BitEncoder encoder = new BitEncoder();
            ModuleMatrix matrixModule = new ModuleMatrix();
            int bitCount = encoder.HEADER_LENGTH_SIZE + matrixModule.dataCellsOrder(SIZE).size() * 8 - encoder.CHECKSUM_SIZE;
            boolean[] bits = matrixModule.readBits(m, bitCount);

            byte lengthByte = (byte) (bits[0] ? 1 : 0);
            for (int i = 1; i < encoder.HEADER_LENGTH_SIZE; i++) {
                lengthByte <<= 1;
                lengthByte |= (bits[i] ? 1 : 0);
            }
            int expectedLength = Byte.toUnsignedInt(lengthByte);

            byte checksum = (byte) (bits[bitCount - encoder.CHECKSUM_SIZE] ? 1 : 0);
            for (int i = 1; i < encoder.CHECKSUM_SIZE; i++) {
                checksum <<= 1;
                checksum |= (bits[bitCount - encoder.CHECKSUM_SIZE + i] ? 1 : 0);
            }
            byte[] payloadBytes = encoder.fromBitsToBytes(Arrays.copyOfRange(bits, encoder.HEADER_LENGTH_SIZE, bitCount - encoder.CHECKSUM_SIZE));

            byte computedChecksum = encoder.computeChecksum(payloadBytes);
            if (computedChecksum != checksum || payloadBytes.length != expectedLength) {
                return false;
            }
            return true;
        }
    }

    static class Detector {
        private static final int HEADER_LENGTH_SIZE = 1;
        private static final int CHECKSUM_SIZE = 1;

        String decode(boolean[][] m) {
            Validator validator = new Validator();
            if (!validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            BitEncoder encoder = new BitEncoder();
            ModuleMatrix matrixModule = new ModuleMatrix();
            int bitCount = encoder.HEADER_LENGTH_SIZE + matrixModule.dataCellsOrder(ModuleMatrix.SIZE).size() * 8 - encoder.CHECKSUM_SIZE;
            boolean[] bits = matrixModule.readBits(m, bitCount);

            byte lengthByte = (byte) (bits[0] ? 1 : 0);
            for (int i = 1; i < HEADER_LENGTH_SIZE; i++) {
                lengthByte <<= 1;
                lengthByte |= (bits[i] ? 1 : 0);
            }
            int expectedLength = Byte.toUnsignedInt(lengthByte);

            byte checksum = (byte) (bits[bitCount - CHECKSUM_SIZE] ? 1 : 0);
            for (int i = 1; i < CHECKSUM_SIZE; i++) {
                checksum <<= 1;
                checksum |= (bits[bitCount - CHECKSUM_SIZE + i] ? 1 : 0);
            }
            byte[] payloadBytes = encoder.fromBitsToBytes(Arrays.copyOfRange(bits, HEADER_LENGTH_SIZE, bitCount - CHECKSUM_SIZE));

            byte computedChecksum = encoder.computeChecksum(payloadBytes);
            if (computedChecksum != checksum || payloadBytes.length != expectedLength) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}