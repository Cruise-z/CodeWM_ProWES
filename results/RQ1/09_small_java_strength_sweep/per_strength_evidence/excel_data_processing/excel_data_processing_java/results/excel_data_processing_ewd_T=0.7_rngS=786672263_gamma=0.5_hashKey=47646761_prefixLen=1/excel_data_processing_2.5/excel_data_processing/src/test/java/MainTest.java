
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test checks that Main.main() runs without exceptions
        Main.main(new String[0]);
        // If we reach here, Main.main() returned successfully without any errors
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = Main.demoPipeline();

        assertEquals(3, result.getFilteredCount(), "filteredCount should be 3");
        assertEquals(4.0, result.getAggregateSum(), "aggregateSum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = Main.demoPipeline();

        String expectedCsvSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsvSnapshot, result.getExportCSV(), "export CSV snapshot does not match the expected output");
    }
}