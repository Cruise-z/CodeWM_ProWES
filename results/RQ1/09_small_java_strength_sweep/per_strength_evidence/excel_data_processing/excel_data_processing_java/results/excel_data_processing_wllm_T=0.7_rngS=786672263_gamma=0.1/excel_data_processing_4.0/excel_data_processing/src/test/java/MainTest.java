
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running Main.main with empty arguments should not throw any exceptions and should return normally.
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Execute the demo pipeline and verify the filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the filtered count is exactly 3.
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        
        // Verify the aggregate sum is exactly 4.0.
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Execute the demo pipeline and verify the CSV snapshot matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the export CSV matches the expected string.
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}