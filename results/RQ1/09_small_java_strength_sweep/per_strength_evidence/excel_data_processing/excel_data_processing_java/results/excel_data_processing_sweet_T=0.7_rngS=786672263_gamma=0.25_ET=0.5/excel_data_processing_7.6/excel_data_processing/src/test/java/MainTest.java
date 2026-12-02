import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main does not throw
        // No assertions needed apart from not throwing
        Main.main(new String[0]);
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify deterministic counts after filtering
        assertEquals(3, result.getFilteredCount(), "filteredCount expected to be 3");
        
        // Verify deterministic aggregation sum
        assertEquals(4.0, result.getAggregateSum(), "aggregateSum expected to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify deterministic CSV output
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "expected CSV output does not match");
    }
}