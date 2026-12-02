import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

public class Main {

    public static void main(String[] args) {
        PrintWriter out = new PrintWriter(System.out, true, StandardCharsets.UTF_8);
        out.println("p10_crud_system_java OK");
    }

    public static class Store {

        private final Map<Long, Record> records;
        private final Map<String, Long> codeIndex;
        private final List<AuditEvent> auditEvents;
        private final AtomicLong nextId;
        private final AtomicLong nextSeq;
        private static final String CODE_PATTERN = "^[A-Za-z0-9_-]{2,20}$";

        public Store() {
            this.records = new HashMap<>();
            this.codeIndex = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = new AtomicLong(1);
            this.nextSeq = new AtomicLong(1);
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches(CODE_PATTERN)) {
                return new Result<>(null, false, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (codeIndex.containsKey(normalizedCode)) {
                return new Result<>(null, false, "duplicate");
            }
            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            records.put(id, record);
            codeIndex.put(normalizedCode, id);
            addAuditEvent(new AuditEvent(nextSeq.incrementAndGet(), EventType.CREATE, id, record.getCode(), record.getName()));
            return new Result<>(record, true, null);
        }

        public Result<Record> readById(long id) {
            Record record = records.get(id);
            if (record != null) {
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = codeIndex.get(normalizedCode);
            if (id != null) {
                return new Result<>(records.get(id), true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record existingRecord = records.get(id);
            if (existingRecord != null) {
                Record updatedRecord = new Record(existingRecord.getId(), existingRecord.getCode(), newName);
                records.put(id, updatedRecord);
                addAuditEvent(new AuditEvent(nextSeq.incrementAndGet(), EventType.UPDATE, id, updatedRecord.getCode(), updatedRecord.getName()));
                return new Result<>(updatedRecord, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record existingRecord = records.get(id);
            if (existingRecord != null) {
                records.remove(id);
                codeIndex.remove(existingRecord.getCode().toUpperCase(Locale.ROOT));
                addAuditEvent(new AuditEvent(nextSeq.incrementAndGet(), EventType.DELETE, id, existingRecord.getCode(), existingRecord.getName()));
                return new Result<>(Boolean.TRUE, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }

            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = new ArrayList<>();

            for (Record record : records.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                        record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)) {
                    filteredRecords.add(record);
                }
            }

            Collections.sort(filteredRecords, Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                    .thenComparing(r -> r.getId()));

            List<Record> pagedResults = new ArrayList<>(filteredRecords.subList(offset, Math.min(offset + limit, filteredRecords.size())));
            return new Page<>(pagedResults, filteredRecords.size());
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(this.auditEvents);
        }

        private void addAuditEvent(AuditEvent event) {
            this.auditEvents.add(event);
        }

        public static void main(String[] args) {
            try {
                Main.class.getMethod("main", String[].class).invoke(null, (Object) args);
            } catch (NoSuchMethodException | IllegalAccessException | InvocationTargetException e) {
                StringWriter sw = new StringWriter();
                e.printStackTrace(new PrintWriter(sw));
                System.err.println(sw.toString());
            }
        }

    }

    public static class Result<T> {

        private final T value;
        private final boolean ok;
        private final String error;

        public Result(T value, boolean ok, String error) {
            this.value = value;
            this.ok = ok;
            this.error = error;
        }

        public boolean isOk() {
            return ok;
        }

        public T getValue() {
            return ok ? value : null;
        }

        public String getError() {
            return ok ? null : error;
        }

    }

    public static class Record {

        private final long id;
        private final String code;
        private final String name;

        public Record(long id, String code, String name) {
            this.id = id;
            this.code = code;
            this.name = name;
        }

        public long getId() {
            return id;
        }

        public String getCode() {
            return code;
        }

        public String getName() {
            return name;
        }

    }

    public static class Page<T> {

        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = items;
            this.total = total;
        }

        public List<T> getItems() {
            return new ArrayList<>(this.items);
        }

        public int getTotal() {
            return total;
        }

    }

    public static class AuditEvent {

        private final long seq;
        private final EventType type;
        private final long recordId;
        private final String code;
        private final String name;

        public AuditEvent(long seq, EventType type, long recordId, String code, String name) {
            this.seq = seq;
            this.type = type;
            this.recordId = recordId;
            this.code = code;
            this.name = name;
        }

        public long getSeq() {
            return seq;
        }

        public EventType getType() {
            return type;
        }

        public long getRecordId() {
            return recordId;
        }

        public String getCode() {
            return code;
        }

        public String getName() {
            return name;
        }

    }

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }

}