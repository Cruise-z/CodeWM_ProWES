import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId;
        private long nextSeq;
        private Map<String, Record> recordsByCode;
        private Map<Long, Record> recordsById;
        private List<AuditEvent> auditEvents;

        public Store() {
            this.nextId = 1L;
            this.nextSeq = 1L;
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.auditEvents = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(normalizedCode)) {
                return Result.error("invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record record = new Record(nextId++, normalizedCode, name);
            recordsById.put(record.getId(), record);
            recordsByCode.put(normalizedCode, record);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.CREATE, record));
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
            Record record = recordsByCode.get(normalizedCode);
            if (record != null) {
                return Result.ok(record);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
                recordsById.put(updatedRecord.getId(), updatedRecord);
                recordsByCode.put(updatedRecord.getCode().toUpperCase(Locale.ROOT), updatedRecord);
                auditEvents.add(new AuditEvent(nextSeq++, EventType.UPDATE, record));
                return Result.ok(updatedRecord);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                recordsById.remove(id);
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                auditEvents.add(new AuditEvent(nextSeq++, EventType.DELETE, record));
                return Result.ok(Boolean.TRUE);
            } else {
                return Result.error("not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative.");
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)
                            || record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                            .thenComparingLong(Record::getId))
                    .collect(Collectors.toList());
            int total = filteredRecords.size();
            List<Record> items = filteredRecords.subList(offset, Math.min(offset + limit, total));
            return new Page<>(items, total);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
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

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}