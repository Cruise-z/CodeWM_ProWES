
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

        // Define expected values for the test
        expectedExportCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        expectedFilteredCount = 3;
        expectedAggregateSum = 4.0;
    }

    @Test
    void runMainEntrypointReturnsNormally() {
        // This test checks that the main method runs without exceptions
        Main.main(new String[]{});
        // Since the main method is deterministic and does not return anything,
        // we only need to check that no exceptions were thrown.
        assertTrue(true, "Main.main should run normally");
    }

    @Test
    void demoPipelineDeterministicCountsAndSum() {
        // Build and run the pipeline using Main's demoPipeline method
        Main.PipelineResult result = pipeline.selectColumns(0, 1, 2)
                                            .filterEquals(0, "US")
                                            .filterEquals(1, "Widget")
                                            .filterNonEmpty(2)
                                            .sortBy(2)
                                            .aggregateSum(2)
                                            .run();

        // Verify that the filtered count matches the expected value
        assertEquals(expectedFilteredCount, result.getFilteredCount(),
                     "Filtered count does not match expected value");

        // Verify that the aggregate sum matches the expected value
        assertEquals(expectedAggregateSum, result.getAggregateSum(), 0.0001,
                     "Aggregate sum does not match expected value");
    }

    @Test
    void csvSnapshotMatchesExpected() {
        // Build and run the pipeline using Main's demoPipeline method
        Main.PipelineResult result = pipeline.selectColumns(0, 1, 2)
                                            .filterEquals(0, "US")
                                            .filterEquals(1, "Widget")
                                            .filterNonEmpty(2)
                                            .sortBy(2)
                                            .aggregateSum(2)
                                            .run();

        // Verify that the exported CSV matches the expected value
        assertEquals(expectedExportCSV, result.getExportCSV(),
                     "Exported CSV does not match expected value");
    }
}