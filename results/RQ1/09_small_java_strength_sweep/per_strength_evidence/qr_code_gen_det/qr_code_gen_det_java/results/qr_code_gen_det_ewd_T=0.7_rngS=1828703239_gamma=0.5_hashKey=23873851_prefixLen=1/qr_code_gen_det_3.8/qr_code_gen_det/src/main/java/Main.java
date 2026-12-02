import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = (MATRIX_SIZE * MATRIX_SIZE) / 2 - 2; // 21*21/2 - header - checksum

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] utf8Bytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(MATRIX_SIZE);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);
        moduleMatrix.writeBits(matrix, bits);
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
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[] bits = moduleMatrix.readBits(matrix, PAYLOAD_MAX_LENGTH * 8 + 16); // header and payload bits + checksum bits
        BitEncoder bitEncoder = new BitEncoder();
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);
        byte[] utf8Bytes = new byte[bytes.length - 2]; // remove header and checksum

        int checksumIndex = bytes.length - 2;
        int actualLength = bytes[0] & 0xFF;
        byte calculatedChecksum = bytes[checksumIndex];

        int checksum = 0;
        for (int i = 0; i < actualLength; i++) {
            utf8Bytes[i] = bytes[i + 1];
            checksum += utf8Bytes[i] & 0xFF;
        }

        if (checksum % 256 != calculatedChecksum && calculatedChecksum != 0) {
            throw new IllegalArgumentException("Checksum mismatch");
        }

        return new String(utf8Bytes, StandardCharsets.UTF_8).stripTrailing();
    }

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);

        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // This should be side-effect-free as required by the specification.
        // No print statements or IO should be here.
    }

    private static class BitEncoder {
        byte[] utf8Bytes(String s) {
            return s.getBytes(StandardCharsets.UTF_8);
        }

        byte[] buildPacket(byte[] payload) {
            if (payload.length > PAYLOAD_MAX_LENGTH) {
                throw new IllegalArgumentException("Payload exceeds maximum length");
            }

            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }

            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = (byte) (checksum % 256);

            return packet;
        }

        boolean[] toBitsMSB(byte[] packet) {
            int bitLength = packet.length * 8;
            boolean[] bits = new boolean[bitLength];
            int index = 0;
            for (byte b : packet) {
                for (int i = 7; i >= 0; i--) {
                    bits[index++] = ((b >> i) & 0x01) == 0x01;
                }
            }
            return bits;
        }

        byte[] fromBitsToBytes(boolean[] bits) {
            int byteLength = (bits.length + 7) / 8;
            byte[] bytes = new byte[byteLength];
            int index = 0;
            int bitIndex = 0;
            int currentByte = 0;
            while (bitIndex < bits.length) {
                for (int i = 7; i >= 0 && bitIndex < bits.length; i--, bitIndex++) {
                    currentByte |= (bits[bitIndex] ? 0x01 : 0x00) << i;
                }
                bytes[index++] = (byte) currentByte;
                currentByte = 0;
            }

            return bytes;
        }
    }

    private static class ModuleMatrix {
        boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        void reserveFinderZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            List<int[]> quietZoneCoords = new ArrayList<>();

            quietZoneCoords.addAll(finderPattern.quietZoneCells(0, 0));
            quietZoneCoords.addAll(finderPattern.quietZoneCells(0, MATRIX_SIZE - 7));
            quietZoneCoords.addAll(finderPattern.quietZoneCells(MATRIX_SIZE - 7, 0));

            quietZoneCoords.forEach(coord -> m[coord[0]][coord[1]] = true); // Mark quiet zone boundaries for reserved areas

            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, MATRIX_SIZE - 7);
            finderPattern.apply(m, MATRIX_SIZE - 7, 0);
        }

        void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, MATRIX_SIZE - 7);
            finderPattern.apply(m, MATRIX_SIZE - 7, 0);
        }

        List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            int[] finderPositions = {0, size - 7}; // Positions of finders (top-left, top-right)

            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (row < 7 && (col < 7 || col >= size - 7) ||
                        row >= size - 7 && col < 7) {
                        continue;
                    }

                    if (row > 7 && row < size - 7 && (col < 7 || col >= size - 7)) {
                        continue;
                    }

                    cells.add(new int[]{row, col});
                }
            }

            return cells;
        }

        void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
            if (dataCells.size() < bits.length) {
                throw new IllegalArgumentException("Insufficient data cells");
            }

            int bitIndex = 0;
            for (int[] cell : dataCells) {
                if (bitIndex < bits.length) {
                    m[cell[0]][cell[1]] = bits[bitIndex++];
                } else {
                    break;
                }
            }
        }

        boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataCells = dataCellsOrder(MATRIX_SIZE);
            if (dataCells.size() < bitCount) {
                throw new IllegalArgumentException("Insufficient data cells");
            }

            boolean[] result = new boolean[bitCount];
            int resultIndex = 0;
            for (int i = 0; i < bitCount; i++) {
                int[] cell = dataCells.get(i);
                result[resultIndex++] = m[cell[0]][cell[1]];
            }

            return result;
        }
    }

    private static class FinderPattern {
        void apply(boolean[][] m, int row, int col) {
            int centerX = row + 3;
            int centerY = col + 3;

            // Draw the 7x7 outer black border
            for (int r = row; r < row + 7; r++) {
                for (int c = col; c < col + 7; c++) {
                    if (r < row + 2 || r > row + 4 ||
                        c < col + 2 || c > col + 4) {
                        m[r][c] = true;
                    }
                }
            }

            // Draw the 3x3 black core
            for (int r = row + 2; r < row + 5; r++) {
                for (int c = col + 2; c < col + 5; c++) {
                    if (r != centerX || c != centerY) {
                        m[r][c] = true;
                    }
                }
            }

            // Draw the 1x1 white center
            m[centerX][centerY] = false;
        }

        boolean validate(boolean[][] m, int row, int col) {
            int centerX = row + 3;
            int centerY = col + 3;

            // Validate 7x7 outer black border with 1-cell white quiet zone
            for (int r = row - 1; r < row + 8; r++) {
                for (int c = col - 1; c < col + 8; c++) {
                    if (r < row || r > row + 6 || c < col || c > col + 6) {
                        if (r < row || r > row + 7 || c < col || c > col + 7) {
                            // Outside quiet zone and finder pattern should be false
                            if (r >= 0 && c >= 0 && r < MATRIX_SIZE && c < MATRIX_SIZE) {
                                if (m[r][c]) {
                                    return false;
                                }
                            }
                        } else {
                            // In quiet zone and finder pattern should be true
                            if (r >= row && c >= col && r < row + 7 && c < col + 7) {
                                if (m[r][c] && !(r < row + 2 || r > row + 4 || c < col + 2 || c > col + 4)) {
                                    return false;
                                }
                            } else {
                                if (r < row || r > row + 7 || c < col || c > col + 7) {
                                    // Outside quiet zone and finder pattern should be false
                                    if (r >= 0 && c >= 0 && r < MATRIX_SIZE && c < MATRIX_SIZE) {
                                        if (m[r][c]) {
                                            return false;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (r < row + 2 || r > row + 4 || c < col + 2 || c > col + 4) {
                            // Outer black border must be true
                            if (m[r][c] != true) {
                                return false;
                            }
                        } else {
                            // Inner area must not interfere
                            // 3x3 black core
                            // 1x1 white center
                            if ((r != centerX || c != centerY) && m[r][c]) {
                                if (r < row + 2 || r > row + 4 || c < col + 2 || c > col + 4) {
                                    return false;
                                }
                            } else if (r == centerX && c == centerY && m[r][c]) {
                                return false;
                            }
                        }
                    }
                }
            }

            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();

            // Add quiet zone around 7x7 finder pattern
            for (int r = row - 1; r < row + 8; r++) {
                for (int c = col - 1; c < col + 8; c++) {
                    if (r < row || r > row + 6 || c < col || c > col + 6) {
                        if (r >= 0 && c >= 0 && r < MATRIX_SIZE && c < MATRIX_SIZE) {
                            quietZone.add(new int[]{r, c});
                        }
                    }
                }
            }

            return quietZone;
        }
    }

    private static class Renderer {
        String toAscii(boolean[][] m) {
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

    private static class Validator {
        boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) &&
                   finderPattern.validate(m, 0, MATRIX_SIZE - 7) &&
                   finderPattern.validate(m, MATRIX_SIZE - 7, 0);
        }

        boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix moduleMatrix = new ModuleMatrix();
            boolean[] headerAndChecksumBits = moduleMatrix.readBits(m, 16); // 8 bits for header, 8 bits for checksum

            BitEncoder bitEncoder = new BitEncoder();
            byte[] headerAndChecksumBytes = bitEncoder.fromBitsToBytes(headerAndChecksumBits);
            int actualLength = headerAndChecksumBytes[0] & 0xFF;
            int checksum = headerAndChecksumBytes[1] & 0xFF;

            if (actualLength == 0 || actualLength > PAYLOAD_MAX_LENGTH) {
                return false;
            }

            int calculatedChecksum = 0;
            List<int[]> dataCells = moduleMatrix.dataCellsOrder(MATRIX_SIZE);
            int bitIndex = 0;
            int[] byteAccumulator = new int[8];
            int bitPosition = 0;
            int currentByte = 0;
            int bytesRead = 0;
            int maxBitsToRead = actualLength * 8;

            for (int i = 0; i < maxBitsToRead + 8; i++) {
                int[] cell = dataCells.get(bitIndex++);
                byteAccumulator[bitPosition++] = m[cell[0]][cell[1]] ? 0x01 : 0x00;
                if (bitPosition == 8) {
                    currentByte = byteAccumulator[0] << 7 | byteAccumulator[1] << 6 |
                                  byteAccumulator[2] << 5 | byteAccumulator[3] << 4 |
                                  byteAccumulator[4] << 3 | byteAccumulator[5] << 2 |
                                  byteAccumulator[6] << 1 | byteAccumulator[7];
                    if (bytesRead++ >= actualLength) {
                        if (currentByte != checksum) {
                            return false;
                        } else {
                            // Checksum matches
                        }
                    } else {
                        calculatedChecksum += (currentByte & 0xFF);
                    }
                    bitPosition = 0;
                    byteAccumulator[0] = byteAccumulator[1] = byteAccumulator[2] = byteAccumulator[3] = byteAccumulator[4] = byteAccumulator[5] = byteAccumulator[6] = byteAccumulator[7] = 0;
                    currentByte = 0;
                }
            }

            return calculatedChecksum % 256 == checksum;
        }
    }

    private static class Detector {
        String decode(boolean[][] m) {
            if (validate(m)) {
                return detectPayload(m);
            }

            throw new IllegalArgumentException("Invalid matrix");
        }
    }
}