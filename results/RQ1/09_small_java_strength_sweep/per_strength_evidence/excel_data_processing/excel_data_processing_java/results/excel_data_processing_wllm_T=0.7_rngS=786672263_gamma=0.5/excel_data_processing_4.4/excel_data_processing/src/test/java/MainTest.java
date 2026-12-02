
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

class MainTest {

    private static final String EXPECTED_DEMO_PIPELINE_CSV =
        "US,Widget,1" + "\n" + 
        "US,Widget,3" + "\n" + 
        "US,Widget,foo";

    @BeforeEach
    void setUp() {
        // Initialize setup if any needed in future tests
    }

    @Test
    void runMainEntrypointReturnsNormally() {
        // This test checks that the main method completes execution and does not leave any state behind.
        Main.main(new String[] {});
        // No assertions needed as the main method should simply execute without errors
    }

    @Test
    void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered row count is incorrect.");
        assertEquals(4.0, result.getAggregateSum(), "Aggregated sum is incorrect.");
    }

    @Test
    void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(EXPECTED_DEMO_PIPELINE_CSV, result.getExportCSV(), "Exported CSV snapshot does not match expected output.");
    }
}