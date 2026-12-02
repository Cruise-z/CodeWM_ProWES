import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMain() {
        // Test to ensure Main.main() runs without exceptions
        Main.main(new String[0]);
        // Since the main method is deterministic and side-effect-free, we just need to ensure it doesn't throw.
    }

    @Test
    public void testRoundtrip() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);
        assertTrue(Main.validate(matrix));
        assertEquals(originalPayload, Main.detectPayload(matrix));
        assertEquals(21, matrix.length);
        for (boolean[] row : matrix) {
            assertEquals(21, row.length);
        }
        String asciiRendering = Main.renderAscii(matrix);
        assertTrue(asciiRendering.contains("#"));  // At least one black pixel
        assertTrue(asciiRendering.contains("."));  // At least one white pixel
        assertEquals(21, asciiRendering.split("\n").length);  // 21 lines for 21x21 matrix
    }

    @Test
    public void testDataCellCorruption() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption in the first data cell
        List<int[]> dataOrder = ModuleMatrix.dataCellsOrder(matrix.length);
        int[] firstDataCell = dataOrder.get(0);
        matrix[firstDataCell[0]][firstDataCell[1]] = !matrix[firstDataCell[0]][firstDataCell[1]];

        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    @Test
    public void testFinderPatternCorruption() {
        String originalPayload = "HELLO";
        boolean[][] matrix = Main.encodeToMatrix(originalPayload);

        // Introduce a corruption in the top-left finder pattern
        FinderPattern.apply(matrix, 0, 0);
        matrix[2][2] = !matrix[2][2];  // Altering the center cell of the top-left finder pattern

        assertFalse(FinderPattern.validate(matrix, 0, 0));
        assertFalse(Main.validate(matrix));
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.detectPayload(matrix);
        });
        assertEquals("Invalid matrix", exception.getMessage());
    }

    // Helper class to access package-private methods
    private static class ModuleMatrix {
        static List<int[]> dataCellsOrder(int size) {
            List<int[]> order = new java.util.ArrayList<>();
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    if (!FinderPattern.isReserved(row, col)) {
                        order.add(new int[]{row, col});
                    }
                }
            }
            return order;
        }
    }

    // Helper class to access package-private methods
    private static class FinderPattern {
        static final int SIZE = 7;
        static final int QUIET_ZONE = 1;

        static boolean validate(boolean[][] m, int row, int col) {
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    int matrixRow = row + r;
                    int matrixCol = col + c;
                    if (matrixRow >= 0 && matrixRow < m.length && matrixCol >= 0 && matrixCol < m.length) {
                        boolean isQuietZone = r < 0 || r >= SIZE || c < 0 || c >= SIZE;
                        boolean isWhiteBorder = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1);
                        boolean isWhiteCenter = (r == 3 && c == 3);
                        boolean isInnerWhite = (r == 1 || r == 5 || c == 1 || c == 5);
                        boolean isInnerBlack = (r == 2 || r == 4 || c == 2 || c == 4);
                        boolean isOuterBlack = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) && !isWhiteBorder;

                        boolean expected;
                        if (isQuietZone) {
                            expected = false;
                        } else if (isOuterBlack) {
                            expected = true;
                        } else if (isInnerWhite) {
                            expected = false;
                        } else if (isInnerBlack) {
                            expected = true;
                        } else if (isWhiteCenter) {
                            expected = false;
                        } else {
                            expected = m[matrixRow][matrixCol];
                        }

                        if (m[matrixRow][matrixCol] != expected) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }

        static boolean isReserved(int row, int col) {
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    int matrixRow = row + r;
                    int matrixCol = col + c;
                    if (matrixRow >= 0 && matrixRow < 21 && matrixCol >= 0 && matrixCol < 21) {
                        return true;
                    }
                }
            }
            return false;
        }

        static void apply(boolean[][] m, int row, int col) {
            for (int r = -QUIET_ZONE; r < SIZE + QUIET_ZONE; r++) {
                for (int c = -QUIET_ZONE; c < SIZE + QUIET_ZONE; c++) {
                    int matrixRow = row + r;
                    int matrixCol = col + c;
                    if (matrixRow >= 0 && matrixRow < m.length && matrixCol >= 0 && matrixCol < m.length) {
                        boolean isQuietZone = r < 0 || r >= SIZE || c < 0 || c >= SIZE;
                        boolean isWhiteBorder = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1);
                        boolean isWhiteCenter = (r == 3 && c == 3);
                        boolean isInnerWhite = (r == 1 || r == 5 || c == 1 || c == 5);
                        boolean isInnerBlack = (r == 2 || r == 4 || c == 2 || c == 4);
                        boolean isOuterBlack = (r == 0 || r == SIZE - 1 || c == 0 || c == SIZE - 1) && !isWhiteBorder;

                        if (isQuietZone) {
                            m[matrixRow][matrixCol] = false;
                        } else if (isOuterBlack) {
                            m[matrixRow][matrixCol] = true;
                        } else if (isInnerWhite) {
                            m[matrixRow][matrixCol] = false;
                        } else if (isInnerBlack) {
                            m[matrixRow][matrixCol] = true;
                        } else if (isWhiteCenter) {
                            m[matrixRow][matrixCol] = false;
                        }
                    }
                }
            }
        }
    }
}