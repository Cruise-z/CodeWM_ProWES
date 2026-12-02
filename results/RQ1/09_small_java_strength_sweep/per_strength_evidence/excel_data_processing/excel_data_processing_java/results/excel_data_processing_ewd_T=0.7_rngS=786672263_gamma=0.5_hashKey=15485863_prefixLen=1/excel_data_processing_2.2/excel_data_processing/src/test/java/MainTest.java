import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test simply checks that the main method completes execution without errors.
        Main.main(new String[0]);
        // Since the main method doesn't do anything that we can assert, we just check that it runs.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected filtered count
        int expectedFilteredCount = 3;
        assertEquals(expectedFilteredCount, result.getFilteredCount(), "Filtered count should be 3");
        
        // Expected aggregate sum
        double expectedAggregateSum = 4.0;
        assertEquals(expectedAggregateSum, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        // Expected CSV snapshot
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "Exported CSV snapshot does not match the expected result");
    }
}