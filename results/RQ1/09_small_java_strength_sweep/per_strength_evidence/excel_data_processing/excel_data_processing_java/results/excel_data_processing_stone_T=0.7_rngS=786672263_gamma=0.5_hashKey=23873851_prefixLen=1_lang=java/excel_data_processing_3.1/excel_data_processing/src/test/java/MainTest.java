import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes without errors.
        Main.main(new String[]{});
        // No assertions needed as we're only checking for completion and no side effects.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the filtered count
        int filteredCount = result.getFilteredCount();
        assertEquals(3, filteredCount, "Expected filtered count to be 3");

        // Verify the aggregate sum
        double aggregateSum = result.getAggregateSum();
        assertEquals(4.0, aggregateSum, "Expected aggregate sum to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify the exported CSV snapshot
        String csvSnapshot = result.getExportCSV();
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, csvSnapshot, "Expected CSV snapshot to match");
    }
}