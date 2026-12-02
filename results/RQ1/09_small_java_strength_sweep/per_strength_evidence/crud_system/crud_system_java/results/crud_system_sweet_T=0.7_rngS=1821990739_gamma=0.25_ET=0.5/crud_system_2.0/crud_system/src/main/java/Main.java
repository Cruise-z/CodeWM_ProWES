
import java.util.*;
import java.util.Locale;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId = 1;
        private long nextSeq = 1;
        private final Map<String, Record> codeToRecord = new HashMap<>();
        private final Map<Long, Record> idToRecord = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private static final Pattern VALID_CODE_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");

        public Store() {}

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!VALID_CODE_PATTERN.matcher(normalizedCode).matches()) {
                return Result.error("invalid");
            }
            if (codeToRecord.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record record = new Record(nextId++, normalizedCode, name);
            codeToRecord.put(normalizedCode, record);
            idToRecord.put(record.getId(), record);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.CREATE, record.getId(), record.getCode(), record.getName()));
            return Result.ok(record);
        }

        public Result<Record> readById(long id) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return Result.error("not_found");
            }
            return Result.ok(record);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = codeToRecord.get(normalizedCode);
            if (record == null) {
                return Result.error("not_found");
            }
            return Result.ok(record);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return Result.error("not_found");
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            idToRecord.put(updatedRecord.getId(), updatedRecord);
            codeToRecord.put(updatedRecord.getCode(), updatedRecord);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.UPDATE, updatedRecord.getId(), updatedRecord.getCode(), updatedRecord.getName()));
            return Result.ok(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return Result.error("not_found");
            }
            idToRecord.remove(id);
            codeToRecord.remove(record.getCode());
            auditEvents.add(new AuditEvent(nextSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative.");
            }
            String normalizedQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = new ArrayList<>();
            for (Record record : codeToRecord.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(normalizedQuery) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(normalizedQuery)) {
                    filteredRecords.add(record);
                }
            }
            filteredRecords.sort(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparingLong(Record::getId));
            int total = filteredRecords.size();
            List<Record> paginatedRecords = filteredRecords.subList(offset, Math.min(offset + limit, total));
            return new Page<>(paginatedRecords, total);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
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
            this.items = Collections.unmodifiableList(items);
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