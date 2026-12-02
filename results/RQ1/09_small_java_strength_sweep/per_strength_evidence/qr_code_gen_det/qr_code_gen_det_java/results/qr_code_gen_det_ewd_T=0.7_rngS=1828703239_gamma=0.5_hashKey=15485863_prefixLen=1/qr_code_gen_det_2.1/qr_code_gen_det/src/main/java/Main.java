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
                        m[matrixRow][matrixCol] = true;  // Reserve by marking as black (irrelevant value, will be overwritten)
                    }
                }
            }
        }
    }

    private static class Renderer {
        static String toAscii(boolean[][] m) {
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
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) &&
                   FinderPattern.validate(m, 0, m.length - 7) &&
                   FinderPattern.validate(m, m.length - 7, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int headerLength = 8;  // 1 byte length header
            int checksumLength = 8;  // 1 byte checksum
            int dataBitCount = order.size() - headerLength - checksumLength;
            boolean[] bits = ModuleMatrix.readBits(m, dataBitCount + headerLength + checksumLength);

            int length = (bits[0] << 7) | (bits[1] << 6) | (bits[2] << 5) | (bits[3] << 4) |
                         (bits[4] << 3) | (bits[5] << 2) | (bits[6] << 1) | (bits[7] << 0);

            int expectedChecksum = (bits[dataBitCount + headerLength] << 7) | (bits[dataBitCount + headerLength + 1] << 6) |
                                 (bits[dataBitCount + headerLength + 2] << 5) | (bits[dataBitCount + headerLength + 3] << 4) |
                                 (bits[dataBitCount + headerLength + 4] << 3) | (bits[dataBitCount + headerLength + 5] << 2) |
                                 (bits[dataBitCount + headerLength + 6] << 1) | (bits[dataBitCount + headerLength + 7] << 0);

            int actualChecksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b <<= 1;
                    if (bits[(i + 1) * 8 + j]) {
                        b |= 0x01;
                    }
                }
                actualChecksum += b & 0xFF;
            }
            actualChecksum %= 256;

            return length <= dataBitCount / 8 && expectedChecksum == actualChecksum;
        }
    }

    private static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int headerLength = 8;  // 1 byte length header
            int checksumLength = 8;  // 1 byte checksum
            int dataBitCount = order.size() - headerLength - checksumLength;
            boolean[] bits = ModuleMatrix.readBits(m, dataBitCount + headerLength + checksumLength);

            int length = (bits[0] << 7) | (bits[1] << 6) | (bits[2] << 5) | (bits[3] << 4) |
                         (bits[4] << 3) | (bits[5] << 2) | (bits[6] << 1) | (bits[7] << 0);

            byte[] payload = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    b <<= 1;
                    if (bits[(i + 1) * 8 + j]) {
                        b |= 0x01;
                    }
                }
                payload[i] = b;
            }

            return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}