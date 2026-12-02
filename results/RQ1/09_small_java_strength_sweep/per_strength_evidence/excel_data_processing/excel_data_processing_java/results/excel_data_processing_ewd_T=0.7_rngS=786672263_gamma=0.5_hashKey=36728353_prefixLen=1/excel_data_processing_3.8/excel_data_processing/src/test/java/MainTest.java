import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void runMainEntrypointReturnsNormally() {
        // Arrange & Act
        Main.main(new String[]{});

        // Assert: Since the function is expected to return normally without external IO or System.exit,
        // this test passes simply by reaching this point without exceptions.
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
        String expectedCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

        // Assert
        assertEquals(expectedCSV, result.getExportCSV(), "Exported CSV should match the expected deterministic CSV snapshot");
    }
}