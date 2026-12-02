import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<Long, Record> recordsById;
        private final Map<String, Long> recordsByCode;
        private final List<AuditEvent> auditEvents;
        private long nextId;
        private long nextSeq;
        private static final Pattern VALID_CODE_PATTERN = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");

        public Store() {
            this.recordsById = new HashMap<>();
            this.recordsByCode = new HashMap<>();
            this.auditEvents = new ArrayList<>();
            this.nextId = 1;
            this.nextSeq = 1;
        }

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!VALID_CODE_PATTERN.matcher(normalizedCode).matches()) {
                return new Result<>(false, null, "invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record record = new Record(nextId++, normalizedCode, name);
            recordsById.put(record.getId(), record);
            recordsByCode.put(normalizedCode, record.getId());
            auditEvents.add(new AuditEvent(nextSeq++, EventType.CREATE, record));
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
            Long id = recordsByCode.get(normalizedCode);
            if (id == null) {
                return new Result<>(false, null, "not_found");
            }
            return new Result<>(true, recordsById.get(id), null);
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            Record updatedRecord = new Record(record.getId(), record.getCode(), newName);
            recordsById.put(id, updatedRecord);
            auditEvents.add(new AuditEvent(nextSeq++, EventType.UPDATE, updatedRecord));
            return new Result<>(true, updatedRecord, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            recordsByCode.remove(record.getCode());
            auditEvents.add(new AuditEvent(nextSeq++, EventType.DELETE, record));
            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative.");
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                                 r.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                                      .thenComparingLong(Record::getId))
                    .collect(Collectors.toList());
            List<Record> paginatedRecords = filteredRecords.subList(offset, Math.min(offset + limit, filteredRecords.size()));
            return new Page<>(paginatedRecords, filteredRecords.size());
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

        public AuditEvent(long seq, EventType type, Record record) {
            this.seq = seq;
            this.type = type;
            this.recordId = record.getId();
            this.code = record.getCode();
            this.name = record.getName();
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