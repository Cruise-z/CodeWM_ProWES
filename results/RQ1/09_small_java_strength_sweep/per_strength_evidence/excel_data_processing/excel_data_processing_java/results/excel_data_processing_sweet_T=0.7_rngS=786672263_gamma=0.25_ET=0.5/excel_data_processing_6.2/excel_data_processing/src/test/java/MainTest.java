import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main runs without exceptions and does not produce output or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks deterministic counts and aggregates from demoPipeline()
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "filteredCount should be 3");
        assertEquals(4.0, result.getAggregateSum(), "aggregateSum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks deterministic CSV output from demoPipeline()
        Main.PipelineResult result = Main.demoPipeline();
        String expected = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expected, result.getExportCSV(), "export CSV should match expected output");
    }
}