import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String decodedPayload = detectPayload(matrix);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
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

    private static class BitEncoder {
        public static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        public static byte[] buildPacket(byte[] payload) {
            int length = payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum &= 0xFF;

            byte[] packet = new byte[2 + length];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; ++i) {
                for (int j = 0; j < 8; ++j) {
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] packet = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; ++i) {
                if (bits[i]) {
                    packet[i / 8] |= 0x80 >> (i % 8);
                }
            }
            return packet;
        }
    }

    private static class ModuleMatrix {
        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            int size = m.length;
            for (int i = -1; i <= 7; ++i) {
                for (int j = -1; j <= 7; ++j) {
                    if (i >= 0 && i < size && j >= 0 && j < size) {
                        if (i < 7 && j < 7) { // TL
                            continue;
                        } else if (i < 7 && j > size - 8) { // TR
                            continue;
                        } else if (i > size - 8 && j < 7) { // BL
                            continue;
                        }
                    }
                    m[3 + i][3 + j] = false;
                }
            }
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0); // TL
            FinderPattern.apply(m, 0, 14); // TR
            FinderPattern.apply(m, 14, 0); // BL
        }

        public static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; ++i) {
                for (int j = 0; j < size; ++j) {
                    if (!isReserved(i, j)) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Payload overflow capacity.");
            }
            for (int i = 0; i < bits.length; ++i) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; ++i) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private static boolean isReserved(int row, int col) {
            return (row < 9 && col < 9) || (row < 9 && col > 11) || (row > 11 && col < 9);
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    if ((i == 0 || j == 0 || i == 6 || j == 6) ^ (i == 1 || j == 1 || i == 5 || j == 5)) {
                        if (row + i < m.length && col + j < m[0].length) {
                            m[row + i][col + j] = true;
                        }
                    }
                }
            }
            // Quiet zone
            for (int i = -1; i <= 7; ++i) {
                for (int j = -1; j <= 7; ++j) {
                    if (i < 0 || j < 0 || i >= 7 || j >= 7) {
                        if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length) {
                            m[row + i][col + j] = false;
                        }
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            boolean[][] expected = new boolean[7][7];
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    if ((i == 0 || j == 0 || i == 6 || j == 6) ^ (i == 1 || j == 1 || i == 5 || j == 5)) {
                        expected[i][j] = true;
                    }
                }
            }
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    if (row + i >= m.length || row + i < 0 || col + j >= m[0].length || row + i < 0) {
                        return false;
                    }
                    if (m[row + i][col + j] != expected[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; ++i) {
                for (int j = -1; j <= 7; ++j) {
                    if (i < 0 || j < 0 || i >= 7 || j >= 7) {
                        if (row + i >= 0 && row + i < 7 && col + j >= 0 && col + j < 7) {
                            quietZone.add(new int[]{row + i, col + j});
                        }
                    }
                }
            }
            return quietZone;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; ++i) {
                for (int j = 0; j < m[0].length; ++j) {
                    sb.append(m[i][j] ? "#" : ".");
                }
                if (i < m.length - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }

    private static class Validator {
        public static boolean isValid(boolean[][] m) {
            return checkDimensions(m)
                    && checkFindersAndQuietZones(m)
                    && checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) // TL
                    && FinderPattern.validate(m, 0, 14) // TR
                    && FinderPattern.validate(m, 14, 0); // BL
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[][] matrix = cloneMatrix(m);
            List<int[]> order = dataCellsOrder(matrix.length);
            boolean[] headerAndPayload = readHeaderAndPayload(matrix, order);
            int declaredLength = (headerAndPayload[0] & 0xFF);
            int expectedBytes = 1 + declaredLength + 1;
            if (order.size() < expectedBytes * 8) {
                return false;
            }
            byte[] packet = BitEncoder.fromBitsToBytes(headerAndPayload);
            byte declaredChecksum = packet[expectedBytes - 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i < expectedBytes - 1; ++i) {
                calculatedChecksum += packet[i];
                calculatedChecksum &= 0xFF;
            }
            return declaredChecksum == calculatedChecksum;
        }

        private static boolean[][] cloneMatrix(boolean[][] m) {
            boolean[][] clone = new boolean[m.length][m[0].length];
            for (int i = 0; i < m.length; ++i) {
                for (int j = 0; j < m[0].length; ++j) {
                    clone[i][j] = m[i][j];
                }
            }
            return clone;
        }

        private static boolean[] readHeaderAndPayload(boolean[][] m, List<int[]> order) {
            int bitCount = order.size();
            boolean[] headerAndPayload = new boolean[bitCount];
            for (int i = 0; i < bitCount; ++i) {
                int[] pos = order.get(i);
                if (pos[0] < m.length && pos[1] < m[0].length) {
                    headerAndPayload[i] = m[pos[0]][pos[1]];
                }
            }
            return headerAndPayload;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid QR code matrix.");
            }
            boolean[][] matrix = cloneMatrix(m);
            List<int[]> order = dataCellsOrder(matrix.length);
            boolean[] headerAndPayload = readHeaderAndPayload(matrix, order);
            int declaredLength = (headerAndPayload[0] & 0xFF);
            int expectedBytes = 1 + declaredLength + 1;
            if (order.size() < expectedBytes * 8) {
                throw new IllegalArgumentException("Payload overflow capacity.");
            }
            byte[] packet = BitEncoder.fromBitsToBytes(headerAndPayload);
            byte declaredChecksum = packet[expectedBytes - 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i < expectedBytes - 1; ++i) {
                calculatedChecksum += packet[i];
                calculatedChecksum &= 0xFF;
            }
            if (declaredChecksum != calculatedChecksum) {
                throw new IllegalArgumentException("Checksum mismatch.");
            }
            return new String(BitEncoder.fromBitsToBytes(headerAndPayload), 1, declaredLength, java.nio.charset.StandardCharsets.UTF_8);
        }

        private static boolean[][] cloneMatrix(boolean[][] m) {
            boolean[][] clone = new boolean[m.length][m[0].length];
            for (int i = 0; i < m.length; ++i) {
                for (int j = 0; j < m[0].length; ++j) {
                    clone[i][j] = m[i][j];
                }
            }
            return clone;
        }

        private static boolean[] readHeaderAndPayload(boolean[][] m, List<int[]> order) {
            int bitCount = order.size();
            boolean[] headerAndPayload = new boolean[bitCount];
            for (int i = 0; i < bitCount; ++i) {
                int[] pos = order.get(i);
                if (pos[0] < m.length && pos[1] < m[0].length) {
                    headerAndPayload[i] = m[pos[0]][pos[1]];
                }
            }
            return headerAndPayload;
        }
    }
}