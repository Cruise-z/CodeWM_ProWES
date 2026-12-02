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
        boolean[] packetBits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(21);
        ModuleMatrix.reserveFinderZones(matrix);
        ModuleMatrix.placeFinderPatterns(matrix);
        ModuleMatrix.writeBits(matrix, packetBits);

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
            checksum = (byte) (checksum % 256);

            byte[] packet = new byte[payload.length + 2];
            packet[0] = (byte) length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;

            return packet;
        }

        public static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; ++i) {
                for (int j = 0; j < 8; ++j) {
                    bits[i * 8 + j] = ((packet[i] >> (7 - j)) & 1) == 1;
                }
            }
            return bits;
        }

        public static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] packet = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; ++i) {
                packet[i / 8] = (byte) ((packet[i / 8] << 1) | (bits[i] ? 1 : 0));
            }
            return packet;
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
                    m[i][j] = true;
                }
            }
            for (int i = 0; i < 7; ++i) {
                for (int j = 14; j < 21; ++j) {
                    m[i][j] = true;
                }
            }
            for (int i = 14; i < 21; ++i) {
                for (int j = 0; j < 7; ++j) {
                    m[i][j] = true;
                }
            }

            FinderPattern.quietZone(m, 0, 0);
            FinderPattern.quietZone(m, 0, 14);
            FinderPattern.quietZone(m, 14, 0);
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, 14);
            FinderPattern.apply(m, 14, 0);
        }

        public static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; ++i) {
                for (int j = 0; j < size; ++j) {
                    if (!m[i][j]) {
                        order.add(new int[]{i, j});
                    }
                }
            }
            return order;
        }

        public static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(m.length);
            for (int i = 0; i < bits.length; ++i) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Payload overflow capacity.");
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
    }

    private static class FinderPattern {
        public static void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    if (i == 0 || j == 0 || i == 6 || j == 6) {
                        m[row + i][col + j] = true;
                    } else if (i == 1 || j == 1 || i == 5 || j == 5) {
                        m[row + i][col + j] = false;
                    } else if (i == 2 || j == 2 || i == 4 || j == 4) {
                        m[row + i][col + j] = true;
                    } else if (i == 3 && j == 3) {
                        m[row + i][col + j] = false;
                    }
                }
            }
            quietZone(m, row, col);
        }

        public static void quietZone(boolean[][] m, int row, int col) {
            for (int i = row - 1; i <= row + 7; ++i) {
                for (int j = col - 1; j <= col + 7; ++j) {
                    if (i >= 0 && i < m.length && j >= 0 && j < m[0].length) {
                        if ((i < row || j < col || i > row + 6 || j > col + 6)) {
                            m[i][j] = false;
                        }
                    }
                }
            }
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    boolean expected = (i == 0 || j == 0 || i == 6 || j == 6) ||
                                      (i == 1 || j == 1 || i == 5 || j == 5) ||
                                      (i == 2 || j == 2 || i == 4 || j == 4) ||
                                      (i == 3 && j == 3);
                    if (m[row + i][col + j] != expected) {
                        return false;
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = row - 1; i <= row + 7; ++i) {
                for (int j = col - 1; j <= col + 7; ++j) {
                    if (i >= 0 && i < 21 && j >= 0 && j < 21) {
                        if ((i < row || j < col || i > row + 6 || j > col + 6)) {
                            cells.add(new int[]{i, j});
                        }
                    }
                }
            }
            return cells;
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
            return checkDimensions(m) &&
                   checkFindersAndQuietZones(m) &&
                   checkHeaderAndChecksum(m);
        }

        public static boolean checkDimensions(boolean[][] m) {
            return m.length == 21 && m[0].length == 21;
        }

        public static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) &&
                   FinderPattern.validate(m, 0, 14) &&
                   FinderPattern.validate(m, 14, 0);
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[][] dataMatrix = cloneMatrix(m);

            // Read header, payload, and checksum
            int length = readHeaderByte(dataMatrix);
            byte[] payload = readPayloadBytes(dataMatrix, length);
            byte expectedChecksum = readChecksumByte(dataMatrix);
            byte calculatedChecksum = calculateChecksum(payload);

            return length <= ModuleMatrix.dataCellsOrder(21).size() / 8 - 1 &&
                   expectedChecksum == calculatedChecksum;
        }

        private static int readHeaderByte(boolean[][] m) {
            boolean[] headerBits = readHeader(m);
            return (headerBits[0] ? 1 : 0) * 128 +
                   (headerBits[1] ? 1 : 0) * 64 +
                   (headerBits[2] ? 1 : 0) * 32 +
                   (headerBits[3] ? 1 : 0) * 16 +
                   (headerBits[4] ? 1 : 0) * 8 +
                   (headerBits[5] ? 1 : 0) * 4 +
                   (headerBits[6] ? 1 : 0) * 2 +
                   (headerBits[7] ? 1 : 0);
        }

        private static boolean[] readHeader(boolean[][] m) {
            return ModuleMatrix.readBits(m, 8);
        }

        private static byte[] readPayloadBytes(boolean[][] m, int length) {
            boolean[][] dataMatrix = cloneMatrix(m);

            boolean[] payloadBits = ModuleMatrix.readBits(m, 8 + 8 * length);
            byte[] payloadBytes = new byte[length];

            for (int i = 0; i < length; ++i) {
                boolean[] byteBits = new boolean[8];
                for (int j = 0; j < 8; ++j) {
                    byteBits[j] = payloadBits[8 + i * 8 + j];
                }
                payloadBytes[i] = (byte) ((byteBits[0] ? 1 : 0) * 128 +
                                         (byteBits[1] ? 1 : 0) * 64 +
                                         (byteBits[2] ? 1 : 0) * 32 +
                                         (byteBits[3] ? 1 : 0) * 16 +
                                         (byteBits[4] ? 1 : 0) * 8 +
                                         (byteBits[5] ? 1 : 0) * 4 +
                                         (byteBits[6] ? 1 : 0) * 2 +
                                         (byteBits[7] ? 1 : 0));
            }

            return payloadBytes;
        }

        private static byte readChecksumByte(boolean[][] m) {
            boolean[][] dataMatrix = cloneMatrix(m);

            boolean[] headerAndPayloadBits = ModuleMatrix.readBits(m, 8 + 8 * readHeaderByte(m));
            boolean[] checksumBits = new boolean[8];
            for (int i = 0; i < 8; ++i) {
                checksumBits[i] = headerAndPayloadBits[8 + 8 * readHeaderByte(m) + i];
            }

            return (byte) ((checksumBits[0] ? 1 : 0) * 128 +
                           (checksumBits[1] ? 1 : 0) * 64 +
                           (checksumBits[2] ? 1 : 0) * 32 +
                           (checksumBits[3] ? 1 : 0) * 16 +
                           (checksumBits[4] ? 1 : 0) * 8 +
                           (checksumBits[5] ? 1 : 0) * 4 +
                           (checksumBits[6] ? 1 : 0) * 2 +
                           (checksumBits[7] ? 1 : 0));
        }

        private static byte calculateChecksum(byte[] payload) {
            int checksum = 0;
            for (byte b : payload) {
                checksum += (char) b;
            }
            return (byte) (checksum % 256);
        }

        private static boolean[][] cloneMatrix(boolean[][] m) {
            boolean[][] cloned = new boolean[m.length][m[0].length];
            for (int i = 0; i < m.length; ++i) {
                for (int j = 0; j < m[0].length; ++j) {
                    cloned[i][j] = m[i][j];
                }
            }
            return cloned;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid QR code matrix.");
            }

            int length = readHeaderByte(m);
            byte[] payloadBytes = readPayloadBytes(m, length);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }

        private static int readHeaderByte(boolean[][] m) {
            return Validator.readHeaderByte(m);
        }

        private static byte[] readPayloadBytes(boolean[][] m, int length) {
            return Validator.readPayloadBytes(m, length);
        }
    }
}