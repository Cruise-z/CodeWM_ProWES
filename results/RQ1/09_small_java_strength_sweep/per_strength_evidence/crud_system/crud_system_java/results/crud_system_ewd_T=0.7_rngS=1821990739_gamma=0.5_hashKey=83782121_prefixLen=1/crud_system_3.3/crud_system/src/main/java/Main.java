import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private Map<String, Record> recordsByCode;
        private Map<Long, Record> recordsById;
        private List<AuditEvent> auditEvents;
        private long nextId;
        private long auditSeq;

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1L;
            this.auditSeq = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return Result.error("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            long id = nextId++;
            Record record = new Record(id, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(id, record);
            addAuditEvent(EventType.CREATE, record);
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
            String normalizedCode = code.toUpperCase(Locale.ROOT);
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
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.put(id, updatedRecord);
            recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
            recordsByCode.put(updatedRecord.getCode().toUpperCase(Locale.ROOT), updatedRecord);
            addAuditEvent(EventType.UPDATE, updatedRecord);
            return Result.ok(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return Result.error("not_found");
            }
            recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
            addAuditEvent(EventType.DELETE, record);
            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), 0);
            }
            List<Record> filteredRecords = recordsById.values()
                    .stream()
                    .filter(record -> record.getCode().toLowerCase().contains(query.toLowerCase())
                            || record.getName().toLowerCase().contains(query.toLowerCase()))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase()).thenComparing(Record::getId))
                    .collect(Collectors.toList());
            List<Record> paginatedItems = filteredRecords.subList(Math.min(offset, filteredRecords.size()), 
                                                                  Math.min(offset + limit, filteredRecords.size()));
            return new Page<>(paginatedItems, filteredRecords.size());
        }

        public List<AuditEvent> audit() {
            return auditEvents;
        }

        private boolean isValidCode(String code) {
            return code.matches("[A-Za-z0-9_-]{2,20}");
        }

        private void addAuditEvent(EventType eventType, Record record) {
            AuditEvent event = new AuditEvent(auditSeq++, eventType, record.getId(), record.getCode(), record.getName());
            auditEvents.add(event);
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