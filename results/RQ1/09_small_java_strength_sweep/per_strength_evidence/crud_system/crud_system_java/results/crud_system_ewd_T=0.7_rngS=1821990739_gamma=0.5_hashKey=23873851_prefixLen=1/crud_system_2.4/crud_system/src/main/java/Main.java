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

        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByCode = new HashMap<>();
        private final AtomicLong nextId = new AtomicLong(1);
        private final AtomicLong nextAuditSeq = new AtomicLong(1);
        private final List<AuditEvent> auditEvents = new ArrayList<>();

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>(null, false, "invalid");
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(null, false, "duplicate");
            }

            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsById.put(id, record);
            recordsByCode.put(normalizedCode, id);
            addAuditEvent(new AuditEvent(nextAuditSeq.getAndIncrement(), EventType.CREATE, id, code, name));
            return new Result<>(record, true, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByCode.get(normalizedCode);
            if (id != null) {
                return new Result<>(recordsById.get(id), true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(id, record.code, newName);
                recordsById.put(id, updatedRecord);
                addAuditEvent(new AuditEvent(nextAuditSeq.getAndIncrement(), EventType.UPDATE, id, record.code, newName));
                return new Result<>(updatedRecord, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.code.toUpperCase(Locale.ROOT));
                addAuditEvent(new AuditEvent(nextAuditSeq.getAndIncrement(), EventType.DELETE, id, record.code, record.name));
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
            List<Record> matchedRecords = new ArrayList<>();

            for (Record record : recordsById.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)
                        || record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)) {
                    matchedRecords.add(record);
                }
            }

            Collections.sort(matchedRecords, Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                    .thenComparingLong(Record::getId));

            int total = matchedRecords.size();
            List<Record> pageItems = matchedRecords.subList(offset, Math.min(offset + limit, total));

            return new Page<>(pageItems, total);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private void addAuditEvent(AuditEvent event) {
            auditEvents.add(event);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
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

    public static class Page<T> {

        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = items;
            this.total = total;
        }

        public List<T> getItems() {
            return new ArrayList<>(items);
        }

        public int getTotal() {
            return total;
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