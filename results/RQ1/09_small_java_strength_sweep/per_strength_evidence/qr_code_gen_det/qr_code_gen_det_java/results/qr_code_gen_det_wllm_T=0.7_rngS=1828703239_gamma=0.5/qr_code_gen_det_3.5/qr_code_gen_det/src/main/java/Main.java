
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        BitEncoder encoder = new BitEncoder();
        ModuleMatrix matrixHelper = new ModuleMatrix();
        FinderPattern finderPattern = new FinderPattern();

        // Encode payload
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix
        boolean[][] matrix = matrixHelper.newMatrix(21);

        // Reserve and place finder patterns
        matrixHelper.reserveFinderZones(matrix);
        matrixHelper.placeFinderPatterns(matrix);

        // Write payload bits to matrix
        matrixHelper.writeBits(matrix, bits);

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
        Detector detector = new Detector();

        if (!validator.isValid(matrix)) {
            throw new IllegalArgumentException("Invalid matrix");
        }
        return detector.decode(matrix);
    }

    public static void main(String[] args) {
        String fixturePayload = "HELLO";
        boolean[][] matrix = encodeToMatrix(fixturePayload);

        // Validate and Decode to ensure correctness
        String detectedPayload = detectPayload(matrix);

        // Ensure the detected payload matches the original
        if (!detectedPayload.equals(fixturePayload)) {
            throw new AssertionError("Payload mismatch: Expected " + fixturePayload + ", but got " + detectedPayload);
        }
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        // Calculate checksum as the sum of bytes modulo 256
        byte checksum = 0;
        for (byte b : payload) {
            checksum += b;
        }
        checksum %= 256;

        // Packet structure: [length][payload][checksum]
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = checksum;

        return packet;
    }

    public boolean[] toBitsMSB(byte[] packet) {
        boolean[] bits = new boolean[packet.length * 8];
        for (int i = 0; i < packet.length; i++) {
            for (int j = 0; j < 8; j++) {
                bits[i * 8 + j] = ((packet[i] >>> (7 - j)) & 1) == 1;
            }
        }
        return bits;
    }

    public byte[] fromBitsToBytes(boolean[] bits) {
        byte[] bytes = new byte[bits.length / 8];
        for (int i = 0; i < bits.length; i++) {
            if (bits[i]) {
                bytes[i / 8] |= 1 << (7 - i % 8);
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    public static final int MATRIX_SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] matrix) {
        for (int y : new int[]{0, 7, 14}) {
            for (int x : new int[]{0, 7, 14}) {
                applyQuietZone(matrix, y, x);
                applyTemplate(matrix, y, x);
            }
        }
    }

    private void applyQuietZone(boolean[][] matrix, int yStart, int xStart) {
        for (int y = yStart - 1; y <= yStart + 7; y++) {
            for (int x = xStart - 1; x <= xStart + 7; x++) {
                if (y >= 0 && y < MATRIX_SIZE && x >= 0 && x < MATRIX_SIZE) {
                    matrix[y][x] = false;
                }
            }
        }
    }

    private void applyTemplate(boolean[][] matrix, int yStart, int xStart) {
        // Outer black border
        fillRectangle(matrix, yStart, xStart, 0, 0, 6, 6, true);
        // Inner white border
        fillRectangle(matrix, yStart, xStart, 1, 1, 4, 4, false);
        // Inner black core
        fillRectangle(matrix, yStart, xStart, 2, 2, 2, 2, true);
        // White center
        matrix[yStart + 3][xStart + 3] = false;
    }

    private void fillRectangle(boolean[][] matrix, int yStart, int xStart, int yOffset, int xOffset, int width, int height, boolean value) {
        for (int y = yOffset; y < yOffset + height; y++) {
            for (int x = xOffset; x < xOffset + width; x++) {
                if (yStart + y < MATRIX_SIZE && xStart + x < MATRIX_SIZE) {
                    matrix[yStart + y][xStart + x] = value;
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] matrix) {
        // No-op, finders are already applied in reserveFinderZones
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (!isReserved(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] matrix, boolean[] bits) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        for (int i = 0; i < bits.length; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            int[] pos = order.get(i);
            matrix[pos[0]][pos[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] matrix, int bitCount) {
        List<int[]> order = dataCellsOrder(MATRIX_SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            if (i >= order.size()) {
                throw new IllegalArgumentException("Payload overflow");
            }
            int[] pos = order.get(i);
            bits[i] = matrix[pos[0]][pos[1]];
        }
        return bits;
    }

    private boolean isReserved(int y, int x) {
        // Check for finder pattern areas
        for (int yStart : new int[]{0, 7, 14}) {
            for (int xStart : new int[]{0, 7, 14}) {
                if (Math.abs(y - yStart) <= 7 && Math.abs(x - xStart) <= 7) {
                    return true;
                }
            }
        }
        return false;
    }
}

class FinderPattern {
    public static final int TEMPLATE_SIZE = 7;

    public void apply(boolean[][] matrix, int yStart, int xStart) {
        // Template is applied in ModuleMatrix's applyTemplate method
    }

    public boolean validate(boolean[][] matrix, int yStart, int xStart) {
        for (int y = yStart; y < yStart + TEMPLATE_SIZE; y++) {
            for (int x = xStart; x < xStart + TEMPLATE_SIZE; x++) {
                if (y < 0 || y >= ModuleMatrix.MATRIX_SIZE || x < 0 || x >= ModuleMatrix.MATRIX_SIZE) {
                    return false;
                }

                // Validate against expected finder pattern template:
                // Black: true, White: false
                // 0 - Black, 1 - White
                // [[True , True , True , True , True , True , True],
                //  [True , False, False, False, False, False, True],
                //  [True , False, True , True , True , False, True],
                //  [True , False, True , False , True , False, True],
                //  [True , False, True , True , True , False, True],
                //  [True , False, False, False, False, False, True],
                //  [True , True , True , True , True , True , True]]

                if (((y - yStart == 0 || y - yStart == TEMPLATE_SIZE - 1 ||
                      x - xStart == 0 || x - xStart == TEMPLATE_SIZE - 1)) && !matrix[y][x]) {
                    return false;
                }

                if (y - yStart == 2 || y - yStart == TEMPLATE_SIZE - 3) {
                    if (!((x - xStart == 2 || x - xStart == TEMPLATE_SIZE - 3 || x - xStart == 4)
                          && matrix[y][x])) {
                        return false;
                    } else if (x - xStart == 3 && matrix[y][x]) {
                        return false;
                    }
                }

                if (y - yStart == 3 && x - xStart == 3 && matrix[y][x]) {
                    return false;
                }

                if (y - yStart == 4 || y - yStart == TEMPLATE_SIZE - 4) {
                    if (!((x - xStart == 2 || x - xStart == TEMPLATE_SIZE - 3 || x - xStart == 4)
                          && matrix[y][x])) {
                        return false;
                    } else if (x - xStart == 3 && matrix[y][x]) {
                        return false;
                    }
                }

            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> cells = new ArrayList<>();
        for (int y = row - 1; y <= row + 7; y++) {
            for (int x = col - 1; x <= col + 7; x++) {
                if (y < 0 || y >= ModuleMatrix.MATRIX_SIZE || x < 0 || x >= ModuleMatrix.MATRIX_SIZE) {
                    continue;
                }
                cells.add(new int[]{y, x});
            }
        }
        return cells;
    }
}

class Renderer {
    public String toAscii(boolean[][] matrix) {
        StringBuilder sb = new StringBuilder();
        for (boolean[] row : matrix) {
            for (boolean cell : row) {
                sb.append(cell ? "#" : ".");
            }
            sb.append("\n");
        }
        return sb.toString().trim(); // Trim to remove trailing newline
    }
}

class Validator {
    public boolean isValid(boolean[][] matrix) {
        return checkDimensions(matrix) &&
               checkFindersAndQuietZones(matrix) &&
               checkHeaderAndChecksum(matrix);
    }

    public boolean checkDimensions(boolean[][] matrix) {
        return matrix.length == ModuleMatrix.MATRIX_SIZE &&
               Arrays.stream(matrix).allMatch(row -> row.length == ModuleMatrix.MATRIX_SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] matrix) {
        for (int y : new int[]{0, 7, 14}) {
            for (int x : new int[]{0, 7, 14}) {
                if (!new FinderPattern().validate(matrix, y, x)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean checkHeaderAndChecksum(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);

        // Read first byte as payload length
        boolean[] lengthBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            lengthBits[i] = matrix[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] lengthByte = encoder.fromBitsToBytes(lengthBits);
        int payloadLength = lengthByte[0];

        // Read payload and calculate checksum
        boolean[] payloadBits = new boolean[8 * payloadLength];
        for (int i = 0; i < payloadBits.length; i++) {
            payloadBits[i] = matrix[order.get(8 + i)[0]][order.get(8 + i)[1]];
        }
        byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
        byte[] packet = new byte[payloadLength + 2];
        System.arraycopy(payloadBytes, 0, packet, 1, payloadBytes.length);
        packet[0] = (byte) payloadLength;
        
        // Recompute checksum
        byte checksum = 0;
        for (byte payloadByte : payloadBytes) {
            checksum += payloadByte;
        }
        checksum %= 256;
        packet[packet.length - 1] = checksum;

        // Validate checksum
        return payloadBytes.length == payloadLength && checksum == packet[packet.length - 1];
    }
}

class Detector {
    public String decode(boolean[][] matrix) {
        ModuleMatrix matrixHelper = new ModuleMatrix();
        BitEncoder encoder = new BitEncoder();
        List<int[]> order = matrixHelper.dataCellsOrder(ModuleMatrix.MATRIX_SIZE);

        // Read first byte as payload length
        boolean[] lengthBits = new boolean[8];
        for (int i = 0; i < 8; i++) {
            lengthBits[i] = matrix[order.get(i)[0]][order.get(i)[1]];
        }
        byte[] lengthByte = encoder.fromBitsToBytes(lengthBits);
        int payloadLength = lengthByte[0];

        // Read payload
        boolean[] payloadBits = new boolean[8 * payloadLength];
        for (int i = 0; i < payloadBits.length; i++) {
            payloadBits[i] = matrix[order.get(8 + i)[0]][order.get(8 + i)[1]];
        }
        byte[] payloadBytes = encoder.fromBitsToBytes(payloadBits);
        return new String(payloadBytes, StandardCharsets.UTF_8);
    }
}