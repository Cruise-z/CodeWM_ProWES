import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes without throwing exceptions or performing I/O
        Main.main(new String[0]);
        // No assertions needed as the method should return normally
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filtered count is as expected
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregate sum is as expected
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the exported CSV matches the expected deterministic snapshot
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV should match the expected snapshot");
    }
}