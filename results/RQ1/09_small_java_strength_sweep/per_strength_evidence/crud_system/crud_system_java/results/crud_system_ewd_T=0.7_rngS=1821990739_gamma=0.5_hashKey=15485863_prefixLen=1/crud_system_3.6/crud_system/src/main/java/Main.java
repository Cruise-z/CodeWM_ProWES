import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private long nextId;
        private long nextAuditSeq;
        private final Map<Long, Record> recordsById;
        private final Map<String, Record> recordsByNormalizedCode;
        private final List<AuditEvent> auditEvents;

        public Store() {
            this.nextId = 1L;
            this.nextAuditSeq = 1L;
            this.recordsById = new HashMap<>();
            this.recordsByNormalizedCode = new HashMap<>();
            this.auditEvents = new ArrayList<>();
        }

        public Result<Record> create(String code, String name) {
            if (!isValidCode(code)) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByNormalizedCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record record = new Record(nextId++, code, name);
            recordsById.put(record.getId(), record);
            recordsByNormalizedCode.put(normalizedCode, record);
            auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.CREATE, record));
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
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.UPDATE, record));
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record != null) {
                String normalizedCode = record.getCode().toUpperCase(Locale.ROOT);
                recordsById.remove(id);
                recordsByNormalizedCode.remove(normalizedCode);
                auditEvents.add(new AuditEvent(nextAuditSeq++, EventType.DELETE, record));
                return new Result<>(true, Boolean.TRUE, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative.");
            }
            List<Record> filteredRecords = recordsById.values().stream()
                .filter(r -> r.getCode().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))
                    || r.getName().toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT)))
                .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparingLong(Record::getId))
                .collect(Collectors.toList());
            int totalCount = filteredRecords.size();
            List<Record> paginatedResults = filteredRecords.subList(
                Math.min(offset, totalCount),
                Math.min(offset + limit, totalCount)
            );
            return new Page<>(paginatedResults, totalCount);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private boolean isValidCode(String code) {
            Pattern codePattern = Pattern.compile("^[A-Za-z0-9_-]{2,20}$");
            return codePattern.matcher(code).matches();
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