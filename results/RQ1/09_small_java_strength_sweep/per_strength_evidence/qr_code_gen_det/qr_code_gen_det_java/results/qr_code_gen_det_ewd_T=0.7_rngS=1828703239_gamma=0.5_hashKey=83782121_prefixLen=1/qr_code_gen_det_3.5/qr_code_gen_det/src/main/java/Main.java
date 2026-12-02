import java.util.ArrayList;
import java.util.List;

class Main {
    public static final int MATRIX_SIZE = 21;

    public static void main(String[] args) {
        String payload = "HELLO";
        try {
            boolean[][] matrix = encodeToMatrix(payload);
            String ascii = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String decodedPayload = detectPayload(matrix);
            if (!isValid || !decodedPayload.equals(payload)) {
                throw new RuntimeException("Validation failed");
            }
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        byte[] utf8Bytes = BitEncoder.utf8Bytes(payload);
        byte[] packet = BitEncoder.buildPacket(utf8Bytes);
        boolean[] bits = BitEncoder.toBitsMSB(packet);

        boolean[][] matrix = ModuleMatrix.newMatrix(MATRIX_SIZE);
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
            if (payload.length > MATRIX_SIZE * MATRIX_SIZE - 138 / 8) { // 138 bits reserved
                throw new IllegalArgumentException("Payload overflow");
            }
            byte length = (byte) payload.length;
            byte checksum = 0;
            for (byte b : payload) {
                checksum += b;
            }
            byte[] packet = new byte[payload.length + 2];
            packet[0] = length;
            System.arraycopy(payload, 0, packet, 1, payload.length);
            packet[packet.length - 1] = checksum;
            return packet;
        }

        static boolean[] toBitsMSB(byte[] packet) {
            boolean[] bits = new boolean[packet.length * 8];
            for (int i = 0; i < packet.length; ++i) {
                for (int j = 0; j < 8; ++j) {
                    bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
                }
            }
            return bits;
        }

        static byte[] fromBitsToBytes(boolean[] bits) {
            byte[] packet = new byte[bits.length / 8];
            for (int i = 0; i < bits.length; ++i) {
                if (bits[i]) {
                    packet[i / 8] |= 0x80 >>> (i % 8);
                }
            }
            return packet;
        }
    }

    static class ModuleMatrix {
        static boolean[][] newMatrix(int size) {
            return new boolean[size][size];
        }

        static void reserveFinderZones(boolean[][] m) {
            for (int i = -2; i < 10; ++i) {
                for (int j = -2; j < 10; ++j) {
                    int[] pos = {0 + i, 0 + j};
                    setQuietZone(m, 0 + i, 0 + j);
                    setQuietZone(m, 0 + i, 14 + j);
                    setQuietZone(m, 14 + i, 0 + j);
                }
            }
        }

        static void setQuietZone(boolean[][] m, int row, int col) {
            if (row >= 0 && row < m.length && col >= 0 && col < m[0].length) {
                m[row][col] = false;
            }
        }

        static void placeFinderPatterns(boolean[][] m) {
            FinderPattern.apply(m, 0, 0);
            FinderPattern.apply(m, 0, 14);
            FinderPattern.apply(m, 14, 0);
        }

        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new ArrayList<>();
            for (int i = 0; i < size; ++i) {
                for (int j = 0; j < size; ++j) {
                    int[] pos = {i, j};
                    if (!isReserved(pos)) {
                        order.add(pos);
                    }
                }
            }
            return order;
        }

        static boolean isReserved(int[] pos) {
            return (pos[0] < 7 && pos[1] < 7) ||
                   (pos[0] < 7 && pos[1] > MATRIX_SIZE - 7) ||
                   (pos[0] > MATRIX_SIZE - 7 && pos[1] < 7);
        }

        static void writeBits(boolean[][] m, boolean[] bits) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            for (int i = 0; i < bits.length && i < order.size(); ++i) {
                m[order.get(i)[0]][order.get(i)[1]] = bits[i];
            }
            if (bits.length > order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
        }

        static boolean[] readBits(boolean[][] m, int bitCount) {
            List<int[]> order = dataCellsOrder(MATRIX_SIZE);
            boolean[] bits = new boolean[bitCount];
            for (int i = 0; i < bitCount && i < order.size(); ++i) {
                bits[i] = m[order.get(i)[0]][order.get(i)[1]];
            }
            return bits;
        }
    }

    static class FinderPattern {
        static final boolean[][] TEMPLATE = {
            {true,  true,  true,  true,  true,  true,  true},
            {true,  false, false, false, false, false, true},
            {true,  false,  true,  true,  true,  false, true},
            {true,  false,  true,  false,  true,  false, true},
            {true,  false,  true,  true,  true,  false, true},
            {true,  false, false, false, false, false, true},
            {true,  true,  true,  true,  true,  true,  true}
        };

        static void apply(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    m[row + i][col + j] = TEMPLATE[i][j];
                }
            }
        }

        static boolean validate(boolean[][] m, int row, int col) {
            for (int i = 0; i < 7; ++i) {
                for (int j = 0; j < 7; ++j) {
                    if (m[row + i][col + j] != TEMPLATE[i][j]) {
                        return false;
                    }
                }
            }
            return validateQuietZone(m, row, col) && validateQuietZone(m, row, col + 14) && validateQuietZone(m, row + 14, col);
        }

        static boolean validateQuietZone(boolean[][] m, int row, int col) {
            for (int i = -2; i < 10; ++i) {
                for (int j = -2; j < 10; ++j) {
                    int[] pos = {row + i, col + j};
                    if (isReserved(pos) && m[pos[0]][pos[1]]) {
                        return false;
                    }
                }
            }
            return true;
        }

        static List<int[]> quietZoneCells(int row, int col) {
            List<int[]> quietZone = new ArrayList<>();
            for (int i = -2; i < 10; ++i) {
                for (int j = -2; j < 10; ++j) {
                    int[] pos = {row + i, col + j};
                    if (isReserved(pos)) {
                        quietZone.add(pos);
                    }
                }
            }
            return quietZone;
        }
    }

    static class Renderer {
        static String toAscii(boolean[][] m) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < m.length; ++i) {
                for (int j = 0; j < m[0].length; ++j) {
                    sb.append(m[i][j] ? "#" : ".");
                }
                if (i != m.length - 1) {
                    sb.append("\n");
                }
            }
            return sb.toString();
        }
    }

    static class Validator {
        static boolean isValid(boolean[][] m) {
            return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
        }

        static boolean checkDimensions(boolean[][] m) {
            return m.length == MATRIX_SIZE && m[0].length == MATRIX_SIZE;
        }

        static boolean checkFindersAndQuietZones(boolean[][] m) {
            return FinderPattern.validate(m, 0, 0) && FinderPattern.validate(m, 0, 14) && FinderPattern.validate(m, 14, 0);
        }

        static boolean checkHeaderAndChecksum(boolean[][] m) {
            boolean[] headerAndPayloadWithCheck = ModuleMatrix.readBits(m, 136);
            byte length = (byte) ((headerAndPayloadWithCheck[0] << 7) +
                                    (headerAndPayloadWithCheck[1] << 6) +
                                    (headerAndPayloadWithCheck[2] << 5) +
                                    (headerAndPayloadWithCheck[3] << 4) +
                                    (headerAndPayloadWithCheck[4] << 3) +
                                    (headerAndPayloadWithCheck[5] << 2) +
                                    (headerAndPayloadWithCheck[6] << 1) +
                                    (headerAndPayloadWithCheck[7]     ));
            if (length > MATRIX_SIZE * MATRIX_SIZE - 138 / 8) {
                return false;
            }
            boolean[] payloadBits = new boolean[length * 8];
            System.arraycopy(headerAndPayloadWithCheck, 8, payloadBits, 0, payloadBits.length);
            byte calculatedChecksum = 0;
            for (int i = 0; i < payloadBits.length; ++i) {
                if (payloadBits[i]) {
                    calculatedChecksum += (i / 8);
                }
            }
            byte receivedChecksum = (byte) ((headerAndPayloadWithCheck[8 + length * 8] << 7) +
                                           (headerAndPayloadWithCheck[9 + length * 8] << 6) +
                                           (headerAndPayloadWithCheck[10 + length * 8] << 5) +
                                           (headerAndPayloadWithCheck[11 + length * 8] << 4) +
                                           (headerAndPayloadWithCheck[12 + length * 8] << 3) +
                                           (headerAndPayloadWithCheck[13 + length * 8] << 2) +
                                           (headerAndPayloadWithCheck[14 + length * 8] << 1) +
                                           (headerAndPayloadWithCheck[15 + length * 8]    ));
            return calculatedChecksum == receivedChecksum;
        }
    }

    static class Detector {
        static String decode(boolean[][] m) {
            if (!Validator.isValid(m)) {
                throw new IllegalArgumentException("Invalid matrix");
            }
            boolean[] headerAndPayloadWithCheck = ModuleMatrix.readBits(m, 136);
            byte length = (byte) ((headerAndPayloadWithCheck[0] << 7) +
                                    (headerAndPayloadWithCheck[1] << 6) +
                                    (headerAndPayloadWithCheck[2] << 5) +
                                    (headerAndPayloadWithCheck[3] << 4) +
                                    (headerAndPayloadWithCheck[4] << 3) +
                                    (headerAndPayloadWithCheck[5] << 2) +
                                    (headerAndPayloadWithCheck[6] << 1) +
                                    (headerAndPayloadWithCheck[7]    ));
            boolean[] payloadBits = new boolean[length * 8];
            System.arraycopy(headerAndPayloadWithCheck, 8, payloadBits, 0, payloadBits.length);
            byte[] payloadBytes = BitEncoder.fromBitsToBytes(payloadBits);
            return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
        }
    }
}

## Code: src/test/java/MainTest.java
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    public void testMain() {
        Main.main(new String[]{});
    }

    @Test
    public void testEncodeDecodeRoundTrip() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        String decodedPayload = Main.detectPayload(matrix);
        assertEquals(payload, decodedPayload);
    }

    @Test
    public void testCorruptionRejectionDataBit() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[2][2] = !matrix[2][2]; // Corrupt a data bit
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }

    @Test
    public void testCorruptionRejectionFinder() {
        String payload = "TEST";
        boolean[][] matrix = Main.encodeToMatrix(payload);
        matrix[2][2] = !matrix[2][2]; // Corrupt a finder pattern cell
        assertFalse(Main.validate(matrix));
        assertThrows(IllegalArgumentException.class, () -> Main.detectPayload(matrix));
    }
}