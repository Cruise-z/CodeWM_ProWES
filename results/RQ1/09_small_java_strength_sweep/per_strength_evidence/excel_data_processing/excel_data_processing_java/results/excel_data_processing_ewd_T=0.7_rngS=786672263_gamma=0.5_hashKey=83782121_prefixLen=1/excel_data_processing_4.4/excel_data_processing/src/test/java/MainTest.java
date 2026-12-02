import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
    }

    @Test
    void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();
        assertEquals(3, pipelineResult.getFilteredCount(), "Filtered Count should be exactly 3.");
        assertEquals(4.0, pipelineResult.getAggregateSum(), 0.0001, "Aggregate Sum should be exactly 4.0.");
    }

    @Test
    void csvSnapshotMatchesExpected() {
        Main.PipelineResult pipelineResult = Main.demoPipeline();
        String expectedCSVSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCSVSnapshot, pipelineResult.getExportCSV(), "CSV Snapshot should match the expected output exactly.");
    }
}