
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private String expectedExportCSV;
    private int expectedFilteredCount;
    private double expectedAggregateSum;
    private Main.Pipeline pipeline;
    private Main.PipelineResult result;

    @BeforeEach
    public void setup() {
        // Initialize pipeline with the same fixture used by demoPipeline
        pipeline = new Main.Pipeline(Main.demoCsvFixture)
                           .selectColumns(0, 1, 2)
                           .filterEquals(0, "US")
                           .filterEquals(1, "Widget")
                           .filterNonEmpty(2)
                           .sortBy(2)
                           .aggregateSum(2);

        // Expected results for the test case from the documentation
        expectedExportCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        expectedFilteredCount = 3;
        expectedAggregateSum = 4.0;

        // Execute the pipeline and store the result for testing
        result = pipeline.run();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that running Main.main completes normally without errors
        Main.main(new String[0]);
        // Since the main function does no I/O, we only need to check that no exceptions occur
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Verify that filtered count matches expectations
        assertEquals(expectedFilteredCount, result.getFilteredCount(),
                     "Expected and actual filtered count do not match");

        // Verify that computed sum matches expectations
        assertEquals(expectedAggregateSum, result.getAggregateSum(), 0.0000000000000001,
                     "Expected and actual aggregate sum do not match");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Verify that exported CSV snapshot matches expectations
        assertEquals(expectedExportCSV, result.getExportCSV(),
                     "Expected and actual CSV export snapshot do not match");

    }
}