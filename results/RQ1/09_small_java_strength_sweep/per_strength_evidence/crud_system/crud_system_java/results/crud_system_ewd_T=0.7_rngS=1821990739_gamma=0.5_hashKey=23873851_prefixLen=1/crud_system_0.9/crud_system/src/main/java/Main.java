import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId = 1;
        private long nextAuditSeq = 1;
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final Map<String, Long> recordsByNormalizedCode = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();

        public Store() {}

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(normalizedCode)) {
                return Result.error("invalid");
            }
            if (recordsByNormalizedCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record record = new Record(nextId++, code, name);
            recordsById.put(record.getId(), record);
            recordsByNormalizedCode.put(normalizedCode, record.getId());
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.CREATE, record));
            return Result.ok(record);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return Result.ok(record);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByNormalizedCode.get(normalizedCode);
            if (id != null) {
                return Result.ok(recordsById.get(id));
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
                recordsById.put(id, updatedRecord);
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.UPDATE, updatedRecord));
                return Result.ok(updatedRecord);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByNormalizedCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.DELETE, record));
                return Result.ok(Boolean.TRUE);
            } else {
                return Result.error("not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)
                            || r.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .sorted((r1, r2) -> {
                        int codeComparison = r1.getCode().toUpperCase(Locale.ROOT).compareTo(r2.getCode().toUpperCase(Locale.ROOT));
                        if (codeComparison == 0) {
                            return Long.compare(r1.getId(), r2.getId());
                        }
                        return codeComparison;
                    })
                    .collect(Collectors.toList());
            List<Record> paginatedRecords = filteredRecords.subList(offset, Math.min(offset + limit, filteredRecords.size()));
            return new Page<>(paginatedRecords, filteredRecords.size());
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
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
            return ok ? value : null;
        }

        public String getError() {
            return !ok ? error : null;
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

    public enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}