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
            if (!isValidCode(normalizedCode)) {
                return new Result<>(false, null, "invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record newRecord = new Record(nextId++, code, name);
            recordsByCode.put(normalizedCode, newRecord);
            recordsById.put(newRecord.getId(), newRecord);
            audits.add(new AuditEvent(auditSeq++, EventType.CREATE, newRecord.getId(), newRecord.getCode(), newRecord.getName()));
            return new Result<>(true, newRecord, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = recordsByCode.get(normalizedCode);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            if (!recordsById.containsKey(id)) {
                return new Result<>(false, null, "not_found");
            }
            Record oldRecord = recordsById.get(id);
            Record newRecord = new Record(oldRecord.getId(), oldRecord.getCode(), newName);
            recordsById.put(newRecord.getId(), newRecord);
            audits.add(new AuditEvent(auditSeq++, EventType.UPDATE, newRecord.getId(), newRecord.getCode(), newRecord.getName()));
            return new Result<>(true, newRecord, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                audits.add(new AuditEvent(auditSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
                return new Result<>(true, Boolean.TRUE, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> filteredRecords = recordsById.values()
                    .stream()
                    .filter(record -> record.getCode().toLowerCase().contains(query.toLowerCase())
                            || record.getName().toLowerCase().contains(query.toLowerCase()))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase()).thenComparingLong(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());
            int totalCount = (int) recordsById.values()
                    .stream()
                    .filter(record -> record.getCode().toLowerCase().contains(query.toLowerCase())
                            || record.getName().toLowerCase().contains(query.toLowerCase()))
                    .count();
            return new Page<>(filteredRecords, totalCount);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(audits);
        }

        private boolean isValidCode(String code) {
            return code.matches("^[A-Za-z0-9_-]{2,20}$");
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