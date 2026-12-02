
import java.io.PrintStream;
import java.util.*;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        PrintStream out = System.out;
        out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsById;
        private final Map<String, Long> recordsByCode;
        private final List<AuditEvent> auditEvents;
        private final AtomicLong nextId;
        private final AtomicLong nextSeq;

        public Store() {
            recordsById = new HashMap<>();
            recordsByCode = new HashMap<>();
            auditEvents = new ArrayList<>();
            nextId = new AtomicLong(1);
            nextSeq = new AtomicLong(1);
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches("[A-Za-z0-9_-]{2,20}")) {
                return Result.error("invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsById.put(Long.toString(id), record);
            recordsByCode.put(normalizedCode, id);
            appendAuditEvent(EventType.CREATE, id, code, name);
            return Result.ok(record);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(Long.toString(id));
            if (record != null) {
                return Result.ok(record);
            }
            return Result.error("not_found");
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = recordsByCode.get(normalizedCode);
            if (id != null) {
                return Result.ok(recordsById.get(id.toString()));
            }
            return Result.error("not_found");
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(Long.toString(id));
            if (record == null) {
                return Result.error("not_found");
            }
            Record updatedRecord = record.updateName(newName);
            recordsById.put(Long.toString(id), updatedRecord);
            appendAuditEvent(EventType.UPDATE, id, updatedRecord.getCode(), updatedRecord.getName());
            return Result.ok(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(Long.toString(id));
            if (record == null) {
                return Result.error("not_found");
            }
            recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
            appendAuditEvent(EventType.DELETE, id, record.getCode(), record.getName());
            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> allMatches = new ArrayList<>();
            for (Record record : recordsById.values()) {
                if (matchesQuery(record, query)) {
                    allMatches.add(record);
                }
            }
            Collections.sort(allMatches, Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId));
            int toIndex = Math.min(offset + limit, allMatches.size());
            List<Record> pageItems = allMatches.subList(offset, toIndex);
            return new Page<>(pageItems, allMatches.size());
        }

        private boolean matchesQuery(Record record, String query) {
            if (query.isEmpty()) {
                return true;
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            return record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                   record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery);
        }

        private void appendAuditEvent(EventType type, long id, String code, String name) {
            long seq = nextSeq.getAndIncrement();
            auditEvents.add(new AuditEvent(seq, type, id, code, name));
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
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

        public boolean isOk() {
            return ok;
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

        public static <T> Result<T> error(String errorMessage) {
            return new Result<>(false, null, errorMessage);
        }
    }

    public static class Page<T> {
        private final List<T> items;
        private final int total;

        private Page(List<T> items, int total) {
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

        private Record(long id, String code, String name) {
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

        private Record updateName(String newName) {
            return new Record(id, code, newName);
        }
    }

    public static class AuditEvent {
        private final long seq;
        private final EventType type;
        private final long recordId;
        private final String code;
        private final String name;

        private AuditEvent(long seq, EventType type, long recordId, String code, String name) {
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

    public enum EventType {
        CREATE, UPDATE, DELETE;
    }
}