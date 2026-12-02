import java.util.ArrayList;
import java.util.List;

public class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        int matrixSize = 21;
        boolean[][] matrix = ModuleMatrix.newMatrix(matrixSize);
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
        String detectedPayload = detectPayload(matrix);

        // This main method is deterministic and side-effect-free
        assert isValid : "Validation failed!";
        assert payload.equals(detectedPayload) : "Detected payload mismatch!";
    }

    private static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += b & 0xFF;
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            int bitCount = packet.length * 8;
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < packet.length; i++) {
                byte b = packet[i];
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = ((b >> (7 - j)) & 0x01) == 1;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            int length = bits.length / 8;
            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b <<= 1;
                    if (bits[i * 8 + j]) {
                        b |= 0x01;
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    private static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            FinderPattern.reserve(m, 0, 0);
            FinderPattern.reserve(m, 0, m.length - 7);
            FinderPattern.reserve(m, m.length - 7, 0);
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, m.length - 7);
            FinderPattern.apply(m, m.length - 7, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!FinderPattern.isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    private static class FinderPattern {
        static final int SIZE = 7;
        static final int QUIET_ZONE = 1;

        static void apply(boolean[][] m, int row, int col) {
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    int matrixRow = row + r;
                    int matrixCol = col + c;
                    if (matrixRow >= 0 && matrixRow < m.length && matrixCol >= 0 && matrixCol < m.length) {
                        boolean isQuietZone = r < 0 || r >= SIZE || c < 0 || c >= SIZE;
                        boolean isWhiteBorder = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1);
                        boolean isWhiteCenter = (r == 3 && c == 3);
                        boolean isInnerWhite = (r == 1 || r == 5 || c == 1 || c == 5);
                        boolean isInnerBlack = (r == 2 || r == 4 || c == 2 || c == 4);
                        boolean isOuterBlack = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) && !isWhiteBorder;

                        if (isQuietZone) {
                            m[matrixRow][matrixCol] = false;
                        } else if (isOuterBlack) {
                            m[matrixRow][matrixCol] = true;
                        } else if (isInnerWhite) {
                            m[matrixRow][matrixCol] = false;
                        } else if (isInnerBlack) {
                            m[matrixRow][matrixCol] = true;
                        } else if (isWhiteCenter) {
                            m[matrixRow][matrixCol] = false;
                        }
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    int matrixRow = row + r;
                    int matrixCol = col + c;
                    if (matrixRow >= 0 && matrixRow < m.length && matrixCol >= 0 && matrixCol < m.length) {
                        boolean isQuietZone = r < 0 || r >= SIZE || c < 0 || c >= SIZE;
                        boolean isWhiteBorder = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1);
                        boolean isWhiteCenter = (r == 3 && c == 3);
                        boolean isInnerWhite = (r == 1 || r == 5 || c == 1 || c == 5);
                        boolean isInnerBlack = (r == 2 || r == 4 || c == 2 || c == 4);
                        boolean isOuterBlack = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) && !isWhiteBorder;

                        boolean expected;
                        if (isQuietZone) {
                            expected = false;
                        } else if (isOuterBlack) {
                            expected = true;
                        } else if (isInnerWhite) {
                            expected = false;
                        } else if (isInnerBlack) {
                            expected = true;
                        } else if (isWhiteCenter) {
                            expected = false;
                        } else {
                            expected = m[matrixRow][matrixCol];
                        }

                        if (m[matrixRow][matrixCol] != expected) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        static boolean isReserved(int row, int col) {
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    int matrixRow = row + r;
                    int matrixCol = col + c;
                    if (matrixRow >= 0 && matrixRow < 21 && matrixCol >= 0 && matrixCol < 21) {
                        return true;
                    }
                }
            }
            return false;
        }

        static void reserve(boolean[][] m, int row, int col) {
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    int matrixRow = row + r;
                    int matrixCol = col + c;
                    if (matrixRow >= 0 && matrixRow < m.length && matrixCol >= 0 && matrixCol < m.length) {
                        m[matrixRow][matrixCol] = true; // Reserve the cell
                    }
                }
            }
        }
    }

    private static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    private static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, m.length - 7) && FinderPattern.validate(m, m.length - 7, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            int matrixSize = m.length;
            int headerSize = 8; // 1 byte length header
            int checksumSize = 8; // 1 byte checksum
            int dataSize = (matrixSize * matrixSize) - 3 * (FinderPattern.SIZE * FinderPattern.SIZE + FinderPattern.QUIET_ZONE * FinderPattern.QUIET_ZONE) - headerSize - checksumSize;

            boolean[] bits = ModuleMatrix.readBits(m, headerSize + dataSize + checksumSize);
            int length = (bits[0] ? 0x80 : 0) +
                         (bits[1] ? 0x40 : 0) +
                         (bits[2] ? 0x20 : 0) +
                         (bits[3] ? 0x10 : 0) +
                         (bits[4] ? 0x08 : 0) +
                         (bits[5] ? 0x04 : 0) +
                         (bits[6] ? 0x02 : 0) +
                         (bits[7] ? 0x01 : 0);

            if (length > dataSize / 8) {
                return false;
            }

            byte[] payloadBytes = BitEncoder.fromBitsToBytes(bits).clone();
            int expectedChecksum = 0;
            for (int i = 0; i < length; i++) {
                expectedChecksum += payloadBytes[i];
            }
            expectedChecksum %= 256;

            int actualChecksum = (payloadBytes[length] & 0xFF);
            return expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            int matrixSize = m.length;
            int headerSize = 8; // 1 byte length header
            int checksumSize = 8; // 1 byte checksum
            int dataSize = (matrixSize * matrixSize) - 3 * (FinderPattern.SIZE * FinderPattern.SIZE + FinderPattern.QUIET_ZONE * FinderPattern.QUIET_ZONE) - headerSize - checksumSize;

            boolean[] bits = ModuleMatrix.readBits(m, headerSize + dataSize + checksumSize);
            int length = (bits[0] ? 0x80 : 0) +
                         (bits[1] ? 0x40 : 0) +
                         (bits[2] ? 0x20 : 0) +
                         (bits[3] ? 0x10 : 0) +
                         (bits[4] ? 0x08 : 0) +
                         (bits[5] ? 0x04 : 0) +
                         (bits[6] ? 0x02 : 0) +
                         (bits[7] ? 0x01 : 0);

            byte[] payloadBytes = BitEncoder.fromBitsToBytes(bits).clone();
            return new String(payloadBytes, 0, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}