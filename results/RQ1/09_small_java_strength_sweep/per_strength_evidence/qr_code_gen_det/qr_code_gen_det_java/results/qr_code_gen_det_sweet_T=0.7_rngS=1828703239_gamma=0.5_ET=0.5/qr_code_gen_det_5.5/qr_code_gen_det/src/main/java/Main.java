
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to bits
        BitEncoder encoder = new BitEncoder();
        byte[] packet = encoder.buildPacket(encoder.utf8Bytes(payload));
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place finder patterns
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        boolean[][] matrix = moduleMatrix.newMatrix(21);
        moduleMatrix.reserveFinderZones(matrix);
        moduleMatrix.placeFinderPatterns(matrix);

        // Write payload bits to matrix
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        if (bits.length > dataCells.size()) {
            throw new IllegalArgumentException("Payload overflow");
        }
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
        Validator validator = new Validator();
        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        Detector detector = new Detector();
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        // Example usage of the functions
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);
        String renderedMatrix = renderAscii(matrix);
        boolean isValid = validate(matrix);
        String detectedPayload = detectPayload(matrix);

        // Ensure the matrix can be rendered back to the original payload
        // No IO or external effects
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        // Packet structure: [1 byte length][payload][1 byte checksum]
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[payload.length + 1] = computeChecksum(payload);
        return packet;
    }

    private byte computeChecksum(byte[] payload) {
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
                bits[i * 8 + j] = (packet[i] & (0x80 >> j)) != 0;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bytes.length; i++) {
            for (int j = 0; j < 8; j++) {
                if (bits[i * 8 + j]) {
                    bytes[i] |= 0x80 >> j;
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                m[r][c] = true;    // Top-left corner
                m[r][m.length - 9 + c] = true;    // Top-right corner
                m[m.length - 9 + r][c] = true;    // Bottom-left corner
            }
        }
        // Ensure quiet zones around the finders are false
        for (int r = -1; r <= 9; r++) {
            for (int c = -1; c <= 9; c++) {
                if (r >= 0 && r < 9 && c >= 0 && c < 9) continue;    // Inside finder pattern
                if (r >= 0 && r < 9) m[r][m.length - 9 - 1 + c] = false;    // Top-right quiet zone
                if (r >= 0 && r < 9) m[r][1 - c] = false;    // Top-left quiet zone
                if (r >= 0 && r < 9) m[m.length - 9 - 1 + r][1 - c] = false;    // Bottom-left quiet zone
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
        List<int[]> order = new ArrayList<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (isReserved(r, c)) continue;
                order.add(new int[]{r, c});
            }
        }
        return order;
    }

    private boolean isReserved(int row, int col) {
        // Check top-left corner
        if (row < 9 && col < 9) return true;
        // Check top-right corner
        if (row < 9 && col >= 12) return true;
        // Check bottom-left corner
        if (row >= 12 && col < 9) return true;
        return false;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> dataCells = dataCellsOrder(m.length);
        for (int i = 0; i < bits.length; i++) {
            if (i >= dataCells.size()) break;
            int[] pos = dataCells.get(i);
            m[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> dataCells = dataCellsOrder(m.length);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= dataCells.size()) break;
            int[] pos = dataCells.get(i);
            bits[i] = m[pos[0]][pos[1]];
        }
        return bits;
    }
}

class FinderPattern {
    public void apply(boolean[][] m, int row, int col) {
        // 7x7 outer black border
        for (int r = row - 3; r <= row + 3; r++) {
            for (int c = col - 3; c <= col + 3; c++) {
                if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                    m[r][c] = true;
                }
            }
        }
        // 5x5 inner white ring
        for (int r = row - 2; r <= row + 2; r++) {
            for (int c = col - 2; c <= col + 2; c++) {
                if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                    m[r][c] = false;
                }
            }
        }
        // 3x3 black core
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = col - 1; c <= col + 1; c++) {
                if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                    m[r][c] = true;
                }
            }
        }
        // 1x1 white center
        m[row][col] = false;
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Validate 7x7 outer black border
        for (int r = row - 3; r <= row + 3; r++) {
            for (int c = col - 3; c <= col + 3; c++) {
                if (r >= 0 && r < m.length && c >= 0 && c < m.length) {
                    if (Math.abs(r - row) == 3 || Math.abs(c - col) == 3) {
                        if (!m[r][c]) return false;
                    } else {
                        if (Math.abs(r - row) == 2 || Math.abs(c - col) == 2) {
                            if (m[r][c]) return false;
                        } else {
                            if (Math.abs(r - row) == 1 || Math.abs(c - col) == 1) {
                                if (!m[r][c]) return false;
                            } else {
                                if (m[r][c]) return false;
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int r = row - 4; r <= row + 4; r++) {
            for (int c = col - 4; c <= col + 4; c++) {
                if (r >= 0 && r < 21 && c >= 0 && c < 21) {
                    if (Math.abs(r - row) > 3 || Math.abs(c - col) > 3) {
                        quietZone.add(new int[]{r, c});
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
        for (boolean[] row : m) {
            for (boolean cell : row) {
                sb.append(cell ? '#' : '.');
            }
            sb.append('\n');
        }
        return sb.toString().trim();    // Trim removes the final newline
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) &&
               checkFindersAndQuietZones(m) &&
               checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == 21 && Arrays.stream(m).allMatch(row -> row.length == 21);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) &&
               fp.validate(m, 0, 14) &&
               fp.validate(m, 14, 0) &&
               checkQuietZone(m, fp.quietZoneCells(0, 0)) &&
               checkQuietZone(m, fp.quietZoneCells(0, 14)) &&
               checkQuietZone(m, fp.quietZoneCells(14, 0));
    }

    private boolean checkQuietZone(boolean[][] m, List<int[]> quietZone) {
        for (int[] pos : quietZone) {
            if (m[pos[0]][pos[1]]) return false;
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        // Read first 9 bits (header + first byte of payload)
        boolean[] headerAndFirstByteBits = new boolean[9];
        for (int i = 0; i < 9; i++) {
            if (i >= dataCells.size()) return false;
            int[] pos = dataCells.get(i);
            headerAndFirstByteBits[i] = m[pos[0]][pos[1]];
        }
        // Decode header to get length
        ByteEncoder byteEncoder = new ByteEncoder();
        byte[] headerAndFirstByte = byteEncoder.fromBitsToBytes(headerAndFirstByteBits);
        int length = (headerAndFirstByte[0] & 0xFF);
        // Read payload and checksum bits
        boolean[] payloadAndChecksumBits = new boolean[length * 8 + 8];
        for (int i = 9; i < 9 + (length * 8 + 8); i++) {
            if (i >= dataCells.size()) return false;
            int[] pos = dataCells.get(i);
            payloadAndChecksumBits[i - 9] = m[pos[0]][pos[1]];
        }
        // Decode payload and checksum
        byte[] payloadAndChecksum = byteEncoder.fromBitsToBytes(payloadAndChecksumBits);
        // Verify checksum
        return verifyChecksum(length, payloadAndChecksum);
    }

    private boolean verifyChecksum(int length, byte[] payloadAndChecksum) {
        // Extract payload and calculate checksum
        byte[] payload = Arrays.copyOfRange(payloadAndChecksum, 0, length);
        byte checksumInBits = payloadAndChecksum[length];
        return new BitEncoder().computeChecksum(payload) == checksumInBits;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        ModuleMatrix moduleMatrix = new ModuleMatrix();
        List<int[]> dataCells = moduleMatrix.dataCellsOrder(21);
        // Read first 9 bits (header + first byte of payload)
        boolean[] headerAndFirstByteBits = new boolean[9];
        for (int i = 0; i < 9; i++) {
            if (i >= dataCells.size()) throw new IllegalArgumentException("Invalid matrix");
            int[] pos = dataCells.get(i);
            headerAndFirstByteBits[i] = m[pos[0]][pos[1]];
        }
        // Decode header to get length
        ByteEncoder byteEncoder = new ByteEncoder();
        byte[] headerAndFirstByte = byteEncoder.fromBitsToBytes(headerAndFirstByteBits);
        int length = (headerAndFirstByte[0] & 0xFF);
        // Read payload and checksum bits
        boolean[] payloadAndChecksumBits = new boolean[length * 8 + 8];
        for (int i = 9; i < 9 + (length * 8 + 8); i++) {
            if (i >= dataCells.size()) throw new IllegalArgumentException("Invalid matrix");
            int[] pos = dataCells.get(i);
            payloadAndChecksumBits[i - 9] = m[pos[0]][pos[1]];
        }
        // Decode payload and checksum
        byte[] payloadAndChecksum = byteEncoder.fromBitsToBytes(payloadAndChecksumBits);
        // Verify checksum
        if (!new Validator().verifyChecksum(length, payloadAndChecksum)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        // Extract payload and convert to string
        byte[] payload = Arrays.copyOfRange(payloadAndChecksum, 0, length);
        return new String(payload, java.nio.charset.StandardCharsets.UTF_8);
    }
}

class ByteEncoder extends BitEncoder {
    public byte[] fromBitsToBytes(boolean[] bits) {
        return super.fromBitsToBytes(bits);
    }
}