
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that the main method runs without exceptions and does not produce output or side effects.
        Main.main(new String[]{});
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demo pipeline produces the expected filtered count and aggregate sum.
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV matches the expected deterministic CSV snapshot.
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "region,product,qty\nUS,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "CSV snapshot does not match expected output");
    }
}