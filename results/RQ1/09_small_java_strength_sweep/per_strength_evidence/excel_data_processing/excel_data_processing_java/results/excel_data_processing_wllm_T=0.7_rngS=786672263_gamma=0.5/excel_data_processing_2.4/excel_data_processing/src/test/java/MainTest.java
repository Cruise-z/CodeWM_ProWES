import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main() returns without throwing exceptions, doing I/O, or exiting the system.
        Main.main(new String[]{});
        // No assertions needed as the method should simply complete execution.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        // Expected results based on the provided CSV and pipeline operations
        assertEquals(3, result.getFilteredCount(), "Filtered count mismatch");
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum mismatch");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        // Expected CSV snapshot after all pipeline operations
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, result.getExportCSV(), "CSV snapshot mismatch");
    }
}