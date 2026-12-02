import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean validationResult = validate(matrix);
        String decodedPayload = detectPayload(matrix);
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] payloadBytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(payloadBytes);
        boolean[] dataBits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, dataBits);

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
            byte lengthByte = (byte) length;
            byte checksum = (byte) (sum(payload) % 256);
            byte[] packet = new byte[2 + length];
            packet[0] = lengthByte;
            System.arraycopy(payload, 0, packet, 1, length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; ++i) {
                for (int b = 0; b < 8; ++b) {
                    bits[i * 8 + 7 - b] = (packet[i] & (1 << b)) != 0;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] packet = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; ++i) {
                packet[i / 8] |= (bits[i] ? 1 : 0) << (7 - i % 8);
            }
            return packet;
        }

        private static int sum(byte[] arr) {
            int result = 0;
            for (byte value : arr) {
                result += (value & 0xFF);
            }
            return result;
        }
    }

    private static class ModuleMatrix {
        public static boolean[][] newMatrix(int size) {
            boolean[][] matrix = new boolean[size][size];
            for (boolean[] row : matrix) {
                for (int i = 0; i < row.length; ++i) {
                    row[i] = false;
                }
            }
            return matrix;
        }

        public static void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    m[i][j] = true;     // TL
                    m[21 - 7 + i][j] = true;  // BL
                    m[i][21 - 7 + j] = true;  // TR
                }
            }
            FinderPattern.applyQuiets(m, 0, 0);       // TL
            FinderPattern.applyQuiets(m, 14, 0);      // BL
            FinderPattern.applyQuiets(m, 0, 14);      // TR
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);       // TL
            FinderPattern.apply(m, 14, 0);      // BL
            FinderPattern.apply(m, 0, 14);      // TR
        }

        public static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; ++i) {
                for (int j = 0; j < size; ++j) {
                    if (!reserved(i, j)) {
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
            boolean[] bits = new boolean[bitCount];
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bitCount; ++i) {
                int[] pos = order.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }

        private static boolean reserved(int row, int col) {
            return (row < 7 && col < 7) || (row < 7 && col > 13) || (row > 13 && col < 7);
        }
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    if ((i == 0 || j == 0 || i == 6 || j == 6) || (i == 1 || j == 1 || i == 5 || j == 5) || (i == 2 || j == 2 || i == 4 || j == 4)) {
                        m[row + i][col + j] = true;
                    } else {
                        m[row + i][col + j] = false;
                    }
                }
            }
            applyQuiets(m, row, col);
        }

        public static void applyQuiets(boolean[][] m, int row, int col) {
            for (int i = -1; i <= 7; ++i) {
                for (int j = -1; j <= 7; ++j) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length) {
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    boolean expected = ((i == 0 || j == 0 || i == 6 || j == 6) || (i == 1 || j == 1 || i == 5 || j == 5) || (i == 2 || j == 2 || i == 4 || j == 4))
                            ? true : false;
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quiets = new ArrayList<>();
            for (int i = -1; i <= 7; ++i) {
                for (int j = -1; j <= 7; ++j) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) continue;
                    quiets.add(new int[]{row + i, col + j});
                }
            }
            return quiets;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (boolean[] row : m) {
                for (boolean cell : row) {
                    sb.append(cell ? "#" : ".");
                }
                sb.append("\n");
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
            return m != null && m.length == 21 && m[0] != null && m[0].length == 21;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0)       // TL
                    && FinderPattern.validate(m, 14, 0)      // BL
                    && FinderPattern.validate(m, 0, 14);      // TR
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[][] dataOnly = cloneMatrix(m);
            ModuleMatrix.writeBits(dataOnly, new boolean[ModuleMatrix.newMatrix(21).length * ModuleMatrix.newMatrix(21)[0].length]);

            boolean[] headerAndPayloadWithCheck = ModuleMatrix.readBits(m, 185);
            boolean[] headerAndPayloadWithoutCheck = new boolean[headerAndPayloadWithCheck.length - 1];
            System.arraycopy(headerAndPayloadWithCheck, 0, headerAndPayloadWithoutCheck, 0, 177);

            byte expectedHeader = (byte) (headerAndPayloadWithCheck[0] | headerAndPayloadWithCheck[1] << 1 | headerAndPayloadWithCheck[2] << 2 | headerAndPayloadWithCheck[3] << 3 |
                    headerAndPayloadWithCheck[4] << 4 | headerAndPayloadWithCheck[5] << 5 | headerAndPayloadWithCheck[6] << 6 | headerAndPayloadWithCheck[7] << 7);
            int expectedPayloadLength = expectedHeader;
            if (headerAndPayloadLength() != expectedHeader) {
                return false;
            }

            byte calculatedChecksum = (byte) (sum(BitEncoder.fromBitsToBytes(headerAndPayloadWithoutCheck)) % 256);
            byte receivedChecksum = (byte) (headerAndPayloadWithCheck[177] | headerAndPayloadWithCheck[178] << 1 | headerAndPayloadWithCheck[179] << 2 | headerAndPayloadWithCheck[180] << 3 |
                    headerAndPayloadWithCheck[181] << 4 | headerAndPayloadWithCheck[182] << 5 | headerAndPayloadWithCheck[183] << 6 | headerAndPayloadWithCheck[184] << 7);

            return calculatedChecksum == receivedChecksum;
        }

        private static int headerAndPayloadLength() {
            return 177;
        }

        private static boolean[][] cloneMatrix(boolean[][] matrix) {
            boolean[][] clone = new boolean[matrix.length][matrix[0].length];
            for (int i = 0; i < matrix.length; ++i) {
                for (int j = 0; j < matrix[i].length; ++j) {
                    clone[i][j] = matrix[i][j];
                }
            }
            return clone;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid QR code matrix.");
            }

            boolean[] headerAndPayloadWithCheck = ModuleMatrix.readBits(m, 185);
            boolean[] headerAndPayloadWithoutCheck = new boolean[headerAndPayloadWithCheck.length - 1];
            System.arraycopy(headerAndPayloadWithCheck, 0, headerAndPayloadWithoutCheck, 0, 177);

            byte expectedHeader = (byte) (headerAndPayloadWithCheck[0] | headerAndPayloadWithCheck[1] << 1 | headerAndPayloadWithCheck[2] << 2 | headerAndPayloadWithCheck[3] << 3 |
                    headerAndPayloadWithCheck[4] << 4 | headerAndPayloadWithCheck[5] << 5 | headerAndPayloadWithCheck[6] << 6 | headerAndPayloadWithCheck[7] << 7);
            int payloadLength = expectedHeader;

            byte[] payloadBytes = BitEncoder.fromBitsToBytes(headerAndPayloadWithoutCheck);
            return new String(payloadBytes, 0, payloadLength, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}