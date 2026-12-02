import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() returns normally without any external IO or System.exit
        Main.main(new String[]{});
        // No assertions needed as the main method should simply return without errors
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline method returns correct filteredCount and aggregateSum
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Expected filtered count to be 3");
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks that the export CSV snapshot matches the expected deterministic CSV
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Expected CSV snapshot to match the expected value");
    }
}