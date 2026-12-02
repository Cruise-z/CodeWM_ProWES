import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> auditEvents;
        private long nextId;
        private long nextSeq;

        private static final Pattern CODE_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");

        public Store() {
            recordsByCode = new HashMap<>();
            recordsById = new HashMap<>();
            auditEvents = new ArrayList<>();
            nextId = 1L;
            nextSeq = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!CODE_PATTERN.matcher(code).matches()) {
                return Result.failure("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.failure("duplicate");
            }
            Record record = new Record(nextId++, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(record.getId(), record);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.CREATE, record.getId(), record.getCode(), record.getName()));
            return Result.success(record);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.failure("not_found");
            }
            return Result.success(record);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = recordsByCode.get(normalizedCode);
            if (record == null) {
                return Result.failure("not_found");
            }
            return Result.success(record);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.failure("not_found");
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.put(updatedRecord.getId(), updatedRecord);
            recordsByCode.put(updatedRecord.getCode().toUpperCase(Locale.ROOT), updatedRecord);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.UPDATE, updatedRecord.getId(), updatedRecord.getCode(), updatedRecord.getName()));
            return Result.success(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return Result.failure("not_found");
            }
            recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
            auditEvents.add(new AuditEvent(nextSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
            return Result.success(true);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> filteredRecords = recordsByCode.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))
                            || r.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                    .collect(Collectors.toList());

            List<Record> paginatedRecords = filteredRecords.subList(offset, Math.min(offset + limit, filteredRecords.size()));
            return new Page<>(paginatedRecords, filteredRecords.size());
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

        private Page(List<T> items, int total) {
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

        private Record(long id, String code, String name) {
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
    }

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}