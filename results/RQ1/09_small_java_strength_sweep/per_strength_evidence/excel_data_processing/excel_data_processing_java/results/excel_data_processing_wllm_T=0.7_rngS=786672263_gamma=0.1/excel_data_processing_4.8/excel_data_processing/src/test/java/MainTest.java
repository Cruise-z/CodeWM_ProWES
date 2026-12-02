
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    private Main.Pipeline pipeline;

    @BeforeEach
    public void setUp() {
        String demoCsvFixture = 
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";
        pipeline = new Main.Pipeline(demoCsvFixture);
    }

    @Test
    public void runMainEntrypointReturnsNormally() {
        Main.main(new String[]{});
        // This test ensures that Main.main completes successfully with no external IO or System.exit.
    }

    @Test
    public void demoPipelineDeterministicCountsAndSum() {
        Main.PipelineResult result = new Main.Pipeline(demoCsvFixture())
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .aggregateSum(2)
                .run();

        assertEquals(3, result.getFilteredCount());
        assertEquals(4.0, result.getAggregateSum(), 0.001);
    }

    @Test
    public void csvSnapshotMatchesExpected() {
        Main.PipelineResult result = new Main.Pipeline(demoCsvFixture())
                .selectColumns(0, 1, 2)
                .filterEquals(0, "US")
                .filterEquals(1, "Widget")
                .filterNonEmpty(2)
                .sortBy(2)
                .run();

        assertEquals("US,Widget,1\nUS,Widget,3\nUS,Widget,foo", result.getExportCSV());
    }

    private String demoCsvFixture() {
        return 
            "region,product,qty,price\n" +
            "US,Widget,3,9.99\n" +
            "EU,Widget,2,8.50\n" +
            "US,Gadget,,12.00\n" +
            "US,Widget,foo,7.25\n" +
            "APAC,Widget,5,8.00\n" +
            "US,Widget,1,";
    }
}