import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main() returns without errors, IO, or exit calls.
        Main.main(new String[]{}); // No arguments expected by the main method.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filtered count and aggregate sum from demoPipeline().
        Main.PipelineResult result = Main.demoPipeline();

        // Expected results based on the provided demo fixture and pipeline operations
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test asserts the correctness of the CSV export from demoPipeline().
        Main.PipelineResult result = Main.demoPipeline();

        // Expected CSV output based on the provided demo fixture and pipeline operations
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV should match expected output");
    }
}