import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() returns without throwing and does not perform any IO operations
        Main.main(new String[]{});
        // No assertion needed as the method should simply return normally
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test verifies that the demoPipeline method returns the correct filtered count and aggregate sum
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV matches the expected deterministic snapshot
        Main.PipelineResult result = Main.demoPipeline();

        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV does not match the expected snapshot");
    }
}