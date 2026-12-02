
import java.util.*;
import java.util.stream.Collectors;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private final Map<String, Record> recordsByCode;
        private final Map<Long, Record> recordsById;
        private final List<AuditEvent> auditEvents;
        private long currentId;
        private long currentSeq;

        public Store() {
            recordsByCode = new HashMap<>();
            recordsById = new HashMap<>();
            auditEvents = new ArrayList<>();
            currentId = 1L;
            currentSeq = 1L;
        }

        public Result<Record> create(String code, String name) {
            if (!code.matches("[A-Za-z0-9_-]{2,20}")) {
                return new Result<>(false, null, "invalid");
            }
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            Record record = new Record(currentId++, normalizedCode, name);
            recordsById.put(record.getId(), record);
            recordsByCode.put(normalizedCode, record);
            appendAuditEvent(EventType.CREATE, record);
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
            Record record = recordsByCode.get(normalizedCode);
            if (record != null) {
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Record> updateName(long id, String newName) {
            Record record = recordsById.get(id);
            if (record != null) {
                record.setName(newName);
                appendAuditEvent(EventType.UPDATE, record);
                return new Result<>(true, record, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.remove(id);
            if (record != null) {
                recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
                appendAuditEvent(EventType.DELETE, record);
                return new Result<>(true, Boolean.TRUE, null);
            } else {
                return new Result<>(false, null, "not_found");
            }
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            String lowerCaseQuery = query.toLowerCase(Locale.ROOT);
            List<Record> filteredRecords = recordsById.values().stream()
                    .filter(record -> record.getCode().toLowerCase(Locale.ROOT).contains(lowerCaseQuery) ||
                                      record.getName().toLowerCase(Locale.ROOT).contains(lowerCaseQuery))
                    .sorted(Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT))
                                      .thenComparing(Record::getId))
                    .collect(Collectors.toList());
            int total = filteredRecords.size();
            List<Record> paginatedRecords = filteredRecords.subList(offset, Math.min(offset + limit, total));
            return new Page<>(paginatedRecords, total);
        }

        public List<AuditEvent> audit() {
            return new ArrayList<>(auditEvents);
        }

        private void appendAuditEvent(EventType type, Record record) {
            AuditEvent event = new AuditEvent(currentSeq++, type, record.getId(), record.getCode(), record.getName());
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

    public enum EventType {
        CREATE, UPDATE, DELETE
    }
}