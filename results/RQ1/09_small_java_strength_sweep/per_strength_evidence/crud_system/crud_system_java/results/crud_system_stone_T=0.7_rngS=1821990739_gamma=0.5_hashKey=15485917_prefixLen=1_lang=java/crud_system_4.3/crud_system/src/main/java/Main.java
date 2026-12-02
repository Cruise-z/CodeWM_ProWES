import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private Map<String, Record> codeToRecord;
        private Map<Long, Record> idToRecord;
        private long nextId;
        private long nextAuditSeq;
        private List<AuditEvent> auditEvents;

        public Store() {
            this.codeToRecord = new HashMap<>();
            this.idToRecord = new HashMap<>();
            this.nextId = 1;
            this.nextAuditSeq = 1;
            this.auditEvents = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches("[A-Za-z0-9_-]{2,20}")) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (codeToRecord.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record newRecord = new Record(nextId, code, name);
            codeToRecord.put(normalizedCode, newRecord);
            idToRecord.put(nextId, newRecord);
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.CREATE, newRecord.getId(), newRecord.getCode(), newRecord.getName()));
            nextId++;
            return new Result<>(true, newRecord, null);
        }

        public Result<Record> readById(long id) {
            Record record = idToRecord.get(id);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = codeToRecord.get(normalizedCode);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = idToRecord.get(id);
            if (record != null) {
                record.setName(newName);
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.UPDATE, record.getId(), record.getCode(), record.getName()));
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = idToRecord.get(id);
            if (record != null) {
                String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
                codeToRecord.remove(normalizedCode);
                idToRecord.remove(id);
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.DELETE, record.getId(), record.getCode(), record.getName()));
                return new Result<>(true, Boolean.TRUE, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);

            List<Record> filteredRecords = idToRecord.values()
                    .stream()
                    .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)
                            || record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparingLong(Record::getId))
                    .skip(offset)
                    .limit(limit)
                    .collect(Collectors.toList());

            return new Page<>(filteredRecords, (int) idToRecord.values().stream()
                    .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery)
                            || record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .count());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }
    }

    public static class Result<T> {
        private final boolean ok;
        private final T value;
        private final String error;

        public Result(boolean ok, T value, String error) {
            this.ok = ok;
            this.value = ok ? value : null;
            this.error = ok ? null : Objects.requireNonNull(error);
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
            this.items = items;
            this.total = total;
        }

        public List<T> getItems() {
            return Collections.unmodifiableList(items);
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
            this.code = Objects.requireNonNull(code);
            this.name = Objects.requireNonNull(name);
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

        public void setName(String newName) {
            this.name = Objects.requireNonNull(newName);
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
            this.type = Objects.requireNonNull(type);
            this.recordId = recordId;
            this.code = Objects.requireNonNull(code);
            this.name = Objects.requireNonNull(name);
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