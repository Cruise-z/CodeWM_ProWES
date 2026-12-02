import java.util.ArrayList;
import java.util.List;

class Main {
    private static final int MATRIX_SIZE = 21;
    private static final int PAYLOAD_MAX_LENGTH = (MATRIX_SIZE * MATRIX_SIZE) / 8 - 2; // 2 for header and checksum

    public static void main(String[] args) {
        String fixture = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixture);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure everything works as expected
        assert ascii != null;
        assert isValid;
        assert detectedPayload.equals(fixture);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        byte[] utf8Bytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(utf8Bytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        ModuleMatrix matrixGenerator = new ModuleMatrix();
        boolean[][] matrix = matrixGenerator.newMatrix(MATRIX_SIZE);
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
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    static class BitEncoder {
        public byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public byte[] buildPacket(byte[] payload) {
            if (payload.length > PAYLOAD_MAX_LENGTH) {
                throw new IllegalArgumentException("Payload exceeds maximum allowed length.");
            }

            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) payload.length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = computeChecksum(payload);
            return packet;
        }

        public boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 7; j >= 0; j--) {
                    bits[i * 8 + (7 - j)] = (packet[i] & (1 << j)) != 0;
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

        private byte computeChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (int) (b & 0xFF);
            }
            return (byte) (checksum % 256);
        }
    }

    static class ModuleMatrix {
        public boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public void reserveFinderZones(boolean[][] m) {
            int quietZone = 1;
            int finderSize = 7;

            reserveZone(m, 0, 0, finderSize + 2 * quietZone);
            reserveZone(m, 0, m.length - finderSize - quietZone, finderSize + 2 * quietZone);
            reserveZone(m, m.length - finderSize - quietZone, 0, finderSize + 2 * quietZone);
        }

        public void placeFinderPatterns(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            finderPattern.apply(m, 0, 0);
            finderPattern.apply(m, 0, m.length - 7);
            finderPattern.apply(m, m.length - 7, 0);
        }

        public void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> dataCells = dataCellsOrder(m.length);
            int bitIndex = 0;
            for (int[] cell : dataCells) {
                if (bitIndex < bits.length) {
                    m[cell[0]][cell[1]] = bits[bitIndex++];
                } else {
                    break;
                }
            }

            if (bitIndex < bits.length) {
                throw new IllegalArgumentException("Payload exceeds available data cells.");
            }
        }

        public boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> dataCells = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] cell = dataCells.get(i);
                bits[i] = m[cell[0]][cell[1]];
            }
            return bits;
        }

        private void reserveZone(boolean[][] m, int row, int col, int size) {
            for (int r = row; r < row + size; r++) {
                for (int c = col; c < col + size; c++) {
                    if (r >= 0 && r < m.length && c >= 0 && c < m[r].length) {
                        m[r][c] = true;
                    }
                }
            }
        }

        public List<int[]> dataCellsOrder(int size) {
            List<int[]> cells = new ArrayList<>();
            for (int r = 0; r < size; r++) {
                for (int c = 0; c < size; c++) {
                    if (!isReservedCell(r, c)) {
                        cells.add(new int[]{r, c});
                    }
                }
            }
            return cells;
        }

        private boolean isReservedCell(int row, int col) {
            int quietZone = 1;
            int finderSize = 7;

            if (row < finderSize + quietZone && col < finderSize + quietZone) return true;
            if (row < finderSize + quietZone && col >= size - finderSize - quietZone) return true;
            if (row >= size - finderSize - quietZone && col < finderSize + quietZone) return true;
            if (row == finderSize / 2 && (col < finderSize + quietZone || col >= size - finderSize - quietZone)) return true;
            if (col == finderSize / 2 && (row < finderSize + quietZone || row >= size - finderSize - quietZone)) return true;
            if (row == finderSize + quietZone && (col < finderSize + quietZone || col >= size - finderSize - quietZone)) return true;
            if (row == size - finderSize - quietZone - 1 && (col < finderSize + quietZone || col >= size - finderSize - quietZone)) return true;
            if (row >= size - finderSize - quietZone - 2 && row <= size - finderSize - quietZone - 2 && (col < finderSize + quietZone || col >= size - finderSize - quietZone)) return true;
            if (row >= size - finderSize - quietZone - 2 && row <= size - finderSize - quietZone - 2 && (col >= size - finderSize - quietZone - 2 && col <= size - finderSize - quietZone - 2)) return true;
            return false;
        }
    }

    static class FinderPattern {
        public void apply(boolean[][] m, int row, int col) {
            int quietZone = 1;
            int finderSize = 7;

            // Draw the 7x7 outer black border
            for (int r = row - quietZone; r < row + finderSize + quietZone; r++) {
                for (int c = col - quietZone; c < col + finderSize + quietZone; c++) {
                    if (r < row || r >= row + finderSize || c < col || c >= col + finderSize) {
                        m[r][c] = true;
                    }
                }
            }

            // Draw the 5x5 inner white ring
            for (int r = row + 1; r < row + finderSize - 1; r++) {
                for (int c = col + 1; c < col + finderSize - 1; c++) {
                    m[r][c] = false;
                }
            }

            // Draw the 3x3 black core
            for (int r = row + 2; r < row + finderSize - 2; r++) {
                for (int c = col + 2; c < col + finderSize - 2; c++) {
                    m[r][c] = true;
                }
            }

            // Draw the 1x1 white center
            m[row + 3][col + 3] = false;
        }

        public boolean validate(boolean[][] m, int row, int col) {
            int quietZone = 1;
            int finderSize = 7;

            // Check quiet zone around the finder pattern
            for (int r = row - quietZone; r < row + finderSize + quietZone; r++) {
                for (int c = col - quietZone; c < col + finderSize + quietZone; c++) {
                    if ((r < row || r >= row + finderSize || c < col || c >= col + finderSize) && (m[r][c])) {
                        return false;
                    }
                }
            }

            // Check finder pattern template
            for (int r = row; r < row + finderSize; r++) {
                for (int c = col; c < col + finderSize; c++) {
                    if (r == row || r == row + finderSize - 1 || c == col || c == col + finderSize - 1) {
                        if (!m[r][c]) return false;
                    } else if (r == row + 1 || r == row + finderSize - 2 || c == col + 1 || c == col + finderSize - 2) {
                        if (m[r][c]) return false;
                    } else if (r == row + 2 || r == row + finderSize - 3 || c == col + 2 || c == col + finderSize - 3) {
                        if (!m[r][c]) return false;
                    } else if (r == row + 3 && c == col + 3) {
                        if (m[r][c]) return false;
                    }
                }
            }

            return true;
        }

        public List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            int quietZoneSize = 1;
            int finderSize = 7;

            for (int r = row - quietZoneSize; r < row + finderSize + quietZoneSize; r++) {
                for (int c = col - quietZoneSize; c < col + finderSize + quietZoneSize; c++) {
                    if (r < row || r >= row + finderSize || c < col || c >= col + finderSize) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }

            return quietZone;
        }
    }

    static class Renderer {
        public String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < m.length; r++) {
                for (int c = 0; c < m[r].length; c++) {
                    sb.append(m[r][c] ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static class Validator {
        public boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        public boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && allRowsSameLength(m, MATRIX_SIZE);
        }

        private boolean allRowsSameLength(boolean[][] m, int expectedLength) {
            for (boolean[] row : m) {
                if (row.length != expectedLength) {
                    return false;
                }
            }
            return true;
        }

        public boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern finderPattern = new FinderPattern();
            return finderPattern.validate(m, 0, 0) && finderPattern.validate(m, 0, m.length - 7) && finderPattern.validate(m, m.length - 7, 0);
        }

        public boolean checkHeaderAndChecksum(boolean[][] m) {
            ModuleMatrix matrixGenerator = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixGenerator.readBits(m, PAYLOAD_MAX_LENGTH * 8 + 2 * 8);
            byte[] packet = encoder.fromBitsToBytes(bits);

            int declaredLength = Byte.toUnsignedInt(packet[0]);
            if (declaredLength > packet.length - 2) {
                return false;
            }

            byte[] payload = new byte[declaredLength];
            System.arraycopy(packet, 1, payload, 0, declaredLength);
            byte checksum = packet[packet.length - 1];

            return checksum == encoder.computeChecksum(payload);
        }
    }

    static class Detector {
        public String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix.");
            }

            ModuleMatrix matrixGenerator = new ModuleMatrix();
            BitEncoder encoder = new BitEncoder();
            boolean[] bits = matrixGenerator.readBits(m, PAYLOAD_MAX_LENGTH * 8 + 2 * 8);
            byte[] packet = encoder.fromBitsToBytes(bits);

            int declaredLength = Byte.toUnsignedInt(packet[0]);
            if (declaredLength > packet.length - 2) {
                throw new IllegalArgumentException("Payload length mismatch.");
            }

            byte[] payload = new byte[declaredLength];
            System.arraycopy(packet, 1, payload, 0, declaredLength);

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}