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
            assertEquals(expectedOutput, baos.toString());
        } finally {
            System.setOut(previous); // Ensure the output stream is reset
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createResult1 = store.create("ABC", "First");
        assertTrue(createResult1.isOk());
        
        Main.Result<Main.Record> createResult2 = store.create("abc", "Second");
        assertFalse(createResult2.isOk());
        assertEquals("duplicate", createResult2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();
        
        Main.Result<Main.Record> createResult1 = store.create("XYZ", "Third");
        assertTrue(createResult1.isOk());
        long id1 = createResult1.getValue().getId();
        
        Main.Result<Main.Record> createResult2 = store.create("UVW", "Fourth");
        assertTrue(createResult2.isOk());
        long id2 = createResult2.getValue().getId();
        
        Main.Result<Main.Record> updateResult = store.updateName(id1, "Modified Third");
        assertTrue(updateResult.isOk());
        
        Main.Result<Boolean> deleteResult = store.delete(id2);
        assertTrue(deleteResult.isOk());
        
        Main.Result<Main.Record> readByIdResult = store.readById(id1);
        assertTrue(readByIdResult.isOk());
        assertEquals("XYZ", readByIdResult.getValue().getCode());
        assertEquals("Modified Third", readByIdResult.getValue().getName());
        
        Main.Result<Main.Record> readByCodeResult = store.readByCode("XYZ".toUpperCase(Locale.ROOT));
        assertTrue(readByCodeResult.isOk());
        assertEquals("XYZ", readByCodeResult.getValue().getCode());
        assertEquals("Modified Third", readByCodeResult.getValue().getName());
        
        Main.Result<Main.Record> deletedReadResult = store.readById(id2);
        assertFalse(deletedReadResult.isOk());
        assertEquals("not_found", deletedReadResult.getError());
        
        Main.Page<Main.Record> listResult = store.list("", 0, 10);
        assertEquals(1, listResult.getTotal());
        assertEquals(1, listResult.getItems().size());
        assertEquals("XYZ", listResult.getItems().get(0).getCode());
        assertEquals("Modified Third", listResult.getItems().get(0).getName());
        
        List<Main.AuditEvent> auditEvents = store.audit();
        assertEquals(4, auditEvents.size());
        assertEquals(1, auditEvents.get(0).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(0).getType());
        assertEquals(1, auditEvents.get(0).getRecordId());
        assertEquals("XYZ".toUpperCase(Locale.ROOT), auditEvents.get(0).getCode());
        assertEquals("Third", auditEvents.get(0).getName());
        
        assertEquals(2, auditEvents.get(1).getSeq());
        assertEquals(Main.EventType.CREATE, auditEvents.get(1).getType());
        assertEquals(2, auditEvents.get(1).getRecordId());
        assertEquals("UVW".toUpperCase(Locale.ROOT), auditEvents.get(1).getCode());
        assertEquals("Fourth", auditEvents.get(1).getName());
        
        assertEquals(3, auditEvents.get(2).getSeq());
        assertEquals(Main.EventType.UPDATE, auditEvents.get(2).getType());
        assertEquals(1, auditEvents.get(2).getRecordId());
        assertEquals("XYZ".toUpperCase(Locale.ROOT), auditEvents.get(2).getCode());
        assertEquals("Modified Third", auditEvents.get(2).getName());
        
        assertEquals(4, auditEvents.get(3).getSeq());
        assertEquals(Main.EventType.DELETE, auditEvents.get(3).getType());
        assertEquals(2, auditEvents.get(3).getRecordId());
        assertEquals("UVW".toUpperCase(Locale.ROOT), auditEvents.get(3).getCode());
        assertEquals("Fourth", auditEvents.get(3).getName());
    }
}