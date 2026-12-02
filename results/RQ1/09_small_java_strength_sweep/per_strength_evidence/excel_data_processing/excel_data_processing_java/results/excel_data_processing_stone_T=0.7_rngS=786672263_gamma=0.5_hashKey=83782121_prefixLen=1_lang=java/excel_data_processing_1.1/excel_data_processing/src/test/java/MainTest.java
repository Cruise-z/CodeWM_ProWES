import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running Main.main should not throw any exceptions and should return normally.
        Main.main(new String[0]);
        // No assertions needed as the behavior is simply to return normally.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the filtered count is as expected.
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3.");

        // Verify the aggregate sum is as expected.
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the exported CSV matches the expected output.
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match the expected snapshot.");
    }
}