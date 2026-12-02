import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main() returns without throwing exceptions, System.exit, or leaving external IO.
        Main.main(new String[]{});
        // No assertions needed for normal return; absence of exceptions implies success.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demo pipeline returns correct filteredCount and aggregateSum.
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the CSV snapshot from the demo pipeline matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV snapshot does not match expected output");
    }
}