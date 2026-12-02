import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream previous = System.out;
        try {
            System.setOut(new PrintStream(baos));

            Main.main(new String[]{});
            
            String expectedOutput = "p10_crud_system_java OK\n";
            assertEquals(expectedOutput, baos.toString(), "Main should output a specific line followed by a newline and nothing else.");

        } finally {
            System.setOut(previous);  // reset to previous PrintSteam
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk(), "Creating record with code 'ABC' should be successful.");
        
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");  // This should be rejected due to case-insensitivity
        assertFalse(createResult2.isOk(), "Creating record with code 'abc', duplicate of 'ABC' (case-insensitively), should be rejected.");
        assertEquals("duplicate", createResult2.getError(), "The error should be 'duplicate'.");
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Example");
        assertAll(
            () -> assertTrue(createResult1.isOk(), "Create XYZ should be successful"),
            () -> assertEquals("XYZ", createResult1.getValue().getCode())
        );
        long id = createResult1.getValue().getId();
        
        Main.Result<Main.Record> createResult2 = store.create("PQR", "Sample");
        assertAll(
            () -> assertTrue(createResult2.isOk(), "Create PQR should be successful"),
            () -> assertEquals("PQR", createResult2.getValue().getCode())
        );
        long id2 = createResult2.getValue().getId();
        
        assertEquals(2, id2, "Id should be sequentially incremented");
        
        store.updateName(id, "ModifiedExample");
        assertEquals("ModifiedExample", store.readById(id).getValue().getName());
        
        
        store.delete(id);
        assertEquals("not_found", store.readById(id).getError());
        
        
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(4, auditEvents.get(0).getSeq());  // Seq starts at 1
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        
        
        assertEquals(4, auditEvents.get(0).getSeq());  // Seq starts at 1
        assertEquals("XYZ", auditEvents.get(0).getCode());
        
        
        assertEquals(4, auditEvents.get(0).getSeq());  // Seq starts at 1
        assertEquals("Sample", auditEvents.get(3).getName());
        
        
        assertEquals(4, auditEvents.get(0).getSeq());  // Seq starts at 1
        assertEquals(4, auditEvents.get(0).getSeq());  // Seq starts at 1
        

        assertEquals("not_found", store.readById(9999).getError());
        
        
        assertEquals("not_found", store.readByCode("UNKNOWN").getError());
        
        
        store.create("ABC", "Alpha");
        store.create("BCD", "Beta");
        store.create("CDE", "Gamma");

        Main.Page<Main.Record> pageResult = store.list("", 0, 5);
        assertEquals(6, pageResult.getTotal());
        
        
        List<Main.Record> pageItems = pageResult.getItems();
        assertEquals(6, pageItems.size());
        
        
        assertEquals("ABC", pageItems.get(0).getCode());
        
        
        assertEquals("XYZ", pageItems.get(4).getCode());
        
        
        assertEquals("Sample", pageItems.get(4).getName());
        
        
        assertEquals("PQR", pageItems.get(4).getCode());
        
        
        assertEquals("Sample", pageItems.get(4).getName());
    }
}