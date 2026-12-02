import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

class Main {
    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByCode; // key: normalized code
        private final Map<Long, Record> recordsById;    // key: record id
        private final List<AuditEvent> auditEvents;
        private long nextId;
        private long nextSequenceAuditEvent;

        public Store() {
            this.recordsByCode = new HashMap<>();
            this.recordsById = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1L;
            this.nextSequenceAuditEvent = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!isCodeValid(code)) {
                return Result.error("invalid");
            }
            String normalizedCode = normalizeCode(code);
            if (recordsByCode.containsKey(normalizedCode)) {
                return Result.error("duplicate");
            }
            Record record = new Record(nextId++, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(record.getId(), record);
            logAuditEvent(EventType.CREATE, record);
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
            String normalizedCode = normalizeCode(code);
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
            logAuditEvent(EventType.UPDATE, record);
            return Result.ok(new Record(id, record.getCode(), newName));
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return Result.error("not_found");
            }
            recordsByCode.remove(normalizeCode(record.getCode()));
            logAuditEvent(EventType.DELETE, record);
            return Result.ok(Boolean.TRUE);
        }

        public Page<Record> list(String query, int offset, int limit) {
            List<Record> filteredRecords = recordsByCode.values().stream()
                    .filter(row -> matchesQuery(row, query))
                    .sorted(Comparator.comparing((Record r) -> normalizeCode(r.getCode())).thenComparing(Long::compareTo))
                    .collect(Collectors.toList());

            List<Record> paginatedItems = filteredRecords.subList(offset, Math.min(limit + offset, filteredRecords.size()))
                    .stream()
                    .map(record -> new Record(record.getId(), record.getCode(), record.getName()))
                    .collect(Collectors.toList());

            return new Page<>(paginatedItems, filteredRecords.size());
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(this.auditEvents);
        }

        private boolean isCodeValid(String code) {
            return Pattern.matches("^[A-Za-z0-9_-]{2,20}$", code);
        }

        private String normalizeCode(String code) {
            return code.toUpperCase(Locale.ROOT);
        }

        private boolean matchesQuery(Record record, String query) {
            if (query != null && !query.isEmpty()) {
                return record.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)) ||
                        record.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT));
            }
            return true;
        }

        private void logAuditEvent(EventType type, Record record) {
            AuditEvent event = new AuditEvent(nextSequenceAuditEvent++, type, record.getId(), record.getCode(), record.getName());
            auditEvents.add(event);
        }
    }

    public static class Result<T> {
        private final T value;
        private final String error;

        private Result(T value, String error) {
            this.value = value;
            this.error = error;
        }

        public static <T> Result<T> ok(T value) {
            return new Result<>(value, null);
        }

        public static <T> Result<T> error(String error) {
            return new Result<>(null, error);
        }

        public boolean isOk() {
            return error == null;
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