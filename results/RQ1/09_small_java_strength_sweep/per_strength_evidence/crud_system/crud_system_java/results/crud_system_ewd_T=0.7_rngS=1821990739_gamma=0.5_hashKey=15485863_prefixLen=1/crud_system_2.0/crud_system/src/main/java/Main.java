import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<Long, Record> recordsById;
        private final Map<String, Record> recordsByCode;
        private final List<AuditEvent> auditEvents;
        private final AtomicLong nextId;
        private final AtomicLong nextSeq;
        private static final Pattern VALID_CODE_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");

        public Store() {
            recordsById = new HashMap<>();
            recordsByCode = new HashMap<>();
            auditEvents = new ArrayList<>();
            nextId = new AtomicLong(1);
            nextSeq = new AtomicLong(1);
        }

        public Result<Record> create(String code, String name) {
            if (!VALID_CODE_PATTERN.matcher(code).matches()) {
                return Result.error("invalid");
            }

            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }

            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsById.put(id, record);
            recordsByCode.put(normalizedCode, record);
            auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.CREATE, id, code, name));
            return Result.ok(record);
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
            Record record = recordsByCode.get(code.toUpperCase(Locale.ROOT));
            if (record != null) {
                return Result.ok(record);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                String originalName = record.getName();
                record.setName(newName);
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.UPDATE, id, record.getCode(), newName));
                return Result.ok(record);
            } else {
                return Result.error("not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.DELETE, id, record.getCode(), record.getName()));
                return Result.ok(Boolean.TRUE);
            } else {
                return Result.error("not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("offset and limit must be non-negative");
            }

            query = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(query) || r.getName().toLowerCase(Locale.ROOT).contains(query))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparingLong(Record::getId))
                    .collect(Collectors.toList());

            int total = filteredRecords.size();
            List<Record> items = filteredRecords.subList(Math.min(offset, total), Math.min(offset + limit, total));
            return new Page<>(items, total);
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

        public void setName(String name) {
            this.name = name;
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

    public enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}