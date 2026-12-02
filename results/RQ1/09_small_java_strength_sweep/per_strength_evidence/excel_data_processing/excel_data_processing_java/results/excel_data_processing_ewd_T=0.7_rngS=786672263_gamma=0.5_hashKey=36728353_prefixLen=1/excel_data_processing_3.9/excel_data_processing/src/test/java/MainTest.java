import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Running the main method should not throw any exceptions and return normally
        Main.main(new String[0]);
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        // Arrange & Act
        Main.PipelineResult result = Main.demoPipeline();

        // Assert
        assertEquals(3, result.getFilteredCount(), "filteredCount should be 3");
        assertEquals(4.0, result.getAggregateSum(), "aggregateSum should be 4.0");
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        // Arrange & Act
        Main.PipelineResult result = Main.demoPipeline();
        String expectedCSVSnapshot = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert
        assertEquals(expectedCSVSnapshot, result.getExportCSV(), "export CSV should match the expected deterministic CSV snapshot");
    }
}