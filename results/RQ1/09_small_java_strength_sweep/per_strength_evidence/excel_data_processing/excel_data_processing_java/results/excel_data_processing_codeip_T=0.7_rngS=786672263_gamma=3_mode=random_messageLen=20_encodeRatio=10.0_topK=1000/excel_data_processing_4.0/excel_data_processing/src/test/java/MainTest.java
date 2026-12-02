
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private String expectedExportCSV;
    private int expectedFilteredCount;
    private double expectedAggregateSum;
    private Main.Pipeline pipeline;

    @BeforeEach
    void setUp() {
        // Initialize the pipeline with the demo CSV fixture
        pipeline = new Main.Pipeline(Main.demoCsvFixture);

        // Configure the pipeline according to the demoPipeline()
        pipeline.selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2);

        // Expected results for the test
        expectedExportCSV = "region,product,qty\n" +
                          "US,Widget,1\n" +
                          "US,Widget,3\n" +
                          "US,Widget,foo";
        expectedFilteredCount = 3;
        expectedAggregateSum = 4.0; // 1.0 + 3.0; "foo" skipped
    }

    @Test
    void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main returns normally without any exceptions
        Main.main(new String[]{});
        // Since the method is expected to return normally, we check that no exceptions were thrown.
        assertTrue(true, "Main.main should execute successfully.");
    }

    @Test
    void demoPipelineDeterministicCountsAndSum() {
        // This test checks the deterministic nature of filteredCount and aggregateSum from the pipeline
        Main.PipelineResult result = pipeline.run();
        assertEquals(expectedFilteredCount, result.getFilteredCount(), "Filtered Count mismatch");
        assertEquals(expectedAggregateSum, result.getAggregateSum(), "Aggregate Sum mismatch");
    }

    @Test
    void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV snapshot matches the expected CSV
        Main.PipelineResult result = pipeline.run();
        assertEquals(expectedExportCSV, result.getExportCSV(), "CSV Snapshot mismatch");
    }
}