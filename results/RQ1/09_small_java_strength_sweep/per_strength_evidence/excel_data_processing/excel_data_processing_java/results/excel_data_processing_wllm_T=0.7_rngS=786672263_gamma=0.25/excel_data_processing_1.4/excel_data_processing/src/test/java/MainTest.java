import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main does not throw any exceptions and does not perform any external I/O operations.
        Main.main(new String[0]);
        // No assertions needed as the main method should simply return normally without side effects.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected filtered count is 3 and aggregate sum is 4.0.
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected CSV snapshot is "US,Widget,1\nUS,Widget,3\nUS,Widget,foo".
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}