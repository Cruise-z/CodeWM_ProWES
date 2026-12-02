
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Main {
    public static boolean[][] encodeToMatrix(String payload) {
        // Encode payload to bits
        BitEncoder encoder = new BitEncoder();
        byte[] payloadBytes = encoder.utf8Bytes(payload);
        byte[] packet = encoder.buildPacket(payloadBytes);
        boolean[] bits = encoder.toBitsMSB(packet);

        // Create matrix and place bits
        ModuleMatrix matrixModule = new ModuleMatrix();
        boolean[][] matrix = matrixModule.newMatrix(21);
        matrixModule.reserveFinderZones(matrix);
        matrixModule.placeFinderPatterns(matrix);
        matrixModule.writeBits(matrix, bits);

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

    public static void main(String[] args) {
        // Example usage for testing purposes
        String payload = "HELLO";
        boolean[][] matrix = encodeToMatrix(payload);
        String ascii = renderAscii(matrix);
        boolean valid = validate(matrix);
        String detectedPayload = detectPayload(matrix);
    }
}

class BitEncoder {
    public byte[] utf8Bytes(String s) {
        return s.getBytes(java.nio.charset.StandardCharsets.UTF_8);
    }

    public byte[] buildPacket(byte[] payload) {
        // Packet structure: [length:1 byte][payload:n bytes][checksum:1 byte]
        byte[] packet = new byte[payload.length + 2];
        packet[0] = (byte) payload.length;
        System.arraycopy(payload, 0, packet, 1, payload.length);
        packet[packet.length - 1] = (byte) Arrays.stream(payload).sum(); // Checksum calculation
        return packet;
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
        for (int i = 0; i < bits.length; i += 8) {
            for (int j = 0; j < 8; j++) {
                if (bits[i + j]) {
                    bytes[i / 8] |= 1 << (7 - j);
                }
            }
        }
        return bytes;
    }
}

class ModuleMatrix {
    private static final int SIZE = 21;

    public boolean[][] newMatrix(int size) {
        return new boolean[size][size];
    }

    public void reserveFinderZones(boolean[][] m) {
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Reserve 9x9 block (including quiet zones)
                for (int dy = -1; dy <= 7; dy++) {
                    for (int dx = -1; dx <= 7; dx++) {
                        if (y + dy >= 0 && y + dy < SIZE && x + dx >= 0 && x + dx < SIZE) {
                            m[y + dy][x + dx] = (dy == 0 || dy == 6 || dx == 0 || dx == 6) || (dy > 1 && dy < 5 && dx > 1 && dx < 5);
                        }
                    }
                }
            }
        }
    }

    public void placeFinderPatterns(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                fp.apply(m, y, x);
            }
        }
        // Place bottom-left finder pattern at (14,0)
        fp.apply(m, 14, 0);
    }

    public List<int[]> dataCellsOrder(int size) {
        List<int[]> order = new ArrayList<>();
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                // Skip reserved finder pattern and quiet zone cells
                if (!isReserved(y, x)) {
                    order.add(new int[]{y, x});
                }
            }
        }
        return order;
    }

    public void writeBits(boolean[][] m, boolean[] bits) {
        List<int[]> order = dataCellsOrder(SIZE);
        if (order.size() < bits.length) {
            throw new IllegalArgumentException("Payload exceeds matrix capacity");
        }
        for (int i = 0; i < bits.length; i++) {
            int[] cell = order.get(i);
            m[cell[0]][cell[1]] = bits[i];
        }
    }

    public boolean[] readBits(boolean[][] m, int bitCount) {
        List<int[]> order = dataCellsOrder(SIZE);
        boolean[] bits = new boolean[bitCount];
        for (int i = 0; i < bitCount; i++) {
            int[] cell = order.get(i);
            bits[i] = m[cell[0]][cell[1]];
        }
        return bits;
    }

    private boolean isReserved(int row, int col) {
        // Check if the cell is part of a finder pattern or quiet zone
        for (int y : new int[]{0, 14}) {
            for (int x : new int[]{0, 14}) {
                // Check top-left, top-right, bottom-left patterns plus bottom-left again
                if (Math.abs(row - y) <= 4 && Math.abs(col - x) <= 4) {
                    return true;
                }
            }
        }
        return false;
    }
}

class FinderPattern {
    private static final int FINDER_SIZE = 7;
    private static final int QUIET_ZONE_SIZE = 1;

    public void apply(boolean[][] m, int row, int col) {
        // Place a 7x7 finder pattern at the specified (row, col) location
        for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dy++) {
            for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dx++) {
                int y = row + dy;
                int x = col + dx;
                if (y >= 0 && y < Main.ModuleMatrix.SIZE && x >= 0 && x < Main.ModuleMatrix.SIZE) {
                    // Calculate quiet zone and template values
                    if (Math.abs(dy) == QUIET_ZONE_SIZE || Math.abs(dx) == QUIET_ZONE_SIZE) {
                        m[y][x] = false; // Quiet zone is always white
                    } else if (Math.abs(dy) == FINDER_SIZE - 1 - QUIET_ZONE_SIZE || Math.abs(dx) == FINDER_SIZE - 1 - QUIET_ZONE_SIZE) {
                        m[y][x] = true; // Outer black border
                    } else if (Math.abs(dy) == FINDER_SIZE - 3 - QUIET_ZONE_SIZE || Math.abs(dx) == FINDER_SIZE - 3 - QUIET_ZONE_SIZE) {
                        m[y][x] = false; // Inner white ring
                    } else if (Math.abs(dy) == FINDER_SIZE - 5 - QUIET_ZONE_SIZE || Math.abs(dx) == FINDER_SIZE - 5 - QUIET_ZONE_SIZE) {
                        m[y][x] = true; // Black core
                    } else if (Math.abs(dy) == FINDER_SIZE - 6 - QUIET_ZONE_SIZE || Math.abs(dx) == FINDER_SIZE - 6 - QUIET_ZONE_SIZE) {
                        m[y][x] = false; // White center
                    }
                }
            }
        }
    }

    public boolean validate(boolean[][] m, int row, int col) {
        // Check that the provided location has the expected finder pattern and quiet zone
        for (int dy = -QUIET_ZONE_SIZE; dy <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dy++) {
            for (int dx = -QUIET_ZONE_SIZE; dx <= FINDER_SIZE + QUIET_ZONE_SIZE - 1; dx++) {
                int y = row + dy;
                int x = col + dx;
                if (y >= 0 && y < Main.ModuleMatrix.SIZE && x >= 0 && x < Main.ModuleMatrix.SIZE) {
                    // Calculate quiet zone and template values
                    boolean expected = (Math.abs(dy) == QUIET_ZONE_SIZE || Math.abs(dx) == QUIET_ZONE_SIZE)
                                     ? false : // Quiet zone is always white
                                 (Math.abs(dy) == FINDER_SIZE - 1 - QUIET_ZONE_SIZE || Math.abs(dx) == FINDER_SIZE - 1 - QUIET_ZONE_SIZE)
                                     ? true : // Outer black border
                                 (Math.abs(dy) == FINDER_SIZE - 3 - QUIET_ZONE_SIZE || Math.abs(dx) == FINDER_SIZE - 3 - QUIET_ZONE_SIZE)
                                     ? false : // Inner white ring
                                 (Math.abs(dy) == FINDER_SIZE - 5 - QUIET_ZONE_SIZE || Math.abs(dx) == FINDER_SIZE - 5 - QUIET_ZONE_SIZE)
                                     ? true : // Black core
                                 (Math.abs(dy) == FINDER_SIZE - 6 - QUIET_ZONE_SIZE || Math.abs(dx) == FINDER_SIZE - 6 - QUIET_ZONE_SIZE)
                                     ? false : true; // White center
                    if (m[y][x] != expected) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public List<int[]> quietZoneCells(int row, int col) {
        List<int[]> quietZone = new ArrayList<>();
        for (int dy = -QUIET_ZONE_SIZE; dy <= QUIET_ZONE_SIZE; dy++) {
            for (int dx = -QUIET_ZONE_SIZE; dx <= QUIET_ZONE_SIZE; dx++) {
                int y = row + dy;
                int x = col + dx;
                if (y >= 0 && y < Main.ModuleMatrix.SIZE && x >= 0 && x < Main.ModuleMatrix.SIZE) {
                    quietZone.add(new int[]{y, x});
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
        return sb.toString();
    }
}

class Validator {
    public boolean isValid(boolean[][] m) {
        return checkDimensions(m) && checkFindersAndQuietZones(m) && checkHeaderAndChecksum(m);
    }

    public boolean checkDimensions(boolean[][] m) {
        return m.length == Main.ModuleMatrix.SIZE && Arrays.stream(m).allMatch(row -> row.length == Main.ModuleMatrix.SIZE);
    }

    public boolean checkFindersAndQuietZones(boolean[][] m) {
        FinderPattern fp = new FinderPattern();
        return fp.validate(m, 0, 0) && fp.validate(m, 0, 14) && fp.validate(m, 14, 0);
    }

    public boolean checkHeaderAndChecksum(boolean[][] m) {
        Main.ModuleMatrix matrixModule = new ModuleMatrix();
        Main.BitEncoder encoder = new Main.BitEncoder();

        // Read payload data and packet header/checksum
        boolean[] headerAndPayloadWithChecksum = matrixModule.readBits(m, (Main.ModuleMatrix.SIZE * Main.ModuleMatrix.SIZE - matrixModule.dataCellsOrder(Main.ModuleMatrix.SIZE).size()));
        byte[] headerAndPayloadWithChecksumBytes = encoder.fromBitsToBytes(headerAndPayloadWithChecksum);
        if (headerAndPayloadWithChecksumBytes.length < 2) {
            return false; // Not enough data to form header/checksum
        }

        // Extract header/checksum
        int headerLength = Byte.toUnsignedInt(headerAndPayloadWithChecksumBytes[0]);
        byte[] payloadBytes = Arrays.copyOfRange(headerAndPayloadWithChecksumBytes, 1, 1 + headerLength);
        byte checksumByteReceived = headerAndPayloadWithChecksumBytes[1 + headerLength];

        // Calculate expected checksum
        int checksumExpected = (headerBytes -> (byte) Arrays.stream(headerBytes).sum()).apply(payloadBytes);

        // Verify payload and checksum match expected lengths/values
        return headerLength == payloadBytes.length && checksumByteReceived == checksumExpected;
    }
}

class Detector {
    public String decode(boolean[][] m) {
        Main.Validator validator = new Main.Validator();
        Main.BitEncoder encoder = new Main.BitEncoder();
        Main.ModuleMatrix matrixModule = new Main.ModuleMatrix();

        // Check validity first; bail early if matrix is corrupted
        if (!validator.isValid(m)) {
            throw new IllegalArgumentException("Invalid QR code matrix");
        }

        // Read payload data and packet header/checksum
        boolean[] headerAndPayloadWithChecksum = matrixModule.readBits(m, (Main.ModuleMatrix.SIZE * Main.ModuleMatrix.SIZE - matrixModule.dataCellsOrder(Main.ModuleMatrix.SIZE).size()));
        byte[] headerAndPayloadWithChecksumBytes = encoder.fromBitsToBytes(headerAndPayloadWithChecksum);
        if (headerAndPayloadWithChecksumBytes.length < 2) {
            throw new IllegalArgumentException("Invalid QR code matrix");
        }

        // Extract header/checksum
        int headerLength = Byte.toUnsignedInt(headerAndPayloadWithChecksumBytes[0]);
        byte[] payloadBytes = Arrays.copyOfRange(headerAndPayloadWithChecksumBytes, 1, 1 + headerLength);
        byte checksumByteReceived = headerAndPayloadWithChecksumBytes[1 + headerLength];

        // Calculate expected checksum
        int checksumExpected = (headerBytes -> (byte) Arrays.stream(headerBytes).sum()).apply(payloadBytes);

        // Verify payload and checksum match expected lengths/values
        if (headerLength != payloadBytes.length || checksumByteReceived != checksumExpected) {
            throw new IllegalArgumentException("Invalid QR code matrix");
        }

        // Decode and return the original text content as a UTF-8 string
        return new String(payloadBytes, java.nio.charset.StandardCharsets.UTF_8);
    }
}