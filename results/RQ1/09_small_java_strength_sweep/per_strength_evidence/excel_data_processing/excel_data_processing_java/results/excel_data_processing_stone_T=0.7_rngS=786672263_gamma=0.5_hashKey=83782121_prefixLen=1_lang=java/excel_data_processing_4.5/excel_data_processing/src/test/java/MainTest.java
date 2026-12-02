import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();
        assertEquals(3, pipelineResult.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, pipelineResult.getAggregateSum(), 0.0001, "Sum should be 4.0 exactly");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSV, pipelineResult.getExportCSV(), "CSV export snapshot does not match");
    }
}