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
        private final Map<Long, Record> idToRecordMap;
        private final List<AuditEvent> auditEvents;
        private long currentId;
        private long currentSeq;

        public Store() {
            this.normalizedCodeIndex = new HashMap<>();
            this.idToRecordMap = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.currentId = 0;
            this.currentSeq = 0;
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (normalizedCodeIndex.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = ++currentId;
            Record record = new Record(id, code, name);
            idToRecordMap.put(id, record);
            normalizedCodeIndex.put(normalizedCode, record);
            auditEvents.add(new AuditEvent(++currentSeq, EventType.CREATE, id, code, name));
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = idToRecordMap.get(id);
            if (record != null) {
                return new Result<>(true, record, null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = normalizedCodeIndex.get(normalizedCode);
            if (record != null) {
                return new Result<>(true, record, null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idToRecordMap.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            String oldCode = record.getCode();
            String oldName = record.getName();
            auditEvents.add(new AuditEvent(++currentSeq, EventType.UPDATE, id, oldCode, oldName));
            record.setName(newName);
            return new Result<>(true, record, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = idToRecordMap.remove(id);
            if (record != null) {
                String code = record.getCode();
                String name = record.getName();
                String normalizedCode = code.toUpperCase(Locale.ROOT);
                normalizedCodeIndex.remove(normalizedCode);
                auditEvents.add(new AuditEvent(++currentSeq, EventType.DELETE, id, code, name));
                return new Result<>(true, true, null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> matchingRecords = new ArrayList<>();
            for (Record record : idToRecordMap.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    matchingRecords.add(record);
                }
            }
            matchingRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId));
            int totalCount = matchingRecords.size();
            List<Record> paginatedItems = matchingRecords.subList(offset, Math.min(offset + limit, totalCount));
            return new Page<>(paginatedItems, totalCount);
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
        private final List<T> items;
        private final int total;

        public Page(List<T> items, int total) {
            this.items = items;
            this.total = total;
        }

        public List<T> getItems() {
            return items;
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

    public enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}