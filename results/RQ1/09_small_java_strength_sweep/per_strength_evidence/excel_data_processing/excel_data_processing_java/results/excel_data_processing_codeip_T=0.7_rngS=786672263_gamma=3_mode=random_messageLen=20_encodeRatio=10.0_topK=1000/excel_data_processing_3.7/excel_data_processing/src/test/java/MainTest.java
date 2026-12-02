
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String EXPECTED_DEMO_CSV_SNAPSHOT = 
        "US,Widget,1\n" +
        "US,Widget,3\n" +
        "US,Widget,foo";

    private static final double EXPECTED_DEMO_AGGREGATE_SUM = 4.0;
    private static final int EXPECTED_DEMO_FILTERED_COUNT = 3;

    private Main.Pipeline pipeline;
    
    @BeforeEach
    public void setup() {
        // Initialize pipeline with the demo CSV fixture
        pipeline = new Main.Pipeline(Main.demoCsvFixture);
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that the main method runs without errors
        Main.main(new String[]{});
        // Since the main method is deterministic and doesn't produce side effects, we only need to check that it runs
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Configure the pipeline with operations similar to the demoPipeline method
        Main.PipelineResult result = pipeline.selectColumns(0, 1, 2)
                                            .filterEquals(0, "US")
                                            .filterEquals(1, "Widget")
                                            .filterNonEmpty(2)
                                            .sortBy(2)
                                            .aggregateSum(2)
                                            .run();

        // Verify that the filtered count matches expectations
        assertEquals(EXPECTED_DEMO_FILTERED_COUNT, result.getFilteredCount(),
                     "Expected and actual filtered counts are different.");

        // Verify that the aggregate sum matches expectations
        assertEquals(EXPECTED_DEMO_AGGREGATE_SUM, result.getAggregateSum(), 0.000001,
                     "Expected and actual aggregate sums are different within a delta of 0.000001.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Configure the pipeline with operations similar to the demoPipeline method
        Main.PipelineResult result = pipeline.selectColumns(0, 1, 2)
                                            .filterEquals(0, "US")
                                            .filterEquals(1, "Widget")
                                            .filterNonEmpty(2)
                                            .sortBy(2)
                                            .aggregateSum(2)
                                            .run();

        // Verify that the exported CSV snapshot matches expectations
        assertEquals(EXPECTED_DEMO_CSV_SNAPSHOT, result.getExportCSV(),
                     "Expected and actual CSV snapshots are different.");
    }
}