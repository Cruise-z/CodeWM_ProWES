import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes without errors.
        Main.main(new String[]{});
        // No assertions needed as we're only checking for completion.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the filtered count is correct.
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Verify the aggregate sum is correct.
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the exported CSV matches the expected snapshot.
        String expectedCsv = "US,Widget,1\n" +
                             "US,Widget,3\n" +
                             "US,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}