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
        private long nextAuditSeq;

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1L;
            this.nextAuditSeq = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return Result.error("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record newRecord = new Record(nextId++, code, name);
            recordsById.put(newRecord.getId(), newRecord);
            recordsByCode.put(normalizedCode, newRecord);
            addAuditEvent(EventType.CREATE, newRecord.getId(), code, name);
            return Result.ok(newRecord);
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
            if (!recordsById.containsKey(id)) {
                return Result.error("not_found");
            }
            Record oldRecord = recordsById.get(id);
            Record updatedRecord = oldRecord.copyWithName(newName);
            recordsById.put(id, updatedRecord);
            addAuditEvent(EventType.UPDATE, updatedRecord.getId(), oldRecord.getCode(), oldRecord.getName());
            return Result.ok(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            if (!recordsById.containsKey(id)) {
                return Result.error("not_found");
            }
            Record removedRecord = recordsById.remove(id);
            recordsByCode.remove(removedRecord.getCode().toUpperCase(Locale.ROOT));
            addAuditEvent(EventType.DELETE, removedRecord.getId(), removedRecord.getCode(), removedRecord.getName());
            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                return new Page<>(Collections.emptyList(), 0);
            }
            List<Record> filteredRecords = recordsById.values()
                    .stream()
                    .filter(record -> record.matchesQuery(query))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                            .thenComparing(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());
            return new Page<>(filteredRecords, (int) recordsById.values()
                    .stream()
                    .filter(record -> record.matchesQuery(query))
                    .count());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code != null && code.matches("[A-Za-z0-9_-]{2,20}");
        }

        private void addAuditEvent(EventType eventType, long recordId, String code, String name) {
            AuditEvent event = new AuditEvent(nextAuditSeq++, eventType, recordId, code, name);
            auditEvents.add(event);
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
            return success ? value : null;
        }

        public String getError() {
            return success ? null : error;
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

        public Record copyWithName(String name) {
            return new Record(this.id, this.code, name);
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
            if (query == null) {
                return true;
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            return this.code.toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                   this.name.toLowerCase(Locale.ROOT).contains(lowerCaseQuery);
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