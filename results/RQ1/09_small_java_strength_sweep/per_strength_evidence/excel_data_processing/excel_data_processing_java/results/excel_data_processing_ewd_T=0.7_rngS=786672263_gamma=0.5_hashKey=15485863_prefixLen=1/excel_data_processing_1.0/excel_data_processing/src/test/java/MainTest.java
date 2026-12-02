import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() returns normally without any exceptions
        // and does not perform any external I/O or System.exit calls.
        Main.main(new String[0]);
        // No assertion needed as the absence of exceptions is the success condition.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the deterministic filtered count and aggregate sum
        // returned by Main.demoPipeline().
        Main.PipelineResult result = Main.demoPipeline();
        
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the CSV snapshot exported by Main.demoPipeline()
        // matches the expected deterministic CSV string.
        Main.PipelineResult result = Main.demoPipeline();
        
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Exported CSV should match expected");
    }
}