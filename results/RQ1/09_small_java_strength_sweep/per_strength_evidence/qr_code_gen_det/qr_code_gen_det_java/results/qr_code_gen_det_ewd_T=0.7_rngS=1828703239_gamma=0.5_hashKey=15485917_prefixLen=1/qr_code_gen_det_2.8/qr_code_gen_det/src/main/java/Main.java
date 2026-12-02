import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            String fixturePayload = "HELLO";
            boolean[][] matrix = encodeToMatrix(fixturePayload);
            String asciiRepresentation = renderAscii(matrix);
            boolean isValid = validate(matrix);
            String detectedPayload = detectPayload(matrix);

            // Asserting correctness in a headless manner
            assert isValid;
            assert fixturePayload.equals(detectedPayload);
        } catch (IllegalArgumentException e) {
            // Handle unexpected errors
            e.printStackTrace();
        }
    }

    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder bitEncoder = new BitEncoder();
        byte[] payloadBytes = bitEncoder.utf8Bytes(payload);
        byte[] packet = bitEncoder.buildPacket(payloadBytes);
        boolean[] bits = bitEncoder.toBitsMSB(packet);

        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        moduleMatrix.writeBits(matrix, bits);
        return matrix;
    }

    public static String renderAscii(boolean[][] matrix) {
        Renderer renderer = new Renderer();
        return renderer.toAscii(matrix);
    }

    public static boolean validate(boolean[][] matrix) {
        Validator validator = new Validator();
        return validator.isValid(matrix);
    }

    public static String detectPayload(boolean[][] matrix) {
        Detector detector = new Detector();
        return detector.decode(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        if (payload.length > 255) {
            throw new IllegalArgumentException("Payload too large");
        }

        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length; // Length
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = calculateChecksum(payload); // Checksum
        return packet;
    }

    private byte calculateChecksum(byte[] payload) {
        int sum = 0;
        for (byte b : payload) {
            sum += b & 0xFF;
        }
        return (byte) (sum % 256);
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = (packet[i] & (1 << (7 - j))) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                bytes[i] = (byte) ((bytes[i] << 1) | (bits[i * 8 + j] ? 1 : 0));
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;
    public static final int FINDERS = 3;
    public static final int QUIET_ZONE_SIZE = 1;
    public static final int FINDER_PATT_SIZE = 7;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int i = 0; i < FINDERS; i++) {
            int row = (i == 0 || i == 2) ? 0 : 14;
            int col = (i == 0 || i == 1) ? 0 : 14;
            for (int r = row - QUIET_ZONE_SIZE; r <= row + FINDER_PATT_SIZE + QUIET_ZONE_SIZE - 1; r++) {
                for (int c = col - QUIET_ZONE_SIZE; c <= col + FINDER_PATT_SIZE + QUIET_ZONE_SIZE - 1; c++) {
                    if (r >= 0 && r < MATRIX_SIZE && c >= 0 && c < MATRIX_SIZE) {
                        m[r][c] = false; // Reserve cells for finder and quiet zones
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        fp.apply(m, 0, 0);
        fp.apply(m, 0, 14);
        fp.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> coordinates = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                int[] coord = {i, j};
                if (!isReserved(coord)) {
                    coordinates.add(coord);
                }
            }
        }
        return coordinates;
    }

    private boolean isReserved(int[] coord) {
        int row = coord[0];
        int col = coord[1];
        for (int i = 0; i < FINDERS; i++) {
            int fRow = (i == 0 || i == 2) ? 0 : 14;
            int fCol = (i == 0 || i == 1) ? 0 : 14;
            if (Math.abs(fRow - row) <= FINDER_PATT_SIZE + QUIET_ZONE_SIZE - 1 &&
                Math.abs(fCol - col) <= FINDER_PATT_SIZE + QUIET_ZONE_SIZE - 1) {
                return true;
            }
        }
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        if (bits.length > coordinates.size()) {
            throw new IllegalArgumentException("Payload too large for matrix");
        }

        for (int i = 0; i < bits.length; i++) {
            int[] coord = coordinates.get(i);
            m[coord[0]][coord[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> coordinates = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] coord = coordinates.get(i);
            bits[i] = m[coord[0]][coord[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                int mr = row + r;
                int mc = col + c;
                if (mr >= 0 && mr < ModuleMatrix.MATRIX_SIZE && mc >= 0 && mc < ModuleMatrix.MATRIX_SIZE) {
                    m[mr][mc] = (r + c) % 2 == 0 || (r + c == 6 && (r == 1 || r == 5 || c == 1 || c == 5)) || (r == 3 && c == 3);
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        for (int r = 0; r < 7; r++) {
            for (int c = 0; c < 7; c++) {
                int mr = row + r;
                int mc = col + c;
                if (mr >= 0 && mr < ModuleMatrix.MATRIX_SIZE && mc >= 0 && mc < ModuleMatrix.MATRIX_SIZE) {
                    boolean expected = (r + c) % 2 == 0 || (r + c == 6 && (r == 1 || r == 5 || c == 1 || c == 5)) || (r == 3 && c == 3);
                    if (m[mr][mc] != expected) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = -1; r <= 7; r++) {
            for (int c = -1; c <= 7; c++) {
                int mr = row + r;
                int mc = col + c;
                if (r < 0 || r > 6 || c < 0 || c > 6) {
                    if (mr >= 0 && mr < ModuleMatrix.MATRIX_SIZE && mc >= 0 && mc < ModuleMatrix.MATRIX_SIZE) {
                        quietZone.add(new int[]{mr, mc});
                    }
                }
            }
        }
        return quietZone;
    }
}

class Renderer {
    public String toAscii(boolean[][] m) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                sb.append(m[i][j] ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m)
            && checkFindersAndQuietZones(m)
            && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == ModuleMatrix.MATRIX_SIZE && m[0].length == ModuleMatrix.MATRIX_SIZE;
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (int i = 0; i < 3; i++) {
            int row = (i == 0 || i == 2) ? 0 : 14;
            int col = (i == 0 || i == 1) ? 0 : 14;
            if (!fp.validate(m, row, col)) {
                return false;
            }
        }

        for (int i = 0; i < 3; i++) {
            int row = (i == 0 || i == 2) ? 0 : 14;
            int col = (i == 0 || i == 1) ? 0 : 14;
            for (int[] qz : fp.quietZoneCells(row, col)) {
                if (m[qz[0]][qz[1]]) {
                    return false; // Quiet zone must be white
                }
            }
        }

        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix mm = new ModuleMatrix();

        List<int[]> coordinates = mm.dataCellsOrder(mm.MATRIX_SIZE);
        boolean[] bits = mm.readBits(m, coordinates.size());
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            return false; // Insufficient data for header and checksum
        }

        int payloadLength = bytes[0] & 0xFF;
        if (bytes.length < payloadLength + 2) {
            return false; // Insufficient data for the specified payload length and checksum
        }

        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);
        byte expectedChecksum = (byte) (bitEncoder.calculateChecksum(payload) & 0xFF);
        return expectedChecksum == bytes[bytes.length - 1];
    }
}

class Detector {
    public String decode(boolean[][] m) {
        if (!validate(m)) {
            throw new IllegalArgumentException("Invalid matrix");
        }

        BitEncoder bitEncoder = new BitEncoder();
        ModuleMatrix mm = new ModuleMatrix();

        List<int[]> coordinates = mm.dataCellsOrder(mm.MATRIX_SIZE);
        boolean[] bits = mm.readBits(m, coordinates.size());
        byte[] bytes = bitEncoder.fromBitsToBytes(bits);

        if (bytes.length < 2) {
            throw new IllegalArgumentException("Insufficient data for header and checksum");
        }

        int payloadLength = bytes[0] & 0xFF;
        if (bytes.length < payloadLength + 2) {
            throw new IllegalArgumentException("Insufficient data for the specified payload length and checksum");
        }

        byte[] payload = new byte[payloadLength];
        System.arraycopy(bytes, 1, payload, 0, payloadLength);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}