import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private Map<String, Record> recordsByCode;
        private Map<Long, Record> recordsById;
        private List<AuditEvent> audits;
        private long nextId;
        private long auditSeq;

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.audits = new ArrayList<>();
            this.nextId = 1L;
            this.auditSeq = 1L;
        }

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(code)) {
                return Result.error("invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            long currentId = nextId++;
            Record newRecord = new Record(currentId, code, name);
            recordsByCode.put(normalizedCode, newRecord);
            recordsById.put(newRecord.getId(), newRecord);
            audits.add(new AuditEvent(auditSeq++, EventType.CREATE, newRecord.getId(), newRecord.getCode(), newRecord.getName()));
            return Result.ok(newRecord);
        }

        public Result<Record> readById(long id) {
            if (recordsById.containsKey(id)) {
                return Result.ok(recordsById.get(id));
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.ok(recordsByCode.get(normalizedCode));
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            if (recordsById.containsKey(id)) {
                Record record = recordsById.get(id);
                recordsById.put(record.getId(), new Record(record.getId(), record.getCode(), newName));
                audits.add(new AuditEvent(auditSeq++, EventType.UPDATE, record.getId(), record.getCode(), newName));
                return Result.ok(recordsById.get(id));
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            if (recordsById.containsKey(id)) {
                Record record = recordsById.remove(id);
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                audits.add(new AuditEvent(auditSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
                return Result.ok(Boolean.TRUE);
            } else {
                return Result.error("not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> filteredRecords = recordsById.values()
                    .stream()
                    .filter(record -> record.getCode().toLowerCase().contains(query.toLowerCase())
                            || record.getName().toLowerCase().contains(query.toLowerCase()))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase()).thenComparing(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());
            return new Page<>(filteredRecords, (int) recordsById.values().stream()
                    .filter(record -> record.getCode().toLowerCase().contains(query.toLowerCase())
                            || record.getName().toLowerCase().contains(query.toLowerCase()))
                    .count());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(audits);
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
            this.items = Objects.requireNonNullElse(items, Collections.emptyList());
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
        private final EventType eventType;
        private final long recordId;
        private final String code;
        private final String name;

        public AuditEvent(long seq, EventType eventType, long recordId, String code, String name) {
            this.seq = seq;
            this.eventType = eventType;
            this.recordId = recordId;
            this.code = code;
            this.name = name;
        }

        public long getSeq() {
            return seq;
        }

        public EventType getType() {
            return eventType;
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