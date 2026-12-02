import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running the main method should not throw any exceptions and should not leave any persistent mutable state
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Expected filtered count is 3
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Expected aggregate sum is 4.0
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Expected CSV snapshot
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Actual CSV snapshot from the pipeline result
        String actualCSV = result.getExportCSV();

        // Assert that the actual CSV matches the expected CSV
        assertEquals(expectedCSV, actualCSV, "CSV snapshot should match expected output");
    }
}