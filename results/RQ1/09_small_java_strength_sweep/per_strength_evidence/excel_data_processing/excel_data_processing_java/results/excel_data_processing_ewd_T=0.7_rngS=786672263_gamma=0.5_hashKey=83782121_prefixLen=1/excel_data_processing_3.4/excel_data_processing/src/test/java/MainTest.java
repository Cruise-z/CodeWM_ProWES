import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
        // Since the main method does not return anything and is supposed to be a normal entry point, 
        // we just ensure no exceptions are thrown by running the main method.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3.");
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be exactly 4.0.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV(), "Export CSV should match the expected deterministic CSV snapshot.");
    }
}