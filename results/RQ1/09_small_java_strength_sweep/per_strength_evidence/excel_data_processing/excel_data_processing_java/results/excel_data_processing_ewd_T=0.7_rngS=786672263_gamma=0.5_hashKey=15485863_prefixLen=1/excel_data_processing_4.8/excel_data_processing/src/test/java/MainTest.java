import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {
    // Constants for expected outcomes in the deterministic demo fixture
    private static final int DEMO_PIPELINE_EXPECTED_FILTERED_COUNT = 3;
    private static final double DEMO_PIPELINE_EXPECTED_AGGREGATE_SUM = 4.0d;
    private static final String DEMO_PIPELINE_EXPECTED_EXPORT_CSV =
            "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

    // Variable to hold instance of Main.PipelineResult for reuse across tests, if needed
    private Main.PipelineResult demoPipelineResult;

    // Initialize the demoPipelineResult before running each test method to ensure a clean setup
    @BeforeEach
    public void setup() {
        this.demoPipelineResult = Main.demoPipeline();
    }

    /**
     * Runs Main.main(String[] args) as an integration test ensuring it executes normally without external side effects
     */
    @Test
    public void runMainEntrypointReturnsNormally() {
        Assertions.assertDoesNotThrow(() -> Main.main(new String[0]),
                                     "Expected Main.main to run successfully with no arguments and no side effects");
    }

    /**
     * Checks that a predefined pipeline configuration produces a stable and expected filtered count and sum
     */
    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Assertions.assertEquals(DEMO_PIPELINE_EXPECTED_FILTERED_COUNT,
                              demoPipelineResult.getFilteredCount(),
                              "Expected the pipeline to produce 3 filtered rows");

        Assertions.assertEquals(DEMO_PIPELINE_EXPECTED_AGGREGATE_SUM,
                              demoPipelineResult.getAggregateSum(),
                              "Expected the pipeline to sum up the 'qty' values to be 4.0");
    }

    /**
     * Validates that a predefined pipeline configuration exports a stable and expected deterministic CSV snapshot string
     */
    @Test
    public void csvSnapshotMatchesExpected() {
        Assertions.assertEquals(DEMO_PIPELINE_EXPECTED_EXPORT_CSV,
                              demoPipelineResult.getExportCSV().trim(),
                              "Expected the pipeline to produce a stable and expected deterministic CSV snapshot without trailing newline characters.");
    }

    // Optionally add additional test for different configurations of the pipeline
}