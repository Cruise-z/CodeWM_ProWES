import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId;
        private long auditSeq;
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> audits;

        public Store() {
            this.nextId = 1L;
            this.auditSeq = 1L;
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.audits = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(code)) {
                return Result.error("invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record newRecord = new Record(nextId++, code, name);
            recordsByCode.put(normalizedCode, newRecord);
            recordsById.put(newRecord.getId(), newRecord);
            audits.add(new AuditEvent(auditSeq++, EventType.CREATE, newRecord.getId(), newRecord.getCode(), newRecord.getName()));
            return Result.ok(newRecord);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.error("not_found");
            }
            return Result.ok(record);
        }

        public Result<Record> readByCode(String code) {
            Record record = recordsByCode.get(code.toUpperCase(Locale.ROOT));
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
            audits.add(new AuditEvent(auditSeq++, EventType.UPDATE, record.getId(), record.getCode(), newName));
            return Result.ok(recordsById.compute(id, (recordId, rec) -> rec.withNewName(newName)));
        }

        public Result<Boolean> delete(long id) {
            Record removedRecord = recordsById.remove(id);
            if (removedRecord == null) {
                return Result.error("not_found");
            }
            audits.add(new AuditEvent(auditSeq++, EventType.DELETE, removedRecord.getId(), removedRecord.getCode(), removedRecord.getName()));
            recordsByCode.remove(removedRecord.getCode().toUpperCase(Locale.ROOT));
            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> filteredRecords = recordsById.values()
                    .stream()
                    .filter(record -> record.matchesQuery(query))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());
            return new Page<>(filteredRecords, recordsById.size());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(audits);
        }

        private boolean isValidCode(String code) {
            return code != null && code.matches("^[A-Za-z0-9_-]{2,20}$");
        }
    }

    public static class Result<T> {
        private final boolean success;
        private final T value;
        private final String error;

        private Result(boolean success, T value, String error) {
            this.success = success;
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
            return success;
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
            this.items = Objects.requireNonNull(items);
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

        public boolean matchesQuery(String query) {
            if (query == null || query.isEmpty()) {
                return true;
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            return getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                   getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery);
        }

        public Record withNewName(String name) {
            return new Record(this.id, this.code, name);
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