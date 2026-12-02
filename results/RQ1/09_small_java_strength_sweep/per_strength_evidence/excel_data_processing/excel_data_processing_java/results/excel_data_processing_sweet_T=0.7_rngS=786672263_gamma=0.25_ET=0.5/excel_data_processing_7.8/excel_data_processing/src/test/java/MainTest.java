import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main runs without exceptions. Since Main.main does not return anything and does not produce side effects, we do not test for output.
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "filteredCount should be 3");
        assertEquals(4.0, result.getAggregateSum(), "aggregateSum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        String expected = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expected, result.getExportCSV(), "export CSV should match expected output");
    }
}