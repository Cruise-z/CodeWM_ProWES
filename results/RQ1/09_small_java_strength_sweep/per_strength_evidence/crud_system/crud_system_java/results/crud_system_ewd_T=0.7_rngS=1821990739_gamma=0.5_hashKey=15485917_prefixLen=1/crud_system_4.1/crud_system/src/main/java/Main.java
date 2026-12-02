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
        private Map<String, Record> codeToRecord = new HashMap<>();
        private Map<Long, Record> idToRecord = new HashMap<>();
        private List<AuditEvent> auditEvents = new ArrayList<>();

        public Store() {}

        public Result<Record> create(String code, String name) {
            if (!Pattern.matches("[A-Za-z0-9_-]{2,20}", code)) {
                return Result.failure("invalid");
            }
            String normCode = code.toUpperCase(Locale.ROOT);
            if (codeToRecord.containsKey(normCode)) {
                return Result.failure("duplicate");
            }
            Record record = new Record(nextId, code, name);
            codeToRecord.put(normCode, record);
            idToRecord.put(nextId, record);
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.CREATE, record.getId(), record.getCode(), record.getName()));
            nextId++;
            return Result.ok(record);
        }

        public Result<Record> readById(long id) {
            Record record = idToRecord.get(id);
            if (record != null) {
                return Result.ok(record);
            }
            return Result.failure("not_found");
        }

        public Result<Record> readByCode(String code) {
            String normCode = code.toUpperCase(Locale.ROOT);
            Record record = codeToRecord.get(normCode);
            if (record != null) {
                return Result.ok(record);
            }
            return Result.failure("not_found");
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idToRecord.get(id);
            if (record != null) {
                record.setName(newName);
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.UPDATE, record.getId(), record.getCode(), record.getName()));
                return Result.ok(record);
            }
            return Result.failure("not_found");
        }

        public Result<Boolean> delete(long id) {
            Record record = idToRecord.remove(id);
            if (record != null) {
                codeToRecord.remove(record.getCode().toUpperCase(Locale.ROOT));
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
                return Result.ok(Boolean.TRUE);
            }
            return Result.failure("not_found");
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            String lowerQuery = query.toLowerCase(Locale.ROOT);

            List<Record> filteredRecords = idToRecord.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery) || 
                               r.getName().toLowerCase(Locale.ROOT).contains(lowerQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());

            int totalCount = (int) idToRecord.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery) || 
                               r.getName().toLowerCase(Locale.ROOT).contains(lowerQuery))
                    .count();

            return new Page<>(filteredRecords, totalCount);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

    }

    public static class Result<T> {
        private boolean ok;
        private T value;
        private String error;

        private Result(boolean ok, T value, String error) {
            this.ok = ok;
            this.value = value;
            this.error = error;
        }

        public static <T> Result<T> ok(T value) {
            return new Result<>(true, value, null);
        }

        public static <T> Result<T> failure(String error) {
            return new Result<>(false, null, error);
        }

        public boolean isOk() {
            return ok;
        }

        public T getValue() {
            return isOk() ? value : null;
        }

        public String getError() {
            return isOk() ? null : error;
        }

    }

    public static class Page<T> {
        private List<T> items;
        private int total;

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
        private long id;
        private String code;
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

        public void setName(String newName) {
            this.name = newName;
        }

    }

    public static class AuditEvent {
        private long seq;
        private EventType type;
        private long recordId;
        private String code;
        private String name;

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
        CREATE, UPDATE, DELETE;
    }
    
}