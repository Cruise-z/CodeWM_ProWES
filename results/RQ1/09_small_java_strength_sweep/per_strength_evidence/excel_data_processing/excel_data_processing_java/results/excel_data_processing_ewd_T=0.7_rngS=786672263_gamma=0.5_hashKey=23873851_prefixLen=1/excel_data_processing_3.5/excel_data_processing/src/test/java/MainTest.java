import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that the main method runs without throwing and returns normally.
        // No assertions needed since the main method just sets up the demo pipeline and returns normally.
        Main.main(new String[0]);
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the filtered count after processing the pipeline
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        
        // Verify the aggregate sum after processing the pipeline
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the CSV export snapshot matches the expected output
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "Export CSV should match the expected snapshot");
    }
}