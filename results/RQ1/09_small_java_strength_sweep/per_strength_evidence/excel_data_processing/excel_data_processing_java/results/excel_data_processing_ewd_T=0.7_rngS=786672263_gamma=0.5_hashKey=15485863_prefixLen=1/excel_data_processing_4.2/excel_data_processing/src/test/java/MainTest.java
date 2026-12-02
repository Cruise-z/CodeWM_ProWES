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
        // This test simply checks that the main method runs without throwing any exceptions.
        Main.main(new String[0]);
        assertEquals(Main.PipelineResult.class, this.result.getClass());
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        assertEquals(3, this.result.getFilteredCount(), "Expected 3 filtered rows");
        assertEquals(4.0, this.result.getAggregateSum(), "Expected sum of 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", this.result.getExportCSV(), "Expected CSV snapshot does not match");
    }
}