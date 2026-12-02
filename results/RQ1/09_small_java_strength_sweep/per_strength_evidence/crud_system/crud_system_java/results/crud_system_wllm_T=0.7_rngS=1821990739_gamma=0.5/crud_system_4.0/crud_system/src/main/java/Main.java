import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.regex.*;

class Main {
    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private static final Pattern CODE_PATTERN = Pattern.compile("[A-Za-z0-9_-]{2,20}");
        private final Map<Long, Record> records = new HashMap<>();
        private final Map<String, Long> codeToId = new HashMap<>(); // Using toUpperCase(Locale.ROOT)
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private long nextId = 1;
        private long nextSeq = 1;

        public Store() {}

        public Result<Record> create(String code, String name) {
            if (!CODE_PATTERN.matcher(code).matches()) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (codeToId.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = nextId++;
            Record record = new Record(id, code, name);
            records.put(id, record);
            codeToId.put(normalizedCode, id);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.CREATE, id, code, name));
            return new Result<>(true, record, null);
        }

        public Result<Record> readById(long id) {
            Record record = records.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, record, null);
        }

        public Result<Record> readByCode(String code) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            Long id = codeToId.get(normalizedCode);
            if (id == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, records.get(id), null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = records.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            records.put(id, updatedRecord);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.UPDATE, id, updatedRecord.getCode(), updatedRecord.getName()));
            return new Result<>(true, updatedRecord, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = records.remove(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            codeToId.remove(record.getCode().toUpperCase(Locale.ROOT));
            auditEvents.add(new AuditEvent(nextSeq++, EventType.DELETE, id, record.getCode(), record.getName()));
            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("offset and limit must be non-negative");
            }
            List<Record> filtered = new ArrayList<>();
            for (Record record : records.values()) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) ||
                    record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    filtered.add(record);
                }
            }
            filtered.sort((r1, r2) -> {
                int cmp = r1.getCode().toUpperCase(Locale.ROOT).compareTo(r2.getCode().toUpperCase(Locale.ROOT));
                if (cmp != 0) {
                    return cmp;
                }
                return Long.compare(r1.getId(), r2.getId());
            });
            List<Record> paginated = filtered.subList(offset, Math.min(offset + limit, filtered.size()));
            return new Page<>(paginated, filtered.size());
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