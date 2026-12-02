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
            byte[] result = new byte[bits.length / 8];
            for (int i = 0; i < result.length; i++) {
                result[i] = 0;
                for (int j = 0; j < 8; ++j) {
                    result[i] |= (bits[i * 8 + j] ? 1 : 0) << (7 - j);
                }
            }
            return result;
        }
    }

    private static class ModuleMatrix {
        public static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        public static void reserveFinderZones(boolean[][] m) {
            FinderPattern.applyTemplate(m, 0, 0);  // Top-left
            FinderPattern.applyTemplate(m, 0, 14); // Top-right
            FinderPattern.applyTemplate(m, 14, 0); // Bottom-left
        }

        public static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.applyTemplate(m, 0, 0);  // Top-left
            FinderPattern.applyTemplate(m, 0, 14); // Top-right
            FinderPattern.applyTemplate(m, 14, 0); // Bottom-left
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
            List<int[]> order = dataCellsOrder(21);
            if (order.size() < bits.length) {
                throw new IllegalArgumentException("Payload too large");
            }
            for (int i = 0; i < bits.length; ++i) {
                int[] pos = order.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        public static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(21);
            boolean[] result = new boolean[bitCount];
            for (int i = 0; i < bitCount; ++i) {
                int[] pos = order.get(i);
                result[i] = m[pos[0]][pos[1]];
            }
            return result;
        }

        private static boolean isReserved(int row, int col) {
            return FinderPattern.isInTemplate(row, col, 0, 0) ||
                   FinderPattern.isInTemplate(row, col, 0, 14) ||
                   FinderPattern.isInTemplate(row, col, 14, 0);
        }
    }

    private static class FinderPattern {
        public static final int TEMPLATE_SIZE = 7;
        public static final int QUIT_ZONE = 1;

        public static void applyTemplate(boolean[][] m, int row, int col) {
            for (int i = -QUIT_ZONE; i <= TEMPLATE_SIZE + QUIT_ZONE; ++i) {
                for (int j = -QUIT_ZONE; j <= TEMPLATE_SIZE + QUIT_ZONE; ++j) {
                    int patternRow = row + i;
                    int patternCol = col + j;
                    if (patternRow >= 0 && patternRow < m.length && patternCol >= 0 && patternCol < m[0].length) {
                        if (i >= 0 && i < TEMPLATE_SIZE && j >= 0 && j < TEMPLATE_SIZE) {
                            if (i == 0 || j == 0 || i == TEMPLATE_SIZE - 1 || j == TEMPLATE_SIZE - 1) {
                                m[patternRow][patternCol] = true;  // Outer black border
                            } else if (i == 1 || j == 1 || i == TEMPLATE_SIZE - 2 || j == TEMPLATE_SIZE - 2) {
                                m[patternRow][patternCol] = false; // Inner white ring
                            } else if (i == 2 || j == 2 || i == TEMPLATE_SIZE - 3 || j == TEMPLATE_SIZE - 3) {
                                m[patternRow][patternCol] = true;  // Inner black ring
                            } else if (i == 3 && j == 3) {
                                m[patternRow][patternCol] = false; // Center
                            }
                        } else {
                            m[patternRow][patternCol] = false;     // Quiet zone
                        }
                    }
                }
            }
        }

        public static boolean isInTemplate(int row, int col, int templateRow, int templateCol) {
            return (row >= templateRow - QUIT_ZONE && row < templateRow + TEMPLATE_SIZE + QUIT_ZONE &&
                    col >= templateCol - QUIT_ZONE && col < templateCol + TEMPLATE_SIZE + QUIT_ZONE);
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int i = -QUIT_ZONE; i <= TEMPLATE_SIZE + QUIT_ZONE; ++i) {
                for (int j = -QUIT_ZONE; j <= TEMPLATE_SIZE + QUIT_ZONE; ++j) {
                    int patternRow = row + i;
                    int patternCol = col + j;
                    if (patternRow >= 0 && patternRow < m.length && patternCol >= 0 && patternCol < m[0].length) {
                        if (i >= 0 && i < TEMPLATE_SIZE && j >= 0 && j < TEMPLATE_SIZE) {
                            if (i == 0 || j == 0 || i == TEMPLATE_SIZE - 1 || j == TEMPLATE_SIZE - 1) {
                                if (!m[patternRow][patternCol]) return false; // Outer black border
                            } else if (i == 1 || j == 1 || i == TEMPLATE_SIZE - 2 || j == TEMPLATE_SIZE - 2) {
                                if (m[patternRow][patternCol]) return false;  // Inner white ring
                            } else if (i == 2 || j == 2 || i == TEMPLATE_SIZE - 3 || j == TEMPLATE_SIZE - 3) {
                                if (!m[patternRow][patternCol]) return false;  // Inner black ring
                            } else if (i == 3 && j == 3) {
                                if (m[patternRow][patternCol]) return false;  // Center
                            }
                        } else {
                            if (m[patternRow][patternCol]) return false;  // Quiet zone
                        }
                    }
                }
            }
            return true;
        }
    }

    private static class Renderer {
        public static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; ++i) {
                for (int j = 0; j < m[0].length; ++j) {
                    sb.append(m[i][j] ? '#' : '.');
                }
                if (i < m.length - 1) {
                    sb.append('\n');
                }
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
            boolean[] headerAndPayloadWithChecksum = ModuleMatrix.readBits(m, 196);
            byte length = (byte) BitEncoder.fromBitsToBytes(new boolean[]{headerAndPayloadWithChecksum[0]}).length;
            byte expectedChecksum = (byte) (BitEncoder.fromBitsToBytes(new boolean[]{headerAndPayloadWithChecksum[194], headerAndPayloadWithChecksum[195]})[0]);
            byte calculatedChecksum = 0;
            for (int i = 0; i < length; ++i) {
                calculatedChecksum += BitEncoder.fromBitsToBytes(new boolean[]{
                        headerAndPayloadWithChecksum[1 + i * 8],
                        headerAndPayloadWithChecksum[2 + i * 8],
                        headerAndPayloadWithChecksum[3 + i * 8],
                        headerAndPayloadWithChecksum[4 + i * 8],
                        headerAndPayloadWithChecksum[5 + i * 8],
                        headerAndPayloadWithChecksum[6 + i * 8],
                        headerAndPayloadWithChecksum[7 + i * 8],
                        headerAndPayloadWithChecksum[8 + i * 8]
                })[0];
            }
            return length <= 194 && expectedChecksum == (calculatedChecksum % 256);
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid QR code matrix");
            }
            boolean[] headerAndPayloadWithChecksum = ModuleMatrix.readBits(m, 196);
            byte length = (byte) BitEncoder.fromBitsToBytes(new boolean[]{
                    headerAndPayloadWithChecksum[0]
            }).length;
            byte[] payloadBytes = new byte[length];
            for (int i = 0; i < length; ++i) {
                payloadBytes[i] = BitEncoder.fromBitsToBytes(new boolean[]{
                        headerAndPayloadWithChecksum[1 + i * 8],
                        headerAndPayloadWithChecksum[2 + i * 8],
                        headerAndPayloadWithChecksum[3 + i * 8],
                        headerAndPayloadWithChecksum[4 + i * 8],
                        headerAndPayloadWithChecksum[5 + i * 8],
                        headerAndPayloadWithChecksum[6 + i * 8],
                        headerAndPayloadWithChecksum[7 + i * 8],
                        headerAndPayloadWithChecksum[8 + i * 8]
                })[0];
            }
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}