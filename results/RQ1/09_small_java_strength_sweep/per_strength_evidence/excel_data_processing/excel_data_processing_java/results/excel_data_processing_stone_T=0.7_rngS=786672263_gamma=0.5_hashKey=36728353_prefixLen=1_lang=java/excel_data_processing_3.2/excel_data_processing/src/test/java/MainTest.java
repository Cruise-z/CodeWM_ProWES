import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Arrange & Act
        Main.main(new String[]{});

        // Assert: Since the function is expected to return normally without external IO or System.exit,
        // we simply verify that the test completes without errors.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Arrange
        Main.PipelineResult result = Main.demoPipeline();

        // Act & Assert
        assertEquals(3, result.getFilteredCount(), "filteredCount should be 3 after filtering and selection.");
        assertEquals(4.0, result.getAggregateSum(), "aggregateSum should be 4.0 after aggregation.");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Arrange
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Act & Assert
        assertEquals(expectedCSV, result.getExportCSV(), "export CSV should match the expected CSV string.");
    }
}