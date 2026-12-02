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
        private final Map<Long, Record> idToRecord;
        private final List<AuditEvent> auditEvents;
        private long nextId;
        private long auditNextSeq;

        public Store() {
            this.normalizedCodeIndex = new HashMap<>();
            this.idToRecord = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1;
            this.auditNextSeq = 1;
        }

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(normalizedCode)) {
                return new Result<>("invalid");
            }
            if (normalizedCodeIndex.containsKey(normalizedCode)) {
                return new Result<>("duplicate");
            }
            long id = nextId++;
            Record record = new Record(id, code, name);
            idToRecord.put(id, record);
            normalizedCodeIndex.put(normalizedCode, record);
            auditEvents.add(new AuditEvent(auditNextSeq++, EventType.CREATE, id, code, name));
            return new Result<>(record);
        }

        public Result<Record> readById(long id) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return new Result<>("not_found");
            }
            return new Result<>(record);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = normalizedCodeIndex.get(normalizedCode);
            if (record == null) {
                return new Result<>("not_found");
            }
            return new Result<>(record);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return new Result<>("not_found");
            }
            String oldCode = record.getCode();
            String oldName = record.getName();
            String newNormalizedCode = record.getCode().toUpperCase(Locale.ROOT);
            if (!isValidCode(newNormalizedCode)) {
                return new Result<>("invalid");
            }
            idToRecord.remove(id);
            idToRecord.put(id, record.updateName(newName));
            auditEvents.add(new AuditEvent(auditNextSeq++, EventType.UPDATE, id, oldCode, newName));
            return new Result<>(new Record(id, record.getCode(), newName));
        }

        public Result<Boolean> delete(long id) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return new Result<>("not_found");
            }
            String code = record.getCode();
            String name = record.getName();
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            idToRecord.remove(id);
            normalizedCodeIndex.remove(normalizedCode);
            auditEvents.add(new AuditEvent(auditNextSeq++, EventType.DELETE, id, code, name));
            return new Result<>(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> resultList = new ArrayList<>();
            for (Record record : idToRecord.values()) {
                if (query.isEmpty()
                    || record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))
                    || record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    resultList.add(record);
                }
            }
            resultList.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId));
            List<Record> paginatedItems = resultList.subList(offset, Math.min(offset + limit, resultList.size()));
            return new Page<>(paginatedItems, resultList.size());
        }

        public java.util.List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
        }
    }

    public static class Result<T> {
        private final T value;
        private final String error;

        public Result(T value) {
            this.value = value;
            this.error = null;
        }

        public Result(String error) {
            this.error = error;
            this.value = null;
        }

        public boolean isOk() {
            return error == null;
        }

        public T getValue() {
            return value;
        }

        public String getError() {
            return error;
        }
    }

    public static class Page<T> {
        private final java.util.List<T> items;
        private final int total;

        public Page(java.util.List<T> items, int total) {
            this.items = items;
            this.total = total;
        }

        public java.util.List<T> getItems() {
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

        public Record updateName(String newName) {
            return new Record(this.id, this.code, newName);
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