import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
        // No assertions needed as the main method should not throw exceptions and should not perform any I/O
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Run the demo pipeline and get the result
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filtered count and aggregate sum
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Run the demo pipeline and get the result
        Main.PipelineResult result = Main.demoPipeline();

        // Define the expected CSV snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert the exported CSV snapshot matches the expected value
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV snapshot should match the expected value");
    }
}