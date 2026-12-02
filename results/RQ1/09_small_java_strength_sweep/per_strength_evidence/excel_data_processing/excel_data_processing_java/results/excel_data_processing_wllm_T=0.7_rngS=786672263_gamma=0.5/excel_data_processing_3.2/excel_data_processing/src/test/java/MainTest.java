import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main() returns without any issues
        Main.main(new String[] {});
        // No assertion needed as the method should simply execute without errors
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Call the demo pipeline method
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filtered count
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregate sum
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Call the demo pipeline method
        Main.PipelineResult result = Main.demoPipeline();

        // Expected CSV snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Get the CSV snapshot from the result
        String actualCsv = result.getExportCSV();

        // Assert that the CSV snapshot matches the expected output
        assertEquals(expectedCsv, actualCsv, "CSV snapshot does not match expected output");
    }
}