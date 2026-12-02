import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() completes without errors, no external IO, and does not exit.
        Main.main(new String[0]);
        // If main completes successfully, this test passes implicitly.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the filtered count is as expected
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Verify the aggregate sum is as expected
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the CSV snapshot matches the expected output
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "CSV snapshot does not match expected output");
    }
}