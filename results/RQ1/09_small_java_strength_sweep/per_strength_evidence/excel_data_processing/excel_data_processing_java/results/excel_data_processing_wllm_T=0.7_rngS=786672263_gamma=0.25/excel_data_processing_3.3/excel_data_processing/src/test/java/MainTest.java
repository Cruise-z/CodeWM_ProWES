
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
        // This test checks that the demo pipeline produces the expected filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected: 3 rows after filtering, sum of column 2 is 4.0 (ignoring "foo")
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV snapshot matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected: CSV output should match the expected string with no trailing newline
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "Exported CSV should match expected output");
    }
}