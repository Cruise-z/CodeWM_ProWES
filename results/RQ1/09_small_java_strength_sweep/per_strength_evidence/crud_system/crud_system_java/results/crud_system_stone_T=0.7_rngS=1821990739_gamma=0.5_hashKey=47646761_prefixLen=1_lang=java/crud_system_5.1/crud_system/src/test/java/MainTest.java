import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream stdout = System.out;
        try {
            System.setOut(new PrintStream(baos));

            Main.main(new String[]{});
            
            String expectedOutput = "p10_crud_system_java OK\n";
            assertEquals(expectedOutput, baos.toString(), "Main should print exact message");
        } finally {
            System.setOut(stdout);  // Make sure stdout is reset to avoid side-effects
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createFirstResult = store.create("ABC", "First");
        assertTrue(createFirstResult.isOk(), "Creating ABC First should be successful");

        Main.Result<Main.Record> createDuplicateResult = store.create("abc", "Second");  // Case should be ignored
        assertFalse(createDuplicateResult.isOk(), "Creating abc Second should fail as duplicate");
        assertEquals("duplicate", createDuplicateResult.getError(), "Create abc Second should return error 'duplicate'");
        
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        // Create Records
        store.create("XYZ1", "Alpha");
        store.create("XYZ2", "beta");
        store.create("XYZ3", "Gamma");

        // Read by ID
        Main.Result<Main.Record> readByIdResult = store.readById(1L);
        assertTrue(readByIdResult.isOk());
        assertEquals("XYZ1", readByIdResult.getValue().getCode());
       
        // Read by Code
        Main.Result<Main.Record> readByCodeResult = store.readByCode("xyz2");
        assertTrue(readByCodeResult.isOk());
        assertEquals("XYZ2", readByCodeResult.getValue().getCode());
       
        // Update Name
        store.updateName(1L, "AlphaUpdated");

        readByIdResult = store.readById(1L);
        assertEquals("AlphaUpdated", readByIdResult.getValue().getName());
       
        // Delete 
        store.delete(2L);

        readByIdResult = store.readById(2L);
        assertFalse(readByIdResult.isOk());
       
        // Pagination and Filter
        Main.Page<Main.Record> pageResult = store.list("", 0, 5);
        assertEquals(2, pageResult.getTotal());
       
        assertEquals(2, pageResult.getItems().size());
       
        assertEquals("XYZ1", pageResult.getItems().get(0).getCode());
        assertEquals("AlphaUpdated", pageResult.getItems().get(0).getName());
       
        assertEquals("XYZ3", pageResult.getItems().get(1).getCode());
       
        // Audits
        List<Main.AuditEvent> audits = store.audit();
        assertEquals(4, audits.size());
       
        assertEquals(1L, audits.get(0).getSeq());  // CREATE XYZ1
        assertEquals(2L, audits.get(1).getSeq());  // CREATE XYZ2
        assertEquals(3L, audits.get(2).getSeq());  // CREATE XYZ3
        assertEquals(4L, audits.get(3).getSeq());  // DELETE XYZ2
    }
}