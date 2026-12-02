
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

        // Expected values are derived from the provided demo fixture and transformations:
        // - Initial rows: 6 (including header)
        // - After selectColumns(0, 1, 2): 6 rows
        // - After filterEquals(0, "US"): 4 rows
        // - After filterEquals(1, "Widget"): 4 rows
        // - After filterNonEmpty(2): 3 rows
        // - Sorted by 2: [1, 3, foo]
        // - Aggregate sum over column 2: 4.0 (ignoring "foo")
        assertEquals(3, result.getFilteredCount(), "Filtered row count mismatch after applying pipeline stages.");
        assertEquals(4.0, result.getAggregateSum(), 0.01, "Aggregate sum mismatch after applying pipeline stages.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // This test checks the CSV snapshot string returned by the demo pipeline
        Main.PipelineResult result = Main.demoPipeline();

        // Expected CSV output after applying the pipeline stages
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Trim any potential trailing newline before comparing
        assertEquals(expectedCSV, result.getExportCSV().trim(), "Exported CSV snapshot does not match expected output.");
    }
}