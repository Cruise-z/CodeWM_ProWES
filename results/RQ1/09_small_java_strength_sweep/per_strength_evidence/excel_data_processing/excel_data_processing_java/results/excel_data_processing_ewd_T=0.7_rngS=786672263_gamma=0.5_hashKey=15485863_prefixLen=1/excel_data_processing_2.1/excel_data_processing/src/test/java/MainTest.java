import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test simply checks that the main method completes execution without errors.
        Main.main(new String[0]);
        // Since the main method doesn't do anything that we can assert, we just check that it runs.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected results based on the pipeline configuration in demoPipeline method
        int expectedFilteredCount = 3;
        double expectedAggregateSum = 4.0;

        assertEquals(expectedFilteredCount, result.getFilteredCount(), "Filtered count should match the expected value.");
        assertEquals(expectedAggregateSum, result.getAggregateSum(), "Aggregate sum should match the expected value.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected CSV output based on the pipeline configuration in demoPipeline method
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "Exported CSV should match the expected value.");
    }
}