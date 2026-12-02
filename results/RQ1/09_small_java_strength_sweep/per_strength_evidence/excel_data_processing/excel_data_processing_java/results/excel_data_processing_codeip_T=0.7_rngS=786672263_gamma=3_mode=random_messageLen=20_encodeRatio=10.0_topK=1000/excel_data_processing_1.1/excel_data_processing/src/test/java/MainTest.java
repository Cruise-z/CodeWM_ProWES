import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() returns normally without any exceptions.
        // It does not expect any output or side effects.
        Main.main(new String[0]);
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filtered count and aggregate sum returned by demoPipeline().
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected filtered count after applying all filters
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        
        // Expected aggregate sum of column 2 after applying all filters
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks the CSV snapshot returned by demoPipeline().
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected CSV snapshot after applying all operations
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        
        // Assert that the exported CSV matches the expected snapshot
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}