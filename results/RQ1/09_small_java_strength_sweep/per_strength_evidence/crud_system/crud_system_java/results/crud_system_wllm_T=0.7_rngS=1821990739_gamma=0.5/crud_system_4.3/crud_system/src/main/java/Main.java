import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;

class Main {
    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private static final Pattern CODE_PATTERN = Pattern.compile("[A-Za-z0-9_-]{2,20}");
        private final Map<String, Record> recordsByCode = new HashMap<>();
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private long nextId = 1;
        private long nextSeq = 1;

        public Store() {}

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
            logAuditEvent(EventType.CREATE, record);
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
            logAuditEvent(EventType.UPDATE, updatedRecord);
            return Result.success(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return Result.failure("not_found");
            }
            recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
            logAuditEvent(EventType.DELETE, record);
            return Result.success(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> filteredRecords = new ArrayList<>(recordsByCode.values());
            filteredRecords.removeIf(record ->
                    !record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) &&
                            !record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)));

            filteredRecords.sort((r1, r2) -> {
                int codeComparison = r1.getCode().toLowerCase(Locale.ROOT)
                        .compareTo(r2.getCode().toLowerCase(Locale.ROOT));
                if (codeComparison == 0) {
                    return Long.compare(r1.getId(), r2.getId());
                }
                return codeComparison;
            });

            List<Record> paginatedItems = filteredRecords.subList(offset, Math.min(limit, filteredRecords.size()));
            return new Page<>(paginatedItems, filteredRecords.size());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private void logAuditEvent(EventType type, Record record) {
            AuditEvent event = new AuditEvent(nextSeq++, type, record.getId(),
                    record.getCode(), record.getName());
            auditEvents.add(event);
        }
    }

    public static class Result<T> {
        private final T value;
        private final String error;

        private Result(T value, String error) {
            this.value = value;
            this.error = error;
        }

        public static <T> Result<T> success(T value) {
            return new Result<>(Objects.requireNonNull(value), null);
        }

        public static <T> Result<T> failure(String error) {
            return new Result<>(null, error != null ? error : "");
        }

        public boolean isOk() {
            return error == null;
        }

        public T getValue() {
            return isOk() ? value : null;
        }

        public String getError() {
            return error != null ? error : "";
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