import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes without errors, no external IO, and no System.exit()
        Main.main(new String[0]);
        // No assertions needed as the method should simply return normally
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filtered count and aggregate sum from the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Expected filtered count is 3
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Expected aggregate sum is 4.0
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV snapshot matches the expected output
        Main.PipelineResult result = Main.demoPipeline();

        // Expected CSV snapshot
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert that the exported CSV matches the expected CSV
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match the expected snapshot");
    }
}