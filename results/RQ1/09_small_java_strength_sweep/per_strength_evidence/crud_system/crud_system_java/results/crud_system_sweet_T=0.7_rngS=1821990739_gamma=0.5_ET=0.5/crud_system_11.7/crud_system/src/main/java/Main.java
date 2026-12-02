import java.util.*;
import java.util.Locale;
import java.util.regex.Pattern;

class Main {
    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByCode; // Key: normalized code
        private final Map<Long, Record> recordsById;    // Key: id
        private final List<AuditEvent> auditEvents;
        private long nextId;
        private long nextSequenceAuditEvent;

        public Store() {
            nextId = 1;   
            nextSequenceAuditEvent = 1;
            recordsByCode = new HashMap<>();
            recordsById = new HashMap<>();
            auditEvents = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            if (!validateCode(code)) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = normalizeCode(code);
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record record = new Record(nextId++, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(record.getId(), record);
            logAuditEvent(EventType.CREATE, record);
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
            if (!validateCode(code)) {
                return new Result<>(false, null, "invalid");
            }
            code = normalizeCode(code);
            Record record = recordsByCode.get(code);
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
            if (newName == null || newName.isEmpty()) {
                return new Result<>(false, null, "invalid");
            }
            if (!validateNewName(newName)) {
                return new Result<>(false, null, "invalid_name");
            }
            Records updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.put(updatedRecord.getId(), updatedRecord);
            logAuditEvent(EventType.UPDATE, updatedRecord);
            return new Result<>(true, updatedRecord, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById remove(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            recordsByCode.remove(normalizeCode(record.getCode()));
            logAuditEvent(EventType.DELETE, record);
            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> allRecords = new ArrayList<>(recordsById.values());
            allRecords.sort(Comparator.comparing((Record r) -> normalizeCode(r.getCode())).thenComparing(Long::valueOf));
            List<Record> filtered = new ArrayList<>();
            for (Record record : allRecords) {
                if (record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    filtered.add(record);
                }

            }
            List<Record> paginated = filtered.subList(offset, Math.min(offset + limit, filtered.size()));
            return new Page<>(paginated, filtered.size());
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private boolean validateCode(String code) {
            return code != null && CODE_PATTERN.matcher(code).matches();
        }

        private boolean validateNewName(String newName) {
            return newName != null && !newName.isBlank();
        }

        private static final Pattern CODE_PATTERN = Pattern.compile("[A-Za-z0-9_-]{2,20}");

        private static String normalizeCode(String code) {
            return code.toUpperCase(Locale.ROOT);
        }

        private void logAuditEvent(EventType type, Record record) {
            AuditEvent event = new AuditEvent(nextSequenceAuditEvent++, type, record.getId(), record.getCode(), record.getName());
            auditEvents.add(event);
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
            return this.value;
        }

        public String getError() {
            return this.error;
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
            return this.items;
        }

        public int getTotal() {
            return this.total;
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
            return this.id;
        }

        public String getCode() {
            return this.code;
        }

        public String getName() {
            return this.name;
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
            return this.seq;
        }

        public EventType getType() {
            return this.type;
        }

        public long getRecordId() {
            return this.recordId;
        }

        public String getCode() {
            return this.code;
        }

        public String getName() {
            return this.name;
        }
    }

    public static enum EventType {
        CREATE,
        UPDATE,
        DELETE
    }
}