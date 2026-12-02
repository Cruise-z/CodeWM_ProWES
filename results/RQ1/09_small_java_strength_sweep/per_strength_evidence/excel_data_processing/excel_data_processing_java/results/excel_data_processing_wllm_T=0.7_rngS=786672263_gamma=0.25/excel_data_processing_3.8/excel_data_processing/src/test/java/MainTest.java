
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
        assertEquals(3, result.getFilteredCount(), "filteredCount should be 3");
        
        // Verify aggregate sum is 4.0
        assertEquals(4.0, result.getAggregateSum(), "aggregateSum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Execute the demo pipeline and verify the exported CSV matches the expected output
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the exported CSV snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "export CSV should match expected output");
    }
}