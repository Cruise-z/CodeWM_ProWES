
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running Main.main with empty arguments should not throw any exceptions
        Main.main(new String[]{});
        // No assertions needed as the main method should return normally without any side effects
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the filtered count
        assertEquals(3, result.getFilteredCount(), "Filtered count should match expected");

        // Verify the aggregate sum
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should match expected");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the CSV snapshot
        String expectedCsvSnapshot =
            "US,Widget,1\n" +
            "US,Widget,3\n" +
            "US,Widget,foo";

        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot should match expected");
    }
}