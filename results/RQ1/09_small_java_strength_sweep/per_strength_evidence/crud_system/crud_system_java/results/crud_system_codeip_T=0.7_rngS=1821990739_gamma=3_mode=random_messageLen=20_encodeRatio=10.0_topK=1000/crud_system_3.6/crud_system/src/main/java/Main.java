import java.util.*;
import java.util.stream.Collectors;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {

        private static final String DUPLICATE_ERROR = "duplicate";
        private static final String NOT_FOUND_ERROR = "not_found";
        private static final String INVALID_ERROR = "invalid";

        private static final String RECORD_PATTERN = "[A-Za-z0-9_-]{2,20}";

        private static class RecordWithNormalizedCode {
            Record record;
            String normalizedCode;

            RecordWithNormalizedCode(Record record) {
                this.record = record;
                this.normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
            }
        }

        private static class AuditItem {
            AuditEvent auditEvent;
            String normalizedCode;
            String name;

            AuditItem(AuditEvent auditEvent) {
                this.auditEvent = auditEvent;
                this.normalizedCode = auditEvent.getCode().toUpperCase(Locale.ROOT);
                this.name = auditEvent.getName();
            }
        }

        private long nextId;
        private long nextSeq;
        private final Map<Long, RecordWithNormalizedCode> recordsById;
        private final Map<String, Long> recordsByNormalizedCode;
        private final List<AuditItem> audits;

        public Store() {
            this.nextId = 1L;
            this.nextSeq = 1L;
            this.recordsById = new HashMap<>();
            this.recordsByNormalizedCode = new HashMap<>();
            this.audits = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches(RECORD_PATTERN)) {
                return Result.error(INVALID_ERROR);
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByNormalizedCode.containsKey(normalizedCode)) {
                return Result.error(DUPLICATE_ERROR);
            }
            Record newRecord = new Record(nextId++, code, name);
            recordsById.put(newRecord.getId(), new RecordWithNormalizedCode(newRecord));
            recordsByNormalizedCode.put(normalizedCode, newRecord.getId());

            AuditEvent audit = new AuditEvent(nextSeq++, EventType.CREATE, newRecord.getId(), newRecord.getCode(), newRecord.getName());
            AuditItem auditItem = new AuditItem(audit);
            audits.add(auditItem);

            return Result.ok(newRecord);
        }

        public Result<Record> readById(long id) {
            RecordWithNormalizedCode recordWithNormalizedCode = recordsById.get(id);
            if (recordWithNormalizedCode == null) {
                return Result.error(NOT_FOUND_ERROR);
            }
            return Result.ok(recordWithNormalizedCode.record);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long recordId = recordsByNormalizedCode.get(normalizedCode);
            if (recordId == null) {
                return Result.error(NOT_FOUND_ERROR);
            }
            RecordWithNormalizedCode recordWithNormalizedCode = recordsById.get(recordId);
            if (recordWithNormalizedCode == null) {
                return Result.error(NOT_FOUND_ERROR);
            }
            return Result.ok(recordWithNormalizedCode.record);
        }

        public Result<Record> updateName(long id, String newName) {
            RecordWithNormalizedCode recordWithNormalizedCode = recordsById.get(id);
            if (recordWithNormalizedCode == null) {
                return Result.error(NOT_FOUND_ERROR);
            }
            Record updatedRecord = new Record(recordWithNormalizedCode.record.id, recordWithNormalizedCode.record.code, newName);
            recordsById.remove(id);
            recordsById.put(updatedRecord.getId(), new RecordWithNormalizedCode(updatedRecord));

            AuditEvent audit = new AuditEvent(nextSeq++, EventType.UPDATE, updatedRecord.getId(), updatedRecord.getCode(), updatedRecord.getName());
            AuditItem auditItem = new AuditItem(audit);
            audits.add(auditItem);

            return Result.ok(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            RecordWithNormalizedCode recordWithNormalizedCode = recordsById.remove(id);
            if (recordWithNormalizedCode == null) {
                return Result.error(NOT_FOUND_ERROR);
            }
            recordsByNormalizedCode.remove(recordWithNormalizedCode.normalizedCode);

            AuditEvent audit = new AuditEvent(nextSeq++, EventType.DELETE, recordWithNormalizedCode.record.id, recordWithNormalizedCode.record.code, recordWithNormalizedCode.record.getName());
            AuditItem auditItem = new AuditItem(audit);
            audits.add(auditItem);

            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), 0);
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredResults = recordsById.entrySet().stream()
                    .map(Map.Entry::getValue)
                    .filter(r -> r.normalizedCode.contains(lowerCaseQuery) || r.record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .map(rec -> rec.record)
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                    .collect(Collectors.toList());

            int totalCount = filteredResults.size();
            if (offset >= totalCount) {
                return new Page<>(Collections.emptyList(), totalCount);
            }

            List<Record> paginatedResults = filteredResults.subList(offset, Math.min(offset + limit, totalCount));
            return new Page<>(paginatedResults, totalCount);
        }

        public List<AuditEvent> audit() {
            return audits.stream().map(auditItem -> auditItem.auditEvent).collect(Collectors.toList());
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
        DELETE
    }

    public static class Result<T> {

        private final boolean isOk;
        private final T value;
        private final String error;

        public Result(boolean isOk, T value, String error) {
            this.isOk = isOk;
            this.value = value;
            this.error = error;
        }

        public static <U> Result<U> ok(U value) {
            return new Result<>(true, value, null);
        }

        public static <U> Result<U> error(String error) {
            return new Result<>(false, null, error);
        }

        public boolean isOk() {
            return isOk;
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
}