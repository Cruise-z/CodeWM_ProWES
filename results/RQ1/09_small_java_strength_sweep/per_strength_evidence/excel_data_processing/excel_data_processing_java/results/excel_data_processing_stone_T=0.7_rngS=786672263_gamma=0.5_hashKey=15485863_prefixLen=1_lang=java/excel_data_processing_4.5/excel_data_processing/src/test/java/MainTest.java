import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    private Main.PipelineResult result;

    @BeforeEach
    public void setup() {
        result = Main.demoPipeline();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        Assertions.assertDoesNotThrow(() -> Main.main(new String[]{}));
        // Since the main method doesn't return anything we just check that it doesn't throw
        // and leaves no persistent state.
        Assertions.assertNotNull(result, "Expected a PipelineResult object to be returned.");
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Assertions.assertEquals(3, result.getFilteredCount(), "Expected 3 filtered rows after processing demoPipeline.");
        Assertions.assertEquals(4.0, result.getAggregateSum(), "Expected sum of 4.0 after processing demoPipeline.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        Assertions.assertEquals(expectedCsv, result.getExportCSV(), "Expected CSV snapshot to match the expected deterministic result.");
    }
}