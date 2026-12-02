import java.io.PrintStream;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        // A01
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId;
        private long nextAuditSeq;
        private Map<Long, Record> recordsById;
        private Map<String, Long> recordsByCode;
        private List<AuditEvent> auditEvents;

        public Store() {
            // A02
            nextId = 1;
            nextAuditSeq = 1;
            recordsById = new HashMap<>();
            recordsByCode = new HashMap<>();
            auditEvents = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            // A03
            if (code == null || !code.matches("[A-Za-z0-9_-]{2,20}")) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record record = new Record(nextId, code, name);
            recordsById.put(nextId, record);
            recordsByCode.put(normalizedCode, nextId);
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.CREATE, record));
            nextId++;
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            // A04
            Record record = recordsById.get(id);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            // A05
            if (code == null) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByCode.get(normalizedCode);
            if (id != null) {
                return new Result<>(true, recordsById.get(id), null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            // A06
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(id, record.code, newName);
                recordsById.put(id, updatedRecord);
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.UPDATE, record));
                return new Result<>(true, updatedRecord, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            // A07
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.normalizedCode);
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.DELETE, record));
                return new Result<>(true, Boolean.TRUE, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            // A08
            if (query == null || offset < 0 || limit < 0) {
                return new Page<>(new ArrayList<>(), 0);
            }
            String normalizedQuery = query.toLowerCase(Locale.ROOT);
            List<Record> matchedRecords = new ArrayList<>();
            for (Record record : recordsById.values()) {
                if (record.normalizedCode.contains(normalizedQuery) || record.name.toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
                    matchedRecords.add(record);
                }
            }
            matchedRecords.sort(Comparator.comparing((Record r) -> r.normalizedCode).thenComparing(r -> r.id));
            int total = matchedRecords.size();
            List<Record> paginatedRecords = matchedRecords.subList(offset, Math.min(offset + limit, total));
            return new Page<>(paginatedRecords, total);
        }

        public List<AuditEvent> audit() {
            // A09
            return new ArrayList<>(auditEvents);
        }
    }

    public static class Record {
        private final long id;
        private final String code;
        private String name;
        private final String normalizedCode;

        public Record(long id, String code, String name) {
            this.id = id;
            this.code = code;
            this.name = name;
            this.normalizedCode = code.toUpperCase(Locale.ROOT);
        }

        public long getId() {
            // A13
            return id;
        }

        public String getCode() {
            // A14
            return code;
        }

        public String getName() {
            // A15
            return name;
        }
    }

    public static class Result<T> {
        private final boolean ok;
        private final T value;
        private final String error;

        public Result(boolean ok, T value, String error) {
            this.ok = ok;
            this.value = value;
            this.error = error;
        }

        public boolean isOk() {
            // A10
            return ok;
        }

        public T getValue() {
            // A11
            return ok ? value : null;
        }

        public String getError() {
            // A12
            return !ok ? error : null;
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
            // A16
            return items;
        }

        public int getTotal() {
            // A17
            return total;
        }
    }

    public static class AuditEvent {
        private final long seq;
        private final EventType type;
        private final long recordId;
        private final String code;
        private final String name;

        public AuditEvent(long seq, EventType type, Record record) {
            this.seq = seq;
            this.type = type;
            this.recordId = record.id;
            this.code = record.code;
            this.name = record.name;
        }

        public long getSeq() {
            // A18
            return seq;
        }

        public EventType getType() {
            // A19
            return type;
        }

        public long getRecordId() {
            // A20
            return recordId;
        }

        public String getCode() {
            // A21
            return code;
        }

        public String getName() {
            // A22
            return name;
        }
    }

    public static enum EventType {
        // A23
        CREATE,
        UPDATE,
        DELETE
    }
}