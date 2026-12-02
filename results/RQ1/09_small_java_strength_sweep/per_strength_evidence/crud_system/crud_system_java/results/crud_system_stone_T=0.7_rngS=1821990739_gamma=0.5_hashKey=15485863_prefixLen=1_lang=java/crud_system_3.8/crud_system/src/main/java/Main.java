import java.io.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> auditEvents;
        private final AtomicLong nextId;
        private final AtomicLong nextSeq;
        private static final Pattern VALID_CODE_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = new AtomicLong(1);
            this.nextSeq = new AtomicLong(1);
        }

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(normalizedCode)) {
                return new Result<>(false, null, "invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = nextId.getAndIncrement();
            long seq = nextSeq.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(id, record);
            auditEvents.add(new AuditEvent(seq, EventType.CREATE, id, code, name));
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = recordsByCode.get(normalizedCode);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            long seq = nextSeq.getAndIncrement();
            record.setName(newName);
            auditEvents.add(new AuditEvent(seq, EventType.UPDATE, id, record.getCode(), newName));
            return new Result<>(true, record, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            long seq = nextSeq.getAndIncrement();
            recordsById.remove(id);
            recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
            auditEvents.add(new AuditEvent(seq, EventType.DELETE, id, record.getCode(), record.getName()));
            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative.");
            }
            query = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(query) ||
                             r.getName().toLowerCase(Locale.ROOT).contains(query))
                .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                .collect(Collectors.toList());
            int totalCount = filteredRecords.size();
            List<Record> paginatedRecords = filteredRecords.subList(
                Math.min(offset, totalCount),
                Math.min(offset + limit, totalCount)
            );
            return new Page<>(paginatedRecords, totalCount);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private boolean isValidCode(String code) {
            return VALID_CODE_PATTERN.matcher(code).matches();
        }
    }

    public static class Result<T> {
        private final boolean ok;
        private final T value;
        private final String error;

        public Result(boolean ok, T value, String error) {
            this.ok = ok;
            this.value = value;
            this.error = error;
        }

        public boolean isOk() {
            return ok;
        }

        public T getValue() {
            return ok ? value : null;
        }

        public String getError() {
            return !ok ? error : null;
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

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}