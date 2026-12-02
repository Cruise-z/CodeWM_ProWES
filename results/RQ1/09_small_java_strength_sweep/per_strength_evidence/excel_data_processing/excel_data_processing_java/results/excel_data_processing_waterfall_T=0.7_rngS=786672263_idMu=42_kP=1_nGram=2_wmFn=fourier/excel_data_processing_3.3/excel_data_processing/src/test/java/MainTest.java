import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main() runs without throwing exceptions and returns normally.
        // Since there is no external IO or System.exit, we simply call the method.
        Main.main(new String[0]);
        // No assertions needed as the absence of exceptions confirms normal return.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline() method returns the correct filteredCount and aggregateSum.
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the exported CSV snapshot matches the expected output.
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "region,product,qty\nUS,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Export CSV does not match expected output");
    }
}