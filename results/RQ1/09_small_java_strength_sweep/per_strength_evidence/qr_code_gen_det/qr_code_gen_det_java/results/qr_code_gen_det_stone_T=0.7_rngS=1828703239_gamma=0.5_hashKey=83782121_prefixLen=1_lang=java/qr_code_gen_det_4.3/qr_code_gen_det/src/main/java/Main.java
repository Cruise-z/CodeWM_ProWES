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
        public static final int QUIET_ZONE = 1;

        public static void applyTemplate(boolean[][] m, int row, int col) {
            for (int i = -QUIET_ZONE; i <= TEMPLATE_SIZE + QUIET_ZONE; ++i) {
                for (int j = -QUIET_ZONE; j <= TEMPLATE_SIZE + QUIET_ZONE; ++j) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                        boolean pixel = (i % 2 == 0 && j % 2 == 0) || (i % 2 != 0 && j % 2 != 0 && Math.max(i, j) % 2 == 1);
                        if (row + i >= 0 && row + i < m.length && col + j >= 0 && col + j < m[0].length) {
                            if (Math.abs(i) > QuiET_ZONE || Math.abs(j) > QuiET_ZONE) {
                                m[row + i][col + j] = pixel;
                            }
                        }
                    }
                }
            }
        }

        public static boolean isInTemplate(int row, int col, int baseRow, int baseCol) {
            int relativeRow = row - baseRow;
            int relativeCol = col - baseCol;
            return relativeRow >= -QUIET_ZONE && relativeRow < TEMPLATE_SIZE + QUIET_ZONE &&
                   relativeCol >= -QUIET_ZONE && relativeCol < TEMPLATE_SIZE + QUIET_ZONE;
        }

        public static boolean validate(boolean[][] m, int row, int col) {
            for (int i = -QUIET_ZONE; i <= TEMPLATE_SIZE + QUIET_ZONE; ++i) {
                for (int j = -QUIET_ZONE; j <= TEMPLATE_SIZE + QUIET_ZONE; ++j) {
                    boolean expectedPixel = (i >= 0 && i < 7 && j >= 0 && j < 7) &&
                                            (i % 2 == 0 && j % 2 == 0) || (i % 2 != 0 && j % 2 != 0 && Math.max(i, j) % 2 == 1);
                    int currentRow = row + i;
                    int currentCol = col + j;
                    if (currentRow >= 0 && currentRow < m.length && currentCol >= 0 && currentCol < m[0].length) {
                        if (Math.abs(i) > QUIET_ZONE || Math.abs(j) > QUIET_ZONE) {
                            if (m[currentRow][currentCol] != expectedPixel) {
                                return false;
                            }
                        } else if (m[currentRow][currentCol]) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        public static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> cells = new ArrayList<>();
            for (int i = -QUIET_ZONE; i <= TEMPLATE_SIZE + QUIET_ZONE; ++i) {
                for (int j = -QUIET_ZONE; j <= TEMPLATE_SIZE + QUIET_ZONE; ++j) {
                    if (Math.abs(i) <= QUIET_ZONE || Math.abs(j) <= QUIET_ZONE) {
                        cells.add(new int[]{row + i, col + j});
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
            return FinderPattern.validate(m, 0, 0) &&  // Top-left
                   FinderPattern.validate(m, 0, 14) && // Top-right
                   FinderPattern.validate(m, 14, 0); // Bottom-left
        }

        public static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] headerAndData = ModuleMatrix.readBits(m, 196);
            byte length = (byte) (headerAndData[0] ? 1 : 0);
            for (int i = 1; i < 8; ++i) {
                length <<= 1;
                if (headerAndData[i]) {
                    length |= 1;
                }
            }

            byte[] payloadBytes = BitEncoder.fromBitsToBytes(headerAndData);
            byte calculatedChecksum = 0;
            for (int i = 1; i < 1 + length; ++i) {
                calculatedChecksum += payloadBytes[i];
            }
            calculatedChecksum = (byte) (calculatedChecksum % 256);

            return length >= 0 && length <= 17 && payloadBytes[1 + length] == calculatedChecksum;
        }
    }

    private static class Detector {
        public static String decode(boolean[][] m) {
            if (!Validator.checkDimensions(m) || !Validator.checkFindersAndQuietZones(m)) {
                throw new IllegalArgumentException("Invalid QR code dimensions or finder patterns");
            }

            boolean[] headerAndData = ModuleMatrix.readBits(m, 196);
            byte length = (byte) (headerAndData[0] ? 1 : 0);
            for (int i = 1; i < 8; ++i) {
                length <<= 1;
                if (headerAndData[i]) {
                    length |= 1;
                }
            }

            byte calculatedChecksum = 0;
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(headerAndData);
            for (int i = 1; i < 1 + length; ++i) {
                calculatedChecksum += payloadBytes[i];
            }
            calculatedChecksum = (byte) (calculatedChecksum % 256);

            if (calculatedChecksum != payloadBytes[1 + length]) {
                throw new IllegalArgumentException("Checksum mismatch in QR code data");
            }

            return new String(BitEncoder.fromBitsToBytes(headerAndData), 1, length, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}