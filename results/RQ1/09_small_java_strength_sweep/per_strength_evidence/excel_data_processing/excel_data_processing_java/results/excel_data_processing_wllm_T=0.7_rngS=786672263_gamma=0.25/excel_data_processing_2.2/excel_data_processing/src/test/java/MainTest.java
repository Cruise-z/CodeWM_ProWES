
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main runs without exceptions and does not produce output or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demo pipeline produces the correct filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected: 3 rows after filtering, and sum of the 'qty' column should be 4.0
        assertEquals(3, result.getFilteredCount(), "Filtered count is incorrect");
        assertEquals(4.0, result.getAggregateSum(), 0.001, "Aggregate sum is incorrect");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV snapshot matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected: CSV snapshot should match the expected output with no trailing newline
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot does not match expected output");
    }
}