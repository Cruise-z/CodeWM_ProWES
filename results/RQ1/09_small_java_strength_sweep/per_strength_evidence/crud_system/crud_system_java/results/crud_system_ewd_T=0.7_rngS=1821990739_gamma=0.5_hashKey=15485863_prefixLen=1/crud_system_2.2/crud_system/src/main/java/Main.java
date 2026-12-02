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
                return new Result<>(null, false, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(null, false, "duplicate");
            }
            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsById.put(id, record);
            recordsByCode.put(normalizedCode, record);
            auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.CREATE, id, code, name));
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
            Record record = recordsByCode.get(code.toUpperCase(Locale.ROOT));
            if (record != null) {
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                String oldCode = record.getCode();
                String oldName = record.getName();
                record.setName(newName);
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.UPDATE, id, oldCode, oldName));
                return new Result<>(record, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                String oldCode = record.getCode();
                String oldName = record.getName();
                recordsById.remove(id);
                recordsByCode.remove(oldCode.toUpperCase(Locale.ROOT));
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.DELETE, id, oldCode, oldName));
                return new Result<>(Boolean.TRUE, true, null);
            } else {
                return new Result<>(null, false, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))
                            || r.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId))
                    .collect(Collectors.toList());
            int total = filteredRecords.size();
            List<Record> paginatedRecords = filteredRecords.subList(Math.min(offset, total), Math.min(offset + limit, total));
            return new Page<>(paginatedRecords, total);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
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