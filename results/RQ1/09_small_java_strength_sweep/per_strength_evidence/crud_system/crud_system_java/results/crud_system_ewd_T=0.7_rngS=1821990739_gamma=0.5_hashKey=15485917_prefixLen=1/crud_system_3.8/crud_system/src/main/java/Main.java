import java.util.*;
import java.util.stream.Collectors;
import java.util.regex.Pattern;
import java.util.concurrent.atomic.AtomicLong;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> codeToRecord;
        private final Map<Long, Record> idToRecord;
        private final List<AuditEvent> auditEvents;
        private final AtomicLong idSequence;
        private final AtomicLong auditSeq;

        public Store() {
            codeToRecord = new HashMap<>();
            idToRecord = new HashMap<>();
            auditEvents = new ArrayList<>();
            idSequence = new AtomicLong(1);
            auditSeq = new AtomicLong(1);
        }

        public Result<Record> create(String code, String name) {
            if (!Pattern.matches("[A-Za-z0-9_-]{2,20}", code)) {
                return Result.error("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (codeToRecord.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record newRecord = new Record(idSequence.getAndIncrement(), code, name);
            codeToRecord.put(normalizedCode, newRecord);
            idToRecord.put(newRecord.getId(), newRecord);
            audit(AuditEvent.EventType.CREATE, newRecord);
            return Result.ok(newRecord);
        }

        public Result<Record> readById(long id) {
            Record record = idToRecord.get(id);
            if (record != null) {
                return Result.ok(record);
            }
            return Result.error("not_found");
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = codeToRecord.get(normalizedCode);
            if (record != null) {
                return Result.ok(record);
            }
            return Result.error("not_found");
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idToRecord.get(id);
            if (record != null) {
                record.setName(newName);
                audit(AuditEvent.EventType.UPDATE, record);
                return Result.ok(record);
            }
            return Result.error("not_found");
        }

        public Result<Boolean> delete(long id) {
            Record record = idToRecord.get(id);
            if (record != null) {
                codeToRecord.remove(record.getCode().toUpperCase(Locale.ROOT));
                idToRecord.remove(id);
                audit(AuditEvent.EventType.DELETE, record);
                return Result.ok(Boolean.TRUE);
            }
            return Result.error("not_found");
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = idToRecord.values()
                    .stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)
                            || r.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());
            return new Page<>(filteredRecords, (int) idToRecord.size());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private void audit(AuditEvent.EventType type, Record record) {
            auditEvents.add(new AuditEvent(auditSeq.getAndIncrement(), type, record.getId(), record.getCode(), record.getName()));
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

        public enum EventType {
            CREATE, UPDATE, DELETE
        }
    }
}