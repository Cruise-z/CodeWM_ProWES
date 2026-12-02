
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running this should not throw any exceptions and should leave no persistent mutable state affecting later tests
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify filtered count
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Verify aggregate sum
        assertEquals(4.0, result.getAggregateSum(), "Aggregation sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Verify deterministic CSV snapshot
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}