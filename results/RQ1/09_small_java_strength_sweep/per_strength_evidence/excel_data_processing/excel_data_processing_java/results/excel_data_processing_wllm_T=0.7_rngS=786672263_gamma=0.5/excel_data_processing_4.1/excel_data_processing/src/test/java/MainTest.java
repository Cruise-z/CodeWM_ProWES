
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import java.util.List;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main() returns without errors, System.exit(), or external I/O
        Main.main(new String[]{}); // No assertions needed as the method should simply execute without issues
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filteredCount, aggregateSum returned by the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(3, result.getFilteredCount(), "Expected filteredCount to be 3");
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregateSum to be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks the CSV export string matches the expected output
        Main.PipelineResult result = Main.demoPipeline();

        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Expected CSV snapshot does not match");
    }
}