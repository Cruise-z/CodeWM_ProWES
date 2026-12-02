import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
        // No assertions needed as the main method should just complete normally
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Run the demo pipeline and retrieve the result
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the filtered count
        assertEquals(3, result.getFilteredCount(), "Expected filtered count to be 3");

        // Verify the aggregate sum
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Run the demo pipeline and retrieve the result
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the exported CSV matches the expected snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Expected CSV snapshot to match exactly");
    }
}