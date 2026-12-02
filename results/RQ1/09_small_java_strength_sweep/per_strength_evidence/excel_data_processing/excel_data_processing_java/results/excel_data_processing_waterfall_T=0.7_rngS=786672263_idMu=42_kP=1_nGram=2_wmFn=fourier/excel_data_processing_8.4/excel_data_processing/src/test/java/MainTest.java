import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MainTest {

    @Test
    void runMainEntrypointReturnsNormally() {
        // This test ensures that Main.main returns without throwing exceptions and performs no external IO.
        // Since Main.main() calls demoPipeline() which does not perform any external IO or exit the system, this test passes if no exceptions occur.
        Main.main(new String[]{});
        // No assertion needed as the absence of an exception is sufficient to pass this test.
    }

    @Test
    void demoPipelineDeterministicCountsAndSum() {
        // This test checks that the demoPipeline() method returns the correct filteredCount and aggregateSum.
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the filteredCount is as expected
        assertEquals(3, result.getFilteredCount(), "Filtered count should be 3");

        // Assert the aggregateSum is as expected
        assertEquals(4.0, result.getAggregateSum(), 0.0001, "Aggregate sum should be 4.0");
    }

    @Test
    void csvSnapshotMatchesExpected() {
        // This test checks that the demoPipeline() method returns the correct CSV snapshot.
        Main.PipelineResult result = Main.demoPipeline();

        // Assert the exportCSV matches the expected output
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";
        assertEquals(expectedCsv, result.getExportCSV(), "Export CSV should match expected output");
    }
}