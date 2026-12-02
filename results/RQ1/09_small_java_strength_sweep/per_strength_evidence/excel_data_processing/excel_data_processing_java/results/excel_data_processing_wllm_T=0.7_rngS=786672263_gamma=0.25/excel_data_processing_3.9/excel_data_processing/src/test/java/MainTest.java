
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Call the main method and ensure it completes successfully without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Execute the demo pipeline and verify the filtered count and aggregate sum
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify filtered count is 3
        assertEquals(3, result.getFilteredCount(), "Filtered count should match expected");

        // Verify aggregate sum is 4.0
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should match expected");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Execute the demo pipeline and verify the exported CSV matches the expected output
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the exported CSV content matches the expected output
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot should match expected output");
    }
}