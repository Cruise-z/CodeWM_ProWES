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
        private long nextSeq;

        public Store() {
            this.normalizedCodeIndex = new HashMap<>();
            this.idIndex = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1L;
            this.nextSeq = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return Result.error("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (normalizedCodeIndex.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record record = new Record(nextId, code, name);
            idIndex.put(nextId, record);
            normalizedCodeIndex.put(normalizedCode, record);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.CREATE, record.getId(), record.getCode(), record.getName()));
            nextId++;
            return Result.ok(record);
        }

        public Result<Record> readById(long id) {
            Record record = idIndex.get(id);
            if (record != null) {
                return Result.ok(record);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = normalizedCodeIndex.get(normalizedCode);
            if (record != null) {
                return Result.ok(record);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idIndex.get(id);
            if (record != null) {
                String oldName = record.getName();
                String oldCode = record.getCode();
                record.setName(newName);
                auditEvents.add(new AuditEvent(nextSeq++, EventType.UPDATE, record.getId(), record.getCode(), record.getName()));
                return Result.ok(record);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = idIndex.get(id);
            if (record != null) {
                String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
                idIndex.remove(id);
                normalizedCodeIndex.remove(normalizedCode);
                auditEvents.add(new AuditEvent(nextSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
                return Result.ok(Boolean.TRUE);
            } else {
                return Result.error("not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> allRecords = new ArrayList<>(idIndex.values());
            List<Record> filteredRecords = new ArrayList<>();
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);

            for (Record record : allRecords) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)) {
                    filteredRecords.add(record);
                }
            }

            filteredRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId));

            int totalCount = filteredRecords.size();
            List<Record> items = new ArrayList<>();
            if (offset >= 0 && limit >= 0 && offset < totalCount) {
                int end = Math.min(offset + limit, totalCount);
                items = filteredRecords.subList(offset, end);
            }

            return new Page<>(items, totalCount);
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

        private Result(boolean ok, T value, String error) {
            this.ok = ok;
            this.value = value;
            this.error = error;
        }

        public static <T> Result<T> ok(T value) {
            return new Result<>(true, value, null);
        }

        public static <T> Result<T> error(String error) {
            return new Result<>(false, null, error);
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