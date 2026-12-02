import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // This test simply checks that the main method completes execution without errors.
        Main.main(new String[0]);
        // Since the main method doesn't return anything and we expect it to complete normally,
        // there's no need for additional assertions.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Arrange
        Main.PipelineResult result = Main.demoPipeline();

        // Act & Assert
        assertEquals(3, result.getFilteredCount(), "Expected filtered count should be 3");
        assertEquals(4.0, result.getAggregateSum(), "Expected aggregate sum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Arrange
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCsv = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Act & Assert
        assertEquals(expectedCsv, result.getExportCSV(), "Expected CSV snapshot does not match");
    }
}