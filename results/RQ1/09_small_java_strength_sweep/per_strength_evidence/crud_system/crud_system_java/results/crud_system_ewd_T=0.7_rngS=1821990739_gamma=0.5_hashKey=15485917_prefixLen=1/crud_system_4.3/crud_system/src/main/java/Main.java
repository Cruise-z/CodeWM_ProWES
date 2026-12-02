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
            String normalizedCode = code.toUpperCase(Locale.ROOT);

            if (!Pattern.matches("[A-Za-z0-9_-]{2,20}", code)) {
                return Result.error("invalid");
            }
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
            Record existingRecord = idToRecord.get(id);
            if (existingRecord == null) {
                return Result.error("not_found");
            }
            Record updatedRecord = new Record(existingRecord.getId(), existingRecord.getCode(), newName);
            idToRecord.put(existingRecord.getId(), updatedRecord);
            codeToRecord.put(updatedRecord.getCode().toUpperCase(Locale.ROOT), updatedRecord);
            audit(AuditEvent.EventType.UPDATE, updatedRecord);
            return Result.ok(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record existingRecord = idToRecord.remove(id);
            if (existingRecord != null) {
                codeToRecord.remove(existingRecord.getCode().toUpperCase(Locale.ROOT));
                audit(AuditEvent.EventType.DELETE, existingRecord);
                return Result.ok(Boolean.TRUE);
            }
            return Result.error("not_found");
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            String lowerQuery = query.toLowerCase(Locale.ROOT);

            Comparator<Record> comparator = Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId);
            List<Record> filteredRecords = idToRecord.values()
                    .stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery) || r.getName().toLowerCase(Locale.ROOT).contains(lowerQuery))
                    .sorted(comparator)
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());

            int totalCount = (int) idToRecord.values()
                    .stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery) || r.getName().toLowerCase(Locale.ROOT).contains(lowerQuery))
                    .count();
            return new Page<>(filteredRecords, totalCount);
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
            this.value = ok ? value : null;
            this.error = ok ? null : Objects.requireNonNull(error);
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
            this.code = Objects.requireNonNull(code);
            this.name = Objects.requireNonNull(name);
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
            this.name = Objects.requireNonNull(name);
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
            this.type = Objects.requireNonNull(type);
            this.recordId = recordId;
            this.code = Objects.requireNonNull(code);
            this.name = Objects.requireNonNull(name);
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

        @Override
        public String toString() {
            return "AuditEvent{" +
                    "seq=" + seq +
                    ", type=" + type +
                    ", recordId=" + recordId +
                    ", code='" + code + '\'' +
                    ", name='" + name + '\'' +
                    '}';
        }
    }

    public static class EventType {
        public static final EventType CREATE = new EventType();
        public static final EventType UPDATE = new EventType();
        public static final EventType DELETE = new EventType();

        private EventType() {
            // Private to prevent further instantiation outside this class.
        }

        @Override
        public String toString() {
            if (this == CREATE) {
                return "CREATE";
            }
            if (this == UPDATE) {
                return "UPDATE";
            }
            if (this == DELETE) {
                return "DELETE";
            }
            throw new AssertionError(this + " is not known!");
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof EventType)) {
                return false;
            }
            EventType eventType = (EventType) o;
            if (this == CREATE && eventType == CREATE ||
                this == UPDATE && eventType == UPDATE ||
                this == DELETE && eventType == DELETE) {
                return true;
            }
            return false;
        }

        @Override
        public int hashCode() {
            if (this == CREATE) {
                return 0;
            }
            if (this == UPDATE) {
                return 1;
            }
            if (this == DELETE) {
                return 2;
            }
            throw new AssertionError(this + " is not known!");
        }
    }
}