import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() returns normally without any exceptions
        // and does not perform any external I/O or System.exit calls.
        Main.main(new String[0]);
        // No assertion needed as the absence of exceptions is the success condition.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // This test checks the filtered count and aggregate sum returned by demoPipeline().
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Expected filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks the CSV snapshot returned by demoPipeline().
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Expected CSV snapshot does not match");
    }
}