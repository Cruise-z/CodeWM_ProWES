import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByNormalizedCode = new HashMap<>();
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private final AtomicLong nextId = new AtomicLong(1);
        private final AtomicLong nextSeq = new AtomicLong(1);

        public Store() {}

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByNormalizedCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = nextId.getAndIncrement();
            Record record = new Record(id, code, name);
            recordsByNormalizedCode.put(normalizedCode, record);
            recordsById.put(id, record);
            auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.CREATE, id, code, name));
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Record record = recordsByNormalizedCode.get(normalizedCode);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                String oldName = record.getName();
                record.setName(newName);
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.UPDATE, id, record.getCode(), newName));
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
                recordsByNormalizedCode.remove(normalizedCode);
                recordsById.remove(id);
                auditEvents.add(new AuditEvent(nextSeq.getAndIncrement(), EventType.DELETE, id, record.getCode(), record.getName()));
                return new Result<>(true, Boolean.TRUE, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative.");
            }
            List<Record> filteredRecords = new ArrayList<>();
            for (Record record : recordsById.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    filteredRecords.add(record);
                }
            }
            filteredRecords.sort((r1, r2) -> {
                int codeComparison = r1.getCode().toUpperCase(Locale.ROOT).compareTo(r2.getCode().toUpperCase(Locale.ROOT));
                if (codeComparison == 0) {
                    return Long.compare(r1.getId(), r2.getId());
                }
                return codeComparison;
            });
            int totalCount = filteredRecords.size();
            List<Record> paginatedItems = filteredRecords.subList(Math.min(offset, totalCount), Math.min(offset + limit, totalCount));
            return new Page<>(paginatedItems, totalCount);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("^[A-Za-z0-9_-]{2,20}$");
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