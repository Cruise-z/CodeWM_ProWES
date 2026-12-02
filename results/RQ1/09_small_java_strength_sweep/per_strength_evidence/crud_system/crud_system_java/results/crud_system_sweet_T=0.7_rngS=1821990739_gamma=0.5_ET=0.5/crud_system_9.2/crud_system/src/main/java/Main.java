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
            Record record = new Record(nextId, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(nextId, record);
            nextId++;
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
            String normalizedCode = normalizeCode(code);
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
            logAuditEvent(EventType.UPDATE, id, record.getCode(), record.getName());
            record.updateName(newName);
            logAuditEvent(EventType.UPDATE, record);
            return new Result<>(true, record, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            logAuditEvent(EventType.DELETE, id, record.getCode(), record.getName());
            removeRecordFromIndices(record);
            return new Result<>(true, Boolean.TRUE, null);
        }

        private void removeRecordFromIndices(Record record) {
            String normalizedCode = normalizeCode(record.getCode());
            recordsByCode.remove(normalizedCode);
            recordsById.remove(record.getId());
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> allRecords = new ArrayList<>(recordsById.values());
            allRecords.sort((r1, r2) -> {
                int cmp = normalizeCode(r1.getCode()).compareTo(normalizeCode(r2.getCode()));
                if (cmp != 0) {
                    return cmp;
                }
                return Long.compare(r1.getId(), r2.getId());
            });
            List<Record> filteredRecords = new ArrayList<>();
            for (Record record : allRecords) {
                if (matchesQuery(record, query)) {
                    filteredRecords.add(record);
                }
            }
            List<Record> paginatedRecords = filteredRecords.subList(offset, Math.min(offset + limit, filteredRecords.size()));
            return new Page<>(paginatedRecords, filteredRecords.size());
        }

        private boolean matchesQuery(Record record, String query) {
            if (query != null && !query.isEmpty()) {
                query = query.toLowerCase(Locale.ROOT);
                return record.getCode().toLowerCase(Locale.ROOT).contains(query) ||
                        record.getName().toLowerCase(Locale.ROOT).contains(query);
            }
            return true;
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private static final Pattern codePattern = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");

        private boolean validateCode(String code) {
            return codePattern.matcher(code).matches();
        }

        private String normalizeCode(String code) {
            return code.toUpperCase(Locale.ROOT);
        }

        private void logAuditEvent(EventType type, Record record) {
            logAuditEvent(type, record.getId(), record.getCode(), record.getName());
        }

        private void logAuditEvent(EventType type, long id, String code, String name) {
            AuditEvent event = new AuditEvent(nextSequenceAuditEvent++, type, id, code, name);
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

        public void updateName(String newName) {
            this.name = newName;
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