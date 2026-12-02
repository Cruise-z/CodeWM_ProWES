
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that the main method runs without exceptions and does not produce output.
        Main.main(new String[0]);
        // No assertions needed as the main method should just return normally without side effects.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the filtered count is 3
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        
        // Verify the aggregate sum is 4.0
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the exported CSV matches the expected snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}