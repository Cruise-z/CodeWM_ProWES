
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running Main.main should not throw any exceptions and should return normally.
        Main.main(new String[0]);
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Running demoPipeline should produce deterministic counts and sum based on the provided CSV fixture.
        Main.PipelineResult result = Main.demoPipeline();
        
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3.");
        assertEquals(4.0, result.getAggregateSum(), "Aggregate sum should be 4.0.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Running demoPipeline should produce a deterministic CSV snapshot.
        Main.PipelineResult result = Main.demoPipeline();
        
        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "CSV snapshot does not match expected output.");
    }
}