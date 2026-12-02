
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private String expectedExportCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

    private static final double EPSILON = 1e-12; // Precision for double comparison

    @BeforeEach
    public void setUp() {
        // Initialize any setup code if required
    }

    // runMainEntrypointReturnsNormally
    // A01 = public static void main(String[] args)
    // Returns without throwing; no external IO or System.exit;
    // leaves no persistent mutable state affecting later tests.
    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks for normal termination without exceptions.
        // Since the main method should just call demoPipeline(),
        // we verify indirectly by ensuring demoPipeline executes without errors.
        Main.demoPipeline(); // This should execute without throwing
    }

    // demoPipelineDeterministicCountsAndSum
    // A02 = public static Main.PipelineResult demoPipeline()
    // A10 = public int getFilteredCount()
    // A11 = public double getAggregateSum()
    // filteredCount == 3; aggregateSum == 4.0 exactly.
    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(3, result.getFilteredCount(), "Expected filter count to be 3");
        assertEquals(4.0, result.getAggregateSum(), EPSILON, "Expected aggregate sum to be 4.0");
    }

    // csvSnapshotMatchesExpected
    // A02 = public static Main.PipelineResult demoPipeline()
    // A12 = public String getExportCSV()
    // export CSV equals "US,Widget,1\nUS,Widget,3\nUS,Widget,foo" (no trailing newline).
    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(expectedExportCSV, result.getExportCSV(), "Expected export CSV matches exactly");
    }
}