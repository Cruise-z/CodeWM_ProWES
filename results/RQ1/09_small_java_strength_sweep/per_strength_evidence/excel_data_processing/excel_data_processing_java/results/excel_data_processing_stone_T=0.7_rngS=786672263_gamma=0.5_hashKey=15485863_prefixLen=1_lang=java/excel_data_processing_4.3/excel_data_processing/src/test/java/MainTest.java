import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test simply checks that the main method completes execution without errors.
        Main.main(new String[0]);
        // Since the main method doesn't return anything and there's no side-effect we need to verify,
        // just calling the method and expecting it not to throw exceptions is sufficient.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();
        
        assertEquals(3, result.getFilteredCount(), "Expected filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();
        
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Expected CSV snapshot does not match");
    }
}