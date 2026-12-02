import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId;
        private long nextAuditSeq;
        private Map<String, Record> recordsByCode;
        private Map<Long, Record> recordsById;
        private List<AuditEvent> auditEvents;

        public Store() {
            this.nextId = 1L;
            this.nextAuditSeq = 1L;
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.auditEvents = new ArrayList<>();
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
            addAuditEvent(EventType.CREATE, newRecord.getId(), newRecord.getCode(), newRecord.getName());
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
            Record record = recordsById.get(id);
            if (record != null) {
                String oldName = record.getName();
                record.updateName(newName);
                addAuditEvent(EventType.UPDATE, record.getId(), record.getCode(), oldName, newName);
                return Result.ok(record);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                addAuditEvent(EventType.DELETE, record.getId(), record.getCode(), record.getName());
                return Result.ok(Boolean.TRUE);
            } else {
                return Result.error("not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(record -> record.matchesQuery(query))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                    .collect(Collectors.toList());
            int total = filteredRecords.size();
            List<Record> pageItems = filteredRecords.subList(Math.min(offset, total), Math.min(offset + limit, total));
            return new Page<>(pageItems, total);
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

        private void addAuditEvent(EventType eventType, long recordId, String code, String oldName, String newName) {
            AuditEvent event = new AuditEvent(nextAuditSeq++, eventType, recordId, code, newName, oldName);
            auditEvents.add(event);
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

        public void updateName(String newName) {
            this.name = newName;
        }

        public boolean matchesQuery(String query) {
            if (query == null || query.isEmpty()) {
                return true;
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            return getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                   getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery);
        }
    }

    public static class AuditEvent {
        private final long seq;
        private final EventType type;
        private final long recordId;
        private final String code;
        private final String name;

        public AuditEvent(long seq, EventType type, long recordId, String code, String name) {
            this(seq, type, recordId, code, name, null);
        }

        public AuditEvent(long seq, EventType type, long recordId, String code, String currentName, String previousName) {
            this.seq = seq;
            this.type = type;
            this.recordId = recordId;
            this.code = code;
            this.name = (previousName == null) ? currentName : previousName;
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