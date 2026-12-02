import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes execution without errors or external I/O
        Main.main(new String[0]);
        // If main() throws an exception, this test will fail. No additional assertions needed.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected filtered count is 3
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        
        // Expected aggregate sum is 4.0
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected CSV snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        
        // Actual CSV snapshot from the pipeline result
        String actualCsv = result.getExportCSV();
        
        // Assert that the actual CSV matches the expected CSV
        assertEquals(expectedCsv, actualCsv, "Exported CSV snapshot does not match expected output");
    }
}