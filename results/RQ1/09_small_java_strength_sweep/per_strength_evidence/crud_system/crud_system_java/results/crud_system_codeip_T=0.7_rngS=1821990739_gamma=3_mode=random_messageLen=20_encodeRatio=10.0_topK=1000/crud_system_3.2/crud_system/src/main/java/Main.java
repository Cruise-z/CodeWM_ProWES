import java.util.*;
import java.util.stream.Collectors;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {

        private static final String CODE_PATTERN = "^[A-Za-z0-9_-]{2,20}$";
        private static final Comparator<Record> RECORD_COMPARATOR =
            Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                      .thenComparing(Record::getId);

        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByCode = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private long nextId = 1;
        private long nextSeq = 1;

        public Store() {}

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!normalizedCode.matches(CODE_PATTERN)) {
                return Result.error("invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record record = new Record(nextId++, code, name);
            recordsById.put(record.getId(), record);
            recordsByCode.put(normalizedCode, record.getId());
            appendAudit(AuditEvent.create(nextSeq++, EventType.CREATE, record));
            return Result.ok(record);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return Result.ok(record);
            }
            return Result.error("not_found");
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByCode.get(normalizedCode);
            if (id != null) {
                return Result.ok(recordsById.get(id));
            }
            return Result.error("not_found");
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
                recordsById.put(updatedRecord.getId(), updatedRecord);
                appendAudit(AuditEvent.create(nextSeq++, EventType.UPDATE, updatedRecord));
                return Result.ok(updatedRecord);
            }
            return Result.error("not_found");
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                appendAudit(AuditEvent.create(nextSeq++, EventType.DELETE, record));
                return Result.ok(Boolean.TRUE);
            }
            return Result.error("not_found");
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), 0);
            }
            String lowerQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery)
                       || r.getName().toLowerCase(Locale.ROOT).contains(lowerQuery))
                .sorted(RECORD_COMPARATOR)
                .collect(Collectors.toList());

            int totalCount = filteredRecords.size();
            List<Record> paginatedItems = filteredRecords.stream()
                .skip(offset)
                .limit(limit)
                .collect(Collectors.toList());

            return new Page<>(paginatedItems, totalCount);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private void appendAudit(AuditEvent auditEvent) {
            auditEvents.add(auditEvent);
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

    public static class Result<T> {
        private final boolean ok;
        private final T value;
        private final String error;

        private Result(boolean ok, T value, String error) {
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

        public static <T> Result<T> ok(T value) {
            return new Result<>(true, value, null);
        }

        public static <T> Result<T> error(String error) {
            return new Result<>(false, null, error);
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

    public static class AuditEvent {
        private final long seq;
        private final EventType type;
        private final long recordId;
        private final String code;
        private final String name;

        private AuditEvent(long seq, EventType type, long recordId, String code, String name) {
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

        public static AuditEvent create(long seq, EventType type, Record record) {
            return new AuditEvent(seq, type, record.getId(), record.getCode(), record.getName());
        }
    }

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}