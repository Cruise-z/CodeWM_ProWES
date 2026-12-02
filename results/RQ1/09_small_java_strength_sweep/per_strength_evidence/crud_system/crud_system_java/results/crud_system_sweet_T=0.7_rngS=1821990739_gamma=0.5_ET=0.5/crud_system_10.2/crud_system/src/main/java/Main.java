import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByCode; // key: normalized code
        private final Map<Long, Record> recordsById;    // key: record id
        private final List<AuditEvent> auditEvents;
        private long nextId;
        private long nextSequenceAuditEvent;

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1L;
            this.nextSequenceAuditEvent = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!isCodeValid(code)) {
                return Result.error("invalid");
            }
            String normalizedCode = normalizeCode(code);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record record = new Record(nextId++, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(record.getId(), record);
            logAuditEvent(EventType.CREATE, record);
            return Result.ok(record);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.error("not_found");
            }
            return Result.ok(record);
        }

        public Result<Record> readByCode(String code) {
            if (!isCodeValid(code)) {
                return Result.error("invalid");
            }
            RecordsByCode normalizedCode = normalizeCode(code);
            Record record = recordsByCode.get(normalizedCode);
            if (record == null) {
                return Result.error("not_found");
            }
            return Result.ok(record);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.error("not_found");
            }
            if (!isNameValid(newName)) {
                return Result.error("invalid");
            }
            RecordsByCode updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.put(updatedRecord.getId(), updatedRecord);
            recordsByCode.put(normalizeCode(updatedRecord.getCode()), updatedRecord);
            logAuditEvent(EventType.UPDATE, updatedRecord);
            return Result.ok(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return Result.error("not_found");
            }
            recordsByCode.remove(normalizeCode(record.getCode()));
            logAuditEvent(EventType.DELETE, record);
            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }

            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(Record -> matchesQuery(query.toLowerCase(Locale.ROOT), Record))
                    .sorted(Comparator.comparing((Record r) -> normalizeCode(r.getCode())).thenComparing(Long::compareTo))
                    .collect(Collectors.toList());

            List<Record> paginatedRecords = filteredRecords.subList(offset, Math.min(offset + limit, filteredRecords.size()))
            return new Page<>(paginatedRecords, filteredRecords.size());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private boolean isCodeValid(String code) {
            return Pattern.matches("^[A-Za-z0-9_-]{2,20}$", code);
        }

        private boolean isNameValid(String name) {
            return name != null && !name.isBlank();
        }

        private String normalizeCode(String code) {
            return code.toUpperCase(Locale.ROOT);
        }

        private boolean matchesQuery(String query, Record record) {
            return record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)
                    || record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT));
        }

        private void logAuditEvent(EventType type, Record record) {
            AuditEvent event = new AuditEvent(nextSequenceAuditEvent++, type, record.getId(), record.getCode(), record.getName());
            auditEvents.add(event);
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