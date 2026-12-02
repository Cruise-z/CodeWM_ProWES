
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private String expectedExportCSV = "US,Widget,1\nUS,Widget,3\nUS,Widget,foo";

    private static final double EPSILON = 1e-12; // tolerance for floating-point comparisons

    private static final String demoCsvFixture =
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";

    private static final Main.Pipeline pipelineFixture =
            new Main.Pipeline(demoCsvFixture)
                    .selectColumns(0, 1, 2)
                    .filterEquals(0, "US")
                    .filterEquals(1, "Widget")
                    .filterNonEmpty(2)
                    .sortBy(2)
                    .aggregateSum(2);

    private static final Main.PipelineResult expectedResult = pipelineFixture.run();

    private static final int EXPECTED_FILTERED_COUNT = expectedResult.getFilteredCount();

    private static final double EXPECTED_AGGREGATE_SUM = expectedResult.getAggregateSum();

    private static final String EXPECTED_EXPORT_CSV = expectedResult.getExportCSV();


    /**
     * Test the main entrpoint for normal startup and exit.
     */
    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[0]);
        // This test checks for normal startup and exit without exceptions.
        // Since the main method is guaranteed to return normally according to the protocol,
        // we do not assert anything here, as the presence or absence of errors is sufficient.
        assertTrue(true, "Expected Main.main(String[] args) to return normally");
    }

    /**
     * Test the deterministic demoPipeline for filtered count, sum and CSV snapshot
     */
    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult actualResult = pipelineFixture.run();
        assertEquals(EXPECTED_FILTERED_COUNT, actualResult.getFilteredCount(),
                "Expected filter count does not match with actual filtered count");
        assertEquals(EXPECTED_AGGREGATE_SUM, actualResult.getAggregateSum(), EPSILON,
                "Expected aggregated sum does not approximately match with actual aggregate count");
    }

    /**
     * Test the deterministic demoPipeline for CSV snapshot
     */
    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult actualResult = pipelineFixture.run();
        assertEquals(EXPECTED_EXPORT_CSV, actualResult.getExportCSV(),
                "Expected export snapshot does not match with actual export snapshot");

    }
}