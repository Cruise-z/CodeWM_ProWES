import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main runs without exceptions. Since Main.main does not return anything and does not produce side effects, we do not need to check for any outputs.
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the filtered count is equal to 3 and the aggregate sum is equal to 4.0.
        assertEquals(3, result.getFilteredCount(), "filteredCount should be 3");
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "aggregateSum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Verify the exported CSV matches the expected output precisely.
        String expected = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expected, result.getExportCSV(), "export CSV should match expected output");
    }
}