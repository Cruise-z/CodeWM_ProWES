
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Call the main method and ensure it completes without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Execute the demo pipeline and verify the filtered count and aggregate sum
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the filtered count is 3
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        
        // Verify the aggregate sum is 4.0
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Execute the demo pipeline and verify the exported CSV snapshot matches the expected output
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the exported CSV matches the expected output
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match expected output");
    }
}