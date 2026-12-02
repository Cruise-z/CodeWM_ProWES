import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> normalizedCodeIndex;
        private final Map<Long, Record> idIndex;
        private final List<AuditEvent> auditEvents;
        private long nextId;
        private long auditSeq;

        public Store() {
            this.normalizedCodeIndex = new HashMap<>();
            this.idIndex = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1;
            this.auditSeq = 1;
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (normalizedCodeIndex.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = nextId++;
            Record record = new Record(id, code, name);
            idIndex.put(id, record);
            normalizedCodeIndex.put(normalizedCode, record);
            auditEvents.add(new AuditEvent(auditSeq++, EventType.CREATE, id, code, name));
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = idIndex.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = normalizedCodeIndex.get(normalizedCode);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idIndex.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            String oldName = record.getName();
            String code = record.getCode();
            record.setName(newName);
            auditEvents.add(new AuditEvent(auditSeq++, EventType.UPDATE, id, code, newName));
            return new Result<>(true, record, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = idIndex.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            String code = record.getCode();
            String name = record.getName();
            idIndex.remove(id);
            normalizedCodeIndex.remove(code.toUpperCase(Locale.ROOT));
            auditEvents.add(new AuditEvent(auditSeq++, EventType.DELETE, id, code, name));
            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> matchedRecords = new ArrayList<>();
            for (Record record : idIndex.values()) {
                if (matchesQuery(record, query)) {
                    matchedRecords.add(record);
                }
            }
            matchedRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId));
            List<Record> items = matchedRecords.subList(offset, Math.min(offset + limit, matchedRecords.size()));
            return new Page<>(matchedRecords.size(), items);
        }

        private boolean matchesQuery(Record record, String query) {
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            String lowerCaseCode = record.getCode().toLowerCase(Locale.ROOT);
            String lowerCaseName = record.getName().toLowerCase(Locale.ROOT);
            return lowerCaseCode.contains(lowerCaseQuery) || lowerCaseName.contains(lowerCaseQuery);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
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
        private final int total;
        private final List<T> items;

        public Page(int total, List<T> items) {
            this.total = total;
            this.items = items;
        }

        public int getTotal() {
            return total;
        }

        public List<T> getItems() {
            return new ArrayList<>(items);
        }
    }

    public static class Record {
        private final long id;
        private final String code;
        private String name;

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