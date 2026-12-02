import java.util.*;
import java.util.stream.Collectors;
import java.util.regex.Pattern;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId = 1;
        private long nextAuditSeq = 1;
        private final Map<String, Record> codeToRecord = new HashMap<>();
        private final Map<Long, Record> idToRecord = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private static final Pattern VALID_CODE_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");

        public Store() {}

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!VALID_CODE_PATTERN.matcher(normalizedCode).matches()) {
                return Result.failure("invalid");
            }
            if (codeToRecord.containsKey(normalizedCode)) {
                return Result.failure("duplicate");
            }
            Record newRecord = new Record(nextId++, code, name);
            codeToRecord.put(normalizedCode, newRecord);
            idToRecord.put(newRecord.getId(), newRecord);
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.CREATE, newRecord.getId(), newRecord.getCode(), newRecord.getName()));
            return Result.success(newRecord);
        }

        public Result<Record> readById(long id) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return Result.failure("not_found");
            }
            return Result.success(record);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = codeToRecord.get(normalizedCode);
            if (record == null) {
                return Result.failure("not_found");
            }
            return Result.success(record);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idToRecord.get(id);
            if (record == null) {
                return Result.failure("not_found");
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            idToRecord.put(updatedRecord.getId(), updatedRecord);
            codeToRecord.put(updatedRecord.getCode().toUpperCase(Locale.ROOT), updatedRecord);
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.UPDATE, updatedRecord.getId(), updatedRecord.getCode(), updatedRecord.getName()));
            return Result.success(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record record = idToRecord.remove(id);
            if (record != null) {
                codeToRecord.remove(record.getCode().toUpperCase(Locale.ROOT));
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
                return Result.success(Boolean.TRUE);
            }
            return Result.failure("not_found");
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            String lowerQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = idToRecord.values().stream()
                    .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery) || record.getName().toLowerCase(Locale.ROOT).contains(lowerQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());
            int totalCount = (int) idToRecord.values().stream()
                    .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery) || record.getName().toLowerCase(Locale.ROOT).contains(lowerQuery))
                    .count();
            return new Page<>(filteredRecords, totalCount);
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

        public static <T> Result<T> success(T value) {
            return new Result<>(true, value, null);
        }

        public static <T> Result<T> failure(String error) {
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
            return Collections.unmodifiableList(items);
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
        DELETE;
    }
}