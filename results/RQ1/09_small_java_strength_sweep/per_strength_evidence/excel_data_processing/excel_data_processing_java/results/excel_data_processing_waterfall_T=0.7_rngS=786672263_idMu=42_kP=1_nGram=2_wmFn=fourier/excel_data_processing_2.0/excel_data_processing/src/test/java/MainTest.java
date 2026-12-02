import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() runs without throwing exceptions and does not perform external IO.
        // Since the method is expected to return normally with no side effects, we simply call it.
        Main.main(new String[]{});
        // No assertions needed for normal return, absence of exceptions is sufficient.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline() method returns the correct filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filtered count is as expected
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregate sum is as expected
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the demoPipeline() method returns the correct CSV snapshot.
        Main.PipelineResult result = Main.demoPipeline();

        // Define the expected CSV snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert the exported CSV matches the expected snapshot
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV should match the expected snapshot");
    }
}