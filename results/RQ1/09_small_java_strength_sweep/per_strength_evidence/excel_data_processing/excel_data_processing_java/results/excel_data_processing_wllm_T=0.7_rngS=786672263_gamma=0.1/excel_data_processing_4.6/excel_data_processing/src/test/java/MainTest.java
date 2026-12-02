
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
        // Running demoPipeline should not throw exceptions and should setup a PipelineResult
        assertNotNull(pipelineResult);
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        assertEquals(3, pipelineResult.getFilteredCount(), "Filtered count should match expected value");
        assertEquals(4.0, pipelineResult.getAggregateSum(), "Aggregation sum should match expected value");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, pipelineResult.getExportCSV(), "CSV snapshot should match expected output");
    }

    private void assertNotNull(Main.PipelineResult result) {
        if (result == null) {
            throw new AssertionError("PipelineResult should not be null");
        }
    }
}