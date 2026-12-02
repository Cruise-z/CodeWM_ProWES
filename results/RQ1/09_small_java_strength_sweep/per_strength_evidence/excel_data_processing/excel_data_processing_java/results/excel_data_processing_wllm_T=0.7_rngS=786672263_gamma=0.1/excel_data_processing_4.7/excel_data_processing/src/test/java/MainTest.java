
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.PipelineResult demoResult;

    @BeforeEach
    public void setUp() {
        demoResult = Main.demoPipeline();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running main does not throw and does not produce any side effects on the test scope
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        assertEquals(3, demoResult.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, demoResult.getAggregateSum(), "Aggregated sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        String expectedCsvSnapshot =
            "US,Widget,1\n" +
            "US,Widget,3\n" +
            "US,Widget,foo";
        assertEquals(expectedCsvSnapshot, demoResult.getExportCSV(), "CSV snapshot does not match expected output");
    }
}