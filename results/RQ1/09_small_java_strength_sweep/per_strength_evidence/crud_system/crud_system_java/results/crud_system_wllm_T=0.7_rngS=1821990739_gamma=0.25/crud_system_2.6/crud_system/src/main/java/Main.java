
import java.util.*;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        System.out.println("p10_crud_system_java OK");
    }

    public static class Store {
        private static class IdGenerator {
            private long currentId = 0;
            public long getNextId() {
                return ++currentId;
            }
        }

        private static class SeqGenerator {
            private long currentSeq = 0;
            public long getNextSeq() {
                return ++currentSeq;
            }
        }

        private final Map<String, Record> recordsByCode = new HashMap<>();
        private final Map<Long, Record> recordsById = new HashMap<>();
        private final List<AuditEvent> auditEvents = new ArrayList<>();
        private final IdGenerator idGenerator = new IdGenerator();
        private final SeqGenerator seqGenerator = new SeqGenerator();

        public Store() {}

        public Result<Record> create(String code, String name) {
            String normalizedCode = code.toUpperCase(Locale.ROOT);
            if (!isValidCode(normalizedCode)) {
                return new Result<>(false, null, "invalid");
            }
            if (recordsByCode.containsKey(normalizedCode)) {
                return new Result<>(false, null, "duplicate");
            }
            long id = idGenerator.getNextId();
            Record record = new Record(id, code, name);
            recordsByCode.put(normalizedCode, record);
            recordsById.put(id, record);
            logAuditEvent(EventType.CREATE, id, code, name);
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
            record.setName(newName);
            logAuditEvent(EventType.UPDATE, id, record.getCode(), newName);
            return new Result<>(true, record, null);
        }

        public Result<Boolean> delete(long id) {
            Record record = recordsById.get(id);
            if (record == null) {
                return new Result<>(false, null, "not_found");
            }
            recordsByCode.remove(record.getCode().toUpperCase(Locale.ROOT));
            recordsById.remove(id);
            logAuditEvent(EventType.DELETE, id, record.getCode(), record.getName());
            return new Result<>(true, Boolean.TRUE, null);
        }

        public Page<Record> list(String query, int offset, int limit) {
            if (offset < 0 || limit < 0) {
                throw new IllegalArgumentException("Offset and limit must be non-negative");
            }
            List<Record> filteredRecords = new ArrayList<>();
            for (Record record : recordsByCode.values()) {
                if (matchesQuery(record.getCode(), record.getName(), query)) {
                    filteredRecords.add(record);
                }
            }
            Collections.sort(filteredRecords, Comparator.comparing((Record r) -> r.getCode().toUpperCase(Locale.ROOT)).thenComparing(Record::getId));
            int totalCount = filteredRecords.size();
            List<Record> paginatedItems = filteredRecords.subList(offset, Math.min(offset + limit, totalCount));
            return new Page<>(paginatedItems, totalCount);
        }

        public List<AuditEvent> audit() {
            return Collections.unmodifiableList(auditEvents);
        }

        private boolean isValidCode(String code) {
            return code.matches("^[A-Za-z0-9_-]{2,20}$");
        }

        private boolean matchesQuery(String code, String name, String query) {
            String normalizedQuery = query.toLowerCase(Locale.ROOT);
            return code.toLowerCase(Locale.ROOT).contains(normalizedQuery) || name.toLowerCase(Locale.ROOT).contains(normalizedQuery);
        }

        private void logAuditEvent(EventType type, long recordId, String code, String name) {
            AuditEvent event = new AuditEvent(seqGenerator.getNextSeq(), type, recordId, code, name);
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