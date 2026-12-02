
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.PipelineResult pipelineResult;

    @BeforeEach
    public void setUp() {
        pipelineResult = Main.demoPipeline();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running main does not throw and does not produce any side effects on the test scope
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        assertEquals(3, pipelineResult.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, pipelineResult.getAggregateSum(), "Aggregation sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, pipelineResult.getExportCSV(), "Exported CSV should match expected snapshot");
    }
}