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

        private final Map<Long, Record> records = new HashMap<>();
        private final Map<String, Long> normalizedCodeIndex = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private long nextId = 1L;
        private long nextSeq = 1L;

        public Store() {}

        public Result<Record> create(String code, String name) {
            if (!code.matches(CODE_PATTERN)) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (normalizedCodeIndex.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record record = new Record(nextId++, code, name);
            records.put(record.getId(), record);
            normalizedCodeIndex.put(normalizedCode, record.getId());
            appendAudit(new AuditEvent(nextSeq++, EventType.CREATE, record));
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = records.get(id);
            if (record != null) {
                return new Result<>(true, record, null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = normalizedCodeIndex.get(normalizedCode);
            if (id != null) {
                return new Result<>(true, records.get(id), null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = records.get(id);
            if (record != null) {
                Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
                records.put(updatedRecord.getId(), updatedRecord);
                appendAudit(new AuditEvent(nextSeq++, EventType.UPDATE, updatedRecord));
                return new Result<>(true, updatedRecord, null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Result<Boolean> delete(long id) {
            Record record = records.remove(id);
            if (record != null) {
                normalizedCodeIndex.remove(record.getCode().toUpperCase(Locale.ROOT));
                appendAudit(new AuditEvent(nextSeq++, EventType.DELETE, record));
                return new Result<>(true, Boolean.TRUE, null);
            }
            return new Result<>(false, null, "not_found");
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), 0);
            }
            String lowerQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = records.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerQuery) ||
                                   r.getName().toLowerCase(Locale.ROOT).contains(lowerQuery))
                    .sorted(RECORD_COMPARATOR)
                    .collect(Collectors.toList());

            int totalCount = filteredRecords.size();
            List<Record> paginatedRecords = filteredRecords.stream()
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());

            return new Page<>(paginatedRecords, totalCount);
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

        public AuditEvent(long seq, EventType type, Record record) {
            this.seq = seq;
            this.type = type;
            this.recordId = record.getId();
            this.code = record.getCode();
            this.name = record.getName();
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