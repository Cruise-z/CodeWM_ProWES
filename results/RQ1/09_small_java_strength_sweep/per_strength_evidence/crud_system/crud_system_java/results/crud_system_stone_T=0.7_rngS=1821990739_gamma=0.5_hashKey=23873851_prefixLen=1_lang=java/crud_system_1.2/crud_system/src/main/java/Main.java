import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByCode = new HashMap<>();
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private final AtomicLong nextId = new AtomicLong(1);
        private final AtomicLong nextSeq = new AtomicLong(1);

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!Pattern.matches("[A-Za-z0-9_-]{2,20}", code)) {
                return Result.error("invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(id, record);
            auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.CREATE, id, code, name));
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
            Record updatedRecord = new Record(id, record.getCode(), newName);
            recordsById.put(id, updatedRecord);
            String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
            recordsByCode.put(normalizedCode, updatedRecord);
            auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.UPDATE, id, record.getCode(), newName));
            return Result.ok(updatedRecord);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return Result.error("not_found");
            }
            String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
            recordsByCode.remove(normalizedCode);
            auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.DELETE, id, record.getCode(), record.getName()));
            return Result.ok(true);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                                 r.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                            .thenComparing(Record::getId))
                    .collect(Collectors.toList());
            int total = filteredRecords.size();
            List<Record> pagedRecords = filteredRecords.subList(offset, Math.min(offset + limit, total));
            return new Page<>(pagedRecords, total);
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

        public static <T> Result<T> error(String error) {
            return new Result<>(false, null, error);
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