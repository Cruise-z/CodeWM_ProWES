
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

        // Run the demo pipeline and store the result
        pipelineResult = Main.demoPipeline();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that running Main.main completes normally without throwing
        // Since there is no output or side-effect verification, we simply run it
        Main.main(new String[]{});
        // Assuming no exceptions means the method completes normally
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filtered count and the aggregate sum returned by demoPipeline
        assertEquals(expectedFilteredCount, pipelineResult.getFilteredCount(),
                     "Expected and actual filtered count do not match.");
        assertEquals(expectedAggregateSum, pipelineResult.getAggregateSum(), 0.000001,
                     "Expected and actual aggregate sum do not match.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV matches the expected snapshot
        assertEquals(expectedExportCSV, pipelineResult.getExportCSV(),
                     "Expected and actual CSV snapshots do not match.");
    }
}