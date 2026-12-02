import java.util.ArrayList;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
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
        renderAscii(matrix);
        validate(matrix);
        detectPayload(matrix);
    }

    static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            int checksum = 0;
            for (byte b : payload) {
                checksum += Byte.toUnsignedInt(b);
            }
            checksum %= 256;

            byte[] packet = new byte[length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[length + 1] = (byte) checksum;

            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            int bitLength = packet.length * 8;
            boolean[] bits = new boolean[bitLength];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            int length = (bits.length + 7) / 8;
            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                byte b = 0;
                for (int j = 0; j < 8; j++) {
                    if (i * 8 + j < bits.length && bits[i * 8 + j]) {
                        b |= (1 << (7 - j));
                    }
                }
                bytes[i] = b;
            }
            return bytes;
        }
    }

    static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int row = -2; row <= 8; row++) {
                for (int col = -2; col <= 8; col++) {
                    if (Math.abs(row) <= 7 && Math.abs(col) <= 7) continue;
                    setReserved(m, 0, 0, row, col);
                    setReserved(m, 0, 14, row, col);
                    setReserved(m, 14, 0, row, col);
                }
            }
        }

        private static void setReserved(boolean[][] m, int centerX, int centerY, int rowOffset, int colOffset) {
            int row = centerY + rowOffset;
            int col = centerX + colOffset;
            if (row >= 0 && row < 21 && col >= 0 && col < 21) {
                m[row][col] = true;  // Marking reserved cells as black (true)
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            fp.apply(m, 0, 0);
            fp.apply(m, 0, 14);
            fp.apply(m, 14, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }

        static boolean isReserved(int row, int col) {
            int[] finders = {0, 7, 14};
            for (int fy : finders) {
                for (int fx : finders) {
                    if (Math.abs(fy - row) <= 7 && Math.abs(fx - col) <= 7) {
                        return true;
                    }
                }
            }
            return false;
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            int index = 0;
            for (int[] pos : order) {
                if (index < bits.length) {
                    m[pos[0]][pos[1]] = bits[index++];
                }
            }
            if (index < bits.length) {
                throw new IllegalArgumentException("Payload overflow");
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

    static class FinderPattern {
        static final int SIZE = 7;

        void apply(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    int dr = r - row, dc = c - col;
                    if ((dr % 2 == 0 && dc % 2 == 0) || (dr > 0 && dr < SIZE - 1 && dc > 0 && dc < SIZE - 1) || (dr == 3 && dc == 3)) {
                        m[r][c] = true;  // Black
                    } else {
                        m[r][c] = false;  // White
                    }
                }
            }
        }

        boolean validate(boolean[][] m, int row, int col) {
            for (int r = row; r < row + SIZE; r++) {
                for (int c = col; c < col + SIZE; c++) {
                    int dr = r - row, dc = c - col;
                    if ((dr % 2 == 0 && dc % 2 == 0) || (dr > 0 && dr < SIZE - 1 && dc > 0 && dc < SIZE - 1) || (dr == 3 && dc == 3)) {
                        if (!m[r][c]) return false;
                    } else {
                        if (m[r][c]) return false;
                    }
                }
            }
            for (int r = row - 2; r <= row + SIZE + 1; r++) {
                for (int c = col - 2; c <= col + SIZE + 1; c++) {
                    if (r == row - 2 || r == row + SIZE + 1 || c == col - 2 || c == col + SIZE + 1) {
                        if (r >= 0 && r < 21 && c >= 0 && c < 21 && m[r][c]) return false;
                    }
                }
            }
            return true;
        }

        List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int r = row - 2; r <= row + SIZE + 1; r++) {
                for (int c = col - 2; c <= col + SIZE + 1; c++) {
                    if (r == row - 2 || r == row + SIZE + 1 || c == col - 2 || c == col + SIZE + 1) {
                        quietZone.add(new int[]{r, c});
                    }
                }
            }
            return quietZone;
        }
    }

    static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean b : row) {
                    sb.append(b ? '#' : '.');
                }
                sb.append('\n');
            }
            return sb.toString();
        }
    }

    static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            FinderPattern fp = new FinderPattern();
            int[] finders = {0, 7, 14};
            for (int fy : finders) {
                for (int fx : finders) {
                    if (!fp.validate(m, fy, fx)) {
                        return false;
                    }
                }
            }
            for (int fy : finders) {
                for (int fx : finders) {
                    for (int[] qc : fp.quietZoneCells(fy, fx)) {
                        int r = qc[0], c = qc[1];
                        if (r >= 0 && r < 21 && c >= 0 && c < 21 && m[r][c]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            int[] dataOrder = ModuleMatrix.dataCellsOrder(m.length).stream()
                    .mapToInt(a -> a[0] * m.length + a[1])
                    .toArray();
            int headerByteIndex = 0, checksumByteIndex;
            for (; headerByteIndex < 8; headerByteIndex++) {
                if (!m[dataOrder[headerByteIndex] / 21][dataOrder[headerByteIndex] % 21]) break;
            }
            int length = (int) Math.pow(2, headerByteIndex);
            int headerSize = Integer.SIZE - Integer.numberOfLeadingZeros(length);
            int dataSize = (length + 1) * Byte.SIZE;

            int dataIndex = headerSize, checksumIndex = dataIndex + length * Byte.SIZE, endIndex = checksumIndex + Byte.SIZE;
            int[] dataBits = new int[endIndex], expectedChecksumBits = new int[Byte.SIZE];

            for (int i = dataIndex; i < endIndex; i++) {
                dataBits[i - dataIndex] = m[dataOrder[i] / 21][dataOrder[i] % 21] ? 1 : 0;
            }

            for (int i = dataIndex; i < checksumIndex; i++) {
                dataBits[i - dataIndex] = m[dataOrder[i] / 21][dataOrder[i] % 21] ? 1 : 0;
            }
            int checksum = 0;
            for (int i = dataIndex; i < checksumIndex; i++) {
                checksum += dataBits[i];
            }
            checksum %= 256;

            for (int i = checksumIndex; i < endIndex; i++) {
                expectedChecksumBits[i - checksumIndex] = (checksum & (1 << (endIndex - 1 - i))) != 0 ? 1 : 0;
            }

            for (int i = dataIndex; i < endIndex; i++) {
                if (dataBits[i - dataIndex] != expectedChecksumBits[i - dataIndex]) {
                    return false;
                }
            }

            return true;
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            List<int[]> order = ModuleMatrix.dataCellsOrder(m.length);
            int headerSize = Integer.SIZE - Integer.numberOfLeadingZeros((order.size() - Byte.SIZE - 1) / Byte.SIZE);
            int[] dataBits = new int[order.size() - headerSize - Byte.SIZE];
            for (int i = headerSize; i < order.size(); i++) {
                dataBits[i - headerSize] = m[order.get(i)[0]][order.get(i)[1]] ? 1 : 0;
            }

            int length = 0;
            for (int i = 0; i < headerSize; i++) {
                if (m[order.get(i)[0]][order.get(i)[1]]) {
                    length |= 1 << (headerSize - 1 - i);
                }
            }

            int expectedChecksum = 0;
            for (int i = 0; i < length; i++) {
                byte b = (byte) (dataBits[i * Byte.SIZE] << 7);
                for (int j = 1; j < Byte.SIZE; j++) {
                    b |= (dataBits[i * Byte.SIZE + j] << (Byte.SIZE - 1 - j));
                }
                expectedChecksum += Byte.toUnsignedInt(b);
            }
            expectedChecksum %= 256;

            int checksumIndex = (length + 1) * Byte.SIZE + headerSize;
            int checksum = 0;
            for (int i = 0; i < Byte.SIZE; i++) {
                if (m[order.get(checksumIndex + i)[0]][order.get(checksumIndex + i)[1]]) {
                    checksum |= 1 << (Byte.SIZE - 1 - i);
                }
            }

            if (expectedChecksum != checksum) {
                throw new IllegalArgumentException("Checksum mismatch");
            }

            byte[] bytes = new byte[length];
            for (int i = 0; i < length; i++) {
                bytes[i] = (byte) (dataBits[i * Byte.SIZE] << 7);
                for (int j = 1; j < Byte.SIZE; j++) {
                    bytes[i] |= (dataBits[i * Byte.SIZE + j] << (Byte.SIZE - 1 - j));
                }
            }

            return new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}