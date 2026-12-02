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
            Record newRecord = new Record(nextId++, code, name);
            recordsById.put(newRecord.getId(), newRecord);
            recordsByCode.put(normalizedCode, newRecord.getId());
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.CREATE, newRecord.getId(), newRecord.getCode(), newRecord.getName()));
            return new Result<>(true, newRecord, null);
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
                record.setName(newName);
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.UPDATE, record.getId(), record.getCode(), record.getName()));
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            // A07
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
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
                if (record.getCode().toLowerCase(Locale.ROOT).contains(normalizedQuery)
                    || record.getName().toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
                    matchedRecords.add(record);
                }
            }
            matchedRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                                             .thenComparing(r -> r.getId()));

            int end = Math.min(offset + limit, matchedRecords.size());
            List<Record> pagedResults = matchedRecords.subList(offset, end);

            return new Page<>(pagedResults, matchedRecords.size());
        }

        public List<AuditEvent> audit() {
            // A09
            return new ArrayList<>(auditEvents);
        }
    }

    public static class Result<T> {
        private final boolean ok;
        private final T value;
        private final String error;

        public Result(boolean ok, T value, String error) {
            // A10, A11, A12
            this.ok = ok;
            this.value = value;
            this.error = error;
        }

        public boolean isOk() {
            return ok;
        }

        public T getValue() {
            return value;
        }

        public String getError() {
            return error;
        }
    }

    public static class Page<T> {
        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            // A16, A17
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
        private String name;

        public Record(long id, String code, String name) {
            // A13, A14, A15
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

        public void setName(String name) {
            this.name = name;
        }
    }

    public static class AuditEvent {
        private final long seq;
        private final EventType type;
        private final long recordId;
        private final String code;
        private final String name;

        public AuditEvent(long seq, EventType type, long recordId, String code, String name) {
            // A18, A19, A20, A21, A22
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

    public enum EventType {
        // A23
        CREATE,
        UPDATE,
        DELETE
    }
}