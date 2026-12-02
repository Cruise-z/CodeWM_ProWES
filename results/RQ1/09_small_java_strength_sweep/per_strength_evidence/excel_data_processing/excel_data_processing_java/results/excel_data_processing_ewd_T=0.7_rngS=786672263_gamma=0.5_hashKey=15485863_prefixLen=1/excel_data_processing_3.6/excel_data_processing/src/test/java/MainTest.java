import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {
    // Constants for expected results based on the given demo CSV and pipeline
    private static final int EXPECTED_FILTERED_COUNT = 3;
    private static final double EXPECTED_AGGREGATE_SUM = 4.0;
    private static final String EXPECTED_EXPORT_CSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

    // Instance variable for reuse in each test method
    private Main.PipelineResult result;

    // Initialize the pipeline and run it before each test method
    @BeforeEach
    public void setup() {
        result = Main.demoPipeline();
    }

    // Test to ensure Main.main() runs correctly without external I/O or System.exit
    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test simply calls Main.main() to ensure it runs correctly without exceptions
        Main.main(new String[]{});
        // Since we are only verifying that it runs, we have no output or side effects to assert
    }

    // Test to verify the deterministic counts and sum from the demoPipeline
    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        assertEquals(EXPECTED_FILTERED_COUNT, result.getFilteredCount(), "Filtered count should match the expected value.");
        assertEquals(EXPECTED_AGGREGATE_SUM, result.getAggregateSum(), "Aggregate sum should match the expected value.");
    }

    // Test to verify the deterministic export CSV matches the expected result
    @Test
    public void csvSnapshotMatchesExpected() {
        assertEquals(EXPECTED_EXPORT_CSV, result.getExportCSV(), "Exported CSV should match the expected value.");
    }
}