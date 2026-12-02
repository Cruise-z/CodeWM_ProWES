import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
        // Since the main method does not return anything and is supposed to be deterministic without side effects, this test ensures it runs without exceptions.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();
        assertEquals(3, pipelineResult.getFilteredCount(), "Filtered count should be 3.");
        assertEquals(4.0, pipelineResult.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, pipelineResult.getExportCSV(), "Export CSV should match the expected output.");
    }
}