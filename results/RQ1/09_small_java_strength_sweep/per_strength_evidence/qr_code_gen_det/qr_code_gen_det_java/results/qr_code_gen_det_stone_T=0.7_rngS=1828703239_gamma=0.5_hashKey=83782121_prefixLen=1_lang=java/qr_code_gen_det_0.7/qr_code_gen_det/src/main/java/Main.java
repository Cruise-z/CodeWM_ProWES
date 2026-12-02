import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String asciiRendering = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure all operations are deterministic and side-effect-free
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

    static class BitEncoder {
        static byte[] utf8Bytes(String s) {
            return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
        }

        static byte[] buildPacket(byte[] payload) {
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            checksum %= 256;

            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;

            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; i++) {
                for (int j = 0; j < 8; j++) {
                    bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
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
    }

    static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int i = 0; i < 7; i++) {
                for (int j = 0; j < 7; j++) {
                    m[i][j] = true; // Placeholder for top-left finder
                    m[i][m.length - 7 + j] = true; // Placeholder for top-right finder
                    m[m.length - 7 + i][j] = true; // Placeholder for bottom-left finder
                }
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0); // Top-left
            FinderPattern.apply(m, 0, m.length - 7); // Top-right
            FinderPattern.apply(m, m.length - 7, 0); // Bottom-left
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> coordinates = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    if (!isReserved(i, j)) {
                        coordinates.add(new int[]{i, j});
                    }
                }
            }
            return coordinates;
        }

        private static boolean isReserved(int row, int col) {
            // Check if the cell is part of any finder pattern or quiet zone
            return (row < 7 && col < 7) || (row < 7 && col >= (21 - 7)) || (row >= (21 - 7) && col < 7);
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            if (bits.length > coordinates.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            for (int i = 0; i < bits.length; i++) {
                int[] pos = coordinates.get(i);
                m[pos[0]][pos[1]] = bits[i];
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> coordinates = dataCellsOrder(m.length);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount; i++) {
                int[] pos = coordinates.get(i);
                bits[i] = m[pos[0]][pos[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static void apply(boolean[][] m, int row, int col) {
            // Apply 7x7 finder pattern with quiet zone
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                        // Inner 7x7 pattern
                        if (i == 0 || i == 6 || j == 0 || j == 6) {
                            m[row + i][col + j] = true; // Outer border
                        } else if (i == 1 || i == 5 || j == 1 || j == 5) {
                            m[row + i][col + j] = false; // Inner white ring
                        } else if (i == 2 || i == 4 || j == 2 || j == 4) {
                            m[row + i][col + j] = true; // Inner black core
                        } else if (i == 3 && j == 3) {
                            m[row + i][col + j] = false; // Center white dot
                        }
                    } else {
                        // Quiet zone
                        m[row + i][col + j] = false;
                    }
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            // Validate 7x7 finder pattern and quiet zone
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i >= 0 && i < 7 && j >= 0 && j < 7) {
                        if (i == 0 || i == 6 || j == 0 || j == 6) {
                            if (!m[row + i][col + j]) return false; // Outer border
                        } else if (i == 1 || i == 5 || j == 1 || j == 5) {
                            if (m[row + i][col + j]) return false; // Inner white ring
                        } else if (i == 2 || i == 4 || j == 2 || j == 4) {
                            if (!m[row + i][col + j]) return false; // Inner black core
                        } else if (i == 3 && j == 3) {
                            if (m[row + i][col + j]) return false; // Center white dot
                        }
                    } else {
                        if (m[row + i][col + j]) return false; // Quiet zone
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -1; i <= 7; i++) {
                for (int j = -1; j <= 7; j++) {
                    if (i < 0 || i > 6 || j < 0 || j > 6) {
                        quietZone.add(new int[]{row + i, col + j});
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
                for (boolean cell : row) {
                    sb.append(cell ? '#' : '.');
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
            return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, m.length - 7) && FinderPattern.validate(m, m.length - 7, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] bits = ModuleMatrix.readBits(m, 192); // Read up to 192 bits for header and payload
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);
            if (bytes.length < 2) return false; // Must have at least header and checksum

            byte expectedLength = bytes[0];
            byte checksum = bytes[bytes.length - 1];
            byte calculatedChecksum = 0;
            for (int i = 1; i < bytes.length - 1; i++) {
                calculatedChecksum += bytes[i];
            }
            calculatedChecksum %= 256;

            return bytes.length - 2 == expectedLength && checksum == calculatedChecksum;
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }

            boolean[] bits = ModuleMatrix.readBits(m, 192); // Read up to 192 bits for header and payload
            byte[] bytes = BitEncoder.fromBitsToBytes(bits);

            byte length = bytes[0];
            byte[] payloadBytes = new byte[length];
            System.arraycopy(bytes, 1, payloadBytes, 0, length);

            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}