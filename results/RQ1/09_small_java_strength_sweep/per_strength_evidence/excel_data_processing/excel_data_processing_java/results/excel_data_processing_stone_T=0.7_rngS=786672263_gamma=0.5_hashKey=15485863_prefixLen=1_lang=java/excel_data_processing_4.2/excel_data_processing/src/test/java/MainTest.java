import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test simply checks that the main method completes execution without errors.
        Main.main(new String[0]);
        // Since the main method doesn't return anything and there's no output, we just expect it not to throw.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        assertEquals(3, result.getFilteredCount(), "Expected 3 filtered rows");
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum of 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Expected CSV snapshot matches expected");
    }
}