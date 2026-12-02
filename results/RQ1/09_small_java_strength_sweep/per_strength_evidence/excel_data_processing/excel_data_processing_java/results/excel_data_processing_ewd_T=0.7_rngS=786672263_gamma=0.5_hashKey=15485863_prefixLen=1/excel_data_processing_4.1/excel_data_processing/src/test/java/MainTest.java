import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {
    private Main.PipelineResult result;

    @BeforeEach
    public void setup() {
        this.result = Main.demoPipeline();
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test simply checks that the main method runs without exceptions.
        // Since there's no IO or side effects, we just invoke it.
        Main.main(new String[]{});
        assertEquals(true, true, "Should not throw exceptions");
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        assertEquals(3, this.result.getFilteredCount(), "Filtered count should be 3");
        assertEquals(4.0, this.result.getAggregateSum(), "Aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", this.result.getExportCSV(), "Exported CSV should match the expected result");
    }
}