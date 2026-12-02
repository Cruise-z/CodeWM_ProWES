import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Call the main method
        Main.main(new String[]{});

        // No assertions needed since main should simply return normally
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();

        // Assert the filtered count
        assertEquals(3, pipelineResult.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregate sum
        assertEquals(4.0, pipelineResult.getAggregateSum(), "Aggregate sum should be 4.0 exactly");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();

        // Assert the CSV snapshot
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", pipelineResult.getExportCSV(), "CSV snapshot should match expected output");
    }
}