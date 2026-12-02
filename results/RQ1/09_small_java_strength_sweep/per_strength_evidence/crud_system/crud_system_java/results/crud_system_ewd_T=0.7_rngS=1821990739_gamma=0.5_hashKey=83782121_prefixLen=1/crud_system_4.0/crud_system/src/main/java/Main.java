import java.util.*;
import java.util.stream.Collectors;

public class Main {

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

        public void setName(String name) {
            this.name = name;
        }
    }

    public static class Result<T> {
        private final boolean success;
        private final T value;
        private final String error;

        public Result(boolean success, T value, String error) {
            this.success = success;
            this.value = value;
            this.error = error;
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

        public static <T> Result<T> ok(T value) {
            return new Result<>(true, value, null);
        }

        public static <T> Result<T> error(String error) {
            return new Result<>(false, null, error);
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

    public static class EventType {
        public static final String CREATE = "CREATE";
        public static final String UPDATE = "UPDATE";
        public static final String DELETE = "DELETE";

        private final String type;

        public EventType(String type) {
            if (!type.equals(CREATE) && !type.equals(UPDATE) && !type.equals(DELETE)) {
                throw new IllegalArgumentException("Invalid EventType");
            }
            this.type = type;
        }

        public String toString() {
            return type;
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

    public static class Store {
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> audits;
        private long currentSeq = 1L;
        private long currentId = 1L;

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.audits = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches("[A-Za-z0-9_-]{2,20}")) {
                return Result.error("invalid");
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }

            Record newRecord = new Record(currentId++, code, name);
            recordsByCode.put(normalizedCode, newRecord);
            recordsById.put(newRecord.getId(), newRecord);

            audits.add(new AuditEvent(currentSeq++, EventType.CREATE, newRecord.getId(), code, name));

            return Result.ok(newRecord);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return Result.error("not_found");
            } else {
                return Result.ok(record);
            }
        }

        public Result<Record> readByCode(String code) {
            Record record = recordsByCode.get(code.toUpperCase(Locale.ROOT));
            if (record == null) {
                return Result.error("not_found");
            } else {
                return Result.ok(record);
            }
        }

        public Result<Record> updateName(long id, String newName) {
            if (!recordsById.containsKey(id)) {
                return Result.error("not_found");
            }

            Record record = recordsById.get(id);
            String code = record.getCode();
            String oldName = record.getName();

            record.setName(newName);

            audits.add(new AuditEvent(currentSeq++, EventType.UPDATE, record.getId(), code, newName));

            return Result.ok(record);
        }

        public Result<Boolean> delete(long id) {
            if (!recordsById.containsKey(id)) {
                return Result.error("not_found");
            }

            Record recordToDelete = recordsById.remove(id);
            recordsByCode.remove(recordToDelete.getCode().toUpperCase(Locale.ROOT));

            audits.add(new AuditEvent(currentSeq++, EventType.DELETE, recordToDelete.getId(),
                                      recordToDelete.getCode(), recordToDelete.getName()));

            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), 0);
            }

            List<Record> filteredRecords = recordsById.values()
                    .stream()
                    .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))
                            || record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                            .thenComparing(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());

            return new Page<>(filteredRecords, filteredRecords.size());
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(audits);
        }
    }

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }
}