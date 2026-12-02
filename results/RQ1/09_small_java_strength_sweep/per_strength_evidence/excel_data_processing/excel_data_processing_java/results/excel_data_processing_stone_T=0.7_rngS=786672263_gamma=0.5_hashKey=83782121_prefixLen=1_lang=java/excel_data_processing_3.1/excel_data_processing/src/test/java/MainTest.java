import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running Main.main() should not throw any exceptions and should not leave persistent mutable state.
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();
        assertEquals(3, pipelineResult.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, pipelineResult.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, pipelineResult.getExportCSV(), "Export CSV should match the expected snapshot");
    }
}