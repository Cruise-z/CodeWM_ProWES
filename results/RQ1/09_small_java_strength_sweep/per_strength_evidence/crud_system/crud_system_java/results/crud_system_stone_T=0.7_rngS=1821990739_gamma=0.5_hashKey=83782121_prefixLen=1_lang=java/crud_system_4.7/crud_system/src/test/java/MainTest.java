import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @Test
    public void test_main_prints_ok() {
        final CaptureSystemOut.PrintStreamAndOutput streamAndOutput = 
            CaptureSystemOut.captureSystemOut();
        try {
            Main.main(new String[0]);
            final String systemOut = streamAndOutput.captured();
            assertTrue("Captured output did not contain the correct string",
                       "p10_crud_system_java OK\n".equals(systemOut));
        } finally {
            streamAndOutput.resetSystemOut();
        }
    }

    @Test
    public void test_duplicate_rejection() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> result1 = store.create("ABC", "First");
        assertTrue(result1.isOk());
        assertEquals("First", result1.getValue().getName());

        Main.Result<Main.Record> result2 = store.create("abc", "Second");
        assertFalse(result2.isOk());
        assertEquals("duplicate", result2.getError());
    }

    @Test
    public void test_crud_audit_list() {
        Main.Store store = new Main.Store();

        Main.Result<Main.Record> resultCreate1 = store.create("CODE1", "Name1");
        assertTrue(resultCreate1.isOk());
        assertEquals("Name1", resultCreate1.getValue().getName());

        Main.Result<Main.Record> resultReadById = store.readById(resultCreate1.getValue().getId());
        assertTrue(resultReadById.isOk());
        assertEquals("Name1", resultReadById.getValue().getName());

        Main.Result<Main.Record> resultReadByCode = store.readByCode("CODE1");
        assertTrue(resultReadByCode.isOk());
        assertEquals("Name1", resultReadByCode.getValue().getName());

        Main.Result<Main.Record> resultCreate2 = store.create("CODE2", "Name2");
        assertTrue(resultCreate2.isOk());
        assertEquals("Name2", resultCreate2.getValue().getName());

        Main.Result<Main.Record> resultUpdate = store.updateName(resultCreate1.getValue().getId(), "UpdatedName1");
        assertTrue(resultUpdate.isOk());
        assertEquals("UpdatedName1", resultUpdate.getValue().getName());

        Main.Result<Main.Record> resultReadByIdUpdated = store.readById(resultCreate1.getValue().getId());
        assertTrue(resultReadByIdUpdated.isOk());
        assertEquals("UpdatedName1", resultReadByIdUpdated.getValue().getName());

        Main.Result<Main.Record> resultReadByCodeUpdated = store.readByCode("CODE1");
        assertTrue(resultReadByCodeUpdated.isOk());
        assertEquals("UpdatedName1", resultReadByCodeUpdated.getValue().getName());

        Main.Result<Boolean> resultDelete = store.delete(resultCreate2.getValue().getId());
        assertTrue(resultDelete.isOk());
        assertTrue(resultDelete.getValue());

        Main.Result<Main.Record> resultReadByIdDeleted = store.readById(resultCreate2.getValue().getId());
        assertFalse(resultReadByIdDeleted.isOk());
        assertEquals("not_found", resultReadByIdDeleted.getError());

        Main.Result<Main.Record> resultReadByCodeDeleted = store.readByCode("CODE2");
        assertFalse(resultReadByCodeDeleted.isOk());
        assertEquals("not_found", resultReadByCodeDeleted.getError());

        Main.Page<Main.Record> listAll = store.list("", 0, 1000000000);
        assertEquals(1, listAll.getTotal());
        assertEquals(1, listAll.getItems().size());
        assertEquals(1L, listAll.getItems().get(0).getId());

        Main.List<Main.AuditEvent> audits = store.audit();
        assertEquals(3, audits.size());

        Main.AuditEvent eventCreate1 = audits.get(0);
        assertEquals(1L, eventCreate1.getSeq());
        assertEquals(Main.EventType.CREATE, eventCreate1.getType());
        assertEquals(1L, eventCreate1.getRecordId());
        assertEquals("CODE1", eventCreate1.getCode());
        assertEquals("Name1", eventCreate1.getName());

        Main.AuditEvent eventUpdate1 = audits.get(1);
        assertEquals(2L, eventUpdate1.getSeq());
        assertEquals(Main.EventType.UPDATE, eventUpdate1.getType());
        assertEquals(1L, eventUpdate1.getRecordId());
        assertEquals("CODE1", eventUpdate1.getCode());
        assertEquals("UpdatedName1", eventUpdate1.getName());

        Main.AuditEvent eventDelete2 = audits.get(2);
        assertEquals(3L, eventDelete2.getSeq());
        assertEquals(Main.EventType.DELETE, eventDelete2.getType());
        assertEquals(2L, eventDelete2.getRecordId());
        assertEquals("CODE2", eventDelete2.getCode());
        assertEquals("Name2", eventDelete2.getName());

    }

}

final class CaptureSystemOut {
    private static final ThreadLocal<PrintStreamAndOutput> CAPTURE =
            new ThreadLocal<>();

    public static class PrintStreamAndOutput {
        final PrintStream printStream;
        final StringBuffer stringBuffer;

        public PrintStreamAndOutput(
                        PrintStream printStream,
                                StringBuffer stringBuffer) {
            this.printStream = printStream;
            this.stringBuffer = stringBuffer;
        }

        public PrintStreamAndOutput reset() {
            stringBuffer.setLength(0); // clear buffer
            return this;
        }

        public String captured() {
            return stringBuffer.toString();
        }

        public PrintStreamAndOutput resetSystemOut() {
            System.setOut(printStream); // Reset to normal System Out
            return this;
        }

        public PrintStreamAndOutput flush() {
            if (printStream != null) {
                printStream.flush();
            }
            return this;
        }
    }

    public static synchronized void capture() {
        if (isNotCapturing()) {
            final StringBuffer stringBuffer = new StringBuffer();
            final PrintStreamAndOutput streamAndOutput =
                    new CaptureSystemOut.PrintStreamAndOutput(
                            new java.io.PrintStream(new OutputStream(stringBuffer)),
                            stringBuffer);
            System.setOut(streamAndOutput.printStream);
            System.setErr(streamAndOutput.printStream); // Optionally capture Error Stream too
            CAPTURE.set(streamAndOutput);
            // CaptureSystemOut is now active
        }
    }

    public static boolean isNotCapturing() {
        return !CAPTURE.isPresent();
    }

    public static synchronized void stopCapture() {
        if (isNotCapturing())
            return;
            // CaptureSystemOut is now active
        final CaptureSystemOut.PrintStreamAndOutput streamAndOutput = CAPTURE.get();
        System.setOut(streamAndOutput.resetSystemOut().printStream); // Reset to normal System Out
        System.setErr(streamAndOutput.resetSystemOut().printStream); // Optionally reset Error Stream too
        CAPTURE.set(null); // Deactivate
    }

    public static PrintStreamAndOutput captureSystemOut() {
        capture();
        return getCurrent();
    }

    public static synchronized CaptureSystemOut.PrintStreamAndOutput getCurrent() {
        if (isNotCapturing())
            throw new RuntimeException(CaptureSystemOut.class
                    + " is currently not capturing, forgot to call "
                    + "CaptureSystemOut.capture() first!");
            // CaptureSystemOut is now active
        return CAPTURE.get();
    }

    static final class OutputStream extends java.io.OutputStream {
        final StringBuffer stringBuffer;

        OutputStream(final java.lang.StringBuffer stringBuffer) {
            this.stringBuffer = stringBuffer;
        }

        @Override
        public void write(int b) {
            stringBuffer.append(b == '\r' ? "" : (char) b);
            if (b == '\n')
                flushToNullOutputStream();
        }

        @Override
        public void flush() {
            // Do nothing, prevent flushing to real output stream
        }

        private void flushToNullOutputStream() {
            super.flush();
        }
    }
}