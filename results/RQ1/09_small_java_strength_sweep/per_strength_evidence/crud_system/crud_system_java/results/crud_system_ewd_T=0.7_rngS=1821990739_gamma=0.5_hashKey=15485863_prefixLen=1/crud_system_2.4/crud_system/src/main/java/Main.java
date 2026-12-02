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
        private final AtomicLong nextAuditSeq = new AtomicLong(1);

        private static final Pattern VALID_CODE_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");

        public Store() {}

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!VALID_CODE_PATTERN.matcher(normalizedCode).matches()) {
                return new Result<>(null, false, "invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(null, false, "duplicate");
            }
            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(id, record);
            appendAuditEvent(EventType.CREATE, record);
            return new Result<>(record, true, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = recordsByCode.get(normalizedCode);
            if (record != null) {
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
                recordsById.put(id, updatedRecord);
                recordsByCode.put(record.getCode().toUpperCase(Locale.ROOT), updatedRecord);
                appendAuditEvent(EventType.UPDATE, updatedRecord);
                return new Result<>(updatedRecord, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                recordsById.remove(id);
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                appendAuditEvent(EventType.DELETE, record);
                return new Result<>(Boolean.TRUE, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            query = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(query) || r.getName().toLowerCase(Locale.ROOT).contains(query))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparingLong(Record::getId))
                    .collect(Collectors.toList());
            int total = filteredRecords.size();
            List<Record> paginatedItems = filteredRecords.subList(Math.min(offset, total), Math.min(offset + limit, total));
            return new Page<>(paginatedItems, total);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private void appendAuditEvent(EventType type, Record record) {
            long seq = nextAuditSeq.getAndIncrement();
            AuditEvent event = new AuditEvent(seq, type, record.getId(), record.getCode(), record.getName());
            auditEvents.add(event);
        }
    }

    public static class Result<T> {
        private final T value;
        private final boolean ok;
        private final String error;

        public Result(T value, boolean ok, String error) {
            this.value = value;
            this.ok = ok;
            this.error = error;
        }

        public boolean isOk() {
            return ok;
        }

        public T getValue() {
            return ok ? value : null;
        }

        public String getError() {
            return ok ? null : error;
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

        @Override
        public String toString() {
            return "Record{" +
                    "id=" + id +
                    ", code='" + code + '\'' +
                    ", name='" + name + '\'' +
                    '}';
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

        @Override
        public String toString() {
            return "AuditEvent{" +
                    "seq=" + seq +
                    ", type=" + type +
                    ", recordId=" + recordId +
                    ", code='" + code + '\'' +
                    ", name='" + name + '\'' +
                    '}';
        }
    }

    public enum EventType {
        CREATE,
        UPDATE,
        DELETE;
    }
}