import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long currentId;
        private long currentSeq;
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> audits;

        public Store() {
            this.currentId = 1;
            this.currentSeq = 1;
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.audits = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return Result.error("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record newRecord = new Record(currentId++, normalizedCode, name);
            recordsByCode.put(normalizedCode, newRecord);
            recordsById.put(newRecord.getId(), newRecord);
            audits.add(new AuditEvent(currentSeq++, EventType.CREATE, newRecord.getId(), newRecord.getCode(), newRecord.getName()));
            return Result.ok(newRecord);
        }

        public Result<Record> readById(long id) {
            if (recordsById.containsKey(id)) {
                return Result.ok(recordsById.get(id));
            }
            return Result.error("not_found");
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.ok(recordsByCode.get(normalizedCode));
            }
            return Result.error("not_found");
        }

        public Result<Record> updateName(long id, String newName) {
            if (!recordsById.containsKey(id)) {
                return Result.error("not_found");
            }
            Record oldRecord = recordsById.get(id);
            Record newRecord = new Record(oldRecord.getId(), oldRecord.getCode(), newName);
            recordsById.put(newRecord.getId(), newRecord);
            audits.add(new AuditEvent(currentSeq++, EventType.UPDATE, newRecord.getId(), newRecord.getCode(), newRecord.getName()));
            return Result.ok(newRecord);
        }

        public Result<Boolean> delete(long id) {
            if (!recordsById.containsKey(id)) {
                return Result.error("not_found");
            }
            Record oldRecord = recordsById.remove(id);
            recordsByCode.remove(oldRecord.getCode().toUpperCase(Locale.ROOT));
            audits.add(new AuditEvent(currentSeq++, EventType.DELETE, oldRecord.getId(), oldRecord.getCode(), oldRecord.getName()));
            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> filteredRecords = recordsById.values()
                    .stream()
                    .filter(record -> record.getCode().toLowerCase().contains(query.toLowerCase())
                           || record.getName().toLowerCase().contains(query.toLowerCase()))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase()).thenComparingLong(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());
            int total = (int) recordsById.values()
                    .stream()
                    .filter(record -> record.getCode().toLowerCase().contains(query.toLowerCase())
                           || record.getName().toLowerCase().contains(query.toLowerCase()))
                    .count();
            return new Page<>(filteredRecords, total);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(audits);
        }

        private boolean isValidCode(String code) {
            return code != null && code.matches("[A-Za-z0-9_-]{2,20}");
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