
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private String expectedExportCSV;
    private int expectedFilteredCount;
    private double expectedAggregateSum;
    private Main.PipelineResult pipelineResult;

    @BeforeEach
    public void setUp() {
        // Define the expected CSV snapshot, filtered count, and aggregate sum for the test
        expectedExportCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        expectedFilteredCount = 3;
        expectedAggregateSum = 4.0;

        // Run the demo pipeline and store the result for testing
        pipelineResult = Main.demoPipeline();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Call Main.main with no arguments
        Main.main(new String[]{});
        // This test checks for normal termination, which is implicit if no exceptions are thrown.
        // Since the main method is deterministic and does no external I/O, we do not expect to catch exceptions.
        assertTrue(true, "Main.main should run normally without throwing an exception.");
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Verify that the filtered count matches the expected value
        assertEquals(expectedFilteredCount, pipelineResult.getFilteredCount(),
                     "The filtered count does not match the expected value.");

        // Verify that the aggregate sum matches the expected value
        assertEquals(expectedAggregateSum, pipelineResult.getAggregateSum(), 0.0000000000000001,
                     "The aggregate sum does not match the expected value.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Verify that the exported CSV snapshot matches the expected value
        assertEquals(expectedExportCSV, pipelineResult.getExportCSV(),
                     "The exported CSV snapshot does not match the expected value.");
    }
}